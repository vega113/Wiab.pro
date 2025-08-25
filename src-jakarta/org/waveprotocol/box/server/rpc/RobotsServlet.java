package org.waveprotocol.box.server.rpc;

import com.google.inject.Inject;
import javax.inject.Singleton;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.URL;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.logging.Logger;

@SuppressWarnings("serial")
@Singleton
public class RobotsServlet extends HttpServlet {
  private static Logger LOG = Logger.getLogger(RobotsServlet.class.getName());

  @Inject
  public RobotsServlet() {}

  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    PrintWriter w = resp.getWriter();
    w.println("User-agent: *");
    w.println("Disallow: /auth/");
    URL url = new URL(req.getRequestURL().toString());
    w.println("Host: " + url.getHost());
    w.println("Sitemap: " + new URL(url, "sitemap.txt").toString());
    w.flush();
  }
}

