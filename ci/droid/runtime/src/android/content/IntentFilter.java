package android.content;

import android.net.Uri;
import java.util.*;

/** Android's IntentFilter with its matching rules (action, category, data type, scheme, host, port and path), so a
 *  receiver hears only the broadcasts its filter asks for, in the runtime and in libraries that match filters
 *  themselves (LocalBroadcastManager). */
public class IntentFilter {
    public static final android.os.Parcelable.Creator<IntentFilter> CREATOR = new android.os.Parcel.lab$Ref<IntentFilter>(IntentFilter.class);
    public static final int SYSTEM_HIGH_PRIORITY = 1000, SYSTEM_LOW_PRIORITY = -1000;
    public static final int MATCH_CATEGORY_MASK = 0xfff0000, MATCH_ADJUSTMENT_MASK = 0x000ffff, MATCH_ADJUSTMENT_NORMAL = 0x8000,
        MATCH_CATEGORY_EMPTY = 0x0100000, MATCH_CATEGORY_SCHEME = 0x0200000, MATCH_CATEGORY_HOST = 0x0300000, MATCH_CATEGORY_PORT = 0x0400000,
        MATCH_CATEGORY_PATH = 0x0500000, MATCH_CATEGORY_SCHEME_SPECIFIC_PART = 0x0580000, MATCH_CATEGORY_TYPE = 0x0600000;
    public static final int NO_MATCH_TYPE = -1, NO_MATCH_DATA = -2, NO_MATCH_ACTION = -3, NO_MATCH_CATEGORY = -4;

    public static class MalformedMimeTypeException extends android.util.AndroidException {
        public MalformedMimeTypeException() {}
        public MalformedMimeTypeException(String name) { super(name); }
    }

    public static final class AuthorityEntry {
        private final String mHost; private final boolean mWild; private final int mPort;
        public AuthorityEntry(String host, String port) {
            mWild = host.length() > 0 && host.charAt(0) == '*';
            mHost = (mWild ? host.substring(1) : host).toLowerCase(Locale.ROOT);
            mPort = port != null ? Integer.parseInt(port) : -1;
        }
        public String getHost() { return mWild ? "*" + mHost : mHost; }
        public int getPort() { return mPort; }
        public int match(Uri data) {
            String host = data == null ? null : data.getHost();
            if (host == null) return NO_MATCH_DATA;
            host = host.toLowerCase(Locale.ROOT);
            if (mWild) { if (host.length() < mHost.length()) return NO_MATCH_DATA; host = host.substring(host.length() - mHost.length()); }
            if (!host.equals(mHost)) return NO_MATCH_DATA;
            if (mPort >= 0) return mPort == data.getPort() ? MATCH_CATEGORY_PORT : NO_MATCH_DATA;
            return MATCH_CATEGORY_HOST;
        }
    }

    private int mPriority, mOrder;
    private final List<String> mActions = new ArrayList<String>();
    private final List<String> mCategories = new ArrayList<String>();
    private final List<String> mSchemes = new ArrayList<String>();
    private final List<android.os.PatternMatcher> mSsps = new ArrayList<android.os.PatternMatcher>();
    private final List<AuthorityEntry> mAuthorities = new ArrayList<AuthorityEntry>();
    private final List<android.os.PatternMatcher> mPaths = new ArrayList<android.os.PatternMatcher>();
    private final List<String> mTypes = new ArrayList<String>();       // full "a/b" types
    private final List<String> mBaseTypes = new ArrayList<String>();   // "a" of "a/*"

    public IntentFilter() {}
    public IntentFilter(String action) { addAction(action); }
    public IntentFilter(String action, String dataType) throws MalformedMimeTypeException { addAction(action); addDataType(dataType); }
    public IntentFilter(IntentFilter o) {
        mPriority = o.mPriority; mOrder = o.mOrder;
        mActions.addAll(o.mActions); mCategories.addAll(o.mCategories); mSchemes.addAll(o.mSchemes); mSsps.addAll(o.mSsps);
        mAuthorities.addAll(o.mAuthorities); mPaths.addAll(o.mPaths); mTypes.addAll(o.mTypes); mBaseTypes.addAll(o.mBaseTypes);
    }
    public static IntentFilter create(String action, String dataType) {
        try { return new IntentFilter(action, dataType); } catch (MalformedMimeTypeException e) { throw new RuntimeException("Bad MIME type", e); }
    }

