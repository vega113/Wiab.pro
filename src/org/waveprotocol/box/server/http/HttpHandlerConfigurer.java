package org.waveprotocol.box.server.http;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.webapp.WebAppContext;

/**
 * Configures the HTTP handler chain for the embedded server.
 * Extracted to enable container-specific wiring and future swaps.
 */
public interface HttpHandlerConfigurer {
  void configure(Server httpServer, WebAppContext context);
}

