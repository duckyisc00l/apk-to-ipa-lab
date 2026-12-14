package lab.nio.file.attribute;

/** java.nio.file.attribute.PosixFilePermission, which MobiVM's runtime lacks (Rewrite points apps here). */
public enum PosixFilePermission { OWNER_READ, OWNER_WRITE, OWNER_EXECUTE, GROUP_READ, GROUP_WRITE, GROUP_EXECUTE, OTHERS_READ, OTHERS_WRITE, OTHERS_EXECUTE }
