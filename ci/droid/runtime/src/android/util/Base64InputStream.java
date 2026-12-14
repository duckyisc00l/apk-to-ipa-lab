package android.util;

import java.io.*;

/** Reads Base64 from another stream and gives the decoded bytes (or encodes, if asked). */
public class Base64InputStream extends FilterInputStream {
    private final int flags; private final boolean encode; private ByteArrayInputStream done;
    public Base64InputStream(InputStream in, int flags) { this(in, flags, false); }
    public Base64InputStream(InputStream in, int flags, boolean encode) { super(in); this.flags = flags; this.encode = encode; }
    private ByteArrayInputStream all() throws IOException {
        if (done == null) {
            ByteArrayOutputStream b = new ByteArrayOutputStream(); byte[] t = new byte[8192]; int n;
            while ((n = in.read(t)) > 0) b.write(t, 0, n);
            byte[] raw = b.toByteArray();
            done = new ByteArrayInputStream(encode ? Base64.encode(raw, flags) : Base64.decode(raw, flags));
        }
        return done;
    }
    @Override public int read() throws IOException { return all().read(); }
    @Override public int read(byte[] b, int off, int len) throws IOException { return all().read(b, off, len); }
    @Override public long skip(long n) throws IOException { return all().skip(n); }
    @Override public int available() throws IOException { return all().available(); }
    @Override public boolean markSupported() { return false; }
}
