package lab.j8;

import java.io.IOException;

/** java.io.UncheckedIOException, which MobiVM's runtime lacks (Rewrite points apps here). */
public class UncheckedIOException extends RuntimeException {
    private static final long serialVersionUID = -8134305061645241065L;
    public UncheckedIOException(String message, IOException cause) { super(message, requireCause(cause)); }
    public UncheckedIOException(IOException cause) { super(requireCause(cause)); }
    private static IOException requireCause(IOException c) { if (c == null) throw new NullPointerException(); return c; }
    @Override public IOException getCause() { return (IOException) super.getCause(); }
}
