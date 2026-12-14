package lab.nio.file;

/** java.nio.file.NoSuchFileException, which MobiVM's runtime lacks (Rewrite points apps here). */
public class NoSuchFileException extends FileSystemException {
    private static final long serialVersionUID = 1L;
    public NoSuchFileException(String file) { super(file); }
    public NoSuchFileException(String file, String other, String reason) { super(file, other, reason); }
}
