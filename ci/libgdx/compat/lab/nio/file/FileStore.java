package lab.nio.file;

/** java.nio.file.FileStore, which MobiVM's runtime lacks (Rewrite points apps here). */
public abstract class FileStore {
    protected FileStore() {}
    public abstract String name();
    public abstract String type();
    public abstract boolean isReadOnly();
    public abstract long getTotalSpace() throws java.io.IOException;
    public abstract long getUsableSpace() throws java.io.IOException;
    public abstract long getUnallocatedSpace() throws java.io.IOException;
    public long getBlockSize() throws java.io.IOException { return 4096; }
    public abstract boolean supportsFileAttributeView(String name);
    public abstract Object getAttribute(String attribute) throws java.io.IOException;
}
