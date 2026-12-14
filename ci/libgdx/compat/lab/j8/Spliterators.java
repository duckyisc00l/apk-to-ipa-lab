package lab.j8;

import java.util.*;
import lab.j8.function.Consumer;

/** java.util.Spliterators, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
public final class Spliterators {
    private Spliterators() {}
    public static <T> Spliterator<T> emptySpliterator() { return new IteratorSpliterator<T>(Collections.<T>emptyList().iterator(), 0, Spliterator.SIZED); }
    public static <T> Spliterator<T> spliterator(Collection<? extends T> c, int characteristics) { return new IteratorSpliterator<T>(c.iterator(), c.size(), characteristics | Spliterator.SIZED); }
    public static <T> Spliterator<T> spliterator(Object[] a, int characteristics) { return spliterator(a, 0, a.length, characteristics); }
    @SuppressWarnings("unchecked")
    public static <T> Spliterator<T> spliterator(Object[] a, int from, int to, int characteristics) { return new IteratorSpliterator<T>((Iterator<T>) Arrays.asList(a).subList(from, to).iterator(), to - from, characteristics | Spliterator.SIZED); }
    public static <T> Spliterator<T> spliterator(Iterator<? extends T> it, long size, int characteristics) { return new IteratorSpliterator<T>(it, size, characteristics | Spliterator.SIZED); }
    public static <T> Spliterator<T> spliteratorUnknownSize(Iterator<? extends T> it, int characteristics) { return new IteratorSpliterator<T>(it, Long.MAX_VALUE, characteristics & ~(Spliterator.SIZED | Spliterator.SUBSIZED)); }
    public static <T> Iterator<T> iterator(final Spliterator<? extends T> s) {
        return new Iterator<T>() {
            boolean ready; T next;
            public boolean hasNext() {
                if (!ready) ready = s.tryAdvance(new Consumer<T>() { public void accept(T t) { next = t; } });
                return ready;
            }
            public T next() { if (!hasNext()) throw new NoSuchElementException(); ready = false; T t = next; next = null; return t; }
            public void remove() { throw new UnsupportedOperationException(); }
        };
    }

    static final class IteratorSpliterator<T> implements Spliterator<T> {
        private final Iterator<? extends T> it; private long size; private final int ch;
        IteratorSpliterator(Iterator<? extends T> it, long size, int ch) { this.it = it; this.size = size; this.ch = ch; }
        public boolean tryAdvance(Consumer<? super T> a) { if (a == null) throw new NullPointerException(); if (!it.hasNext()) return false; a.accept(it.next()); if (size != Long.MAX_VALUE && size > 0) size--; return true; }
        public void forEachRemaining(Consumer<? super T> a) { if (a == null) throw new NullPointerException(); while (it.hasNext()) a.accept(it.next()); size = 0; }
        public Spliterator<T> trySplit() { return null; }
        public long estimateSize() { return size; }
        public int characteristics() { return ch; }
    }

    /** java.util.Spliterators.AbstractSpliterator: a spliterator that apps finish with tryAdvance */
    public abstract static class AbstractSpliterator<T> implements Spliterator<T> {
        private long est; private final int ch;
        protected AbstractSpliterator(long est, int additionalCharacteristics) {
            this.est = est;
            ch = (additionalCharacteristics & Spliterator.SIZED) != 0 ? additionalCharacteristics | Spliterator.SUBSIZED : additionalCharacteristics;
        }
        public Spliterator<T> trySplit() { return null; }
        public long estimateSize() { return est; }
        public int characteristics() { return ch; }
    }
}
