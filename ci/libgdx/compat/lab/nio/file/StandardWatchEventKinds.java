package lab.nio.file;

/** java.nio.file.StandardWatchEventKinds, which MobiVM's runtime lacks (Rewrite points apps here). */
public final class StandardWatchEventKinds {
    private StandardWatchEventKinds() {}
    static <T> WatchEvent.Kind<T> kind(final String n, final Class<T> c) { return new WatchEvent.Kind<T>() { public String name() { return n; } public Class<T> type() { return c; } public String toString() { return n; } }; }
    public static final WatchEvent.Kind<Object> OVERFLOW = kind("OVERFLOW", Object.class);
    public static final WatchEvent.Kind<Path> ENTRY_CREATE = kind("ENTRY_CREATE", Path.class);
    public static final WatchEvent.Kind<Path> ENTRY_DELETE = kind("ENTRY_DELETE", Path.class);
    public static final WatchEvent.Kind<Path> ENTRY_MODIFY = kind("ENTRY_MODIFY", Path.class);
}
