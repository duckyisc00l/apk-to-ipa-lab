package lab.j8;

import java.util.Iterator;
import lab.j8.function.*;

/** java.util.PrimitiveIterator, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
public interface PrimitiveIterator<T, C> extends Iterator<T> {
    void forEachRemaining(C action);
    interface OfInt extends PrimitiveIterator<Integer, IntConsumer> {
        int nextInt();
        default Integer next() { return nextInt(); }
        default void forEachRemaining(IntConsumer a) { while (hasNext()) a.accept(nextInt()); }
        default void remove() { throw new UnsupportedOperationException("remove"); }
    }
    interface OfLong extends PrimitiveIterator<Long, LongConsumer> {
        long nextLong();
        default Long next() { return nextLong(); }
        default void forEachRemaining(LongConsumer a) { while (hasNext()) a.accept(nextLong()); }
        default void remove() { throw new UnsupportedOperationException("remove"); }
    }
    interface OfDouble extends PrimitiveIterator<Double, DoubleConsumer> {
        double nextDouble();
        default Double next() { return nextDouble(); }
        default void forEachRemaining(DoubleConsumer a) { while (hasNext()) a.accept(nextDouble()); }
        default void remove() { throw new UnsupportedOperationException("remove"); }
    }
}
