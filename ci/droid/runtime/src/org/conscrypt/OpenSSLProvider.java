package org.conscrypt;

/** Conscrypt's provider class, made directly by some apps (ConnectBot): an empty provider here, so the platform TLS serves. */
public final class OpenSSLProvider extends java.security.Provider {
    public OpenSSLProvider() { this("Conscrypt"); }
    public OpenSSLProvider(String name) { super(name, 1.0, "empty stand-in for Conscrypt"); lab.droid.Droid.log("droid: Conscrypt replaced by the platform TLS"); }
}
