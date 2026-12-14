package lab.nio.file;

/** java.nio.file.ClosedWatchServiceException, which MobiVM's runtime lacks (Rewrite points apps here). */
public class ClosedWatchServiceException extends IllegalStateException { private static final long serialVersionUID = 1L; public ClosedWatchServiceException() {} }
