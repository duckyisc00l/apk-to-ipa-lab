package android.content;

import android.net.Uri;
import java.util.*;

/** Matches content URIs against authority/path patterns, "#" for a number and "*" for any segment (as Android's). */
public class UriMatcher {
    public static final int NO_MATCH = -1;
    private int code; private String text; private int which;   // which: 0 exact, 1 number, 2 text
    private final ArrayList<UriMatcher> children = new ArrayList<UriMatcher>();
    public UriMatcher(int code) { this.code = code; which = -1; text = null; }
    private UriMatcher() { code = NO_MATCH; which = -1; }
    public void addURI(String authority, String path, int code) {
        if (code < 0) throw new IllegalArgumentException("code " + code + " is invalid: it must be positive");
        String[] tokens = null;
        if (path != null) { String p = path; if (p.length() > 1 && p.charAt(0) == '/') p = p.substring(1); tokens = p.split("/"); }
        int n = tokens == null ? 0 : tokens.length;
        UriMatcher node = this;
        for (int i = -1; i < n; i++) {
            String token = i < 0 ? authority : tokens[i];
            UriMatcher child = null;
            for (UriMatcher c : node.children) if (token.equals(c.text)) { child = c; break; }
            if (child == null) {
                child = new UriMatcher();
                child.which = "#".equals(token) ? 1 : "*".equals(token) ? 2 : 0;
                child.text = token; node.children.add(child);
            }
            node = child;
        }
        node.code = code;
    }
    private static boolean lab$digits(String u) { if (u == null || u.isEmpty()) return false; for (int i = 0; i < u.length(); i++) { char ch = u.charAt(i); if (ch < '0' || ch > '9') return false; } return true; }
    public int match(Uri uri) {
        List<String> segs = uri.getPathSegments(); int n = segs.size();
        UriMatcher node = this;
        if (n == 0 && uri.getAuthority() == null) return code;
        for (int i = -1; i < n; i++) {
            String u = i < 0 ? uri.getAuthority() : segs.get(i);
            ArrayList<UriMatcher> list = node.children;
            if (list.isEmpty()) break;
            node = null;
            for (UriMatcher c : list) {
                if (c.which == 0) { if (c.text.equals(u)) node = c; }
                else if (c.which == 1) { if (lab$digits(u)) node = c; }
                else if (c.which == 2) node = c;
                if (node != null) break;
            }
            if (node == null) return NO_MATCH;
        }
        return node.code;
    }
}
