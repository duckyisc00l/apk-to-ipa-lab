package lab.nio.file.attribute;

/** java.nio.file.attribute.PosixFileAttributeView, which MobiVM's runtime lacks (Rewrite points apps here). */
public interface PosixFileAttributeView extends BasicFileAttributeView, FileOwnerAttributeView {
    PosixFileAttributes readAttributes() throws java.io.IOException;
    void setPermissions(java.util.Set<PosixFilePermission> perms) throws java.io.IOException;
    void setGroup(GroupPrincipal group) throws java.io.IOException;
}
