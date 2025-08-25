package org.waveprotocol.box.server.http;

import org.eclipse.jetty.servlet.DefaultServlet;
import org.waveprotocol.box.server.rpc.ServerRpcProvider;

/**
 * Default servlet mappings for Jetty: static, webclient, and render.
 */
public class JettyServletMappingsConfigurer implements ServletMappingsConfigurer {
  @Override
  public void configure(ServerRpcProvider provider) {
    provider.addServlet("/static/*", DefaultServlet.class);
    provider.addServlet("/webclient/*", DefaultServlet.class);
    provider.addServlet("/render/*", DefaultServlet.class);
  }
}

