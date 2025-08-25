package org.waveprotocol.box.server.http;

import com.google.inject.Injector;
import com.google.inject.AbstractModule;
import com.google.inject.servlet.ServletModule;
import jakarta.servlet.DispatcherType;
import jakarta.servlet.ServletContext;
import java.util.EnumSet;
import org.eclipse.jetty.servlet.FilterHolder;
import org.eclipse.jetty.servlet.ServletHolder;
import org.eclipse.jetty.webapp.WebAppContext;
import org.waveprotocol.box.server.rpc.ServerRpcProvider;
import org.waveprotocol.wave.model.util.Pair;

/**
 * Jakarta mode: programmatically wire servlets and filters into Jetty using Guice-instantiated instances.
 */
public class JettyWebAppConfigurer implements WebAppConfigurer {
  @Override
  public void wire(WebAppContext context, Injector parentInjector, ServletModule servletModule) {
    // Obtain the provider from the parent injector to access registered mappings.
    ServerRpcProvider provider = parentInjector.getInstance(ServerRpcProvider.class);

    // Create a child injector that provides ServletContext for Jakarta Templates, etc.
    Injector injector = parentInjector.createChildInjector(new AbstractModule() {
      @Override
      protected void configure() {
        bind(ServletContext.class).toInstance(context.getServletContext());
      }
    });

    // Register servlets from the provider's registry (instantiate via Guice to honor DI).
    for (var mapping : provider.getServletMappings()) {
      var servlet = injector.getInstance(mapping.clazz);
      var holder = new ServletHolder(servlet);
      if (mapping.initParams != null) {
        for (var e : mapping.initParams.entrySet()) {
          holder.setInitParameter(e.getKey(), e.getValue());
        }
      }
      holder.setInitOrder(0);
      context.addServlet(holder, mapping.url);
    }

    // Register filters from the provider's registry (instantiate via Guice to honor DI).
    for (Pair<String, Class<? extends jakarta.servlet.Filter>> pair : provider.getFilterMappings()) {
      String pattern = pair.first;
      var filter = injector.getInstance(pair.second);
      var fholder = new FilterHolder(filter);
      context.addFilter(fholder, pattern, EnumSet.allOf(DispatcherType.class));
    }
  }
}
