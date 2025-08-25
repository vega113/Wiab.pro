package org.waveprotocol.box.server.http;

import org.eclipse.jetty.util.resource.ResourceCollection;
import org.eclipse.jetty.webapp.WebAppContext;

/** Jetty-specific resource base configuration. */
public class JettyResourceBaseConfigurer implements ResourceBaseConfigurer {
  @Override
  public void configure(WebAppContext context, String[] resourceBases) {
    final ResourceCollection resources = new ResourceCollection(resourceBases);
    context.setBaseResource(resources);
  }
}

