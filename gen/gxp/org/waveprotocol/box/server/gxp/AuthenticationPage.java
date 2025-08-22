// ===================================================================
//
//   WARNING: GENERATED CODE! DO NOT EDIT!
//
// ===================================================================
/*
 This file generated from:

 /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp
*/

package org.waveprotocol.box.server.gxp;

import com.google.gxp.base.*;
import com.google.gxp.css.*;                                                    // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L26, C42
import com.google.gxp.html.*;                                                   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L26, C42
import com.google.gxp.js.*;                                                     // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L26, C42
import com.google.gxp.text.*;                                                   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L26, C42

public class AuthenticationPage extends com.google.gxp.base.GxpTemplate {       // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L26, C42

  private static final String GXP$MESSAGE_SOURCE = "org.waveprotocol.box.server.gxp";

  public static void write(final java.lang.Appendable gxp$out, final com.google.gxp.base.GxpContext gxp_context, final String domain, final String message, final String responseType, final Boolean disableLoginPage, final String analyticsAccount)
      throws java.io.IOException {
    final java.util.Locale gxp_locale = gxp_context.getLocale();
    gxp$out.append("<html dir=\"ltr\"><head><meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\"");   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L34, C3
    if (gxp_context.isUsingXmlSyntax()) {                                       // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L36, C3
      gxp$out.append(" /");                                                     // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L36, C3
    }
    gxp$out.append(">\n<link type=\"text/css\" rel=\"stylesheet\" href=\"/static/auth.css\"");   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L36, C3
    if (gxp_context.isUsingXmlSyntax()) {                                       // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L37, C3
      gxp$out.append(" /");                                                     // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L37, C3
    }
    gxp$out.append(">\n<link type=\"text/css\" rel=\"buttons stylesheet\" href=\"/static/auth-buttons.css\"");   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L37, C3
    if (gxp_context.isUsingXmlSyntax()) {                                       // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L38, C3
      gxp$out.append(" /");                                                     // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L38, C3
    }
    gxp$out.append(">\n<link rel=\"shortcut icon\" href=\"/static/favicon.ico\"");   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L38, C3
    if (gxp_context.isUsingXmlSyntax()) {                                       // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L39, C3
      gxp$out.append(" /");                                                     // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L39, C3
    }
    gxp$out.append(">\n<title>Wave in a Box login</title>\n");                  // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L39, C3
    org.waveprotocol.box.server.gxp.AnalyticsFragment.write(gxp$out, gxp_context, analyticsAccount, org.waveprotocol.box.server.gxp.AnalyticsFragment.getDefaultError());   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L41, C3
    gxp$out.append("\n<meta name=\"google-site-verification\" content=\"GMJfIe-gJytjZawOAoKL_zW8LdEGlryA4Z7aAzCRh60\"");   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L41, C60
    if (gxp_context.isUsingXmlSyntax()) {                                       // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L42, C3
      gxp$out.append(" /");                                                     // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L42, C3
    }
    gxp$out.append("></head>\n<body onload=\"init()\"><table width=\"100%\" border=\"0\" align=\"center\" cellpadding=\"0\" cellspacing=\"0\" style=\"margin-top: 15px\"><tr><td valign=\"top\" style=\"padding-left: 20px; padding-right: 10px\"><img src=\"/static/logo.png\" border=\"0\" width=\"45px\" height=\"30\" align=\"left\" vspace=\"10\" alt=\"Wave in a Box logo\"");   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L42, C3
    if (gxp_context.isUsingXmlSyntax()) {                                       // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L49, C7
      gxp$out.append(" /");                                                     // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L49, C7
    }
    gxp$out.append("></td>\n<td width=\"95%\" bgcolor=\"#ffffff\"><table width=\"100%\" align=\"right\" cellspacing=\"0\" dir=\"ltr\"><tr><td class=\"bubble\" style=\"font-family: arial; text-align: left; font-weight: bold; padding-right: 10px;\" dir=\"ltr\"><b>Welcome to Wiab Professional</b></td></tr></table></td></tr></table>\n<table border=\"0\" width=\"100%\" cellpadding=\"1\" cellspacing=\"1\" style=\"margin-top: 10px;\"><tr><td valign=\"top\"><table><td><div style=\"margin: 0 75px 0 25px;\"><span style=\"font-weight: bold; font-size: larger\">Wiab Professional improves <a style=\"color: #0066cc;\" href=\"http://incubator.apache.org/wave/\">Apache Wave</a>:</span>\n<p><b>Supports the following new features:</b>\n<p style=\"width: 60%;\"><ul><li><a style=\"color: #0066cc;\" href=\"http://www.waveprotocol.org/protocol/design-proposals/clientserver-protocol\">New client/server protocol</a>\nwith own improvements:\n<ul><li>Separate opening of wavelets;</li>\n<li>Fully supported simultaneous editing of wave by multiple users;</li>\n<li>Displaying external changes accumulated during the period before the wave re-opening;</li>\n<li>Reconnection anytime support;</li>\n<li>Error codes.</li>\n<li>Reliability and scalability.</li></ul></li>\n<li>Wave view improvements:\n<ul><li>Google-style design;</li>\n<li>Displaying changes in set of participants and tags;</li>\n<li>Displaying deleted blips;</li>\n<li>Context menu by double click;</li></ul></li>\n<li>Full-featured search:\n<ul><li>Full text search;</li>\n<li>Search by tags;</li>\n<li>Custom searches list.</li></ul></li>\n<li>Other features:\n<ul><li>Archiving;</li>\n<li>Tags;</li>\n<li>Contact management;</li>\n<li>Login with Google;</li></ul></li></ul></p>\n<b>Improves safety, performance and scalability:</b>\n<p style=\"width: 60%;\"><ul><li>Stores digest of waves in the index;</li>\n<li>Caches waves in the memory;</li>\n<li>Increases speed of the opening wave by storing the history of snapshots of the wave;</li>\n<li>Increases speed of wave update by deferred cumulative index calculation;</li>\n<li>Accelerated gadget initialization.</li></ul></p></p></div></td></table></td>\n<td valign=\"top\" align=\"center\" style=\"padding-right: 30px\">");   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L49, C7
    if (disableLoginPage == true) {                                             // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L179, C7
      gxp$out.append("HTTP Authentication disabled by Administrator. Install and use your certificate instead.");   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L179, C47
    }
    gxp$out.append("\n");                                                       // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L181, C16
    if (disableLoginPage == false) {                                            // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L182, C7
      gxp$out.append("<form id=\"wiab_loginform\" action=\"\" method=\"post\"><table class=\"form-noindent\" style=\"padding: 1;\" border=\"0\" align=\"right\"><tr><td valign=\"top\" style=\"text-align: center\" class=\"loginBox\" width=\"280px\"><table align=\"center\" border=\"0\" cellpadding=\"1\" cellspacing=\"0\" style=\"margin: auto;\"><tr><td class=\"smallfont\" colspan=\"2\" align=\"center\">Sign\nin\n<h2>Wave in a Box</h2></td></tr>\n<tr><td colspan=\"2\" align=\"center\"></td></tr>\n<tr><td><div align=\"right\"><span class=\"wiab le lbl\">Username:</span></div></td>\n<td><input type=\"text\" name=\"address\" id=\"address\" size=\"22\" value=\"\" class=\"wiab le val\"");   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L183, C7
      if (gxp_context.isUsingXmlSyntax()) {                                     // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L205, C19
        gxp$out.append(" /");                                                   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L205, C19
      }
      gxp$out.append("></td></tr>\n<tr><td></td>\n<td align=\"right\" style=\"color: #444444; font-size: 75%; overflow: hidden; padding-top: 0px\" dir=\"ltr\">@");   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L205, C19
      com.google.gxp.html.HtmlAppender.INSTANCE.append(gxp$out, gxp_context, (domain));   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L212, C28
      gxp$out.append("</td></tr>\n<tr><td></td>\n<td align=\"right\"></td></tr>\n<tr class=\"enabled\"><td align=\"right\"><span class=\"wiab le lbl\">Password:</span></td>\n<td><input type=\"password\" name=\"password\" id=\"password\" size=\"22\" class=\"wiab le val\"");   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L210, C15
      if (gxp_context.isUsingXmlSyntax()) {                                     // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L221, C19
        gxp$out.append(" /");                                                   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L221, C19
      }
      gxp$out.append("></td></tr>\n<tr><td></td>\n<td align=\"center\" style=\"font-size: 75%; overflow: hidden;\" width=\"40px\"><label id=\"messageLbl\" style=\"display: none;\"></label></td></tr>\n<tr><td></td>\n<td align=\"left\"><table width=\"100%\" border=\"0\" cellpadding=\"1\" cellspacing=\"0\" style=\"margin: auto;\"><tr><td><input type=\"submit\" class=\"wiab le button\" name=\"signIn\" id=\"signIn\" value=\"Sign in\"");   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L221, C19
      if (gxp_context.isUsingXmlSyntax()) {                                     // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L237, C21
        gxp$out.append(" /");                                                   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L237, C21
      }
      gxp$out.append("></td>\n<td><a style=\"font-size: 12px; float: right; color: #0066cc\" href=\"/auth/change_password\">Change password</a></td></tr></table></td></tr></table>\n<table align=\"center\" border=\"0\" cellpadding=\"0\" cellspacing=\"0\"><tr><td colspan=\"2\" height=\"20\" align=\"center\" valign=\"bottom\"><div style=\"font-size: 12px; margin-left: 15px; margin-top: 5px; background-color: d3d4d6; text-align: center;\">Don&#39;t have a Wave in a Box @");   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L237, C21
      com.google.gxp.html.HtmlAppender.INSTANCE.append(gxp$out, gxp_context, (domain));   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L256, C43
      gxp$out.append("\naccount?</div>\n<div style=\"padding-bottom: 10px\"><span><a style=\"color: #0066cc; margin-left: 15px;\" href=\"/auth/register\">Register a new account</a></span></div>\n<table style=\"margin-top: 5px;\"><tr><td><span style=\"font-size: 14px; margin-right: 4px;\">or</span></td>\n<td align=\"center\"><a class=\"btn-auth btn-google\" href=\"/auth/signin_google\">Login with <b>Google</b></a></td></tr></table></td></tr></table></td></tr></table></form>");   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L256, C69
    }
    gxp$out.append("</td></tr></table>\n<table width=\"100%\" border=\"0\" align=\"center\" cellpadding=\"0\" cellspacing=\"0\" style=\"margin-top: 10px\"><tr><td width=\"95%\" bgcolor=\"#ffffff\"><table width=\"100%\" align=\"right\" cellspacing=\"0\" bgcolor=\"#C3D9FF\" dir=\"ltr\"><tr><td class=\"bubble\" style=\"font-family: arial; text-align: left; font-weight: bold; padding-right: 10px;\" dir=\"ltr\"></td></tr></table></td></tr></table>\n<br");   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L178, C7
    if (gxp_context.isUsingXmlSyntax()) {                                       // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L295, C3
      gxp$out.append(" /");                                                     // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L295, C3
    }
    gxp$out.append(">\n<br");                                                   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L295, C3
    if (gxp_context.isUsingXmlSyntax()) {                                       // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L296, C3
      gxp$out.append(" /");                                                     // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L296, C3
    }
    gxp$out.append(">\n<script type=\"text/javascript\">\n    var RESPONSE_STATUS_NONE = \"NONE\";\n    var RESPONSE_STATUS_FAILED = \"FAILED\";\n    var RESPONSE_STATUS_SUCCESS = \"SUCCESS\";\n\n    var message = ");   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L296, C3
    com.google.gxp.js.JavascriptAppender.INSTANCE.append(gxp$out, gxp_context, (message));   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L302, C19
    gxp$out.append(";\n    var responseType = ");                               // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L302, C45
    com.google.gxp.js.JavascriptAppender.INSTANCE.append(gxp$out, gxp_context, (responseType));   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L303, C24
    gxp$out.append(";\n\n    function init() {\n        setFocus();\n        handleResponse(responseType, message);\n    }\n\n    function setFocus() {\n        document.getElementById(\"address\").focus();\n    }\n\n    function handleResponse(responseType, message) {\n        var messageLbl = document.getElementById(\"messageLbl\");\n        if (responseType == RESPONSE_STATUS_NONE) {\n            messageLbl.style.display = \"none\";\n        } else if (responseType == RESPONSE_STATUS_FAILED) {\n            messageLbl.style.display = \"inline\";\n            messageLbl.style.color = \"red\";\n            messageLbl.innerHTML = message;\n        }\n    }\n  </script></body></html>");   // /Users/vega/devroot/Wiab.pro/src/org/waveprotocol/box/server/gxp/AuthenticationPage.gxp: L303, C55
  }

