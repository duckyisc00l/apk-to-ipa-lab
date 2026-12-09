package lab.j8.stream;

import java.util.Iterator;

/** java.util.stream.BaseStream, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
public interface BaseStream<T, S extends BaseStream<T, S>> extends AutoCloseable {
    Iterator<T> iterator();
    lab.j8.Spliterator<T> spliterator();
    boolean isParallel();
    S sequential();
    S parallel();
    S unordered();
    S onClose(Runnable closeHandler);
    void close();
}
