package lab.nio.file;

/** java.nio.file.WatchKey, which MobiVM's runtime lacks (Rewrite points apps here). */
public interface WatchKey {
    boolean isValid();
    java.util.List<WatchEvent<?>> pollEvents();
    boolean reset();
    void cancel();
    Watchable watchable();
}
