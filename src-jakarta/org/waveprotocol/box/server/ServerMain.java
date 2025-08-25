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

package org.waveprotocol.box.server;

import com.google.inject.Guice;
import com.google.inject.Injector;
import com.google.inject.Key;
import com.google.inject.Module;
import com.google.inject.name.Names;
import org.apache.commons.configuration.ConfigurationException;
import org.waveprotocol.box.server.executor.ExecutorsModule;
import org.waveprotocol.box.server.rpc.ServerRpcProvider;
import org.waveprotocol.box.server.rpc.SocketStatusServlet;
import org.waveprotocol.box.server.waveserver.WaveServerException;
import org.waveprotocol.box.server.persistence.PersistenceModule;
import org.waveprotocol.wave.util.logging.Log;
import org.waveprotocol.wave.util.settings.SettingsBinder;
import org.waveprotocol.box.server.persistence.AccountStore;
import org.waveprotocol.box.server.persistence.ContactStore;
import org.waveprotocol.box.server.authentication.AccountStoreHolder;
import org.waveprotocol.wave.crypto.CertPathStore;
import org.waveprotocol.box.server.persistence.SignerInfoStore;
import org.waveprotocol.box.server.waveserver.WaveletProvider;
import org.waveprotocol.box.server.persistence.PersistenceException;

/**
 * Jakarta-mode Server entrypoint (minimal wiring): starts Jetty 11 with static resources,
 * JSR-356 websocket endpoint at /socket, and /statusz/socket JSON endpoint.
 *
 * This avoids javax.servlet-based Guice filter wiring and heavy servlet registration.
 */
public class ServerMain {
  private static final String PROPERTIES_FILE_KEY = "wave.server.config";
  private static final Log LOG = Log.get(ServerMain.class);

  public static void main(String... args) {
    try {
      Module coreSettings = SettingsBinder.bindSettings(PROPERTIES_FILE_KEY, CoreSettings.class);
      run(coreSettings);
    } catch (Throwable e) {
      e.printStackTrace();
      LOG.severe("Error running server:", e);
    }
  }

