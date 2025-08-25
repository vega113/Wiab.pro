package org.waveprotocol.box.server.rpc;

import com.google.inject.Inject;
import javax.inject.Singleton;
import com.google.inject.name.Named;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Calendar;
import java.util.List;
import java.util.logging.Level;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileItemFactory;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.commons.fileupload.FileUploadBase;
import org.apache.commons.fileupload.RequestContext;
import org.apache.commons.io.FilenameUtils;
import org.waveprotocol.box.attachment.AttachmentMetadata;
import org.waveprotocol.box.server.CoreSettings;
import org.waveprotocol.box.server.attachment.AttachmentService;
import org.waveprotocol.box.server.authentication.SessionManager;
import org.waveprotocol.box.server.persistence.AttachmentStore.AttachmentData;
import org.waveprotocol.box.server.persistence.AttachmentUtil;
import org.waveprotocol.box.server.waveserver.WaveServerException;
import org.waveprotocol.box.server.waveserver.WaveletProvider;
import org.waveprotocol.wave.media.model.AttachmentId;
import org.waveprotocol.wave.model.id.InvalidIdException;
import org.waveprotocol.wave.model.id.WaveletName;
import org.waveprotocol.wave.model.wave.ParticipantId;
import org.waveprotocol.wave.util.logging.Log;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletException;

/**
 * Jakarta variant: serves attachments and thumbnails from store.
 */
@SuppressWarnings("serial")
@Singleton
public class AttachmentServlet extends HttpServlet {
  public static final String CONTENT_TYPE_IMAGE = "image/";

  public static final String ATTACHMENT_URL = "/attachment";
  public static final String THUMBNAIL_URL = "/thumbnail";

  public static final String THUMBNAIL_PATTERN_FORMAT_NAME = "png";
  public static final String THUMBNAIL_PATTERN_DEFAULT = "default";

  private static final Log LOG = Log.get(AttachmentServlet.class);

  private final AttachmentService service;
  private final WaveletProvider waveletProvider;
  private final SessionManager sessionManager;
  private final String thumbnailPattternsDirectory;

  @Inject
  public AttachmentServlet(AttachmentService service, WaveletProvider waveletProvider,
      SessionManager sessionManager,
      @Named(CoreSettings.THUMBNAIL_PATTERNS_DIRECTORY) String thumbnailPatternsDirectory) {
    this.service = service;
    this.waveletProvider = waveletProvider;
    this.sessionManager = sessionManager;
    this.thumbnailPattternsDirectory = thumbnailPatternsDirectory;
  }

  @Override
  protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
    AttachmentId attachmentId = getAttachmentIdFromRequest(request);
    if (attachmentId == null) {
      response.sendError(HttpServletResponse.SC_NOT_FOUND);
      return;
    }

    String fileName = getFileNameFromRequest(request);
    String waveRefStr = getWaveRefFromRequest(request);

    AttachmentMetadata metadata = service.getMetadata(attachmentId);
    WaveletName waveletName;

    if (metadata == null) {
      if (waveRefStr != null) {
        waveletName = AttachmentUtil.waveRef2WaveletName(waveRefStr);
      } else {
        response.sendError(HttpServletResponse.SC_NOT_FOUND);
        return;
      }
    } else {
      waveletName = AttachmentUtil.waveRef2WaveletName(metadata.getWaveRef());
    }

    ParticipantId user = sessionManager.getLoggedInUser(request.getSession(false));
    try {
      if (!waveletProvider.checkExistence(waveletName)) {
        response.sendError(HttpServletResponse.SC_NOT_FOUND);
        return;
      }
      if (!waveletProvider.checkAccessPermission(waveletName, user)) {
        response.sendError(HttpServletResponse.SC_FORBIDDEN);
        return;
      }
    } catch (WaveServerException e) {
      LOG.warning("Problem while authorizing user: " + user + " for wavelet: " + waveletName, e);
    }

    if (metadata == null) {
      metadata = service.buildAndStoreMetadataWithThumbnail(attachmentId, waveletName, fileName, null);
    }

    String contentType;
    AttachmentData data;
    String uri = request.getRequestURI();
    if (uri.startsWith(ATTACHMENT_URL)) {
      contentType = metadata.getMimeType();
      data = service.getAttachment(attachmentId);
      if (data == null) {
        response.sendError(HttpServletResponse.SC_NOT_FOUND);
        return;
      }
    } else if (uri.startsWith(THUMBNAIL_URL)) {
      if (metadata.hasImageMetadata()) {
        contentType = AttachmentService.THUMBNAIL_MIME_TYPE;
        data = service.getThumbnail(attachmentId);
        if (data == null) {
          response.sendError(HttpServletResponse.SC_NOT_FOUND);
          return;
        }
      } else {
        contentType = THUMBNAIL_PATTERN_FORMAT_NAME;
        data = getThumbnailByContentType(metadata.getMimeType());
      }
    } else {
      response.sendError(HttpServletResponse.SC_NOT_FOUND);
      return;
    }
    if (data == null) {
      response.sendError(HttpServletResponse.SC_NOT_FOUND);
      return;
    }

