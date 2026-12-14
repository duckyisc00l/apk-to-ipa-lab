package lab.nio.file;

/** java.nio.file.StandardOpenOption, which MobiVM's runtime lacks (Rewrite points apps here). */
public enum StandardOpenOption implements OpenOption { READ, WRITE, APPEND, TRUNCATE_EXISTING, CREATE, CREATE_NEW, DELETE_ON_CLOSE, SPARSE, SYNC, DSYNC }
