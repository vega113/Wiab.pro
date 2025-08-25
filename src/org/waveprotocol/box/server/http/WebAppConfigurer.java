package org.waveprotocol.box.server.http;

import com.google.inject.Injector;
import com.google.inject.servlet.ServletModule;
import org.eclipse.jetty.webapp.WebAppContext;

/**
 * Wires the WebAppContext with listeners/filters required by the application.
 * Allows container-specific Guice setup to be abstracted.
 */
public interface WebAppConfigurer {
  void wire(WebAppContext context, Injector parentInjector, ServletModule servletModule);
}

