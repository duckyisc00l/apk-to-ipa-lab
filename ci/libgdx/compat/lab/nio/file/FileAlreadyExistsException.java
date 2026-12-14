package lab.nio.file;

/** java.nio.file.FileAlreadyExistsException, which MobiVM's runtime lacks (Rewrite points apps here). */
public class FileAlreadyExistsException extends FileSystemException {
    private static final long serialVersionUID = 1L;
    public FileAlreadyExistsException(String file) { super(file); }
    public FileAlreadyExistsException(String file, String other, String reason) { super(file, other, reason); }
}
