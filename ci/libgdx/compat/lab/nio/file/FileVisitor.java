package lab.nio.file;

import lab.nio.file.attribute.BasicFileAttributes;

/** java.nio.file.FileVisitor, which MobiVM's runtime lacks (Rewrite points apps here). */
public interface FileVisitor<T> {
    FileVisitResult preVisitDirectory(T dir, BasicFileAttributes attrs) throws java.io.IOException;
    FileVisitResult visitFile(T file, BasicFileAttributes attrs) throws java.io.IOException;
    FileVisitResult visitFileFailed(T file, java.io.IOException exc) throws java.io.IOException;
    FileVisitResult postVisitDirectory(T dir, java.io.IOException exc) throws java.io.IOException;
}
