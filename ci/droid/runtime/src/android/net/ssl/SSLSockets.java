package android.net.ssl;

import javax.net.ssl.SSLSocket;

/**
 * Android's extra TLS socket controls. The sockets here come from the platform's own TLS (not Conscrypt), so none of
 * them is a "supported socket": as on Android, the setters then throw IllegalArgumentException, and callers (OkHttp's
 * Android10Platform) check isSupportedSocket first and fall back to the standard API.
 */
public final class SSLSockets {
    private SSLSockets() {}
    public static boolean isSupportedSocket(SSLSocket s) { return false; }
    public static void setUseSessionTickets(SSLSocket s, boolean use) { throw new IllegalArgumentException("not a Conscrypt socket: " + s); }
    public static byte[] exportKeyingMaterial(SSLSocket s, String label, byte[] context, int length) throws javax.net.ssl.SSLException { throw new IllegalArgumentException("not a Conscrypt socket: " + s); }
}