    boolean isImage = contentType != null && contentType.startsWith(CONTENT_TYPE_IMAGE);
    response.setContentType(contentType);
    response.setContentLength((int) data.getSize());
    if (!isImage) {
      response.setHeader("Content-Disposition", "attachment; filename=\"" + encodeFileName(metadata.getFileName()) + "\"");
    }
    response.setStatus(HttpServletResponse.SC_OK);
    response.setDateHeader("Last-Modified", Calendar.getInstance().getTimeInMillis());
    AttachmentUtil.writeTo(data.getInputStream(), response.getOutputStream());

    LOG.info("Fetched attachment with id '" + attachmentId + "'");
  }

  @Override
  protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    request.setCharacterEncoding("UTF-8");
    RequestContext ctx = new RequestContext() {
      @Override public String getCharacterEncoding() { return request.getCharacterEncoding(); }
      @Override public String getContentType() { return request.getContentType(); }
      @Override public int getContentLength() { return request.getContentLength(); }
      @Override public java.io.InputStream getInputStream() throws IOException { return request.getInputStream(); }
    };
    if (FileUploadBase.isMultipartContent(ctx)) {
      FileItemFactory factory = new DiskFileItemFactory();
      ServletFileUpload upload = new ServletFileUpload(factory);
      try {
        @SuppressWarnings("unchecked")
        List<FileItem> items = upload.parseRequest(ctx);
        AttachmentId id = null;
        String waveRefStr = null;
        FileItem fileItem = null;
        for (FileItem item : items) {
          if (item.isFormField()) {
            if ("attachmentId".equals(item.getFieldName())) {
              id = AttachmentId.deserialise(item.getString());
            }
            if ("waveRef".equals(item.getFieldName())) {
              waveRefStr = item.getString();
            }
          } else {
            fileItem = item;
          }
        }

        if (id == null) {
          response.sendError(HttpServletResponse.SC_BAD_REQUEST, "No attachment Id in the request.");
          return;
        }
        if (waveRefStr == null) {
          response.sendError(HttpServletResponse.SC_BAD_REQUEST, "No wave reference in request.");
          return;
        }

        WaveletName waveletName = AttachmentUtil.waveRef2WaveletName(waveRefStr);
        ParticipantId user = sessionManager.getLoggedInUser(request.getSession(false));

        if (!waveletProvider.checkExistence(waveletName)) {
          response.sendError(HttpServletResponse.SC_NOT_FOUND);
          return;
        }
        if (!waveletProvider.checkAccessPermission(waveletName, user)) {
          response.sendError(HttpServletResponse.SC_FORBIDDEN);
          return;
        }

        String fileName = fileItem != null ? fileItem.getName() : null;
        if (fileName != null) {
          fileName = FilenameUtils.getName(fileName);
          service.storeAttachment(id, fileItem.getInputStream(), waveletName, fileName, user);
          response.setStatus(HttpServletResponse.SC_CREATED);
          response.getWriter().print("OK");
          response.flushBuffer();
        }
      } catch (Exception e) {
        LOG.log(Level.SEVERE, "File upload error", e);
        response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error uploading file: " + e.getMessage());
      }
    } else {
      LOG.severe("Request contents type is not supported by the servlet.");
      response.sendError(HttpServletResponse.SC_UNSUPPORTED_MEDIA_TYPE, "Unsupported content type.");
    }
  }

  private static AttachmentId getAttachmentIdFromRequest(HttpServletRequest request) {
    if (request.getPathInfo() == null || request.getPathInfo().length() == 0) {
      return null;
    }
    String id = getAttachmentIdStringFromRequest(request);
    try {
      return AttachmentId.deserialise(id);
    } catch (InvalidIdException ex) {
      LOG.log(Level.SEVERE, "Deserialize attachment Id " + id, ex);
      return null;
    }
  }

  private static String getAttachmentIdStringFromRequest(HttpServletRequest request) {
    return request.getPathInfo().substring(1);
  }

  private AttachmentData getThumbnailByContentType(String contentType) throws IOException {
    File file = new File(thumbnailPattternsDirectory, contentType.replaceAll("/", "_"));
    if (!file.exists()) {
      file = new File(thumbnailPattternsDirectory, THUMBNAIL_PATTERN_DEFAULT);
    }
    final File thumbFile = file;
    return new AttachmentData() {
      @Override
      public InputStream getInputStream() throws IOException {
        return new FileInputStream(thumbFile);
      }
      @Override
      public long getSize() {
        return thumbFile.length();
      }
    };
  }

  private static String getFileNameFromRequest(HttpServletRequest request) {
    String fileName = request.getParameter("fileName");
    return fileName != null ? fileName : "";
  }

  private static String getWaveRefFromRequest(HttpServletRequest request) {
    String waveRefStrEncoded = request.getParameter("waveRef");
    String waveRefStr = null;
    if (waveRefStrEncoded != null) {
      try {
        waveRefStr = URLDecoder.decode(waveRefStrEncoded, "UTF-8");
      } catch (UnsupportedEncodingException e) {
        LOG.warning("Problem decoding: " + waveRefStrEncoded, e);
      }
    }
    return waveRefStr;
  }

  private static String encodeFileName(String fileName) throws UnsupportedEncodingException {
    return "=?UTF-8?B?" + (new String(Base64.encodeBase64(fileName.getBytes("UTF-8")))) + "?=";
  }
}
