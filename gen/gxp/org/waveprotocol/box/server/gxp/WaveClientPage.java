// ===================================================================
//
//   WARNING: GENERATED CODE! DO NOT EDIT!
//
// ===================================================================
/*
 This file generated from:

 /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp
*/

package org.waveprotocol.box.server.gxp;

import com.google.gxp.base.*;
import com.google.gxp.css.*;                                                    // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L26, C44
import com.google.gxp.html.*;                                                   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L26, C44
import com.google.gxp.js.*;                                                     // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L26, C44
import com.google.gxp.text.*;                                                   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L26, C44
import org.json.JSONObject;                                                     // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L28, C3
import org.waveprotocol.box.server.gxp.TopBar;                                  // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L29, C3

public class WaveClientPage extends com.google.gxp.base.GxpTemplate {           // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L26, C44

  private static final String GXP$MESSAGE_SOURCE = "org.waveprotocol.box.server.gxp";

  public static void write(final java.lang.Appendable gxp$out, final com.google.gxp.base.GxpContext gxp_context, final JSONObject sessionJson, final JSONObject clientFlags, final String websocketAddress, final HtmlClosure topBar, final String analyticsAccount, final String lastModified)
      throws java.io.IOException {
    final java.util.Locale gxp_locale = gxp_context.getLocale();
    if (gxp_context.isUsingXmlSyntax()) {                                       // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L38, C3
      gxp$out.append("<?xml version=\"1.0\" ?>\n<!DOCTYPE html PUBLIC \"-//W3C//DTD XHTML 1.0 Transitional//EN\" \"http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd\">");   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L38, C3
    } else {
      gxp$out.append("<!DOCTYPE HTML PUBLIC \"-//W3C//DTD HTML 4.0 Transitional//EN\" \"http://www.w3.org/TR/html4/loose.dtd\">");   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L38, C3
    }
    gxp$out.append("<html");                                                    // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L38, C3
    if (gxp_context.isUsingXmlSyntax()) {                                       // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L38, C3
      gxp$out.append(" xmlns=\"http://www.w3.org/1999/xhtml\"");                // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L38, C3
    }
    gxp$out.append("><head><meta http-equiv=\"content-type\" content=\"text/html; charset=UTF-8\"");   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L38, C3
    if (gxp_context.isUsingXmlSyntax()) {                                       // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L40, C7
      gxp$out.append(" /");                                                     // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L40, C7
    }
    gxp$out.append(">\n<title>Wave in a Box</title>\n<link rel=\"shortcut icon\" href=\"/static/favicon.ico\"");   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L40, C7
    if (gxp_context.isUsingXmlSyntax()) {                                       // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L42, C7
      gxp$out.append(" /");                                                     // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L42, C7
    }
    gxp$out.append(">\n<script type=\"text/javascript\" language=\"javascript\">\n        var __session = ");   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L42, C7
    com.google.gxp.js.JavascriptAppender.INSTANCE.append(gxp$out, gxp_context, (sessionJson));   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L46, C25
    gxp$out.append(";\n        var __websocket_address = ");                    // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L46, C56
    com.google.gxp.js.JavascriptAppender.INSTANCE.append(gxp$out, gxp_context, (websocketAddress));   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L47, C35
    gxp$out.append(";\n        var __client_flags = ");                         // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L47, C71
    com.google.gxp.js.JavascriptAppender.INSTANCE.append(gxp$out, gxp_context, (clientFlags));   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L48, C30
    gxp$out.append(";\n      </script>\n<style type=\"text/css\">\n        /* TODO: Minimize this. */\n        body {\n          /* Override UA defaults. */\n          margin: 0;\n        }\n\n        .topbar {\n          height: 32px;\n          /* Line-height set to full height, in order to get vertical text alignment. */\n          line-height: 32px;\n          border-bottom: solid 1px black;\n          font-family: \"Gill Sans\", \"Lucida Grande\", Verdana, Arial, sans-serif;\n          font-size: 16px;\n\n          /* Left/right padding to keep content off the screen edges. */\n          padding: 0 0.5em;\n\n          /* Z-index to ensure topbar sits on top of the app body. */\n          position: relative;\n          z-index: 1;\n        }\n\n        .logo {\n          /* Logo image is 30px high.  1px padding brings it to 32px, which is the topbar height. */\n          padding: 1px;\n          float: left;\n        }\n\n        .title {\n          float: left;\n          margin-left: 0.5em;\n        }\n\n        .banner {\n          float: left;\n          margin-left: 0.5em;\n        }\n\n        .earth {\n          /* Earth image is 24px high.  4px padding brings it to 32px, which is the topbar height. */\n          padding: 4px;\n          float: left;\n        }\n\n        .lang {\n          height: 19px;\n        }\n\n        .domain {\n          color: #606060;\n        }\n\n        .info {\n          float: right;\n        }\n\n        .online {\n          color: green;\n        }\n\n        .connecting {\n          color: #ff7f00;\n          font-weight: bold;\n        }\n\n        .offline {\n          color: red;\n          font-weight: bold;\n        }\n\n      </style>\n<script type=\"text/javascript\" language=\"javascript\">\n      var stats = window.__stats = [];\n      window.__gwtStatsEvent = function(evt) {\n        stats[stats.length] = evt;\n        var listener = window.__stats_listener;\n        listener && listener(evt);\n        return true;\n      }\n      </script>\n<script type=\"text/javascript\" language=\"javascript\"");   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L48, C61
    gxp$out.append(" src=\"");                                                  // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L133, C9
    gxp$out.append("webclient/webclient.nocache.js?");                          // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L133, C30
    com.google.gxp.html.HtmlAppender.INSTANCE.append(gxp$out, gxp_context, (lastModified));   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L134, C42
    gxp$out.append("\"");                                                       // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L133, C9
    gxp$out.append(">\n        \n      </script>\n");                           // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L132, C7
    org.waveprotocol.box.server.gxp.AnalyticsFragment.write(gxp$out, gxp_context, analyticsAccount, org.waveprotocol.box.server.gxp.AnalyticsFragment.getDefaultError());   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L137, C7
    gxp$out.append("</head>\n<body><iframe src=\"javascript:&#39;&#39;\" id=\"__gwt_historyFrame\" style=\"position:absolute;width:0;height:0;border:0\"></iframe>\n");   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L39, C5
    com.google.gxp.html.HtmlAppender.INSTANCE.append(gxp$out, gxp_context, (topBar));   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L143, C7
    gxp$out.append("\n<div id=\"app\" style=\"position:absolute; top:33px; right:0px; bottom:0px; left:0px;\"></div>\n<noscript><div style=\"width: 22em; position: absolute; left: 50%; margin-left: -11em; color: red; background-color: white; border: 1px solid red; padding: 4px; font-family: sans-serif\">Your web browser must have JavaScript enabled\nin order for this application to display correctly.</div></noscript></body></html>");   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/WaveClientPage.gxp: L143, C32
  }

