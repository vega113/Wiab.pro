package org.waveprotocol.box.server.rpc;

import com.google.inject.Inject;
import javax.inject.Singleton;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.waveprotocol.box.attachment.AttachmentMetadata;
import org.waveprotocol.box.attachment.AttachmentProto.AttachmentsResponse;
import org.waveprotocol.box.attachment.proto.AttachmentMetadataProtoImpl;
import org.waveprotocol.box.server.attachment.AttachmentService;
import org.waveprotocol.box.server.authentication.SessionManager;
import org.waveprotocol.box.server.persistence.AttachmentUtil;
import org.waveprotocol.box.server.rpc.ProtoSerializer.SerializationException;
import org.waveprotocol.box.server.waveserver.WaveServerException;
import org.waveprotocol.box.server.waveserver.WaveletProvider;
import org.waveprotocol.wave.media.model.AttachmentId;
import org.waveprotocol.wave.model.id.InvalidIdException;
import org.waveprotocol.wave.model.id.WaveletName;
import org.waveprotocol.wave.model.wave.ParticipantId;
import org.waveprotocol.wave.util.logging.Log;

@SuppressWarnings("serial")
@Singleton
public class AttachmentInfoServlet extends HttpServlet {
  public static final String ATTACHMENTS_INFO_URL = "/attachmentsInfo";

  private static final Log LOG = Log.get(AttachmentInfoServlet.class);

  private final AttachmentService service;
  private final WaveletProvider waveletProvider;
  private final SessionManager sessionManager;
  private final ProtoSerializer serializer;

  @Inject
  public AttachmentInfoServlet(AttachmentService service, WaveletProvider waveletProvider,
      SessionManager sessionManager, ProtoSerializer serializer) {
    this.service = service;
    this.waveletProvider = waveletProvider;
    this.sessionManager = sessionManager;
    this.serializer = serializer;
  }

  @Override
  protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
    List<AttachmentId> attachmentIds = getIdsFromRequest(request);
    if (attachmentIds == null) {
      response.sendError(HttpServletResponse.SC_NOT_FOUND);
      return;
    }
    ParticipantId user = sessionManager.getLoggedInUser(request.getSession(false));
    AttachmentsResponse.Builder attachmentsResponse = AttachmentsResponse.newBuilder();
    for (AttachmentId id : attachmentIds) {
      AttachmentMetadata metadata = service.getMetadata(id);
      if (metadata != null) {
        boolean isAuthorized = false;
        WaveletName waveletName = AttachmentUtil.waveRef2WaveletName(metadata.getWaveRef());
        try {
          isAuthorized = waveletProvider.checkAccessPermission(waveletName, user);
        } catch (WaveServerException e) {
          LOG.warning("Problem while authorizing user: " + user + " for wavelet: " + waveletName, e);
        }
        if (isAuthorized) {
          attachmentsResponse.addAttachment(new AttachmentMetadataProtoImpl(metadata).getPB());
        }
      }
    }

    String info;
    try {
      info = serializer.toJson(attachmentsResponse.build()).toString();
    } catch (SerializationException ex) {
      LOG.log(Level.SEVERE, "Attachments info serialize", ex);
      response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
      return;
    }

    response.setStatus(HttpServletResponse.SC_OK);
    response.setContentType("application/json; charset=utf8");
    response.setHeader("Cache-Control", "no-store");
    response.getWriter().append(info);
  }

  private static List<AttachmentId> getIdsFromRequest(HttpServletRequest request) {
    String par = request.getParameter("attachmentIds");
    if (par != null) {
      List<AttachmentId> ids = new ArrayList<AttachmentId>();
      for (String id : par.split(",", -1)) {
        try {
          ids.add(AttachmentId.deserialise(id));
        } catch (InvalidIdException ex) {
          LOG.log(Level.SEVERE, "Deserialize attachment Id " + id, ex);
        }
      }
      return ids;
    }
    return null;
  }
}

