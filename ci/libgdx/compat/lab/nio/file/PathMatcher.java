package lab.nio.file;

/** java.nio.file.PathMatcher, which MobiVM's runtime lacks (Rewrite points apps here). */
public interface PathMatcher { boolean matches(Path path); }
