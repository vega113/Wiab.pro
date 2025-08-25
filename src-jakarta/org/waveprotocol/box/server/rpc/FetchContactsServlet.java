package org.waveprotocol.box.server.rpc;

import com.google.gson.JsonElement;
import com.google.inject.Inject;
import javax.inject.Singleton;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.*;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import org.waveprotocol.box.server.contact.Contact;
import org.waveprotocol.box.server.authentication.SessionManager;
import org.waveprotocol.box.server.rpc.ProtoSerializer.SerializationException;
import org.waveprotocol.box.server.persistence.PersistenceException;
import org.waveprotocol.box.contact.ContactsProto;
import org.waveprotocol.box.contact.ContactsProto.ContactResponse;
import org.waveprotocol.box.contact.ContactsProto.ContactRequest;
import org.waveprotocol.box.server.contact.ContactManager;
import org.waveprotocol.wave.model.wave.ParticipantId;
import org.waveprotocol.wave.util.logging.Log;

@SuppressWarnings("serial")
@Singleton
public final class FetchContactsServlet extends HttpServlet {
  private final static Log LOG = Log.get(FetchContactsServlet.class);

  final static long NEW_CALLS_PERIOD_SEC = 7*24*60*60; // 7 days.
  final static long CALL_IN_TIME_SCORE_SEC = 24*60*60; // 1 day.

  private final SessionManager sessionManager;
  private final ContactManager contactManager;
  private final ProtoSerializer serializer;

  private static ContactRequest parseContactRequest(HttpServletRequest req) throws UnsupportedEncodingException {
    long timestamp = Long.parseLong(URLDecoder.decode(req.getParameter("timestamp"), "UTF-8"));
    return ContactRequest.newBuilder().setTimestamp(timestamp).build();
  }

  @Inject
  public FetchContactsServlet(SessionManager sessionManager, ContactManager contactManager,
      ProtoSerializer serializer) {
    this.sessionManager = sessionManager;
    this.contactManager = contactManager;
    this.serializer = serializer;
  }

  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
    ParticipantId participantId = sessionManager.getLoggedInUser(req.getSession(false));
    if (participantId == null) {
      resp.setStatus(HttpServletResponse.SC_FORBIDDEN);
      return;
    }
    ContactRequest contactRequest = parseContactRequest(req);
    long clientTimestamp = contactRequest.getTimestamp();
    List<Contact> contacts = new ArrayList<Contact>();
    try {
      contacts = contactManager.getContacts(participantId, clientTimestamp);
    } catch (PersistenceException ex) {
      LOG.severe("Get contacts error", ex);
    }
    resp.setContentType("application/json; charset=utf8");
    resp.setStatus(HttpServletResponse.SC_OK);
    resp.setHeader("Cache-Control", "no-store");
    try {
      long currentTimestamp = Calendar.getInstance().getTimeInMillis();
      ContactResponse response = serializeContacts(contacts, currentTimestamp);
      JsonElement responseJson = serializer.toJson(response);
      resp.getWriter().append(responseJson.toString());
    } catch (SerializationException ex) {
      LOG.severe("Contact serialization error", ex);
    }
  }

  private ContactResponse serializeContacts(List<Contact> contacts, long timestamp) {
    ContactResponse.Builder contactsBuilder = ContactsProto.ContactResponse.newBuilder();
    for (Contact contact : contacts) {
      ContactResponse.Contact.Builder contactBuilder = ContactResponse.Contact.newBuilder();
      contactBuilder.setParticipant(contact.getParticipantId().getAddress());
      contactBuilder.setScore(timestamp + contactManager.getScoreBonusAtTime(contact, timestamp));
      contactsBuilder.addContact(contactBuilder);
    }
    contactsBuilder.setTimestamp(timestamp);
    return contactsBuilder.build();
  }
}

