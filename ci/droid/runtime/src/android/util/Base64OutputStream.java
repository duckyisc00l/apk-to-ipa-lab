package android.util;

import java.io.*;

/** Base64-encodes (or decodes) what is written and passes it on when closed. */
public class Base64OutputStream extends FilterOutputStream {
    private final int flags; private final boolean encode;
    private final ByteArrayOutputStream buf = new ByteArrayOutputStream();
    public Base64OutputStream(OutputStream out, int flags) { this(out, flags, true); }
    public Base64OutputStream(OutputStream out, int flags, boolean encode) { super(out); this.flags = flags; this.encode = encode; }
    @Override public void write(int b) { buf.write(b); }
    @Override public void write(byte[] b, int off, int len) { buf.write(b, off, len); }
    @Override public void flush() throws IOException {}
    @Override public void close() throws IOException {
        byte[] in = buf.toByteArray(); buf.reset();
        out.write(encode ? Base64.encode(in, flags) : Base64.decode(in, flags));
        out.flush();
        if ((flags & Base64.NO_CLOSE) == 0) out.close();
    }
}
