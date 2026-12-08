package android.webkit;

import java.util.*;

/** Cookies the app sets or reads for its WebViews, kept per host for the run. */
public class CookieManager {
    private static final CookieManager INSTANCE = new CookieManager();
    private final Map<String, LinkedHashMap<String, String>> jar = new HashMap<String, LinkedHashMap<String, String>>();
    private boolean accept = true, thirdParty;
    protected CookieManager() {}
    public static CookieManager getInstance() { return INSTANCE; }
    public static boolean allowFileSchemeCookies() { return false; }
    public static void setAcceptFileSchemeCookies(boolean a) {}
    public synchronized void setAcceptCookie(boolean a) { accept = a; }
    public synchronized boolean acceptCookie() { return accept; }
    public synchronized void setAcceptThirdPartyCookies(WebView w, boolean a) { thirdParty = a; }
    public synchronized boolean acceptThirdPartyCookies(WebView w) { return thirdParty; }
    private static String host(String url) { try { String h = android.net.Uri.parse(url).getHost(); return h == null ? url : h.toLowerCase(Locale.ROOT); } catch (Exception e) { return url; } }
    public synchronized void setCookie(String url, String value) {
        if (url == null || value == null) return;
        String pair = value.split(";", 2)[0].trim(); int eq = pair.indexOf('=');
        String name = eq < 0 ? pair : pair.substring(0, eq).trim();
        LinkedHashMap<String, String> m = jar.get(host(url));
        if (m == null) jar.put(host(url), m = new LinkedHashMap<String, String>());
        if (value.toLowerCase(Locale.ROOT).contains("max-age=0") || value.toLowerCase(Locale.ROOT).contains("expires=thu, 01 jan 1970")) m.remove(name); else m.put(name, pair);
    }
    public void setCookie(String url, String value, ValueCallback<Boolean> cb) { setCookie(url, value); if (cb != null) cb.onReceiveValue(Boolean.TRUE); }
    public synchronized String getCookie(String url) {
        if (url == null) return null;
        String h = host(url); StringBuilder b = new StringBuilder();
        for (Map.Entry<String, LinkedHashMap<String, String>> e : jar.entrySet())
            if (h.equals(e.getKey()) || h.endsWith("." + e.getKey())) for (String c : e.getValue().values()) { if (b.length() > 0) b.append("; "); b.append(c); }
        return b.length() == 0 ? null : b.toString();
    }
    public synchronized boolean hasCookies() { for (Map<String, String> m : jar.values()) if (!m.isEmpty()) return true; return false; }
    public synchronized void removeAllCookies(ValueCallback<Boolean> cb) { boolean had = hasCookies(); jar.clear(); if (cb != null) cb.onReceiveValue(had); }
    public void removeSessionCookies(ValueCallback<Boolean> cb) { if (cb != null) cb.onReceiveValue(Boolean.FALSE); }
    @Deprecated public void removeAllCookie() { removeAllCookies(null); }
    @Deprecated public void removeSessionCookie() {}
    @Deprecated public void removeExpiredCookie() {}
    public void flush() {}
}
