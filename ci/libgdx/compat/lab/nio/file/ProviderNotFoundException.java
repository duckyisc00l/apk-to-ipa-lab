package lab.nio.file;

/** java.nio.file.ProviderNotFoundException, which MobiVM's runtime lacks (Rewrite points apps here). */
public class ProviderNotFoundException extends RuntimeException { private static final long serialVersionUID = 1L; public ProviderNotFoundException() {} public ProviderNotFoundException(String m) { super(m); } }
