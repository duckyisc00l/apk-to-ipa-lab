package android.security.keystore;

/** What an app asks of a key in Android's key store; lab.droid.KeyStoreProvider makes and keeps the key. */
public final class KeyGenParameterSpec implements java.security.spec.AlgorithmParameterSpec {
    final int keySize;
    final java.security.spec.AlgorithmParameterSpec spec;
    final String[] blockModes;
    final String[] encryptionPaddings;
    final String[] signaturePaddings;
    final String[] digests;
    final String[] mgf1Digests;
    final boolean randomized;
    final boolean userAuth;
    final int authSeconds;
    final boolean strongBox;
    final boolean invalidatedByBiometric;
    final boolean unlockedDevice;
    final boolean userConfirmation;
    final boolean userPresence;
    final boolean whileOnBody;
    final byte[] challenge;
    final boolean deviceProps;
    final String attestKeyAlias;
    final int maxUsage;
    final javax.security.auth.x500.X500Principal subject;
    final java.math.BigInteger serial;
    final java.util.Date notBefore;
    final java.util.Date notAfter;
    final java.util.Date validStart;
    final java.util.Date validOrigEnd;
    final java.util.Date validUseEnd;
    KeyGenParameterSpec(Builder b) { keySize = b.keySize; spec = b.spec; blockModes = b.blockModes; encryptionPaddings = b.encryptionPaddings; signaturePaddings = b.signaturePaddings; digests = b.digests; mgf1Digests = b.mgf1Digests; randomized = b.randomized; userAuth = b.userAuth; authSeconds = b.authSeconds; strongBox = b.strongBox; invalidatedByBiometric = b.invalidatedByBiometric; unlockedDevice = b.unlockedDevice; userConfirmation = b.userConfirmation; userPresence = b.userPresence; whileOnBody = b.whileOnBody; challenge = b.challenge; deviceProps = b.deviceProps; attestKeyAlias = b.attestKeyAlias; maxUsage = b.maxUsage; subject = b.subject; serial = b.serial; notBefore = b.notBefore; notAfter = b.notAfter; validStart = b.validStart; validOrigEnd = b.validOrigEnd; validUseEnd = b.validUseEnd; lab$extra(b); }
    private String alias; private int purposes;
    private void lab$extra(Builder b) { alias = b.alias; purposes = b.purposes; }
    public String getKeystoreAlias() { return alias; }
    public int getPurposes() { return purposes; }
    public int getKeySize() { return keySize; }
    public java.security.spec.AlgorithmParameterSpec getAlgorithmParameterSpec() { return spec; }
    public String[] getBlockModes() { return blockModes; }
    public String[] getEncryptionPaddings() { return encryptionPaddings; }
    public String[] getSignaturePaddings() { return signaturePaddings; }
    public String[] getDigests() { return digests; }
    public String[] getMgf1Digests() { return mgf1Digests; }
    public boolean isRandomizedEncryptionRequired() { return randomized; }
    public boolean isUserAuthenticationRequired() { return userAuth; }
    public int getUserAuthenticationValidityDurationSeconds() { return authSeconds; }
    public boolean isStrongBoxBacked() { return strongBox; }
    public boolean isInvalidatedByBiometricEnrollment() { return invalidatedByBiometric; }
    public boolean isUnlockedDeviceRequired() { return unlockedDevice; }
    public boolean isUserConfirmationRequired() { return userConfirmation; }
    public boolean isUserPresenceRequired() { return userPresence; }
    public boolean isUserAuthenticationValidWhileOnBody() { return whileOnBody; }
    public byte[] getAttestationChallenge() { return challenge; }
    public boolean isDevicePropertiesAttestationIncluded() { return deviceProps; }
    public String getAttestKeyAlias() { return attestKeyAlias; }
    public int getMaxUsageCount() { return maxUsage; }
    public javax.security.auth.x500.X500Principal getCertificateSubject() { return subject; }
    public java.math.BigInteger getCertificateSerialNumber() { return serial; }
    public java.util.Date getCertificateNotBefore() { return notBefore; }
    public java.util.Date getCertificateNotAfter() { return notAfter; }
    public java.util.Date getKeyValidityStart() { return validStart; }
    public java.util.Date getKeyValidityForOriginationEnd() { return validOrigEnd; }
    public java.util.Date getKeyValidityForConsumptionEnd() { return validUseEnd; }
    public static final class Builder {
        int keySize = -1;
        java.security.spec.AlgorithmParameterSpec spec = null;
        String[] blockModes = new String[0];
        String[] encryptionPaddings = new String[0];
        String[] signaturePaddings = new String[0];
        String[] digests = new String[0];
        String[] mgf1Digests = new String[0];
        boolean randomized = true;
        boolean userAuth = false;
        int authSeconds = 0;
        boolean strongBox = false;
        boolean invalidatedByBiometric = true;
        boolean unlockedDevice = false;
        boolean userConfirmation = false;
        boolean userPresence = false;
        boolean whileOnBody = false;
        byte[] challenge = null;
        boolean deviceProps = false;
        String attestKeyAlias = null;
        int maxUsage = -1;
        javax.security.auth.x500.X500Principal subject = null;
        java.math.BigInteger serial = null;
        java.util.Date notBefore = null;
        java.util.Date notAfter = null;
        java.util.Date validStart = null;
        java.util.Date validOrigEnd = null;
        java.util.Date validUseEnd = null;
        public Builder(String alias, int purposes) { this.alias = alias; this.purposes = purposes; }
        final String alias; final int purposes;
        public Builder setKeySize(int v) { keySize = v; return this; }
        public Builder setAlgorithmParameterSpec(java.security.spec.AlgorithmParameterSpec v) { spec = v; return this; }
        public Builder setBlockModes(String... v) { blockModes = v; return this; }
        public Builder setEncryptionPaddings(String... v) { encryptionPaddings = v; return this; }
        public Builder setSignaturePaddings(String... v) { signaturePaddings = v; return this; }
        public Builder setDigests(String... v) { digests = v; return this; }
        public Builder setMgf1Digests(String... v) { mgf1Digests = v; return this; }
        public Builder setRandomizedEncryptionRequired(boolean v) { randomized = v; return this; }
        public Builder setUserAuthenticationRequired(boolean v) { userAuth = v; return this; }
        public Builder setUserAuthenticationValidityDurationSeconds(int v) { authSeconds = v; return this; }
        public Builder setIsStrongBoxBacked(boolean v) { strongBox = v; return this; }
        public Builder setInvalidatedByBiometricEnrollment(boolean v) { invalidatedByBiometric = v; return this; }
        public Builder setUnlockedDeviceRequired(boolean v) { unlockedDevice = v; return this; }
        public Builder setUserConfirmationRequired(boolean v) { userConfirmation = v; return this; }
        public Builder setUserPresenceRequired(boolean v) { userPresence = v; return this; }
        public Builder setUserAuthenticationValidWhileOnBody(boolean v) { whileOnBody = v; return this; }
        public Builder setAttestationChallenge(byte[] v) { challenge = v; return this; }
        public Builder setDevicePropertiesAttestationIncluded(boolean v) { deviceProps = v; return this; }
        public Builder setAttestKeyAlias(String v) { attestKeyAlias = v; return this; }
        public Builder setMaxUsageCount(int v) { maxUsage = v; return this; }
        public Builder setCertificateSubject(javax.security.auth.x500.X500Principal v) { subject = v; return this; }
        public Builder setCertificateSerialNumber(java.math.BigInteger v) { serial = v; return this; }
        public Builder setCertificateNotBefore(java.util.Date v) { notBefore = v; return this; }
        public Builder setCertificateNotAfter(java.util.Date v) { notAfter = v; return this; }
        public Builder setKeyValidityStart(java.util.Date v) { validStart = v; return this; }
        public Builder setKeyValidityForOriginationEnd(java.util.Date v) { validOrigEnd = v; return this; }
        public Builder setKeyValidityForConsumptionEnd(java.util.Date v) { validUseEnd = v; return this; }
        public Builder setUserAuthenticationParameters(int seconds, int type) { userAuth = true; authSeconds = seconds; return this; }
        public KeyGenParameterSpec build() { return new KeyGenParameterSpec(this); }
    }
}
