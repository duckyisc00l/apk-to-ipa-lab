package android.net;

import java.io.UnsupportedEncodingException;
import java.util.*;

public abstract class Uri implements Comparable<Uri>, android.os.Parcelable {
    public static final android.os.Parcelable.Creator<Uri> CREATOR = new android.os.Parcel.lab$Ref<Uri>(Uri.class);
    public static final Uri EMPTY = parse("");
    public static Uri parse(String s) { return new Str(s == null ? "" : s); }
    public static Uri fromFile(java.io.File f) { return new Str("file://" + f.getAbsolutePath()); }
    public static Uri fromParts(String scheme, String ssp, String fragment) { return new Str(scheme + ":" + encode(ssp, "@/:") + (fragment == null ? "" : "#" + fragment)); }
    public static Uri withAppendedPath(Uri base, String seg) { return base.buildUpon().appendEncodedPath(seg).build(); }
    public abstract String getScheme();
    public abstract String getSchemeSpecificPart();
    public abstract String getAuthority();
    public abstract String getHost();
    public abstract int getPort();
    public abstract String getPath();
    public abstract String getQuery();
    public abstract String getFragment();
    public abstract List<String> getPathSegments();
    public String getEncodedPath() { return getPath(); }
    public String getEncodedQuery() { return getQuery(); }
    public String getEncodedAuthority() { return getAuthority(); }
    public String getEncodedFragment() { return getFragment(); }
    public String getEncodedSchemeSpecificPart() { return getSchemeSpecificPart(); }
    public String getUserInfo() { return null; }
    public String getEncodedUserInfo() { return null; }
    public String getLastPathSegment() { List<String> s = getPathSegments(); return s.isEmpty() ? null : s.get(s.size() - 1); }
    public boolean isHierarchical() { String s = getSchemeSpecificPart(); return s == null || s.startsWith("/"); }
    public boolean isOpaque() { return !isHierarchical(); }
    public boolean isRelative() { return getScheme() == null; }
    public boolean isAbsolute() { return !isRelative(); }
    public Set<String> getQueryParameterNames() { Set<String> s = new LinkedHashSet<String>(); String q = getQuery(); if (q != null) for (String p : q.split("&")) if (!p.isEmpty()) s.add(decode(p.split("=", 2)[0])); return s; }
    public List<String> getQueryParameters(String key) { List<String> l = new ArrayList<String>(); String q = getQuery(); if (q != null) for (String p : q.split("&")) { String[] kv = p.split("=", 2); if (decode(kv[0]).equals(key)) l.add(kv.length > 1 ? decode(kv[1]) : ""); } return l; }
    public String getQueryParameter(String key) { List<String> l = getQueryParameters(key); return l.isEmpty() ? null : l.get(0); }
    public boolean getBooleanQueryParameter(String key, boolean def) { String v = getQueryParameter(key); return v == null ? def : !(v.equals("false") || v.equals("0")); }
    public Uri normalizeScheme() { return this; }
    public Builder buildUpon() { Builder b = new Builder(); b.mScheme = getScheme(); b.mAuthority = getAuthority(); b.mPath = new StringBuilder(getPath() == null ? "" : getPath()); b.mQuery = getQuery() == null ? null : new StringBuilder(getQuery()); b.mFragment = getFragment(); if (isOpaque()) b.mOpaque = getSchemeSpecificPart(); return b; }
    public int compareTo(Uri o) { return toString().compareTo(o.toString()); }
    public boolean equals(Object o) { return o instanceof Uri && toString().equals(o.toString()); }
    public int hashCode() { return toString().hashCode(); }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); }
    public static String encode(String s) { return encode(s, null); }
    public static String encode(String s, String allow) {
        if (s == null) return null;
        StringBuilder b = new StringBuilder();
        try {
            for (byte x : s.getBytes("UTF-8")) {
                char c = (char) (x & 0xff);
                if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9') || "_-!.~'()*".indexOf(c) >= 0 || (allow != null && allow.indexOf(c) >= 0)) b.append(c);
                else b.append('%').append(String.format("%02X", x & 0xff));
            }
        } catch (UnsupportedEncodingException e) { throw new AssertionError(e); }
        return b.toString();
    }
    public static String decode(String s) { if (s == null) return null; try { return java.net.URLDecoder.decode(s.replace("+", "%2B"), "UTF-8"); } catch (Exception e) { return s; } }

    static final class Str extends Uri {
        private final String s; private String scheme, ssp, authority, path, epath, query, fragment; private volatile boolean parsed;
        Str(String s) { this.s = s; }
        /** parsed once, on first use; a shared Uri (MediaStore's EXTERNAL_CONTENT_URI) is read from several threads at once,
         *  so the fields are filled before parsed says so (a reader saw a null authority while another thread parsed) */
        private void parse() {
            if (parsed) return;
            synchronized (this) { if (parsed) return; parseNow(); parsed = true; }
        }
        private void parseNow() {
            String rest = s; int hash = rest.indexOf('#'); if (hash >= 0) { fragment = decode(rest.substring(hash + 1)); rest = rest.substring(0, hash); }
            int colon = rest.indexOf(':'), slash = rest.indexOf('/'), q0 = rest.indexOf('?');
            if (colon > 0 && (slash < 0 || colon < slash) && (q0 < 0 || colon < q0)) { scheme = rest.substring(0, colon); rest = rest.substring(colon + 1); }
            ssp = rest;
            if (rest.startsWith("//")) { rest = rest.substring(2); int end = rest.length(); for (char c : "/?".toCharArray()) { int i = rest.indexOf(c); if (i >= 0 && i < end) end = i; } authority = rest.substring(0, end); rest = rest.substring(end); }
            else if (scheme != null && !rest.startsWith("/")) { path = null; int q = rest.indexOf('?'); if (q >= 0) query = rest.substring(q + 1); return; }
            int q = rest.indexOf('?'); if (q >= 0) { query = rest.substring(q + 1); rest = rest.substring(0, q); }
            epath = rest; path = decode(rest);
        }
        public String getScheme() { parse(); return scheme; }
        public String getSchemeSpecificPart() { parse(); return decode(ssp); }
        public String getAuthority() { parse(); return authority == null ? null : decode(authority); }
        public String getHost() { parse(); if (authority == null) return null; String a = authority; int at = a.lastIndexOf('@'); if (at >= 0) a = a.substring(at + 1); int c = a.lastIndexOf(':'); return c >= 0 && !a.endsWith("]") ? a.substring(0, c) : a; }
        public int getPort() { parse(); if (authority == null) return -1; int c = authority.lastIndexOf(':'); try { return c >= 0 ? Integer.parseInt(authority.substring(c + 1)) : -1; } catch (NumberFormatException e) { return -1; } }
        public String getUserInfo() { parse(); if (authority == null) return null; int at = authority.lastIndexOf('@'); return at < 0 ? null : decode(authority.substring(0, at)); }
        public String getPath() { parse(); return path; }
        public String getQuery() { parse(); return query == null ? null : query; }
        public String getFragment() { parse(); return fragment; }
        // split before decoding, as Android does: an encoded slash (%2F, document ids) stays inside its segment
        public List<String> getPathSegments() { parse(); List<String> l = new ArrayList<String>(); if (epath != null) for (String p : epath.split("/")) if (!p.isEmpty()) l.add(decode(p)); return l; }
        public String getEncodedPath() { parse(); return epath; }
        public String toString() { return s; }
    }
    public static final class Builder {
        String mScheme, mAuthority, mFragment, mOpaque; StringBuilder mPath = new StringBuilder(); StringBuilder mQuery;
        public Builder() {}
        public Builder scheme(String s) { mScheme = s; return this; }
        public Builder authority(String a) { mAuthority = a == null ? null : encode(a, "@:[]"); return this; }
        public Builder encodedAuthority(String a) { mAuthority = a; return this; }
        public Builder opaquePart(String o) { mOpaque = encode(o, "/@:"); return this; }
        public Builder encodedOpaquePart(String o) { mOpaque = o; return this; }
        public Builder path(String p) { mPath = new StringBuilder(encode(p == null ? "" : p, "/")); return this; }
        public Builder encodedPath(String p) { mPath = new StringBuilder(p == null ? "" : p); return this; }
        public Builder appendPath(String seg) { return appendEncodedPath(encode(seg)); }
        public Builder appendEncodedPath(String seg) { if (mPath.length() == 0 || mPath.charAt(mPath.length() - 1) != '/') mPath.append('/'); mPath.append(seg.startsWith("/") ? seg.substring(1) : seg); return this; }
        public Builder query(String q) { mQuery = q == null ? null : new StringBuilder(encode(q, "=&")); return this; }
        public Builder encodedQuery(String q) { mQuery = q == null ? null : new StringBuilder(q); return this; }
        public Builder appendQueryParameter(String k, String v) { if (mQuery == null) mQuery = new StringBuilder(); else if (mQuery.length() > 0) mQuery.append('&'); mQuery.append(encode(k)).append('=').append(encode(v)); return this; }
        public Builder clearQuery() { mQuery = null; return this; }
        public Builder fragment(String f) { mFragment = f; return this; }
        public Builder encodedFragment(String f) { mFragment = decode(f); return this; }
        public Uri build() {
            StringBuilder b = new StringBuilder();
            if (mScheme != null) b.append(mScheme).append(':');
            if (mOpaque != null) b.append(mOpaque);
            else { if (mAuthority != null) b.append("//").append(mAuthority); b.append(mPath); if (mQuery != null) b.append('?').append(mQuery); }
            if (mFragment != null) b.append('#').append(encode(mFragment, "/?"));
            return parse(b.toString());
        }
        public String toString() { return build().toString(); }
    }
}
