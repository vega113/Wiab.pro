/**
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */

package org.waveprotocol.box.server.rpc;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.inject.Inject;
import com.google.inject.Injector;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import com.google.inject.servlet.ServletModule;
import com.google.protobuf.Descriptors;
import com.google.protobuf.Descriptors.MethodDescriptor;
import com.google.protobuf.Message;
import com.google.protobuf.RpcCallback;
import com.google.protobuf.Service;
import java.net.InetSocketAddress;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Collections;
import jakarta.servlet.Filter;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpSession;
import org.eclipse.jetty.server.Connector;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.server.session.SessionHandler;
import org.eclipse.jetty.webapp.WebAppContext;
import org.waveprotocol.box.server.CoreSettings;
import org.waveprotocol.box.server.authentication.SessionManager;
import org.waveprotocol.box.server.executor.ExecutorAnnotations;
import org.waveprotocol.box.server.http.HttpHandlerConfigurer;
import org.waveprotocol.box.stat.Timed;
import org.waveprotocol.wave.clientserver.ClientServer.DisconnectRequest;
import org.waveprotocol.wave.clientserver.ClientServer.TransportAuthenticationRequest;
import org.waveprotocol.wave.common.logging.Logger;
import org.waveprotocol.wave.util.logging.Log;
import org.waveprotocol.wave.model.util.Pair;
import org.waveprotocol.wave.model.wave.ParticipantId;

/**
 * Jakarta variant of ServerRpcProvider with container-neutral wiring.
 */
public class ServerRpcProvider {
  private static final Log LOG = Log.get(ServerRpcProvider.class);

  private final InetSocketAddress[] httpAddresses;
  private final Integer flashsocketPolicyPort;
  private final java.util.concurrent.Executor threadPool;
  private final SessionManager sessionManager;
  private final SessionHandler sessionHandler;
  private final String[] resourceBases;
  private final String sessionStoreDir;
  private Server httpServer = null;
  private final boolean sslEnabled;
  private final String sslKeystorePath;
  private final String sslKeystorePassword;

  static class RegisteredServiceMethod {
    final Service service;
    final MethodDescriptor method;
    RegisteredServiceMethod(Service service, MethodDescriptor method) {
      this.service = service; this.method = method;
    }
  }

  static abstract class Connection implements ProtoCallback {
    private final Map<Integer, ServerRpcController> activeRpcs =
        new ConcurrentHashMap<Integer, ServerRpcController>();
    private ParticipantId loggedInUser;
    private final ServerRpcProvider provider;
    public Connection(ServerRpcProvider provider) { this.provider = provider; }
    protected void expectMessages(MessageExpectingChannel channel) {
      synchronized (provider.registeredServices) {
        for (RegisteredServiceMethod serviceMethod : provider.registeredServices.values()) {
          channel.expectMessage(serviceMethod.service.getRequestPrototype(serviceMethod.method));
          LOG.fine("Expecting: " + serviceMethod.method.getFullName());
        }
      }
      channel.expectMessage(org.waveprotocol.wave.clientserver.Rpc.CancelRpc.getDefaultInstance());
    }
    protected abstract void sendMessage(int sequenceNo, Message message);
    private ParticipantId authenticate(String token) {
      HttpSession session = provider.sessionManager.getSessionFromToken(token);
      ParticipantId user = provider.sessionManager.getLoggedInUser(session);
      return user;
    }
    @Override
    public void message(final int sequenceNo, Message message, String connectionId) {
      processMessage(sequenceNo, message, connectionId);
    }
    void processMessage(final int sequenceNo, Message message, String connectionId) {
      final String messageName = "/" + message.getClass().getSimpleName();
      final org.waveprotocol.box.stat.Timer profilingTimer = org.waveprotocol.box.stat.Timing.startRequest(messageName);
      if (message instanceof org.waveprotocol.wave.clientserver.Rpc.CancelRpc) {
        final ServerRpcController controller = activeRpcs.get(sequenceNo);
        if (controller == null) {
          LOG.info("CancelRpc for non-active sequence " + sequenceNo + "; ignoring");
        } else {
          LOG.info("Cancelling open RPC " + sequenceNo);
          controller.cancel();
        }
      } else if (provider.registeredServices.containsKey(message.getDescriptorForType())) {
        if (activeRpcs.containsKey(sequenceNo)) {
          throw new IllegalStateException("Can't invoke a new RPC with a sequence number already in use.");
        } else {
          final RegisteredServiceMethod serviceMethod = provider.registeredServices.get(message.getDescriptorForType());
          final ServerRpcController controller = new ServerRpcControllerImpl(message, serviceMethod.service, serviceMethod.method,
                  loggedInUser, connectionId, new RpcCallback<Message>() {
                    @Override
                    synchronized public void run(Message message) {
                      if (message instanceof org.waveprotocol.wave.clientserver.Rpc.RpcFinished
                          || !serviceMethod.method.getOptions().getExtension(org.waveprotocol.wave.clientserver.Rpc.isStreamingRpc)) {
                        boolean failed = message instanceof org.waveprotocol.wave.clientserver.Rpc.RpcFinished
                            ? ((org.waveprotocol.wave.clientserver.Rpc.RpcFinished) message).getFailed() : false;
                        LOG.fine("RPC " + sequenceNo + " is now finished, failed = " + failed);
                        if (failed) {
                          LOG.info("error = " + ((org.waveprotocol.wave.clientserver.Rpc.RpcFinished) message).getErrorText());
                        }
                        activeRpcs.remove(sequenceNo);
                      }
                      sendMessage(sequenceNo, message);
                      if (profilingTimer != null) {
                        org.waveprotocol.box.stat.Timing.stop(profilingTimer);
                      }
                    }
                   });
          activeRpcs.put(sequenceNo, controller);
          provider.threadPool.execute(controller);
        }
      } else {
        throw new IllegalStateException("Got expected but unknown message  (" + message + ") for sequence: " + sequenceNo);
      }
    }
    @Override
    public void disconnect(String connectionId) {
      Message message = DisconnectRequest.getDefaultInstance();
      final RegisteredServiceMethod serviceMethod = provider.registeredServices.get(message.getDescriptorForType());
      final ServerRpcController controller = new ServerRpcControllerImpl(message, serviceMethod.service, serviceMethod.method,
          loggedInUser, connectionId, new RpcCallback<Message>() { @Override synchronized public void run(Message m) {} });
      provider.threadPool.execute(controller);
    }
  }

