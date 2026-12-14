package lab.nio.file;

/** java.nio.file.FileSystemAlreadyExistsException, which MobiVM's runtime lacks (Rewrite points apps here). */
public class FileSystemAlreadyExistsException extends RuntimeException { private static final long serialVersionUID = 1L; public FileSystemAlreadyExistsException() {} public FileSystemAlreadyExistsException(String m) { super(m); } }
