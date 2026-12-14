package lab.nio.file;

/** java.nio.file.WatchEvent, which MobiVM's runtime lacks (Rewrite points apps here). */
public interface WatchEvent<T> {
    interface Kind<T> { String name(); Class<T> type(); }
    interface Modifier { String name(); }
    Kind<T> kind();
    int count();
    T context();
}