  private final Map<Descriptors.Descriptor, RegisteredServiceMethod> registeredServices = Maps.newHashMap();
  private final List<ServletMapping> servletRegistry = Lists.newArrayList();
  private final List<Pair<String, Class<? extends Filter>>> filterRegistry = Lists.newArrayList();

  public ServerRpcProvider(InetSocketAddress[] httpAddresses, Integer flashsocketPolicyPort,
      String[] resourceBases, java.util.concurrent.Executor threadPool, SessionManager sessionManager,
      SessionHandler sessionHandler, String sessionStoreDir,
      boolean sslEnabled, String sslKeystorePath, String sslKeystorePassword) {
    this.httpAddresses = httpAddresses;
    this.flashsocketPolicyPort = flashsocketPolicyPort;
    this.resourceBases = resourceBases;
    this.threadPool = threadPool;
    this.sessionManager = sessionManager;
    this.sessionHandler = sessionHandler;
    this.sessionStoreDir = sessionStoreDir;
    this.sslEnabled = sslEnabled;
    this.sslKeystorePath = sslKeystorePath;
    this.sslKeystorePassword = sslKeystorePassword;
  }

  @Inject
  public ServerRpcProvider(@Named(CoreSettings.HTTP_FRONTEND_ADDRESSES) List<String> httpAddresses,
      @Named(CoreSettings.HTTP_WEBSOCKET_PUBLIC_ADDRESS) String websocketAddress,
      @Named(CoreSettings.FLASHSOCKET_POLICY_PORT) Integer flashsocketPolicyPort,
      @Named(CoreSettings.RESOURCE_BASES) List<String> resourceBases,
      org.waveprotocol.box.server.authentication.SessionManager sessionManager, SessionHandler sessionHandler,
      @Named(CoreSettings.SESSIONS_STORE_DIRECTORY) String sessionStoreDir,
      @Named(CoreSettings.ENABLE_SSL) boolean sslEnabled,
      @Named(CoreSettings.SSL_KEYSTORE_PATH) String sslKeystorePath,
      @Named(CoreSettings.SSL_KEYSTORE_PASSWORD) String sslKeystorePassword,
      @ExecutorAnnotations.ClientServerExecutor java.util.concurrent.Executor executorService) {
    this(parseAddressList(httpAddresses, websocketAddress), flashsocketPolicyPort, resourceBases.toArray(new String[0]),
        executorService, sessionManager, sessionHandler, sessionStoreDir, sslEnabled, sslKeystorePath, sslKeystorePassword);
  }

