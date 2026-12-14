package lab.j8;

/** java.util.concurrent.CompletionException, which MobiVM's runtime lacks (Rewrite points apps here). */
public class CompletionException extends RuntimeException {
    private static final long serialVersionUID = 7830266012832686185L;
    protected CompletionException() {}
    protected CompletionException(String message) { super(message); }
    public CompletionException(String message, Throwable cause) { super(message, cause); }
    public CompletionException(Throwable cause) { super(cause); }
}
