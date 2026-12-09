package lab.j8;

import java.util.Comparator;
import lab.j8.function.Consumer;

/** java.util.Spliterator, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
public interface Spliterator<T> {
    int ORDERED = 0x00000010, DISTINCT = 0x00000001, SORTED = 0x00000004, SIZED = 0x00000040,
        NONNULL = 0x00000100, IMMUTABLE = 0x00000400, CONCURRENT = 0x00001000, SUBSIZED = 0x00004000;
    boolean tryAdvance(Consumer<? super T> action);
    default void forEachRemaining(Consumer<? super T> action) { do { } while (tryAdvance(action)); }
    Spliterator<T> trySplit();
    long estimateSize();
    default long getExactSizeIfKnown() { return (characteristics() & SIZED) == 0 ? -1L : estimateSize(); }
    int characteristics();
    default boolean hasCharacteristics(int c) { return (characteristics() & c) == c; }
    default Comparator<? super T> getComparator() { throw new IllegalStateException(); }
}
