package lab.j8;

import java.io.*;
import java.nio.ByteBuffer;
import java.util.Arrays;

/** java.util.Base64, which MobiVM's runtime lacks (Rewrite points apps here): the basic, URL-safe and MIME encoders and
 *  decoders of RFC 4648 and RFC 2045, with the JDK's rules (padding optional on decoding, '=' ends the data, the MIME
 *  decoder skips characters outside the alphabet). Only Java 7 APIs are used. */
public class Base64 {
    private Base64() {}
    static final char[] STD = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
    static final char[] URL = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".toCharArray();
    static final int[] FROM_STD = new int[256], FROM_URL = new int[256];
    static {
        Arrays.fill(FROM_STD, -1); Arrays.fill(FROM_URL, -1);
        for (int i = 0; i < 64; i++) { FROM_STD[STD[i]] = i; FROM_URL[URL[i]] = i; }
        FROM_STD['='] = -2; FROM_URL['='] = -2;
    }
    static final byte[] CRLF = { '\r', '\n' };
    static final Encoder RFC4648 = new Encoder(false, null, -1, true), RFC4648_URLSAFE = new Encoder(true, null, -1, true),
        RFC2045 = new Encoder(false, CRLF, 76, true);
    static final Decoder D_RFC4648 = new Decoder(false, false), D_URLSAFE = new Decoder(true, false), D_RFC2045 = new Decoder(false, true);

    public static Encoder getEncoder() { return RFC4648; }
    public static Encoder getUrlEncoder() { return RFC4648_URLSAFE; }
    public static Encoder getMimeEncoder() { return RFC2045; }
    public static Encoder getMimeEncoder(int lineLength, byte[] lineSeparator) {
        if (lineSeparator == null) throw new NullPointerException();
        for (byte b : lineSeparator) if (FROM_STD[b & 0xff] != -1) throw new IllegalArgumentException("Illegal base64 line separator character 0x" + Integer.toString(b, 16));
        lineLength -= lineLength % 4;
        if (lineLength <= 0) return RFC4648;
        return new Encoder(false, lineSeparator.clone(), lineLength, true);
    }
    public static Decoder getDecoder() { return D_RFC4648; }
    public static Decoder getUrlDecoder() { return D_URLSAFE; }
    public static Decoder getMimeDecoder() { return D_RFC2045; }

    public static class Encoder {
        final boolean url, pad; final byte[] newline; final int linemax;
        Encoder(boolean url, byte[] newline, int linemax, boolean pad) { this.url = url; this.newline = newline; this.linemax = linemax; this.pad = pad; }
        int outLength(int n) {
            int len = pad ? 4 * ((n + 2) / 3) : n / 3 * 4 + (n % 3 == 0 ? 0 : n % 3 + 1);
            if (linemax > 0 && len > 0) len += (len - 1) / linemax * newline.length;
            return len;
        }
        public byte[] encode(byte[] src) { byte[] dst = new byte[outLength(src.length)]; int n = encode0(src, 0, src.length, dst); return n == dst.length ? dst : Arrays.copyOf(dst, n); }
        public int encode(byte[] src, byte[] dst) {
            if (dst.length < outLength(src.length)) throw new IllegalArgumentException("Output byte array is too small for encoding all input bytes");
            return encode0(src, 0, src.length, dst);
        }
        @SuppressWarnings("deprecation")
        public String encodeToString(byte[] src) { byte[] e = encode(src); return new String(e, 0, 0, e.length); }
        public ByteBuffer encode(ByteBuffer buffer) {
            byte[] src = new byte[buffer.remaining()]; buffer.get(src);
            return ByteBuffer.wrap(encode(src));
        }
        public OutputStream wrap(final OutputStream os) {
            if (os == null) throw new NullPointerException();
            final Encoder enc = this;
            return new FilterOutputStream(os) {
                final byte[] b3 = new byte[3]; int n; int col; boolean closed;
                @Override public void write(int b) throws IOException { write(new byte[] { (byte) b }, 0, 1); }
                @Override public void write(byte[] b, int off, int len) throws IOException {
                    if (closed) throw new IOException("Stream is closed");
                    for (int i = 0; i < len; i++) { b3[n++] = b[off + i]; if (n == 3) { emit(enc.chunk(b3, 3, true)); n = 0; } }
                }
                void emit(byte[] q) throws IOException {
                    if (enc.linemax > 0 && col >= enc.linemax) { out.write(enc.newline); col = 0; }
                    out.write(q); col += q.length;
                }
                @Override public void close() throws IOException {
                    if (closed) return; closed = true;
                    if (n > 0) emit(enc.chunk(b3, n, enc.pad));
                    out.close();
                }
            };
        }
        byte[] chunk(byte[] b, int n, boolean padIt) {
            byte[] tmp = new byte[4]; char[] a = url ? URL : STD;
            int v = (b[0] & 0xff) << 16 | (n > 1 ? (b[1] & 0xff) << 8 : 0) | (n > 2 ? b[2] & 0xff : 0);
            tmp[0] = (byte) a[v >>> 18 & 63]; tmp[1] = (byte) a[v >>> 12 & 63];
            int k = 2;
            if (n > 1) tmp[k++] = (byte) a[v >>> 6 & 63]; else if (padIt) tmp[k++] = '=';
            if (n > 2) tmp[k++] = (byte) a[v & 63]; else if (padIt) tmp[k++] = '=';
            return Arrays.copyOf(tmp, k);
        }
        int encode0(byte[] src, int off, int end, byte[] dst) {
            int dp = 0, col = 0;
            for (int sp = off; sp < end; sp += 3) {
                int n = Math.min(3, end - sp);
                byte[] q = chunk(Arrays.copyOfRange(src, sp, sp + n), n, pad);
                if (linemax > 0 && col >= linemax) { System.arraycopy(newline, 0, dst, dp, newline.length); dp += newline.length; col = 0; }
                System.arraycopy(q, 0, dst, dp, q.length); dp += q.length; col += q.length;
            }
            return dp;
        }
        public Encoder withoutPadding() { return pad ? new Encoder(url, newline, linemax, false) : this; }
    }

