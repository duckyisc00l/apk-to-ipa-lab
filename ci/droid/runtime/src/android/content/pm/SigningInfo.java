package android.content.pm;

public final class SigningInfo {
    private Signature[] mSigners = { new Signature(new byte[] { 1 }) };
    public SigningInfo() {}
    /** (lab) the signer certificates a stand-in package reports */
    public SigningInfo(Signature[] signers) { mSigners = signers; }
    public Signature[] getApkContentsSigners() { return mSigners.clone(); }
    public Signature[] getSigningCertificateHistory() { return getApkContentsSigners(); }
    public boolean hasMultipleSigners() { return mSigners.length > 1; }
    public boolean hasPastSigningCertificates() { return false; }
}