    public final void setPriority(int p) { mPriority = p; }
    public final int getPriority() { return mPriority; }
    public final void setOrder(int o) { mOrder = o; }
    public final int getOrder() { return mOrder; }

    public final void addAction(String a) { if (a != null && !mActions.contains(a)) mActions.add(a); }
    public final int countActions() { return mActions.size(); }
    public final String getAction(int i) { return mActions.get(i); }
    public final boolean hasAction(String a) { return a != null && mActions.contains(a); }
    public final boolean matchAction(String a) { return hasAction(a); }
    public final Iterator<String> actionsIterator() { return mActions.iterator(); }

    public final void addCategory(String c) { if (c != null && !mCategories.contains(c)) mCategories.add(c); }
    public final int countCategories() { return mCategories.size(); }
    public final String getCategory(int i) { return mCategories.get(i); }
    public final boolean hasCategory(String c) { return mCategories.contains(c); }
    public final Iterator<String> categoriesIterator() { return mCategories.iterator(); }
    /** null when every category of the intent is in this filter, else the first one that isn't */
    public final String matchCategories(Set<String> categories) {
        if (categories == null) return null;
        for (String c : categories) if (!mCategories.contains(c)) return c;
        return null;
    }

    public final void addDataType(String type) throws MalformedMimeTypeException {
        int slash = type == null ? -1 : type.indexOf('/');
        if (slash <= 0 || type.length() < slash + 2) throw new MalformedMimeTypeException(type);
        if (type.length() == slash + 2 && type.charAt(slash + 1) == '*') { String base = type.substring(0, slash); if (!mBaseTypes.contains(base)) mBaseTypes.add(base); }
        else if (!mTypes.contains(type)) mTypes.add(type);
    }
    public final boolean hasDataType(String type) { return findMimeType(type); }
    public final boolean hasExactDataType(String type) { return mTypes.contains(type); }
    public final int countDataTypes() { return mTypes.size() + mBaseTypes.size(); }
    public final String getDataType(int i) { return i < mTypes.size() ? mTypes.get(i) : mBaseTypes.get(i - mTypes.size()) + "/*"; }
    public final Iterator<String> typesIterator() { List<String> l = new ArrayList<String>(); for (int i = 0; i < countDataTypes(); i++) l.add(getDataType(i)); return l.iterator(); }

    public final void addDataScheme(String s) { if (s != null && !mSchemes.contains(s)) mSchemes.add(s); }
    public final int countDataSchemes() { return mSchemes.size(); }
    public final String getDataScheme(int i) { return mSchemes.get(i); }
    public final boolean hasDataScheme(String s) { return mSchemes.contains(s); }
    public final Iterator<String> schemesIterator() { return mSchemes.iterator(); }

    public final void addDataSchemeSpecificPart(String ssp, int type) { mSsps.add(new android.os.PatternMatcher(ssp, type)); }
    public final int countDataSchemeSpecificParts() { return mSsps.size(); }
    public final android.os.PatternMatcher getDataSchemeSpecificPart(int i) { return mSsps.get(i); }
    public final boolean hasDataSchemeSpecificPart(String ssp) { for (android.os.PatternMatcher p : mSsps) if (p.match(ssp)) return true; return false; }

    public final void addDataAuthority(String host, String port) { mAuthorities.add(new AuthorityEntry(host, port)); }
    public final void addDataAuthority(AuthorityEntry ent) { mAuthorities.add(ent); }
    public final int countDataAuthorities() { return mAuthorities.size(); }
    public final AuthorityEntry getDataAuthority(int i) { return mAuthorities.get(i); }
    public final Iterator<AuthorityEntry> authoritiesIterator() { return mAuthorities.iterator(); }
    public final boolean hasDataAuthority(Uri data) { return matchDataAuthority(data) >= 0; }

