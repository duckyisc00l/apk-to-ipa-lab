package lab.nio.file.attribute;

/** java.nio.file.attribute.BasicFileAttributeView, which MobiVM's runtime lacks (Rewrite points apps here). */
public interface BasicFileAttributeView extends FileAttributeView {
    BasicFileAttributes readAttributes() throws java.io.IOException;
    void setTimes(FileTime lastModifiedTime, FileTime lastAccessTime, FileTime createTime) throws java.io.IOException;
}
