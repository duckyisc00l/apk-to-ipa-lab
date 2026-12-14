package lab.nio.file;

/** java.nio.file.DirectoryStream, which MobiVM's runtime lacks (Rewrite points apps here). */
public interface DirectoryStream<T> extends java.io.Closeable, Iterable<T> {
    interface Filter<T> { boolean accept(T entry) throws java.io.IOException; }
    java.util.Iterator<T> iterator();
}
