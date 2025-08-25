package org.waveprotocol.box.server.http;

import org.eclipse.jetty.servlet.DefaultServlet;
import org.waveprotocol.box.server.rpc.ServerRpcProvider;

/**
 * Jakarta mode: register default static mappings similar to javax variant.
 */
public class JettyServletMappingsConfigurer implements ServletMappingsConfigurer {
  @Override
  public void configure(ServerRpcProvider provider) {
    provider.addServlet("/static/*", DefaultServlet.class);
    provider.addServlet("/webclient/*", DefaultServlet.class);
    provider.addServlet("/render/*", DefaultServlet.class);
  }
}
