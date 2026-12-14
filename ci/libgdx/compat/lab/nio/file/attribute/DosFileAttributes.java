package lab.nio.file.attribute;

/** java.nio.file.attribute.DosFileAttributes, which MobiVM's runtime lacks (Rewrite points apps here). */
public interface DosFileAttributes extends BasicFileAttributes {
    boolean isReadOnly(); boolean isHidden(); boolean isArchive(); boolean isSystem();
}
