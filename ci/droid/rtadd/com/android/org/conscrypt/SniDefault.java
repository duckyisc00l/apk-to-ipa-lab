package com.android.org.conscrypt;

import java.lang.reflect.Field;
import java.net.InetAddress;

/**
 * MobiVM's TLS sends the server's name (SNI) only after setHostname, which Android 4.4's own HTTP code called; OkHttp 4
 * on a newer Android reports none of that here, so its handshakes went without one and servers that need it refused
 * them (AntennaPod's podcast feeds on feeds.simplecast.com, a real iPhone, Dec 30). RtAdd makes startHandshake call
 * fill first: the name the socket was made for becomes its SNI, as current Android and Java do by themselves.
 */
public final class SniDefault {
    private static Field host, wrapped;
    public static void fill(OpenSSLSocketImpl s) {
        try {
            if (host == null) {
                Field h = OpenSSLSocketImpl.class.getDeclaredField("hostname"); h.setAccessible(true);
                Field w = OpenSSLSocketImpl.class.getDeclaredField("wrappedHost"); w.setAccessible(true);
                wrapped = w; host = h;
            }
            if (host.get(s) != null) return;
            String n = (String) wrapped.get(s);
            if (n == null) {   // made by address: "name/1.2.3.4" when the name is known, "/1.2.3.4" when not (no lookup)
                InetAddress a = s.getInetAddress(); String t = a == null ? "" : a.toString(); int i = t.indexOf('/');
                if (i > 0) n = t.substring(0, i);
            }
            if (isName(n)) s.setHostname(n);
        } catch (Throwable ignore) { }
    }
    /** a DNS name SNI can carry: has a dot, isn't an IP address */
    static boolean isName(String n) {
        if (n == null || n.isEmpty() || n.indexOf(':') >= 0 || n.indexOf('.') < 0 || n.endsWith(".")) return false;
        for (int i = 0; i < n.length(); i++) { char c = n.charAt(i); if (c != '.' && (c < '0' || c > '9')) return true; }
        return false;
    }
}
