package android.util;

import java.io.UnsupportedEncodingException;

/** android.util.Base64 with its flags (DEFAULT wraps lines at 76 characters like Android). */
public class Base64 {
    public static final int DEFAULT = 0, NO_PADDING = 1, NO_WRAP = 2, CRLF = 4, URL_SAFE = 8, NO_CLOSE = 16;
    private static final char[] STD = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
    private static final char[] URL = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".toCharArray();
    public static String encodeToString(byte[] input, int flags) { return encodeToString(input, 0, input.length, flags); }
    public static String encodeToString(byte[] input, int off, int len, int flags) { try { return new String(encode(input, off, len, flags), "US-ASCII"); } catch (UnsupportedEncodingException e) { throw new AssertionError(e); } }
    public static byte[] encode(byte[] input, int flags) { return encode(input, 0, input.length, flags); }
    public static byte[] encode(byte[] in, int off, int len, int flags) {
        char[] a = (flags & URL_SAFE) != 0 ? URL : STD;
        boolean pad = (flags & NO_PADDING) == 0, wrap = (flags & NO_WRAP) == 0, crlf = (flags & CRLF) != 0;
        StringBuilder b = new StringBuilder(len * 4 / 3 + 4);
        int line = 0;
        for (int i = off; i < off + len; i += 3) {
            int n = (in[i] & 0xff) << 16; int k = 1;
            if (i + 1 < off + len) { n |= (in[i + 1] & 0xff) << 8; k++; }
            if (i + 2 < off + len) { n |= in[i + 2] & 0xff; k++; }
            b.append(a[(n >> 18) & 63]).append(a[(n >> 12) & 63]);
            if (k > 1) b.append(a[(n >> 6) & 63]); else if (pad) b.append('=');
            if (k > 2) b.append(a[n & 63]); else if (pad) b.append('=');
            line += 4;
            if (wrap && line >= 76) { if (crlf) b.append('\r'); b.append('\n'); line = 0; }
        }
        if (wrap && line > 0) { if (crlf) b.append('\r'); b.append('\n'); }
        byte[] out = new byte[b.length()]; for (int i = 0; i < out.length; i++) out[i] = (byte) b.charAt(i);
        return out;
    }
    public static byte[] decode(String str, int flags) { byte[] b = new byte[str.length()]; for (int i = 0; i < b.length; i++) b[i] = (byte) str.charAt(i); return decode(b, 0, b.length, flags); }
    public static byte[] decode(byte[] input, int flags) { return decode(input, 0, input.length, flags); }
    public static byte[] decode(byte[] in, int off, int len, int flags) {
        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream(len * 3 / 4);
        int buf = 0, bits = 0;
        for (int i = off; i < off + len; i++) {
            int c = in[i] & 0xff, v;
            if (c >= 'A' && c <= 'Z') v = c - 'A'; else if (c >= 'a' && c <= 'z') v = c - 'a' + 26; else if (c >= '0' && c <= '9') v = c - '0' + 52;
            else if (c == '+' || c == '-') v = 62; else if (c == '/' || c == '_') v = 63;
            else if (c == '=') break; else if (c == '\n' || c == '\r' || c == ' ' || c == '\t') continue;
            else throw new IllegalArgumentException("bad base-64");
            buf = (buf << 6) | v; bits += 6;
            if (bits >= 8) { bits -= 8; out.write((buf >> bits) & 0xff); }
        }
        return out.toByteArray();
    }
}
