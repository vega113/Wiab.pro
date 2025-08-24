package org.waveprotocol.box.server.http;

import com.google.inject.Injector;
import com.google.inject.servlet.GuiceFilter;
import com.google.inject.servlet.GuiceServletContextListener;
import com.google.inject.servlet.ServletModule;
import javax.servlet.DispatcherType;
import javax.servlet.ServletContextListener;
import java.util.EnumSet;
import org.eclipse.jetty.webapp.WebAppContext;

/** Jetty-specific Guice + filter wiring for the WebAppContext. */
public class JettyWebAppConfigurer implements WebAppConfigurer {
  @Override
  public void wire(WebAppContext context, Injector parentInjector, ServletModule servletModule) {
    ServletContextListener contextListener = new GuiceServletContextListener() {
      private final Injector childInjector = parentInjector.createChildInjector(servletModule);
      @Override
      protected Injector getInjector() {
        return childInjector;
      }
    };
    context.addEventListener(contextListener);
    context.addFilter(GuiceFilter.class, "/*", EnumSet.allOf(DispatcherType.class));
  }
}

