package lab.nio.file;

/** java.nio.file.FileSystemLoopException, which MobiVM's runtime lacks (Rewrite points apps here). */
public class FileSystemLoopException extends FileSystemException {
    private static final long serialVersionUID = 1L;
    public FileSystemLoopException(String file) { super(file); }
}
