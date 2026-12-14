package lab.nio.file;

/** java.nio.file.WatchService, which MobiVM's runtime lacks (Rewrite points apps here). */
public interface WatchService extends java.io.Closeable {
    WatchKey poll();
    WatchKey poll(long timeout, java.util.concurrent.TimeUnit unit) throws InterruptedException;
    WatchKey take() throws InterruptedException;
}
