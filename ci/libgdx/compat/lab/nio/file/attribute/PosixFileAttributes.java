package lab.nio.file.attribute;

/** java.nio.file.attribute.PosixFileAttributes, which MobiVM's runtime lacks (Rewrite points apps here). */
public interface PosixFileAttributes extends BasicFileAttributes {
    UserPrincipal owner();
    GroupPrincipal group();
    java.util.Set<PosixFilePermission> permissions();
}
