package lab.nio.file;

/** java.nio.file.FileSystemNotFoundException, which MobiVM's runtime lacks (Rewrite points apps here). */
public class FileSystemNotFoundException extends RuntimeException { private static final long serialVersionUID = 1L; public FileSystemNotFoundException() {} public FileSystemNotFoundException(String m) { super(m); } }
