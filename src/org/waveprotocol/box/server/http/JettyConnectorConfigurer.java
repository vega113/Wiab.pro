package org.waveprotocol.box.server.http;

import com.google.common.base.Preconditions;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.List;
import org.eclipse.jetty.server.Connector;
import org.eclipse.jetty.server.HttpConfiguration;
import org.eclipse.jetty.server.HttpConnectionFactory;
import org.eclipse.jetty.server.SecureRequestCustomizer;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.server.ServerConnector;
import org.eclipse.jetty.server.SslConnectionFactory;
import org.eclipse.jetty.util.ssl.SslContextFactory;

/** Jetty-specific connector builder (HTTP/HTTPS). */
public class JettyConnectorConfigurer implements ConnectorConfigurer {
  @Override
  public List<Connector> buildConnectors(Server httpServer,
      InetSocketAddress[] httpAddresses,
      boolean sslEnabled,
      String sslKeystorePath,
      String sslKeystorePassword) {
    List<Connector> list = new ArrayList<>();
    String[] excludeCiphers = {
      "SSL_RSA_EXPORT_WITH_RC4_40_MD5", "SSL_RSA_EXPORT_WITH_DES40_CBC_SHA",
      "SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", "SSL_RSA_WITH_DES_CBC_SHA",
      "SSL_DHE_RSA_WITH_DES_CBC_SHA", "TLS_DHE_RSA_WITH_AES_128_CBC_SHA",
      "SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", "TLS_DHE_RSA_WITH_AES_256_CBC_SHA"
    };
    SslContextFactory.Server sslContextFactory = null;
    HttpConfiguration httpConfig = new HttpConfiguration();
    httpConfig.addCustomizer(new SecureRequestCustomizer());

    if (sslEnabled) {
      Preconditions.checkState(sslKeystorePath != null && !sslKeystorePath.isEmpty(),
          "SSL Keystore path left blank");
      Preconditions.checkState(sslKeystorePassword != null && !sslKeystorePassword.isEmpty(),
          "SSL Keystore password left blank");

      sslContextFactory = new SslContextFactory.Server();
      sslContextFactory.setKeyStorePath(sslKeystorePath);
      sslContextFactory.setKeyStorePassword(sslKeystorePassword);
      sslContextFactory.setExcludeCipherSuites(excludeCiphers);
      // Want client auth preserves websocket compatibility.
      sslContextFactory.setWantClientAuth(true);
    }

    for (InetSocketAddress address : httpAddresses) {
      ServerConnector connector = sslEnabled
          ? new ServerConnector(
              httpServer,
              new SslConnectionFactory(sslContextFactory, "http/1.1"),
              new HttpConnectionFactory(httpConfig))
          : new ServerConnector(httpServer);
      connector.setHost(address.getAddress().getHostAddress());
      connector.setPort(address.getPort());
      list.add(connector);
    }
    return list;
  }
}

