package org.waveprotocol.box.server.rpc;

import javax.inject.Singleton;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.waveprotocol.wave.util.logging.Log;

@SuppressWarnings("serial")
@Singleton
public class GadgetProxyServlet extends HttpServlet {
  private static final Log LOG = Log.get(GadgetProxyServlet.class);
  private String hostHeader;

  @Override
  public void init(ServletConfig config) throws ServletException {
    super.init(config);
    this.hostHeader = config.getInitParameter("HostHeader");
  }

  @Override
  protected void service(HttpServletRequest req, HttpServletResponse resp) throws IOException {
    if (hostHeader == null || hostHeader.isEmpty()) {
      resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "HostHeader not configured");
      return;
    }
    String path = req.getRequestURI();
    URL url = new URL("http://" + hostHeader + path);
    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
    conn.setRequestMethod("GET");
    conn.setDoInput(true);
    int code = conn.getResponseCode();
    resp.setStatus(code);
    try (var in = conn.getInputStream(); var out = resp.getOutputStream()) {
      in.transferTo(out);
    }
  }
}
