package org.waveprotocol.box.server.http;

import java.net.InetSocketAddress;
import java.util.List;
import org.eclipse.jetty.server.Connector;
import org.eclipse.jetty.server.Server;

/**
 * Builds and returns HTTP(S) connectors for the embedded server.
 */
public interface ConnectorConfigurer {
  List<Connector> buildConnectors(Server httpServer,
      InetSocketAddress[] httpAddresses,
      boolean sslEnabled,
      String sslKeystorePath,
      String sslKeystorePassword);
}

