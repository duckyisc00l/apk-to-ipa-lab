package lab.nio.file;

import lab.nio.file.attribute.BasicFileAttributes;

/** java.nio.file.SimpleFileVisitor, which MobiVM's runtime lacks (Rewrite points apps here). */
public class SimpleFileVisitor<T> implements FileVisitor<T> {
    protected SimpleFileVisitor() {}
    static void nn(Object o) { if (o == null) throw new NullPointerException(); }
    public FileVisitResult preVisitDirectory(T dir, BasicFileAttributes attrs) throws java.io.IOException { nn(dir); nn(attrs); return FileVisitResult.CONTINUE; }
    public FileVisitResult visitFile(T file, BasicFileAttributes attrs) throws java.io.IOException { nn(file); nn(attrs); return FileVisitResult.CONTINUE; }
    public FileVisitResult visitFileFailed(T file, java.io.IOException exc) throws java.io.IOException { nn(file); throw exc; }
    public FileVisitResult postVisitDirectory(T dir, java.io.IOException exc) throws java.io.IOException { nn(dir); if (exc != null) throw exc; return FileVisitResult.CONTINUE; }
}
