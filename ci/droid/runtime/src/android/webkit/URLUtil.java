package android.webkit;

import java.util.Locale;

public final class URLUtil {
    private URLUtil() {}
    private static boolean starts(String u, String p) { return u != null && u.length() >= p.length() && u.regionMatches(true, 0, p, 0, p.length()); }
    public static boolean isAssetUrl(String u) { return starts(u, "file:///android_asset/"); }
    public static boolean isResourceUrl(String u) { return starts(u, "file:///android_res/"); }
    public static boolean isFileUrl(String u) { return starts(u, "file://") && !isAssetUrl(u) && !isResourceUrl(u); }
    public static boolean isAboutUrl(String u) { return starts(u, "about:"); }
    public static boolean isDataUrl(String u) { return starts(u, "data:"); }
    public static boolean isJavaScriptUrl(String u) { return starts(u, "javascript:"); }
    public static boolean isHttpUrl(String u) { return starts(u, "http://"); }
    public static boolean isHttpsUrl(String u) { return starts(u, "https://"); }
    public static boolean isNetworkUrl(String u) { return isHttpUrl(u) || isHttpsUrl(u); }
    public static boolean isContentUrl(String u) { return starts(u, "content:"); }
    public static boolean isValidUrl(String u) { return u != null && u.length() > 0 && (isAssetUrl(u) || isResourceUrl(u) || isFileUrl(u) || isAboutUrl(u) || isHttpUrl(u) || isHttpsUrl(u) || isJavaScriptUrl(u) || isContentUrl(u)); }
    public static String guessUrl(String in) {
        if (in == null) return null; String s = in.trim();
        if (s.length() == 0 || s.contains(" ")) return s;
        if (s.contains("://") || isAboutUrl(s) || isDataUrl(s) || isJavaScriptUrl(s)) return s;
        return "http://" + s + (s.indexOf('/') < 0 ? "/" : "");
    }
    public static String stripAnchor(String u) { if (u == null) return null; int h = u.indexOf('#'); return h < 0 ? u : u.substring(0, h); }
    public static String guessFileName(String url, String contentDisposition, String mimeType) {
        String name = null;
        if (contentDisposition != null) {
            java.util.regex.Matcher m = java.util.regex.Pattern.compile("(?i)filename\\*?=(?:UTF-8'')?\"?([^\";]+)\"?").matcher(contentDisposition);
            if (m.find()) { name = m.group(1); int sl = Math.max(name.lastIndexOf('/'), name.lastIndexOf('\\')); if (sl >= 0) name = name.substring(sl + 1); }
        }
        if (name == null && url != null) {
            String p = stripAnchor(url); int q = p.indexOf('?'); if (q >= 0) p = p.substring(0, q);
            int sl = p.lastIndexOf('/'); if (sl >= 0 && sl < p.length() - 1) name = p.substring(sl + 1);
            try { if (name != null) name = java.net.URLDecoder.decode(name, "UTF-8"); } catch (Exception e) {}
        }
        if (name == null || name.length() == 0) name = "downloadfile";
        if (name.indexOf('.') < 0) {
            String ext = mimeType == null ? null : MimeTypeMap.getSingleton().getExtensionFromMimeType(mimeType.toLowerCase(Locale.ROOT));
            name += "." + (ext != null ? ext : mimeType != null && mimeType.toLowerCase(Locale.ROOT).startsWith("text/") ? (mimeType.equalsIgnoreCase("text/html") ? "html" : "txt") : "bin");
        }
        return name;
    }
    public static String composeSearchUrl(String q, String template, String placeholder) {
        if (template == null || placeholder == null || q == null) return null;
        try { return template.replace(placeholder, java.net.URLEncoder.encode(q, "UTF-8")); } catch (Exception e) { return null; }
    }
    public static byte[] decode(byte[] url) { try { return java.net.URLDecoder.decode(new String(url, "ISO-8859-1"), "ISO-8859-1").getBytes("ISO-8859-1"); } catch (Exception e) { return url; } }
}
