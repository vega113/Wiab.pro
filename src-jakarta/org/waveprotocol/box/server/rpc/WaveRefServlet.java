package org.waveprotocol.box.server.rpc;

import com.google.inject.Inject;
import javax.inject.Singleton;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.waveprotocol.box.server.authentication.SessionManager;
import org.waveprotocol.wave.model.wave.ParticipantId;

@SuppressWarnings("serial")
@Singleton
public class WaveRefServlet extends HttpServlet {
  private final SessionManager sessionManager;

  @Inject
  public WaveRefServlet(SessionManager sessionManager) {
    this.sessionManager = sessionManager;
  }

  @Override
  protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    ParticipantId user = sessionManager.getLoggedInUser(req.getSession(false));
    String path = req.getRequestURI().replace("/waveref/", "");
    if (user != null) {
      resp.sendRedirect("/#" + path);
    } else {
      resp.sendRedirect("/auth/signin?r=/#" + path);
    }
  }
}

