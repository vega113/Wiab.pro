package org.waveprotocol.box.server.rpc;

import javax.websocket.CloseReason;
import javax.websocket.Endpoint;
import javax.websocket.EndpointConfig;
import javax.websocket.MessageHandler;
import javax.websocket.Session;
import javax.websocket.server.ServerContainer;
import javax.websocket.server.ServerEndpointConfig;

import com.google.protobuf.Message;

import org.eclipse.jetty.websocket.jsr356.server.deploy.WebSocketServerContainerInitializer;
import org.waveprotocol.box.server.ws.WebSocketRegistrar;
import org.waveprotocol.box.stat.Timed;
import org.waveprotocol.wave.util.logging.Log;

/**
 * Jetty-based registrar for a JSR-356 websocket endpoint at /socket.
 */
public class JettyJsr356Registrar implements WebSocketRegistrar {
  private static final Log LOG = Log.get(JettyJsr356Registrar.class);

  @Override
  public void register(Object context, Object providerObj) {
    if (!(providerObj instanceof ServerRpcProvider)) {
      throw new IllegalArgumentException("provider must be ServerRpcProvider");
    }
    final ServerRpcProvider provider = (ServerRpcProvider) providerObj;
    try {
      ServerContainer jsrContainer = WebSocketServerContainerInitializer.configureContext(
          (org.eclipse.jetty.webapp.WebAppContext) context);
      ServerEndpointConfig sec = ServerEndpointConfig.Builder
          .create(Jsr356Endpoint.class, "/socket")
          .configurator(new ServerEndpointConfig.Configurator() {
            @Override
            public <T> T getEndpointInstance(Class<T> endpointClass) throws InstantiationException {
              return endpointClass.cast(new Jsr356Endpoint(provider));
            }
          })
          .build();
      jsrContainer.addEndpoint(sec);
    } catch (Exception e) {
      LOG.severe("Failed to configure JSR 356 websocket endpoint", e);
    }
  }

  static class Jsr356WebSocketChannel extends WebSocketChannel {
    private volatile Session session;

    Jsr356WebSocketChannel(ProtoCallback callback) {
      super(callback);
    }

    void bind(Session s) { this.session = s; }

    @Override
    protected void sendMessageString(String data) {
      Session s = this.session;
      if (s == null || !s.isOpen()) {
        LOG.warning("Websocket (JSR 356) is not connected");
        return;
      }
      s.getAsyncRemote().sendText(data);
    }
  }

  static class Jsr356WebSocketConnection extends ServerRpcProvider.Connection {
    private final Jsr356WebSocketChannel socketChannel;

    Jsr356WebSocketConnection(ServerRpcProvider provider) {
      super(provider);
      socketChannel = new Jsr356WebSocketChannel(this);
      expectMessages(socketChannel);
    }

    Jsr356WebSocketChannel getChannel() { return socketChannel; }

    @Override
    @Timed
    protected void sendMessage(int sequenceNo, Message message) {
      socketChannel.sendMessage(sequenceNo, message);
    }
  }

  public static class Jsr356Endpoint extends Endpoint {
    private final ServerRpcProvider provider;
    private Jsr356WebSocketConnection connection;

    public Jsr356Endpoint(ServerRpcProvider provider) { this.provider = provider; }

    @Override
    public void onOpen(Session session, EndpointConfig config) {
      connection = new Jsr356WebSocketConnection(provider);
      connection.getChannel().bind(session);
      session.addMessageHandler(new MessageHandler.Whole<String>() {
        @Override
        public void onMessage(String msg) {
          connection.getChannel().handleMessageString(msg);
        }
      });
    }

    @Override
    public void onClose(Session session, CloseReason closeReason) {
      if (connection != null) {
        connection.getChannel().handleDisconnect();
      }
    }
  }
}
