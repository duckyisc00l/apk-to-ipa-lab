package lab.nio.file;

/** java.nio.file.DirectoryIteratorException, which MobiVM's runtime lacks (Rewrite points apps here). */
public final class DirectoryIteratorException extends java.util.ConcurrentModificationException {
    private static final long serialVersionUID = -6012699886086212874L;
    public DirectoryIteratorException(java.io.IOException cause) { super(); initCause(cause); }
    @Override public java.io.IOException getCause() { return (java.io.IOException) super.getCause(); }
}
