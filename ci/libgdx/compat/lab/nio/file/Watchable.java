package lab.nio.file;

/** java.nio.file.Watchable, which MobiVM's runtime lacks (Rewrite points apps here). */
public interface Watchable {
    WatchKey register(WatchService watcher, WatchEvent.Kind<?>[] events, WatchEvent.Modifier... modifiers) throws java.io.IOException;
    WatchKey register(WatchService watcher, WatchEvent.Kind<?>... events) throws java.io.IOException;
}
