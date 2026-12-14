package org.conscrypt;

import java.security.Provider;

/**
 * Stand-in for Conscrypt (Google's BoringSSL-based TLS provider, a native .so on Android). The app's own copy is
 * replaced by this one: it reports Conscrypt as unavailable and hands out an empty provider, so apps and OkHttp fall
 * back to the platform's TLS (RoboVM's on iPhone, the JDK's on the test bench). Connections stay verified as normal.
 */
public final class Conscrypt {
    private Conscrypt() {}
    public static final class Version { public int major() { return 2; } public int minor() { return 5; } public int patch() { return 2; } }
    public static boolean isAvailable() { return false; }
    public static void checkAvailability() { throw new UnsatisfiedLinkError("Conscrypt's native library isn't part of this iPhone build; the platform TLS is used"); }
    public static Version version() { return new Version(); }
    public static Provider newProvider() { lab.droid.Droid.log("droid: Conscrypt replaced by the platform TLS"); return new Empty(); }
    public static Provider newProvider(String providerName) { return newProvider(); }
    public static boolean isConscrypt(Provider p) { return false; }
    public static boolean isConscrypt(javax.net.ssl.SSLContext c) { return false; }
    public static boolean isConscrypt(javax.net.ssl.SSLSocketFactory f) { return false; }
    public static boolean isConscrypt(javax.net.ssl.SSLServerSocketFactory f) { return false; }
    public static boolean isConscrypt(javax.net.ssl.SSLSocket s) { return false; }
    public static boolean isConscrypt(javax.net.ssl.SSLEngine e) { return false; }
    public static boolean isConscrypt(javax.net.ssl.TrustManager t) { return false; }
    /** a provider with no algorithms: inserting it first changes nothing */
    static final class Empty extends Provider { Empty() { super("LabPlatformTLS", 1.0, "empty stand-in for Conscrypt"); } }
}
