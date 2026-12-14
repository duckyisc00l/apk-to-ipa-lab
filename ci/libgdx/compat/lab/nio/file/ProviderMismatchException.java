package lab.nio.file;

/** java.nio.file.ProviderMismatchException, which MobiVM's runtime lacks (Rewrite points apps here). */
public class ProviderMismatchException extends IllegalArgumentException {
    private static final long serialVersionUID = 4990847485741612530L;
    public ProviderMismatchException() {}
    public ProviderMismatchException(String msg) { super(msg); }
}
