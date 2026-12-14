package lab.nio.file;

/** java.nio.file.FileVisitResult, which MobiVM's runtime lacks (Rewrite points apps here). */
public enum FileVisitResult { CONTINUE, TERMINATE, SKIP_SUBTREE, SKIP_SIBLINGS }
