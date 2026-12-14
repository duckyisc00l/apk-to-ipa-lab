package android.content.pm;

public final class SigningInfo {
    public Signature[] getApkContentsSigners() { return new Signature[] { new Signature(new byte[] { 1 }) }; }
    public Signature[] getSigningCertificateHistory() { return getApkContentsSigners(); }
    public boolean hasMultipleSigners() { return false; }
    public boolean hasPastSigningCertificates() { return false; }
}