  public static void run(Module coreSettings) throws ConfigurationException, WaveServerException {
    // Avoid Guice stacktrace ASM parsing issues on Java 11+ with old Guice
    System.setProperty("guice_include_stack_traces", "OFF");
    Injector injector = Guice.createInjector(coreSettings);
    Module profilingModule = injector.getInstance(StatModule.class);
    ExecutorsModule executorsModule = injector.getInstance(ExecutorsModule.class);
    injector = injector.createChildInjector(profilingModule, executorsModule);

    // Bring in server and persistence modules (bindings are container-agnostic)
    Module serverModule = injector.getInstance(ServerModule.class);
    Module persistenceModule = injector.getInstance(PersistenceModule.class);
    // Include Robot API (Data API registry + converters) and Search module
    Module robotApiModule = new org.waveprotocol.box.server.robots.RobotApiModule();
    Module searchModule   = injector.getInstance(org.waveprotocol.box.server.SearchModule.class);
    injector = injector.createChildInjector(serverModule, persistenceModule, robotApiModule, searchModule);

    ServerRpcProvider server = injector.getInstance(ServerRpcProvider.class);

    // Initialize persistence-backed services (account/contact/signer) and wave server
    String waveDomain = injector.getInstance(Key.get(String.class, Names.named(CoreSettings.WAVE_SERVER_DOMAIN)));
    initializeServer(injector, waveDomain);

    // Filters (Jakarta variants)
    server.addFilter("/*", org.waveprotocol.box.server.stat.RequestScopeFilter.class);
    server.addFilter("/*", org.waveprotocol.box.server.stat.TimingFilter.class);

    // Minimal servlet mapping for health/status verification
    server.addServlet("/statusz/socket", SocketStatusServlet.class);

    // Search endpoints (Jakarta variants)
    server.addServlet("/search/*", org.waveprotocol.box.server.rpc.SearchServlet.class);
    server.addServlet("/searches", org.waveprotocol.box.server.rpc.SearchesServlet.class);
    server.addServlet("/notification/*", org.waveprotocol.box.server.rpc.NotificationServlet.class);

    // Attachments and helpers (Jakarta variants)
    server.addServlet(org.waveprotocol.box.server.rpc.AttachmentServlet.ATTACHMENT_URL + "/*", org.waveprotocol.box.server.rpc.AttachmentServlet.class);
    server.addServlet(org.waveprotocol.box.server.rpc.AttachmentServlet.THUMBNAIL_URL + "/*", org.waveprotocol.box.server.rpc.AttachmentServlet.class);
    server.addServlet(org.waveprotocol.box.server.rpc.AttachmentInfoServlet.ATTACHMENTS_INFO_URL, org.waveprotocol.box.server.rpc.AttachmentInfoServlet.class);
    server.addServlet("/waveref/*", org.waveprotocol.box.server.rpc.WaveRefServlet.class);
    server.addServlet("/folder/*", org.waveprotocol.box.server.rpc.FolderServlet.class);
    server.addServlet("/locale/*", org.waveprotocol.box.server.rpc.LocaleServlet.class);
    server.addServlet("/profile/*", org.waveprotocol.box.server.rpc.FetchProfilesServlet.class);
    server.addServlet("/contact/*", org.waveprotocol.box.server.rpc.FetchContactsServlet.class);

    // Shared render pages (Jakarta variants)
    server.addServlet("/render/wavelist", org.waveprotocol.box.server.rpc.render.WavelistRenderServlet.class);
    server.addServlet("/render/wave/*", org.waveprotocol.box.server.rpc.render.RenderSharedWaveServlet.class);
    server.addServlet("/robots.txt", org.waveprotocol.box.server.rpc.RobotsServlet.class);
    server.addServlet("/sitemap.txt", org.waveprotocol.box.server.rpc.SitemapServlet.class);

    // Robots endpoints (Jakarta variants)
    server.addServlet("/robot/dataapi", org.waveprotocol.box.server.robots.dataapi.DataApiServlet.class);
    server.addServlet("/robot/dataapi/rpc", org.waveprotocol.box.server.robots.dataapi.DataApiServlet.class);
    server.addServlet("/robot/rpc", org.waveprotocol.box.server.robots.active.ActiveApiServlet.class);

    // Gadgets (Jakarta variants)
    String gadgetServerHostname = injector.getInstance(com.google.inject.Key.get(String.class, com.google.inject.name.Names.named(CoreSettings.GADGET_SERVER_HOSTNAME)) );
    int gadgetServerPort = injector.getInstance(com.google.inject.Key.get(Integer.class, com.google.inject.name.Names.named(CoreSettings.GADGET_SERVER_PORT)) );
    java.util.Map<String, String> initParams = java.util.Collections.singletonMap("HostHeader", gadgetServerHostname + ":" + gadgetServerPort);
    server.addServlet("/gadgets/*", org.waveprotocol.box.server.rpc.GadgetProxyServlet.class, initParams);
    server.addServlet("/gadget/gadgetlist", org.waveprotocol.box.server.rpc.GadgetProviderServlet.class);

    // Auth + root client page (Jakarta variants)
    server.addServlet("/auth/signin", org.waveprotocol.box.server.rpc.AuthenticationServlet.class);
    server.addServlet("/auth/signout", org.waveprotocol.box.server.rpc.SignOutServlet.class);
    server.addServlet("/", org.waveprotocol.box.server.rpc.WaveClientServlet.class);

    // Subscribe search to WaveBus
    org.waveprotocol.box.server.waveserver.WaveBus waveBus = injector.getInstance(org.waveprotocol.box.server.waveserver.WaveBus.class);
    org.waveprotocol.box.server.waveserver.WaveBus.Subscriber searchSubscriber = injector.getInstance(org.waveprotocol.box.server.search.SearchBusSubscriber.class);
    waveBus.subscribe(searchSubscriber);
    // Robots passive gateway subscription
    try {
      org.waveprotocol.box.server.robots.passive.RobotsGateway robotsGateway = injector.getInstance(org.waveprotocol.box.server.robots.passive.RobotsGateway.class);
      waveBus.subscribe(robotsGateway);
    } catch (Throwable t) {
      LOG.warning("RobotsGateway binding unavailable; skipping passive robots subscription");
    }

    LOG.info("Starting server (Jakarta mode)");
    server.startWebSocketServer(injector);
  }

  private static void initializeServer(Injector injector, String waveDomain)
      throws WaveServerException {
    try {
      AccountStore accountStore = injector.getInstance(AccountStore.class);
      accountStore.initializeAccountStore();
      AccountStoreHolder.init(accountStore, waveDomain);

      ContactStore contactStore = injector.getInstance(ContactStore.class);
      contactStore.initializeContactStore();

      CertPathStore certPathStore = injector.getInstance(CertPathStore.class);
      if (certPathStore instanceof SignerInfoStore) {
        ((SignerInfoStore) certPathStore).initializeSignerInfoStore();
      }

      WaveletProvider waveServer = injector.getInstance(WaveletProvider.class);
      waveServer.initialize();
    } catch (PersistenceException e) {
      throw new WaveServerException("Persistence initialization failed", e);
    }
  }
}
