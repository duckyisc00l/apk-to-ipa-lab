package lab.nio.file;

import java.util.Set;
import lab.nio.file.attribute.UserPrincipalLookupService;
import lab.nio.file.spi.FileSystemProvider;

/** java.nio.file.FileSystem, which MobiVM's runtime lacks (Rewrite points apps here). */
public abstract class FileSystem implements java.io.Closeable {
    protected FileSystem() {}
    public abstract FileSystemProvider provider();
    public abstract void close() throws java.io.IOException;
    public abstract boolean isOpen();
    public abstract boolean isReadOnly();
    public abstract String getSeparator();
    public abstract Iterable<Path> getRootDirectories();
    public abstract Iterable<FileStore> getFileStores();
    public abstract Set<String> supportedFileAttributeViews();
    public abstract Path getPath(String first, String... more);
    public abstract PathMatcher getPathMatcher(String syntaxAndPattern);
    public abstract UserPrincipalLookupService getUserPrincipalLookupService();
    public abstract WatchService newWatchService() throws java.io.IOException;
}
