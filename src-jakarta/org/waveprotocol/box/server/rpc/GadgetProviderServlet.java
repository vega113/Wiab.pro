package org.waveprotocol.box.server.rpc;

import com.google.inject.Inject;
import javax.inject.Singleton;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.waveprotocol.wave.util.logging.Log;

@SuppressWarnings("serial")
@Singleton
public class GadgetProviderServlet extends HttpServlet {
  private static final Log LOG = Log.get(GadgetProviderServlet.class);

  @Inject
  public GadgetProviderServlet() {}

  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
    // Minimal stub: returns empty list (extend if needed with real gadget metadata)
    resp.setContentType("application/json; charset=utf8");
    PrintWriter w = resp.getWriter();
    w.print("[]");
    w.flush();
  }
}

