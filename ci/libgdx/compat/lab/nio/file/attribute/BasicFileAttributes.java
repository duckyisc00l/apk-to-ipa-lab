package lab.nio.file.attribute;

/** java.nio.file.attribute.BasicFileAttributes, which MobiVM's runtime lacks (Rewrite points apps here). */
public interface BasicFileAttributes {
    FileTime lastModifiedTime();
    FileTime lastAccessTime();
    FileTime creationTime();
    boolean isRegularFile();
    boolean isDirectory();
    boolean isSymbolicLink();
    boolean isOther();
    long size();
    Object fileKey();
}
