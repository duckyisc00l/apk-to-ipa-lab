package android.webkit;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** android.webkit.URLUtil: string checks on URLs, as the platform does them. */
public final class URLUtil {
    private URLUtil() {}
    static final String ASSET_BASE = "file:///android_asset/", RESOURCE_BASE = "file:///android_res/", FILE_BASE = "file:", PROXY_BASE = "file:///cookieless_proxy/", CONTENT_BASE = "content:";

    private static boolean starts(String url, String p) { return url != null && url.length() >= p.length() && url.regionMatches(true, 0, p, 0, p.length()); }
    public static boolean isAssetUrl(String url) { return url != null && url.startsWith(ASSET_BASE); }
    public static boolean isResourceUrl(String url) { return url != null && url.startsWith(RESOURCE_BASE); }
    @Deprecated public static boolean isCookielessProxyUrl(String url) { return url != null && url.startsWith(PROXY_BASE); }
    public static boolean isFileUrl(String url) { return url != null && url.startsWith(FILE_BASE) && !url.startsWith(ASSET_BASE) && !url.startsWith(PROXY_BASE); }
    public static boolean isAboutUrl(String url) { return starts(url, "about:"); }
    public static boolean isDataUrl(String url) { return starts(url, "data:"); }
    public static boolean isJavaScriptUrl(String url) { return starts(url, "javascript:"); }
    public static boolean isHttpUrl(String url) { return url != null && url.length() > 6 && url.substring(0, 7).equalsIgnoreCase("http://"); }
    public static boolean isHttpsUrl(String url) { return url != null && url.length() > 7 && url.substring(0, 8).equalsIgnoreCase("https://"); }
    public static boolean isNetworkUrl(String url) { return url != null && url.length() != 0 && (isHttpUrl(url) || isHttpsUrl(url)); }
    public static boolean isContentUrl(String url) { return url != null && url.startsWith(CONTENT_BASE); }
    public static boolean isValidUrl(String url) {
        if (url == null || url.length() == 0) return false;
        return isAssetUrl(url) || isResourceUrl(url) || isFileUrl(url) || isAboutUrl(url) || isHttpUrl(url) || isHttpsUrl(url) || isJavaScriptUrl(url) || isContentUrl(url);
    }
    public static String stripAnchor(String url) { int i = url.indexOf('#'); return i != -1 ? url.substring(0, i) : url; }
    public static String guessUrl(String in) {
        String s = in == null ? "" : in.trim();
        if (s.length() == 0 || s.startsWith("about:") || s.startsWith("data:") || s.startsWith("file:") || s.startsWith("javascript:")) return s;
        if (s.endsWith(".")) s = s.substring(0, s.length() - 1);
        int c = s.indexOf("://");
        if (c < 0) s = "http://" + s;
        else s = s.substring(0, c).toLowerCase(Locale.ROOT) + s.substring(c);
        try {
            java.net.URI u = new java.net.URI(s);
            String host = u.getHost();
            if (host != null && host.indexOf('.') == -1 && !host.equals("localhost")) s = s.replaceFirst(Pattern.quote(host), "www." + host + ".com");
        } catch (Exception e) { }
        return s;
    }
    public static String composeSearchUrl(String query, String template, String queryPlaceHolder) {
        int p = template.indexOf(queryPlaceHolder); if (p < 0) return null;
        try { return template.substring(0, p) + java.net.URLEncoder.encode(query, "utf-8") + template.substring(p + queryPlaceHolder.length()); }
        catch (java.io.UnsupportedEncodingException e) { return null; }
    }
    public static byte[] decode(byte[] url) throws IllegalArgumentException {
        if (url.length == 0) return new byte[0];
        byte[] t = new byte[url.length]; int n = 0;
        for (int i = 0; i < url.length; i++) {
            byte b = url[i];
            if (b == '%') {
                if (url.length - i > 2) { b = (byte) (hex(url[i + 1]) * 16 + hex(url[i + 2])); i += 2; }
                else throw new IllegalArgumentException("Invalid format");
            }
            t[n++] = b;
        }
        byte[] r = new byte[n]; System.arraycopy(t, 0, r, 0, n); return r;
    }
    private static int hex(byte b) {
        if (b >= '0' && b <= '9') return b - '0';
        if (b >= 'A' && b <= 'F') return b - 'A' + 10;
        if (b >= 'a' && b <= 'f') return b - 'a' + 10;
        throw new IllegalArgumentException("Invalid hex char '" + (char) b + "'");
    }
    private static final Pattern DISPOSITION = Pattern.compile("attachment\\s*;\\s*filename\\s*=\\s*(\"?)([^\"]*)\\1\\s*$", Pattern.CASE_INSENSITIVE);
    public static String guessFileName(String url, String contentDisposition, String mimeType) {
        String name = null, ext = null;
        if (contentDisposition != null) {
            Matcher m = DISPOSITION.matcher(contentDisposition);
            if (m.find()) { name = m.group(2); int s = name.lastIndexOf('/') + 1; if (s > 0) name = name.substring(s); }
        }
        if (name == null && url != null) {
            String path = url; int q = path.indexOf('?'); if (q >= 0) path = path.substring(0, q); int h = path.indexOf('#'); if (h >= 0) path = path.substring(0, h);
            int sl = path.lastIndexOf('/'); if (sl >= 0) path = path.substring(sl + 1);
            try { path = java.net.URLDecoder.decode(path, "UTF-8"); } catch (Exception e) { }
            if (path.length() > 0) name = path;
        }
        if (name == null) name = "downloadfile";
        int dot = name.indexOf('.');
        if (dot < 0) {
            if (mimeType != null) { ext = MimeTypeMap.getSingleton().getExtensionFromMimeType(mimeType); if (ext != null) ext = "." + ext; }
            if (ext == null) ext = mimeType != null && mimeType.toLowerCase(Locale.ROOT).startsWith("text/") ? (mimeType.equalsIgnoreCase("text/html") ? ".html" : ".txt") : ".bin";
        } else {
            if (mimeType != null) {
                String typeFromExt = MimeTypeMap.getSingleton().getMimeTypeFromExtension(name.substring(name.lastIndexOf('.') + 1));
                if (typeFromExt != null && !typeFromExt.equalsIgnoreCase(mimeType)) { ext = MimeTypeMap.getSingleton().getExtensionFromMimeType(mimeType); if (ext != null) ext = "." + ext; }
            }
            if (ext == null) ext = name.substring(dot);
            name = name.substring(0, dot);
        }
        return name + ext;
    }
}
