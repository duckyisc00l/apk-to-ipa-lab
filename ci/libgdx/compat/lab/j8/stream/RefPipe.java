package lab.j8.stream;

import java.util.*;
import lab.j8.Optional;
import lab.j8.Spliterator;
import lab.j8.Spliterators;
import lab.j8.function.*;

/** The runtime's one Stream: a pull pipeline over an iterator, each stage pulling from the one before. */
final class RefPipe<T> implements Stream<T> {
    final Iterator<T> src;
    final Closers closers;
    private boolean used;

    RefPipe(Iterator<T> src) { this(src, new Closers()); }
    RefPipe(Iterator<T> src, Closers closers) { this.src = src; this.closers = closers; }

    /** the iterator, once: a stream is used up by its first operation */
    Iterator<T> take() { if (used) throw new IllegalStateException("stream has already been operated upon or closed"); used = true; return src; }
    private <R> RefPipe<R> next(Iterator<R> it) { return new RefPipe<R>(it, closers); }

    /** an iterator that works out its next item on demand */
    abstract static class Gen<E> implements Iterator<E> {
        private boolean ready, done; private E item;
        /** sets the next item with emit and returns true, or returns false at the end */
        abstract boolean step();
        final void emit(E e) { item = e; }
        public final boolean hasNext() { if (ready) return true; if (done) return false; if (step()) { ready = true; return true; } done = true; return false; }
        public final E next() { if (!hasNext()) throw new NoSuchElementException(); ready = false; E e = item; item = null; return e; }
        public final void remove() { throw new UnsupportedOperationException(); }
    }
    static final class Closers {
        final ArrayList<Runnable> list = new ArrayList<Runnable>(); boolean closed;
        void close() {
            if (closed) return; closed = true; RuntimeException first = null;
            for (Runnable r : list) try { r.run(); } catch (RuntimeException e) { if (first == null) first = e; }
            if (first != null) throw first;
        }
    }

