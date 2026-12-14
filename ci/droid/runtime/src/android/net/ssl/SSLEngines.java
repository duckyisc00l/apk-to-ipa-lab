package android.net.ssl;

import javax.net.ssl.SSLEngine;

/** Android's extra TLS engine controls; as SSLSockets, no engine here is a supported one. */
public final class SSLEngines {
    private SSLEngines() {}
    public static boolean isSupportedEngine(SSLEngine e) { return false; }
    public static void setUseSessionTickets(SSLEngine e, boolean use) { throw new IllegalArgumentException("not a Conscrypt engine: " + e); }
    public static byte[] exportKeyingMaterial(SSLEngine e, String label, byte[] context, int length) throws javax.net.ssl.SSLException { throw new IllegalArgumentException("not a Conscrypt engine: " + e); }
}