    public static class Decoder {
        final boolean url, mime;
        Decoder(boolean url, boolean mime) { this.url = url; this.mime = mime; }
        public byte[] decode(byte[] src) {
            ByteArrayOutputStream out = new ByteArrayOutputStream(src.length * 3 / 4 + 3);
            decode0(src, 0, src.length, out);
            return out.toByteArray();
        }
        public byte[] decode(String src) {
            byte[] b = new byte[src.length()];
            for (int i = 0; i < b.length; i++) { char c = src.charAt(i); b[i] = c < 256 ? (byte) c : (byte) 0xff; if (c >= 256 && !mime) throw new IllegalArgumentException("Illegal base64 character " + Integer.toString(c, 16)); }
            return decode(b);
        }
        public int decode(byte[] src, byte[] dst) {
            byte[] d = decode(src);
            if (dst.length < d.length) throw new IllegalArgumentException("Output byte array is too small for decoding all input bytes");
            System.arraycopy(d, 0, dst, 0, d.length); return d.length;
        }
        public ByteBuffer decode(ByteBuffer buffer) {
            int pos = buffer.position();
            try { byte[] src = new byte[buffer.remaining()]; buffer.get(src); return ByteBuffer.wrap(decode(src)); }
            catch (IllegalArgumentException e) { buffer.position(pos); throw e; }
        }
        public InputStream wrap(final InputStream is) {
            if (is == null) throw new NullPointerException();
            // read it all and decode: simple and exact (the JDK decodes as it goes; the data is the same)
            return new InputStream() {
                ByteArrayInputStream d;
                void fill() throws IOException {
                    if (d != null) return;
                    ByteArrayOutputStream all = new ByteArrayOutputStream(); byte[] buf = new byte[8192]; int n;
                    while ((n = is.read(buf)) > 0) all.write(buf, 0, n);
                    try { d = new ByteArrayInputStream(decode(all.toByteArray())); } catch (IllegalArgumentException e) { throw new IOException(e.getMessage()); }
                }
                @Override public int read() throws IOException { fill(); return d.read(); }
                @Override public int read(byte[] b, int off, int len) throws IOException { fill(); return d.read(b, off, len); }
                @Override public int available() throws IOException { fill(); return d.available(); }
                @Override public void close() throws IOException { is.close(); }
            };
        }
        void decode0(byte[] src, int sp, int sl, ByteArrayOutputStream out) {
            int[] base64 = url ? FROM_URL : FROM_STD;
            int bits = 0, shiftto = 18;
            while (sp < sl) {
                int b = src[sp++] & 0xff;
                if ((b = base64[b]) < 0) {
                    if (b == -2) {   // padding: "xx==" or "xxx=", nothing but (MIME) skippable characters after it
                        if (shiftto == 6 && (sp == sl || src[sp++] != '=') || shiftto == 18)
                            throw new IllegalArgumentException("Input byte array has wrong 4-byte ending unit");
                        break;
                    }
                    if (mime) continue;
                    throw new IllegalArgumentException("Illegal base64 character " + Integer.toString(src[sp - 1], 16));
                }
                bits |= b << shiftto;
                shiftto -= 6;
                if (shiftto < 0) { out.write(bits >> 16); out.write(bits >> 8); out.write(bits); shiftto = 18; bits = 0; }
            }
            if (shiftto == 6) out.write(bits >> 16);
            else if (shiftto == 0) { out.write(bits >> 16); out.write(bits >> 8); }
            else if (shiftto == 12) throw new IllegalArgumentException("Last unit does not have enough valid bits");
            while (sp < sl) {
                if (mime && base64[src[sp] & 0xff] < 0) { sp++; continue; }
                throw new IllegalArgumentException("Input byte array has incorrect ending byte at " + sp);
            }
        }
    }
}
