package lab.nio.file;

/** java.nio.file.NotDirectoryException, which MobiVM's runtime lacks (Rewrite points apps here). */
public class NotDirectoryException extends FileSystemException {
    private static final long serialVersionUID = 1L;
    public NotDirectoryException(String file) { super(file); }
}