    public final void addDataPath(String path, int type) { mPaths.add(new android.os.PatternMatcher(path, type)); }
    public final int countDataPaths() { return mPaths.size(); }
    public final android.os.PatternMatcher getDataPath(int i) { return mPaths.get(i); }
    public final boolean hasDataPath(String data) { for (android.os.PatternMatcher p : mPaths) if (p.match(data)) return true; return false; }
    public final Iterator<android.os.PatternMatcher> pathsIterator() { return mPaths.iterator(); }

    public final int matchDataAuthority(Uri data) {
        if (data == null || mAuthorities.isEmpty()) return NO_MATCH_DATA;
        for (AuthorityEntry ae : mAuthorities) { int m = ae.match(data); if (m >= 0) return m; }
        return NO_MATCH_DATA;
    }

    /** Android's data test: type, then scheme, then scheme-specific part or authority and path */
    public final int matchData(String type, String scheme, Uri data) {
        boolean noTypes = mTypes.isEmpty() && mBaseTypes.isEmpty();
        if (noTypes && mSchemes.isEmpty()) return type == null && data == null ? (MATCH_CATEGORY_EMPTY + MATCH_ADJUSTMENT_NORMAL) : NO_MATCH_DATA;
        int match = MATCH_CATEGORY_EMPTY;
        if (!mSchemes.isEmpty()) {
            if (!mSchemes.contains(scheme != null ? scheme : "")) return NO_MATCH_DATA;
            match = MATCH_CATEGORY_SCHEME;
            if (!mSsps.isEmpty() && data != null && hasDataSchemeSpecificPart(data.getSchemeSpecificPart())) match = MATCH_CATEGORY_SCHEME_SPECIFIC_PART;
            else if (!mAuthorities.isEmpty()) {
                int am = matchDataAuthority(data);
                if (am < 0) return NO_MATCH_DATA;
                if (mPaths.isEmpty()) match = am;
                else if (data != null && data.getPath() != null && hasDataPath(data.getPath())) match = MATCH_CATEGORY_PATH;
                else return NO_MATCH_DATA;
            } else if (!mSsps.isEmpty()) return NO_MATCH_DATA;
        } else if (scheme != null && !"".equals(scheme) && !"content".equals(scheme) && !"file".equals(scheme)) {
            return NO_MATCH_DATA;   // a filter with types and no schemes takes content: and file: data only
        }
        if (!noTypes) { if (findMimeType(type)) match = MATCH_CATEGORY_TYPE; else return NO_MATCH_TYPE; }
        else if (type != null) return NO_MATCH_TYPE;
        return match + MATCH_ADJUSTMENT_NORMAL;
    }

    private boolean findMimeType(String type) {
        if (type == null) return false;
        if (mTypes.contains(type)) return true;
        int slash = type.indexOf('/');
        if (type.equals("*/*")) return !mTypes.isEmpty() || !mBaseTypes.isEmpty();
        if (slash > 0 && mBaseTypes.contains(type.substring(0, slash))) return true;
        if (slash > 0 && type.length() == slash + 2 && type.charAt(slash + 1) == '*') {
            String base = type.substring(0, slash + 1);
            for (String t : mTypes) if (t.startsWith(base)) return true;
        }
        return false;
    }

    public final int match(String action, String type, String scheme, Uri data, Set<String> categories, String logTag) {
        if (action != null && !matchAction(action)) return NO_MATCH_ACTION;
        int dataMatch = matchData(type, scheme, data);
        if (dataMatch < 0) return dataMatch;
        if (matchCategories(categories) != null) return NO_MATCH_CATEGORY;
        return dataMatch;
    }
    public final int match(ContentResolver resolver, Intent intent, boolean resolve, String logTag) {
        String type = resolve ? intent.resolveType(resolver) : intent.getType();
        return match(intent.getAction(), type, intent.getScheme(), intent.getData(), intent.getCategories(), logTag);
    }

    public String toString() { return "IntentFilter{actions=" + mActions + (mCategories.isEmpty() ? "" : " categories=" + mCategories) + (mSchemes.isEmpty() ? "" : " schemes=" + mSchemes) + (countDataTypes() == 0 ? "" : " types=" + mTypes + mBaseTypes) + "}"; }
    public void dump(android.util.Printer du, String prefix) { du.println(prefix + "IntentFilter " + toString()); }
}
