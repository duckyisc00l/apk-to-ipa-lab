package lab.j8.stream;

import java.util.*;
import lab.j8.Optional;
import lab.j8.function.*;

/** java.util.stream.Stream, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here.
 *  Sequential only: a parallel stream runs in order on the calling thread, which gives the same results. */
public interface Stream<T> extends BaseStream<T, Stream<T>> {
    Stream<T> filter(Predicate<? super T> p);
    <R> Stream<R> map(Function<? super T, ? extends R> f);
    IntStream mapToInt(ToIntFunction<? super T> f);
    LongStream mapToLong(ToLongFunction<? super T> f);
    DoubleStream mapToDouble(ToDoubleFunction<? super T> f);
    <R> Stream<R> flatMap(Function<? super T, ? extends Stream<? extends R>> f);
    IntStream flatMapToInt(Function<? super T, ? extends IntStream> f);
    LongStream flatMapToLong(Function<? super T, ? extends LongStream> f);
    DoubleStream flatMapToDouble(Function<? super T, ? extends DoubleStream> f);
    <R> Stream<R> mapMulti(BiConsumer<? super T, ? super Consumer<R>> mapper);
    Stream<T> distinct();
    Stream<T> sorted();
    Stream<T> sorted(Comparator<? super T> c);
    Stream<T> peek(Consumer<? super T> c);
    Stream<T> limit(long n);
    Stream<T> skip(long n);
    Stream<T> takeWhile(Predicate<? super T> p);
    Stream<T> dropWhile(Predicate<? super T> p);
    void forEach(Consumer<? super T> c);
    void forEachOrdered(Consumer<? super T> c);
    Object[] toArray();
    <A> A[] toArray(IntFunction<A[]> gen);
    T reduce(T identity, BinaryOperator<T> acc);
    Optional<T> reduce(BinaryOperator<T> acc);
    <U> U reduce(U identity, BiFunction<U, ? super T, U> acc, BinaryOperator<U> combiner);
    <R> R collect(Supplier<R> supplier, BiConsumer<R, ? super T> acc, BiConsumer<R, R> combiner);
    <R, A> R collect(Collector<? super T, A, R> c);
    List<T> toList();
    Optional<T> min(Comparator<? super T> c);
    Optional<T> max(Comparator<? super T> c);
    long count();
    boolean anyMatch(Predicate<? super T> p);
    boolean allMatch(Predicate<? super T> p);
    boolean noneMatch(Predicate<? super T> p);
    Optional<T> findFirst();
    Optional<T> findAny();

    static <T> Builder<T> builder() {
        return new Builder<T>() {
            final ArrayList<T> items = new ArrayList<T>(); boolean built;
            public void accept(T t) { if (built) throw new IllegalStateException(); items.add(t); }
            public Stream<T> build() { if (built) throw new IllegalStateException(); built = true; return new RefPipe<T>(items.iterator()); }
        };
    }
    static <T> Stream<T> empty() { return new RefPipe<T>(Collections.<T>emptyList().iterator()); }
    static <T> Stream<T> of(T t) { return new RefPipe<T>(Collections.singletonList(t).iterator()); }
    static <T> Stream<T> ofNullable(T t) { return t == null ? Stream.<T>empty() : of(t); }
    @SafeVarargs static <T> Stream<T> of(T... values) { return new RefPipe<T>(Arrays.asList(values).iterator()); }
    static <T> Stream<T> iterate(final T seed, final UnaryOperator<T> f) {
        return new RefPipe<T>(new Iterator<T>() {
            T next = seed; boolean first = true;
            public boolean hasNext() { return true; }
            public T next() { if (first) first = false; else next = f.apply(next); return next; }
            public void remove() { throw new UnsupportedOperationException(); }
        });
    }
    static <T> Stream<T> iterate(final T seed, final Predicate<? super T> hasNext, final UnaryOperator<T> next) {
        return new RefPipe<T>(new Iterator<T>() {
            T cur = seed; boolean started, done, ready;
            public boolean hasNext() {
                if (ready) return true; if (done) return false;
                if (started) cur = next.apply(cur); else started = true;
                if (!hasNext.test(cur)) { done = true; return false; }
                ready = true; return true;
            }
            public T next() { if (!hasNext()) throw new NoSuchElementException(); ready = false; return cur; }
            public void remove() { throw new UnsupportedOperationException(); }
        });
    }
    static <T> Stream<T> generate(final Supplier<? extends T> s) {
        return new RefPipe<T>(new Iterator<T>() {
            public boolean hasNext() { return true; }
            public T next() { return s.get(); }
            public void remove() { throw new UnsupportedOperationException(); }
        });
    }
    @SuppressWarnings("unchecked")
    static <T> Stream<T> concat(Stream<? extends T> a, Stream<? extends T> b) {
        final Iterator<T> x = (Iterator<T>) a.iterator(), y = (Iterator<T>) b.iterator();
        final Stream<? extends T> ca = a, cb = b;
        return new RefPipe<T>(new Iterator<T>() {
            public boolean hasNext() { return x.hasNext() || y.hasNext(); }
            public T next() { return x.hasNext() ? x.next() : y.next(); }
            public void remove() { throw new UnsupportedOperationException(); }
        }).onClose(new Runnable() { public void run() { try { ca.close(); } finally { cb.close(); } } });
    }

    interface Builder<T> extends Consumer<T> {
        void accept(T t);
        default Builder<T> add(T t) { accept(t); return this; }
        Stream<T> build();
    }
}
