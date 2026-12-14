package android.media;

import java.util.UUID;

/** Protected (DRM) media is not supported: no scheme is available. */
public final class MediaCrypto {
    public MediaCrypto(UUID uuid, byte[] initData) throws MediaCryptoException { throw new MediaCryptoException("DRM is not supported"); }
    public static boolean isCryptoSchemeSupported(UUID uuid) { return false; }
    public boolean requiresSecureDecoderComponent(String mime) { return false; }
    public void setMediaDrmSession(byte[] sessionId) throws MediaCryptoException {}
    public void release() {}
}
