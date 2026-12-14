package lab.nio.file;

/** java.nio.file.DirectoryNotEmptyException, which MobiVM's runtime lacks (Rewrite points apps here). */
public class DirectoryNotEmptyException extends FileSystemException {
    private static final long serialVersionUID = 1L;
    public DirectoryNotEmptyException(String file) { super(file); }
}
