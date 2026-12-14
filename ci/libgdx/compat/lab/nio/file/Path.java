package lab.nio.file;

import java.io.File;
import java.net.URI;
import java.util.Iterator;

/** java.nio.file.Path, which MobiVM's runtime lacks (Rewrite points apps here). The one file system is the device's own;
 *  LabPath is its path. Java 11's Path.of is here too. */
public interface Path extends Comparable<Path>, Iterable<Path>, Watchable {
    static Path of(String first, String... more) { return FileSystems.getDefault().getPath(first, more); }
    static Path of(URI uri) { return Paths.get(uri); }
    FileSystem getFileSystem();
    boolean isAbsolute();
    Path getRoot();
    Path getFileName();
    Path getParent();
    int getNameCount();
    Path getName(int index);
    Path subpath(int beginIndex, int endIndex);
    boolean startsWith(Path other);
    boolean startsWith(String other);
    boolean endsWith(Path other);
    boolean endsWith(String other);
    Path normalize();
    Path resolve(Path other);
    Path resolve(String other);
    Path resolveSibling(Path other);
    Path resolveSibling(String other);
    Path relativize(Path other);
    URI toUri();
    Path toAbsolutePath();
    Path toRealPath(LinkOption... options) throws java.io.IOException;
    File toFile();
    Iterator<Path> iterator();
    int compareTo(Path other);
    boolean equals(Object other);
    int hashCode();
    String toString();
}
