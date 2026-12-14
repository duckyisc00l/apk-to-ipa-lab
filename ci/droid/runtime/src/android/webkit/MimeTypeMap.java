package android.webkit;

import java.util.*;

/** File-extension and MIME-type lookups, with the common types Android knows. */
public class MimeTypeMap {
    private static final MimeTypeMap sMap = new MimeTypeMap();
    private static final Map<String, String> E2M = new HashMap<String, String>(), M2E = new HashMap<String, String>();
    static {
        String[] t = {
            "txt", "text/plain", "text", "text/plain", "log", "text/plain", "md", "text/markdown", "markdown", "text/markdown", "csv", "text/csv", "tsv", "text/tab-separated-values",
            "htm", "text/html", "html", "text/html", "xhtml", "application/xhtml+xml", "css", "text/css", "js", "text/javascript", "xml", "text/xml", "json", "application/json", "ics", "text/calendar", "vcf", "text/x-vcard",
            "jpg", "image/jpeg", "jpeg", "image/jpeg", "png", "image/png", "gif", "image/gif", "webp", "image/webp", "bmp", "image/bmp", "svg", "image/svg+xml", "heic", "image/heic", "ico", "image/x-icon",
            "mp3", "audio/mpeg", "m4a", "audio/mp4", "aac", "audio/aac", "ogg", "audio/ogg", "opus", "audio/ogg", "wav", "audio/x-wav", "flac", "audio/flac",
            "mp4", "video/mp4", "m4v", "video/mp4", "webm", "video/webm", "3gp", "video/3gpp", "mkv", "video/x-matroska", "mov", "video/quicktime",
            "pdf", "application/pdf", "zip", "application/zip", "gz", "application/gzip", "tar", "application/x-tar", "apk", "application/vnd.android.package-archive",
            "doc", "application/msword", "docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", "xls", "application/vnd.ms-excel",
            "xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", "ppt", "application/vnd.ms-powerpoint", "pptx", "application/vnd.openxmlformats-officedocument.presentationml.presentation",
            "odt", "application/vnd.oasis.opendocument.text", "epub", "application/epub+zip", "rtf", "application/rtf", "ttf", "font/ttf", "otf", "font/otf", "woff", "font/woff", "woff2", "font/woff2",
        };
        for (int i = 0; i < t.length; i += 2) { E2M.put(t[i], t[i + 1]); if (!M2E.containsKey(t[i + 1])) M2E.put(t[i + 1], t[i]); }
    }
    private MimeTypeMap() {}
    public static MimeTypeMap getSingleton() { return sMap; }
    public static String getFileExtensionFromUrl(String url) {
        if (url == null || url.isEmpty()) return "";
        int f = url.lastIndexOf('#'); if (f > 0) url = url.substring(0, f);
        int q = url.lastIndexOf('?'); if (q > 0) url = url.substring(0, q);
        int s = url.lastIndexOf('/'); String name = s >= 0 ? url.substring(s + 1) : url;
        if (!name.isEmpty() && name.matches("[a-zA-Z_0-9.\\-()%]+")) { int d = name.lastIndexOf('.'); if (d >= 0) return name.substring(d + 1); }
        return "";
    }
    public boolean hasMimeType(String m) { return m != null && M2E.containsKey(m.toLowerCase(Locale.ROOT)); }
    public String getMimeTypeFromExtension(String e) { return e == null ? null : E2M.get(e.toLowerCase(Locale.ROOT)); }
    public boolean hasExtension(String e) { return e != null && E2M.containsKey(e.toLowerCase(Locale.ROOT)); }
    public String getExtensionFromMimeType(String m) { return m == null ? null : M2E.get(m.toLowerCase(Locale.ROOT)); }
}
