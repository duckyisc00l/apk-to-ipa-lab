package lab.nio.file;

/** java.nio.file.AtomicMoveNotSupportedException, which MobiVM's runtime lacks (Rewrite points apps here). */
public class AtomicMoveNotSupportedException extends FileSystemException {
    private static final long serialVersionUID = 1L;
    public AtomicMoveNotSupportedException(String source, String target, String reason) { super(source, target, reason); }
}
