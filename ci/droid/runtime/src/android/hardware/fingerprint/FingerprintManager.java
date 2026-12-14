package android.hardware.fingerprint;

/** No fingerprint reader as far as the app can tell (see BiometricManager). */
public class FingerprintManager {
    public static final int FINGERPRINT_ERROR_HW_UNAVAILABLE = 1, FINGERPRINT_ERROR_CANCELED = 5, FINGERPRINT_ERROR_HW_NOT_PRESENT = 12;
    public boolean isHardwareDetected() { return false; }
    public boolean hasEnrolledFingerprints() { return false; }
    public static abstract class AuthenticationCallback {
        public void onAuthenticationError(int code, CharSequence msg) {}
        public void onAuthenticationHelp(int code, CharSequence msg) {}
        public void onAuthenticationSucceeded(AuthenticationResult r) {}
        public void onAuthenticationFailed() {}
    }
    public static class AuthenticationResult { public CryptoObject getCryptoObject() { return null; } }
    public static final class CryptoObject {
        private final Object o;
        public CryptoObject(java.security.Signature s) { o = s; }
        public CryptoObject(javax.crypto.Cipher c) { o = c; }
        public CryptoObject(javax.crypto.Mac m) { o = m; }
        public java.security.Signature getSignature() { return o instanceof java.security.Signature ? (java.security.Signature) o : null; }
        public javax.crypto.Cipher getCipher() { return o instanceof javax.crypto.Cipher ? (javax.crypto.Cipher) o : null; }
        public javax.crypto.Mac getMac() { return o instanceof javax.crypto.Mac ? (javax.crypto.Mac) o : null; }
    }
    public void authenticate(CryptoObject crypto, android.os.CancellationSignal cancel, int flags, AuthenticationCallback cb, android.os.Handler h) {
        if (cb != null) cb.onAuthenticationError(FINGERPRINT_ERROR_HW_NOT_PRESENT, "No fingerprint hardware");
    }
}
