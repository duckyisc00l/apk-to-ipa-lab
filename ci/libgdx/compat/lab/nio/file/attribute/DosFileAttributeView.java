package lab.nio.file.attribute;

/** java.nio.file.attribute.DosFileAttributeView, which MobiVM's runtime lacks (Rewrite points apps here). */
public interface DosFileAttributeView extends BasicFileAttributeView {
    DosFileAttributes readAttributes() throws java.io.IOException;
    void setReadOnly(boolean value) throws java.io.IOException;
    void setHidden(boolean value) throws java.io.IOException;
    void setSystem(boolean value) throws java.io.IOException;
    void setArchive(boolean value) throws java.io.IOException;
}
