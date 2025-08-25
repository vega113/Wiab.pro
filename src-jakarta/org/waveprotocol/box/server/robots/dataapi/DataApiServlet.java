/**
 * Jakarta variant of DataApiServlet.
 */
package org.waveprotocol.box.server.robots.dataapi;

import com.google.inject.Inject;
import com.google.inject.name.Named;
import com.google.wave.api.RobotSerializer;
import com.google.wave.api.data.converter.EventDataConverterManager;

import net.oauth.OAuth;
import net.oauth.OAuthAccessor;
import net.oauth.OAuthMessage;
import net.oauth.OAuthProblemException;
import net.oauth.OAuthValidator;
import net.oauth.server.HttpRequestMessage;

import org.waveprotocol.box.server.robots.OperationServiceRegistry;
import org.waveprotocol.box.server.robots.util.ConversationUtil;
import org.waveprotocol.box.server.waveserver.WaveletProvider;
import org.waveprotocol.box.server.attachment.AttachmentService;
import org.waveprotocol.wave.model.wave.ParticipantId;
import org.waveprotocol.wave.util.logging.Log;

import java.io.IOException;

import javax.inject.Singleton;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
@Singleton
public class DataApiServlet extends BaseApiServlet {

  private static final Log LOG = Log.get(DataApiServlet.class);
  private final DataApiTokenContainer tokenContainer;

  @Inject
  public DataApiServlet(RobotSerializer robotSerializer,
      EventDataConverterManager converterManager, WaveletProvider waveletProvider,
      @Named("DataApiRegistry") OperationServiceRegistry operationRegistry,
      ConversationUtil conversationUtil, OAuthValidator validator,
      DataApiTokenContainer tokenContainer, AttachmentService attachmentService) {
    super(robotSerializer, converterManager, waveletProvider, operationRegistry, conversationUtil,
        validator, attachmentService);
    this.tokenContainer = tokenContainer;
  }

  @Override
  protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
    ParticipantId participant = validateAndAuthorize(req, resp);
    if (participant != null) {
      processOpsRequest(req, resp, participant);
    }
  }

  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    ParticipantId participant = validateAndAuthorize(req, resp);
    if (participant != null) {
      processGetAttachmentRequest(req, resp, participant);
    }
  }

  private ParticipantId validateAndAuthorize(HttpServletRequest req, HttpServletResponse resp) throws IOException {
    OAuthMessage message = new OAuthMessage(req.getMethod(), req.getRequestURL().toString(), java.util.Collections.<java.util.Map.Entry<String,String>>emptyList());

    OAuthAccessor accessor;
    try {
      message.requireParameters(OAuth.OAUTH_TOKEN);
      accessor = tokenContainer.getAccessTokenAccessor(message.getParameter(OAuth.OAUTH_TOKEN));
    } catch (OAuthProblemException e) {
      LOG.info("No valid OAuth token present", e);
      resp.sendError(HttpServletResponse.SC_UNAUTHORIZED, e.getMessage());
      return null;
    }
    if (!validateMessage(req, accessor)) {
      resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
      return null;
    }
    return (ParticipantId) accessor.getProperty(DataApiTokenContainer.USER_PROPERTY_NAME);
  }
}
