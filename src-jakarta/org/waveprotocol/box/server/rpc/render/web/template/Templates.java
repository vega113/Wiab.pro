package org.waveprotocol.box.server.rpc.render.web.template;

import com.google.common.base.Preconditions;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.inject.Inject;
import com.google.inject.Provider;
import com.google.inject.Singleton;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.text.MessageFormat;
import java.util.logging.Logger;
import jakarta.servlet.ServletContext;

@Singleton
public class Templates {
  public static final String OUTER_TEMPLATE = "start.html.fragment";
  public static final String WAVELIST_TEMPLATE = "wavelist.html.fragment";
  public static final String AVATAR_TEMPLATE = "avatar.html.fragment";
  public static final String DIGEST_TEMPLATE = "digest.html.fragment";
  public static final String BLIP_TEMPLATE = "blip.html.fragment";
  public static final String ANCHOR_TEMPLATE = "anchor.html.fragment";
  public static final String HEADER_TEMPLATE = "header.html.fragment";
  public static final String FEED_TEMPLATE = "feed.html.fragment";
  public static final String PERMALINK_WAVE_TEMPLATE = "permalink_client.html";
  public static final String CLIENT_TEMPLATE = "full_client.html";
  public static final String MOBILE_TEMPLATE = "mobile_client.html";
  public static final String WAVE_NOT_FOUND_TEMPLATE = "wave_not_found.html.fragment";

  public static String GA_FRAGMENT(String analyticAccount) {
    return "<script type=\"text/javascript\">\n"
        + "  var _gaq = _gaq || [];\n"
        + "  _gaq.push(['_setAccount', \"" + analyticAccount + "\"]);\n"
        + "  _gaq.push(['_trackPageview']);\n"
        + "  (function() {\n"
        + "    var ga = document.createElement('script'); ga.type = 'text/javascript'; ga.async = true;\n"
        + "    ga.src = ('https:' == document.location.protocol ? 'https://ssl' : 'http://www') + '.google-analytics.com/ga.js';\n"
        + "    var s = document.getElementsByTagName('script')[0]; s.parentNode.insertBefore(ga, s);\n"
        + "  })();\n"
        + "</script>";
  }

  private static boolean PRODUCTION_MODE = false;
  private static final Logger log = Logger.getLogger(Templates.class.getName());

  public static String convertStreamToString(InputStream is) throws IOException {
    if (is != null) {
      Writer writer = new StringWriter();
      char[] buffer = new char[1024];
      try {
        Reader reader = new BufferedReader(new InputStreamReader(is, "UTF-8"));
        int n;
        while ((n = reader.read(buffer)) != -1) {
          writer.write(buffer, 0, n);
        }
      } finally {
        is.close();
      }
      return writer.toString();
    } else {
      return "";
    }
  }

  public static String makeAnchorTag(String id) {
    return "<div class='anchor' id='" + id + "'></anchor>";
  }

  public static void insertIntoAnchor(String id, String inner, StringBuilder outer) {
    String anchorPrefix = "<div class='anchor' id='" + id + "'>";
    int offset = outer.indexOf(anchorPrefix);
    outer.insert(offset + anchorPrefix.length(), inner);
  }

  private final Cache<String, String> templates = CacheBuilder.newBuilder().build(new CacheLoader<String, String>() {
    @Override
    public String load(String template) throws Exception {
      return loadTemplate(template);
    }
  });

  private final Provider<ServletContext> servletContext;

  @Inject
  public Templates(Provider<ServletContext> servletContext) {
    this.servletContext = servletContext;
  }

  private String loadTemplate(String template) {
    InputStream is = openResource(template);
    Preconditions.checkArgument(is != null, "Could not find template named: " + template);
    try {
      return convertStreamToString(is);
    } catch (IOException e) {
      log.warning(e.toString());
    } finally {
      try { is.close(); } catch (Exception ex) {}
    }
    return "";
  }

  public InputStream openResource(String file) {
    InputStream stream = PRODUCTION_MODE ? Templates.class.getResourceAsStream(file) : servletContext.get().getResourceAsStream("/templates/" + file);
    if (null == stream) {
      log.info("Could not find resource named: " + file);
    }
    return stream;
  }

  public String process(String template, Object[] context) {
    String pattern = PRODUCTION_MODE ? templates.getIfPresent(template) : loadTemplate(template);
    return MessageFormat.format(pattern, context);
  }
}

