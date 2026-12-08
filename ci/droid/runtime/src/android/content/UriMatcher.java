package android.content;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;

/** Matches content URIs against authority/path patterns, with # for a number and * for any text, as on Android. */
public class UriMatcher {
    public static final int NO_MATCH = -1;
    private static final int EXACT = 0, NUMBER = 1, TEXT = 2;
    private int mCode, mWhich;
    private String mText;
    private final ArrayList<UriMatcher> mChildren = new ArrayList<UriMatcher>();
    public UriMatcher(int code) { mCode = code; mWhich = -1; mText = null; }
    private UriMatcher(String text, int code) { mCode = code; mText = text; mWhich = "#".equals(text) ? NUMBER : "*".equals(text) ? TEXT : EXACT; }

    public void addURI(String authority, String path, int code) {
        if (code < 0) throw new IllegalArgumentException("code " + code + " is invalid: it must be positive");
        String[] tokens = null;
        if (path != null) {
            String p = path;
            if (p.length() > 1 && p.charAt(0) == '/') p = p.substring(1);
            tokens = p.split("/");
        }
        int n = tokens != null ? tokens.length : 0;
        UriMatcher node = this;
        for (int i = -1; i < n; i++) {
            String token = i < 0 ? authority : tokens[i];
            UriMatcher child = null;
            for (UriMatcher c : node.mChildren) if (token.equals(c.mText)) { child = c; break; }
            if (child == null) { child = new UriMatcher(token, NO_MATCH); node.mChildren.add(child); }
            node = child;
        }
        node.mCode = code;
    }

    public int match(Uri uri) {
        List<String> segs = uri.getPathSegments();
        int li = segs.size();
        UriMatcher node = this;
        if (li == 0 && uri.getAuthority() == null) return mCode;
        for (int i = -1; i < li; i++) {
            String u = i < 0 ? uri.getAuthority() : segs.get(i);
            ArrayList<UriMatcher> list = node.mChildren;
            if (list == null || list.isEmpty()) break;
            node = null;
            for (UriMatcher n : list) {
                switch (n.mWhich) {
                    case EXACT: if (n.mText.equals(u)) node = n; break;
                    case NUMBER:
                        int lk = u == null ? 0 : u.length();
                        boolean num = lk > 0;
                        for (int k = 0; k < lk; k++) { char c = u.charAt(k); if (c < '0' || c > '9') { num = false; break; } }
                        if (num) node = n;
                        break;
                    case TEXT: node = n; break;
                }
                if (node != null) break;
            }
            if (node == null) return NO_MATCH;
        }
        return node.mCode;
    }
}