  private static final java.util.List<String> GXP$ARGLIST = java.util.Collections.unmodifiableList(java.util.Arrays.asList("domain", "message", "responseType", "disableLoginPage", "analyticsAccount"));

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

  public static com.google.gxp.html.HtmlClosure getGxpClosure(final String domain, final String message, final String responseType, final Boolean disableLoginPage, final String analyticsAccount) {
    return new TunnelingHtmlClosure() {
      public void writeImpl(final java.lang.Appendable gxp$out, final com.google.gxp.base.GxpContext gxp_context)
          throws java.io.IOException {
        org.waveprotocol.box.server.gxp.AuthenticationPage.write(gxp$out, gxp_context, domain, message, responseType, disableLoginPage, analyticsAccount);
      }
    };
  }

  /**
   * Interface that defines a strategy for writing this GXP
   */
  public interface Interface {
    public void write(final java.lang.Appendable gxp$out, final com.google.gxp.base.GxpContext gxp_context, final String domain, final String message, final String responseType, final Boolean disableLoginPage, final String analyticsAccount)
        throws java.io.IOException;

    public com.google.gxp.html.HtmlClosure getGxpClosure(final String domain, final String message, final String responseType, final Boolean disableLoginPage, final String analyticsAccount);
  }

  /**
   * Instantiable instance of this GXP
   */
  public static class Instance implements Interface {

    public Instance() {
    }

    public void write(final java.lang.Appendable gxp$out, final com.google.gxp.base.GxpContext gxp_context, final String domain, final String message, final String responseType, final Boolean disableLoginPage, final String analyticsAccount)
        throws java.io.IOException {
      org.waveprotocol.box.server.gxp.AuthenticationPage.write(gxp$out, gxp_context, domain, message, responseType, disableLoginPage, analyticsAccount);
    }

    public com.google.gxp.html.HtmlClosure getGxpClosure(final String domain, final String message, final String responseType, final Boolean disableLoginPage, final String analyticsAccount) {
      return new TunnelingHtmlClosure() {
        public void writeImpl(final java.lang.Appendable gxp$out, final com.google.gxp.base.GxpContext gxp_context)
            throws java.io.IOException {
          Instance.this.write(gxp$out, gxp_context, domain, message, responseType, disableLoginPage, analyticsAccount);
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