  public void startWebSocketServer(final Injector injector) {
    httpServer = new Server();
    List<Connector> connectors = injector
        .getInstance(org.waveprotocol.box.server.http.ConnectorConfigurer.class)
        .buildConnectors(httpServer, httpAddresses, sslEnabled, sslKeystorePath, sslKeystorePassword);
    for (Connector connector : connectors) httpServer.addConnector(connector);

    final WebAppContext context = new WebAppContext();
    context.setParentLoaderPriority(true);
    if (sessionHandler != null) {
      sessionHandler.setSessionIdPathParameterName(null);
      context.setSessionHandler(sessionHandler);
    }
    injector.getInstance(org.waveprotocol.box.server.http.ResourceBaseConfigurer.class)
        .configure(context, resourceBases);

    injector.getInstance(org.waveprotocol.box.server.http.ServletMappingsConfigurer.class)
        .configure(this);

    injector.getInstance(org.waveprotocol.box.server.ws.WebSocketRegistrar.class)
        .register(context, this);

    try {
      final Injector parentInjector = injector;
      final com.google.inject.servlet.ServletModule servletModule = getServletModule(parentInjector);
      injector.getInstance(org.waveprotocol.box.server.http.WebAppConfigurer.class)
          .wire(context, parentInjector, servletModule);
      injector.getInstance(HttpHandlerConfigurer.class).configure(httpServer, context);
      httpServer.start();
      restoreSessions();
    } catch (Exception e) {
      LOG.severe("Fatal error starting http server.", e);
      return;
    }
    LOG.fine("WebSocket server running.");
  }

  private void restoreSessions() { }

  public com.google.inject.servlet.ServletModule getServletModule(final Injector injector) {
    // Jakarta mode: return empty ServletModule; we don't wire servlets via Guice here.
    return new ServletModule() { protected void configureServlets() {} };
  }

  public void registerService(Service service) {
    synchronized (registeredServices) {
      for (MethodDescriptor methodDescriptor : service.getDescriptorForType().getMethods()) {
        registeredServices.put(methodDescriptor.getInputType(), new RegisteredServiceMethod(service, methodDescriptor));
      }
    }
  }

  public static class ServletMapping {
    public final String url;
    public final Class<? extends HttpServlet> clazz;
    public final Map<String, String> initParams;
    ServletMapping(String url, Class<? extends HttpServlet> clazz, Map<String, String> params) {
      this.url = url; this.clazz = clazz; this.initParams = params == null ? Maps.<String,String>newHashMap() : params;
    }
  }

  private static InetSocketAddress[] parseAddressList(List<String> addressList, String websocketAddress) {
    if (addressList == null || addressList.isEmpty()) return new InetSocketAddress[0];
    Set<InetSocketAddress> addresses = Sets.newHashSet();
    for (String address : addressList) {
      String[] parts = address.split(":");
      if (parts.length != 2) continue;
      addresses.add(new InetSocketAddress(parts[0], Integer.parseInt(parts[1])));
    }
    if (websocketAddress != null && websocketAddress.contains(":")) {
      String[] parts = websocketAddress.split(":");
      addresses.add(new InetSocketAddress(parts[0], Integer.parseInt(parts[1])));
    }
    return addresses.toArray(new InetSocketAddress[0]);
  }

  public void addServlet(String urlPattern, Class<? extends HttpServlet> servlet,
      Map<String, String> initParams) {
    servletRegistry.add(new ServletMapping(urlPattern, servlet, initParams));
  }

  public void addFilter(String urlPattern, Class<? extends Filter> filter) {
    filterRegistry.add(new Pair<String, Class<? extends Filter>>(urlPattern, filter));
  }

  public void addServlet(String urlPattern, Class<? extends HttpServlet> servlet) {
    addServlet(urlPattern, servlet, null);
  }

  /** Expose snapshot of servlet mappings for container wiring. */
  public List<ServletMapping> getServletMappings() {
    return Collections.unmodifiableList(Lists.newArrayList(servletRegistry));
  }

  /** Expose snapshot of filter mappings for container wiring. */
  public List<Pair<String, Class<? extends Filter>>> getFilterMappings() {
    return Collections.unmodifiableList(Lists.newArrayList(filterRegistry));
  }

  /** Returns the socket the WebSocket server is listening on. */
  public java.net.SocketAddress getWebSocketAddress() {
    if (httpAddresses == null || httpAddresses.length == 0) return null;
    return httpAddresses[0];
  }
}
