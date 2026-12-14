package lab.j8.stream;

import lab.j8.Spliterator;
import lab.j8.Spliterators;
import lab.j8.function.Supplier;

/** java.util.stream.StreamSupport, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
public final class StreamSupport {
    private StreamSupport() {}
    public static <T> Stream<T> stream(Spliterator<T> s, boolean parallel) { return new RefPipe<T>(Spliterators.iterator(s)); }
    public static <T> Stream<T> stream(final Supplier<? extends Spliterator<T>> s, int characteristics, boolean parallel) {
        return new RefPipe<T>(new java.util.Iterator<T>() {
            java.util.Iterator<T> it;
            java.util.Iterator<T> it() { if (it == null) it = Spliterators.iterator(s.get()); return it; }
            public boolean hasNext() { return it().hasNext(); }
            public T next() { return it().next(); }
            public void remove() { throw new UnsupportedOperationException(); }
        });
    }
}
