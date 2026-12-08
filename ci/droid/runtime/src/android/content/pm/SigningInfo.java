package android.content.pm;

public final class SigningInfo {
    private final Signature[] mSigners;
    public SigningInfo() { this(new Signature[] { new Signature(new byte[] { 1 }) }); }
    SigningInfo(Signature[] signers) { mSigners = signers; }
    public Signature[] getApkContentsSigners() { return mSigners.clone(); }
    public Signature[] getSigningCertificateHistory() { return getApkContentsSigners(); }
    public boolean hasMultipleSigners() { return mSigners.length > 1; }
    public boolean hasPastSigningCertificates() { return false; }
}
