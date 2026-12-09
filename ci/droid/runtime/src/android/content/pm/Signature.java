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
}