    public Stream<T> filter(final Predicate<? super T> p) {
        if (p == null) throw new NullPointerException(); final Iterator<T> it = take();
        return next(new Gen<T>() { boolean step() { while (it.hasNext()) { T t = it.next(); if (p.test(t)) { emit(t); return true; } } return false; } });
    }
    public <R> Stream<R> map(final Function<? super T, ? extends R> f) {
        if (f == null) throw new NullPointerException(); final Iterator<T> it = take();
        return next(new Iterator<R>() {
            public boolean hasNext() { return it.hasNext(); }
            public R next() { return f.apply(it.next()); }
            public void remove() { throw new UnsupportedOperationException(); }
        });
    }
    public IntStream mapToInt(final ToIntFunction<? super T> f) { return new IntPipe(map(new Function<T, Integer>() { public Integer apply(T t) { return f.applyAsInt(t); } }).iterator(), closers); }
    public LongStream mapToLong(final ToLongFunction<? super T> f) { return new LongPipe(map(new Function<T, Long>() { public Long apply(T t) { return f.applyAsLong(t); } }).iterator(), closers); }
    public DoubleStream mapToDouble(final ToDoubleFunction<? super T> f) { return new DoublePipe(map(new Function<T, Double>() { public Double apply(T t) { return f.applyAsDouble(t); } }).iterator(), closers); }
    public <R> Stream<R> flatMap(final Function<? super T, ? extends Stream<? extends R>> f) {
        if (f == null) throw new NullPointerException(); final Iterator<T> it = take();
        return next(new Gen<R>() {
            Iterator<? extends R> cur; Stream<? extends R> curStream;
            boolean step() {
                while (true) {
                    if (cur != null && cur.hasNext()) { emit(cur.next()); return true; }
                    if (curStream != null) { curStream.close(); curStream = null; cur = null; }
                    if (!it.hasNext()) return false;
                    curStream = f.apply(it.next()); cur = curStream == null ? null : curStream.iterator();
                }
            }
        });
    }
    @SuppressWarnings("unchecked") public IntStream flatMapToInt(final Function<? super T, ? extends IntStream> f) { return new IntPipe(flatMap(new Function<T, Stream<Integer>>() { public Stream<Integer> apply(T t) { IntStream s = f.apply(t); return s == null ? null : s.boxed(); } }).iterator(), closers); }
    @SuppressWarnings("unchecked") public LongStream flatMapToLong(final Function<? super T, ? extends LongStream> f) { return new LongPipe(flatMap(new Function<T, Stream<Long>>() { public Stream<Long> apply(T t) { LongStream s = f.apply(t); return s == null ? null : s.boxed(); } }).iterator(), closers); }
    @SuppressWarnings("unchecked") public DoubleStream flatMapToDouble(final Function<? super T, ? extends DoubleStream> f) { return new DoublePipe(flatMap(new Function<T, Stream<Double>>() { public Stream<Double> apply(T t) { DoubleStream s = f.apply(t); return s == null ? null : s.boxed(); } }).iterator(), closers); }
    public <R> Stream<R> mapMulti(final BiConsumer<? super T, ? super Consumer<R>> mapper) {
        return flatMap(new Function<T, Stream<R>>() { public Stream<R> apply(T t) { final ArrayList<R> out = new ArrayList<R>(); mapper.accept(t, new Consumer<R>() { public void accept(R r) { out.add(r); } }); return new RefPipe<R>(out.iterator()); } });
    }
    public Stream<T> distinct() {
        final Iterator<T> it = take(); final HashSet<Object> seen = new HashSet<Object>();
        return next(new Gen<T>() { boolean step() { while (it.hasNext()) { T t = it.next(); if (seen.add(t)) { emit(t); return true; } } return false; } });
    }
    @SuppressWarnings("unchecked") public Stream<T> sorted() { return sorted((Comparator<? super T>) null); }
    public Stream<T> sorted(final Comparator<? super T> c) {
        final Iterator<T> it = take();
        return next(new Gen<T>() {
            Iterator<T> sortedIt;
            boolean step() {
                if (sortedIt == null) { ArrayList<T> all = new ArrayList<T>(); while (it.hasNext()) all.add(it.next()); Collections.sort(all, c); sortedIt = all.iterator(); }
                if (!sortedIt.hasNext()) return false; emit(sortedIt.next()); return true;
            }
        });
    }
    public Stream<T> peek(final Consumer<? super T> c) {
        final Iterator<T> it = take();
        return next(new Gen<T>() { boolean step() { if (!it.hasNext()) return false; T t = it.next(); c.accept(t); emit(t); return true; } });
    }
    public Stream<T> limit(final long n) {
        if (n < 0) throw new IllegalArgumentException(Long.toString(n)); final Iterator<T> it = take();
        return next(new Gen<T>() { long left = n; boolean step() { if (left <= 0 || !it.hasNext()) return false; left--; emit(it.next()); return true; } });
    }
    public Stream<T> skip(final long n) {
        if (n < 0) throw new IllegalArgumentException(Long.toString(n)); final Iterator<T> it = take();
        return next(new Gen<T>() { long left = n; boolean step() { while (left > 0 && it.hasNext()) { it.next(); left--; } if (!it.hasNext()) return false; emit(it.next()); return true; } });
    }
    public Stream<T> takeWhile(final Predicate<? super T> p) {
        final Iterator<T> it = take();
        return next(new Gen<T>() { boolean stop; boolean step() { if (stop || !it.hasNext()) return false; T t = it.next(); if (!p.test(t)) { stop = true; return false; } emit(t); return true; } });
    }
    public Stream<T> dropWhile(final Predicate<? super T> p) {
        final Iterator<T> it = take();
        return next(new Gen<T>() { boolean dropping = true; boolean step() { while (it.hasNext()) { T t = it.next(); if (dropping && p.test(t)) continue; dropping = false; emit(t); return true; } return false; } });
    }
    public void forEach(Consumer<? super T> c) { Iterator<T> it = take(); while (it.hasNext()) c.accept(it.next()); }
    public void forEachOrdered(Consumer<? super T> c) { forEach(c); }
    ArrayList<T> drain() { Iterator<T> it = take(); ArrayList<T> l = new ArrayList<T>(); while (it.hasNext()) l.add(it.next()); return l; }
    public Object[] toArray() { return drain().toArray(); }
    public <A> A[] toArray(IntFunction<A[]> gen) { ArrayList<T> l = drain(); A[] a = gen.apply(l.size()); return l.toArray(a); }
    public T reduce(T identity, BinaryOperator<T> acc) { T r = identity; Iterator<T> it = take(); while (it.hasNext()) r = acc.apply(r, it.next()); return r; }
    public Optional<T> reduce(BinaryOperator<T> acc) {
        Iterator<T> it = take(); if (!it.hasNext()) return Optional.empty();
        T r = it.next(); while (it.hasNext()) r = acc.apply(r, it.next()); return Optional.of(r);
    }
    public <U> U reduce(U identity, BiFunction<U, ? super T, U> acc, BinaryOperator<U> combiner) { U r = identity; Iterator<T> it = take(); while (it.hasNext()) r = acc.apply(r, it.next()); return r; }
    public <R> R collect(Supplier<R> supplier, BiConsumer<R, ? super T> acc, BiConsumer<R, R> combiner) { R r = supplier.get(); Iterator<T> it = take(); while (it.hasNext()) acc.accept(r, it.next()); return r; }
    @SuppressWarnings("unchecked")
    public <R, A> R collect(Collector<? super T, A, R> c) {
        A a = c.supplier().get(); BiConsumer<A, ? super T> acc = c.accumulator(); Iterator<T> it = take();
        while (it.hasNext()) acc.accept(a, it.next());
        return c.characteristics().contains(Collector.Characteristics.IDENTITY_FINISH) ? (R) a : c.finisher().apply(a);
    }
    public List<T> toList() { return Collections.unmodifiableList(drain()); }
    public Optional<T> min(final Comparator<? super T> c) { return reduce(new BinaryOperator<T>() { public T apply(T a, T b) { return c.compare(a, b) <= 0 ? a : b; } }); }
    public Optional<T> max(final Comparator<? super T> c) { return reduce(new BinaryOperator<T>() { public T apply(T a, T b) { return c.compare(a, b) >= 0 ? a : b; } }); }
    public long count() { long n = 0; Iterator<T> it = take(); while (it.hasNext()) { it.next(); n++; } return n; }
    public boolean anyMatch(Predicate<? super T> p) { Iterator<T> it = take(); while (it.hasNext()) if (p.test(it.next())) return true; return false; }
    public boolean allMatch(Predicate<? super T> p) { Iterator<T> it = take(); while (it.hasNext()) if (!p.test(it.next())) return false; return true; }
    public boolean noneMatch(Predicate<? super T> p) { return !anyMatch(p); }
    public Optional<T> findFirst() { Iterator<T> it = take(); return it.hasNext() ? Optional.of(it.next()) : Optional.<T>empty(); }
    public Optional<T> findAny() { return findFirst(); }

    public Iterator<T> iterator() { return take(); }
    public Spliterator<T> spliterator() { return Spliterators.spliteratorUnknownSize(take(), Spliterator.ORDERED); }
    public boolean isParallel() { return false; }
    public Stream<T> sequential() { return this; }
    public Stream<T> parallel() { return this; }
    public Stream<T> unordered() { return this; }
    public Stream<T> onClose(Runnable r) { if (r == null) throw new NullPointerException(); closers.list.add(r); return this; }
    public void close() { closers.close(); }
}
