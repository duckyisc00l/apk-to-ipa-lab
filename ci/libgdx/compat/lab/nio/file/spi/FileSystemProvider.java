package lab.nio.file.spi;

import java.io.*;
import java.net.URI;
import java.util.*;
import lab.nio.file.*;
import lab.nio.file.attribute.*;

/** java.nio.file.spi.FileSystemProvider, which MobiVM's runtime lacks (Rewrite points apps here). The one provider is
 *  the device's own file system; its methods are the Files operations. */
public abstract class FileSystemProvider {
    protected FileSystemProvider() {}
    public static List<FileSystemProvider> installedProviders() { return Collections.singletonList(FileSystems.getDefault().provider()); }
    public abstract String getScheme();
    public FileSystem newFileSystem(URI uri, Map<String, ?> env) throws IOException { throw new FileSystemAlreadyExistsException(); }
    public FileSystem getFileSystem(URI uri) { return FileSystems.getDefault(); }
    public Path getPath(URI uri) { return Paths.get(uri); }
    public FileSystem newFileSystem(Path path, Map<String, ?> env) throws IOException { throw new UnsupportedOperationException(); }
    public InputStream newInputStream(Path path, OpenOption... options) throws IOException { return Files.newInputStream(path, options); }
    public OutputStream newOutputStream(Path path, OpenOption... options) throws IOException { return Files.newOutputStream(path, options); }
    public lab.nio.channels.SeekableByteChannel newByteChannel(Path path, Set<? extends OpenOption> options, FileAttribute<?>... attrs) throws IOException { return Files.newByteChannel(path, options, attrs); }
    public java.nio.channels.FileChannel newFileChannel(Path path, Set<? extends OpenOption> options, FileAttribute<?>... attrs) throws IOException { return Files.openChannel(path, options); }
    public DirectoryStream<Path> newDirectoryStream(Path dir, DirectoryStream.Filter<? super Path> filter) throws IOException { return Files.newDirectoryStream(dir, filter); }
    public void createDirectory(Path dir, FileAttribute<?>... attrs) throws IOException { Files.createDirectory(dir, attrs); }
    public void createSymbolicLink(Path link, Path target, FileAttribute<?>... attrs) throws IOException { Files.createSymbolicLink(link, target, attrs); }
    public void delete(Path path) throws IOException { Files.delete(path); }
    public boolean deleteIfExists(Path path) throws IOException { return Files.deleteIfExists(path); }
    public void copy(Path source, Path target, CopyOption... options) throws IOException { Files.copy(source, target, options); }
    public void move(Path source, Path target, CopyOption... options) throws IOException { Files.move(source, target, options); }
    public boolean isSameFile(Path path, Path path2) throws IOException { return Files.isSameFile(path, path2); }
    public boolean isHidden(Path path) throws IOException { return Files.isHidden(path); }
    public FileStore getFileStore(Path path) throws IOException { return Files.getFileStore(path); }
    public void checkAccess(Path path, AccessMode... modes) throws IOException {
        File f = path.toFile(); if (!f.exists()) throw new NoSuchFileException(path.toString());
        for (AccessMode m : modes) {
            boolean ok = m == AccessMode.READ ? f.canRead() : m == AccessMode.WRITE ? f.canWrite() : f.canExecute();
            if (!ok) throw new AccessDeniedException(path.toString());
        }
    }
    public <V extends FileAttributeView> V getFileAttributeView(Path path, Class<V> type, LinkOption... options) { return Files.getFileAttributeView(path, type, options); }
    public <A extends BasicFileAttributes> A readAttributes(Path path, Class<A> type, LinkOption... options) throws IOException { return Files.readAttributes(path, type, options); }
    public Map<String, Object> readAttributes(Path path, String attributes, LinkOption... options) throws IOException { return Files.readAttributes(path, attributes, options); }
    public void setAttribute(Path path, String attribute, Object value, LinkOption... options) throws IOException { Files.setAttribute(path, attribute, value, options); }
}