  private static final java.util.List<String> GXP$ARGLIST = java.util.Collections.unmodifiableList(java.util.Arrays.asList("sessionJson", "clientFlags", "websocketAddress", "topBar", "analyticsAccount", "lastModified"));

  /**
   * @return the names of the user defined arguments to this template.
   * This is sort of like a mapping between the positional and named
   * parameters. The first two parameters (common to all templates) are
   * not included in this list. (BTW: No, Java reflection does not
   * provide this information)
   */
  public static java.util.List<String> getArgList() {
    return GXP$ARGLIST;
  }

  private abstract static class TunnelingHtmlClosure
      extends GxpTemplate.TunnelingGxpClosure
      implements com.google.gxp.html.HtmlClosure {
  }

  public static com.google.gxp.html.HtmlClosure getGxpClosure(final JSONObject sessionJson, final JSONObject clientFlags, final String websocketAddress, final HtmlClosure topBar, final String analyticsAccount, final String lastModified) {
    return new TunnelingHtmlClosure() {
      public void writeImpl(final java.lang.Appendable gxp$out, final com.google.gxp.base.GxpContext gxp_context)
          throws java.io.IOException {
        org.waveprotocol.box.server.gxp.WaveClientPage.write(gxp$out, gxp_context, sessionJson, clientFlags, websocketAddress, topBar, analyticsAccount, lastModified);
      }
    };
  }

  /**
   * Interface that defines a strategy for writing this GXP
   */
  public interface Interface {
    public void write(final java.lang.Appendable gxp$out, final com.google.gxp.base.GxpContext gxp_context, final JSONObject sessionJson, final JSONObject clientFlags, final String websocketAddress, final HtmlClosure topBar, final String analyticsAccount, final String lastModified)
        throws java.io.IOException;

    public com.google.gxp.html.HtmlClosure getGxpClosure(final JSONObject sessionJson, final JSONObject clientFlags, final String websocketAddress, final HtmlClosure topBar, final String analyticsAccount, final String lastModified);
  }

  /**
   * Instantiable instance of this GXP
   */
  public static class Instance implements Interface {

    public Instance() {
    }

    public void write(final java.lang.Appendable gxp$out, final com.google.gxp.base.GxpContext gxp_context, final JSONObject sessionJson, final JSONObject clientFlags, final String websocketAddress, final HtmlClosure topBar, final String analyticsAccount, final String lastModified)
        throws java.io.IOException {
      org.waveprotocol.box.server.gxp.WaveClientPage.write(gxp$out, gxp_context, sessionJson, clientFlags, websocketAddress, topBar, analyticsAccount, lastModified);
    }

    public com.google.gxp.html.HtmlClosure getGxpClosure(final JSONObject sessionJson, final JSONObject clientFlags, final String websocketAddress, final HtmlClosure topBar, final String analyticsAccount, final String lastModified) {
      return new TunnelingHtmlClosure() {
        public void writeImpl(final java.lang.Appendable gxp$out, final com.google.gxp.base.GxpContext gxp_context)
            throws java.io.IOException {
          Instance.this.write(gxp$out, gxp_context, sessionJson, clientFlags, websocketAddress, topBar, analyticsAccount, lastModified);
        }
      };
    }
  }
}

// ===================================================================
//
//   WARNING: GENERATED CODE! DO NOT EDIT!
//
// ===================================================================
