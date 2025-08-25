package org.waveprotocol.box.server.http;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.server.handler.gzip.GzipHandler;
import org.eclipse.jetty.webapp.WebAppContext;

/**
 * Jetty-specific HTTP handler chain: wraps the context in a GzipHandler and attaches to server.
 */
public class JettyHttpHandlerConfigurer implements HttpHandlerConfigurer {
  @Override
  public void configure(Server httpServer, WebAppContext context) {
    GzipHandler gzip = new GzipHandler();
    gzip.setIncludedPaths("/webclient/*", "/static/*", "/render/*");
    gzip.setHandler(context);
    httpServer.setHandler(gzip);
  }
}

