package android.content.pm;

public class Signature {
    private final byte[] mBytes;
    public Signature(byte[] b) { mBytes = b; }
    public Signature(String hex) { mBytes = new byte[hex.length() / 2]; for (int i = 0; i < mBytes.length; i++) mBytes[i] = (byte) Integer.parseInt(hex.substring(2 * i, 2 * i + 2), 16); }
    public byte[] toByteArray() { return mBytes.clone(); }
    public char[] toChars() { return toCharsString().toCharArray(); }
    public String toCharsString() { StringBuilder b = new StringBuilder(); for (byte x : mBytes) b.append(String.format("%02x", x)); return b.toString(); }
    public int hashCode() { return java.util.Arrays.hashCode(mBytes); }
    public boolean equals(Object o) { return o instanceof Signature && java.util.Arrays.equals(mBytes, ((Signature) o).mBytes); }

    // A converted app is no longer signed with its maker's key, so it reports a certificate of the translator's own
    // (self-signed, made for this purpose): it parses like any signing certificate, and an app that compares it with
    // its maker's sees that it was repackaged. The maker's certificate is never reported, so Google services that
    // check it are not fooled (see the build report's Google checks).
    static final String LAB_APP_CERT = "308201983082013ea0030201020209008f5705e5ce2a6dda300a06082a8648ce3d040302303f31173015060355040a130e61706b2d746f2d6970612d6c6162312430220603550403131b41504b20746f20495041207472616e736c61746f722028617070293020170d3236303130313136343135385a180f32313235313230383136343135385a303f31173015060355040a130e61706b2d746f2d6970612d6c6162312430220603550403131b41504b20746f20495041207472616e736c61746f722028617070293059301306072a8648ce3d020106082a8648ce3d03010703420004d75f6dde8ab689f9ee031dbf6edcc0094434b9e63d3d7d2d1ed3ab0ca4da9e21ca3d6fd2b710c65b765922239d93386e5c1e976bb842989da567ec0c5283542aa321301f301d0603551d0e041604140b58d564fb8a24ead135bd4c9f83f80fdc2a94b9300a06082a8648ce3d0403020348003045022100a24a2a173031c1a315e31a6a06a70b9de0c40b27e90fb1a083267666a5fbd22f02201c262d62575627cc2319baf410a24b38da1d72387ee7f3682ab84dcf1cc8a83f";
    static final String LAB_FRAMEWORK_CERT = "3082019b30820142a003020102020900b9bcc253cbf241e7300a06082a8648ce3d040302304131173015060355040a130e61706b2d746f2d6970612d6c6162312630240603550403131d41504b20746f20495041207472616e736c61746f7220286f74686572293020170d3236303130313136343135385a180f32313235313230383136343135385a304131173015060355040a130e61706b2d746f2d6970612d6c6162312630240603550403131d41504b20746f20495041207472616e736c61746f7220286f74686572293059301306072a8648ce3d020106082a8648ce3d030107034200047d71adff3e287d5c7291716fbb827e6b9f3cc3372d11a85147fc056f3212867b24fe4eb70e382571094bbdfc1ecefb2adc62ddf6f356cb7afdd03d50a301d86ea321301f301d0603551d0e04160414118271afb6afac612d627dc0d746b00813a713a0300a06082a8648ce3d040302034700304402203196e20fbd929826e48c3f96b29ead88e17f1ff4564a4d6caf694ee611cdf63702207444c8165fa4a368832312e05f97f8a588365b7cf0a5990c0acbdc41e5d668de";
    public static Signature lab$app() { return new Signature(LAB_APP_CERT); }
    public static Signature lab$framework() { return new Signature(LAB_FRAMEWORK_CERT); }
}
