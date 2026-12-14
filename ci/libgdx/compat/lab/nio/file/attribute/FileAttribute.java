package lab.nio.file.attribute;

/** java.nio.file.attribute.FileAttribute, which MobiVM's runtime lacks (Rewrite points apps here). */
public interface FileAttribute<T> { String name(); T value(); }
