package lab.nio.file;

/** java.nio.file.ReadOnlyFileSystemException, which MobiVM's runtime lacks (Rewrite points apps here). */
public class ReadOnlyFileSystemException extends UnsupportedOperationException { private static final long serialVersionUID = 1L; public ReadOnlyFileSystemException() {} }
