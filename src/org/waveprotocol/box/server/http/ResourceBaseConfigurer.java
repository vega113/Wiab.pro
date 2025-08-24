package org.waveprotocol.box.server.http;

import org.eclipse.jetty.webapp.WebAppContext;

/**
 * Configures static resource bases for the web application context.
 */
public interface ResourceBaseConfigurer {
  void configure(WebAppContext context, String[] resourceBases);
}

