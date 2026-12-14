package lab.nio.file;

/** java.nio.file.StandardCopyOption, which MobiVM's runtime lacks (Rewrite points apps here). */
public enum StandardCopyOption implements CopyOption { REPLACE_EXISTING, COPY_ATTRIBUTES, ATOMIC_MOVE }
