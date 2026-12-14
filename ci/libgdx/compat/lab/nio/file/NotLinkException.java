package lab.nio.file;

/** java.nio.file.NotLinkException, which MobiVM's runtime lacks (Rewrite points apps here). */
public class NotLinkException extends FileSystemException {
    private static final long serialVersionUID = 1L;
    public NotLinkException(String file) { super(file); }
    public NotLinkException(String file, String other, String reason) { super(file, other, reason); }
}
