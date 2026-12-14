package lab.j8.stream;

import lab.j8.function.*;

/** LongStream over a boxed pipeline (see RefPipe) */
final class LongPipe implements LongStream {
    final RefPipe<Long> r;
    LongPipe(java.util.Iterator<Long> it) { r = new RefPipe<Long>(it); }
    LongPipe(java.util.Iterator<Long> it, RefPipe.Closers c) { r = new RefPipe<Long>(it, c); }
    private LongPipe w(Stream<Long> s) { return new LongPipe(s.iterator(), r.closers); }
    public LongStream filter(final LongPredicate p) { return w(r.filter(new Predicate<Long>() { public boolean test(Long v) { return p.test(v); } })); }
    public LongStream map(final LongUnaryOperator f) { return w(r.map(new Function<Long, Long>() { public Long apply(Long v) { return f.applyAsLong(v); } })); }
    public <U> Stream<U> mapToObj(final LongFunction<? extends U> f) { return r.map(new Function<Long, U>() { public U apply(Long v) { return f.apply(v); } }); }
    public IntStream mapToInt(final LongToIntFunction f) { return new IntPipe(r.map(new Function<Long, Integer>() { public Integer apply(Long v) { return f.applyAsInt(v); } }).iterator(), r.closers); }
    public DoubleStream mapToDouble(final LongToDoubleFunction f) { return new DoublePipe(r.map(new Function<Long, Double>() { public Double apply(Long v) { return f.applyAsDouble(v); } }).iterator(), r.closers); }
    public LongStream flatMap(final LongFunction<? extends LongStream> f) { return w(r.flatMap(new Function<Long, Stream<Long>>() { public Stream<Long> apply(Long v) { LongStream s = f.apply(v); return s == null ? null : s.boxed(); } })); }
    public LongStream distinct() { return w(r.distinct()); }
    public LongStream sorted() { return w(r.sorted()); }
    public LongStream peek(final LongConsumer c) { return w(r.peek(new Consumer<Long>() { public void accept(Long v) { c.accept(v); } })); }
    public LongStream limit(long n) { return w(r.limit(n)); }
    public LongStream skip(long n) { return w(r.skip(n)); }
    public LongStream takeWhile(final LongPredicate p) { return w(r.takeWhile(new Predicate<Long>() { public boolean test(Long v) { return p.test(v); } })); }
    public LongStream dropWhile(final LongPredicate p) { return w(r.dropWhile(new Predicate<Long>() { public boolean test(Long v) { return p.test(v); } })); }
    public void forEach(LongConsumer c) { java.util.Iterator<Long> it = r.take(); while (it.hasNext()) c.accept(it.next()); }
    public void forEachOrdered(LongConsumer c) { forEach(c); }
    public long[] toArray() { java.util.ArrayList<Long> l = r.drain(); long[] a = new long[l.size()]; for (int i = 0; i < a.length; i++) a[i] = l.get(i); return a; }
    public long reduce(long identity, LongBinaryOperator op) { long x = identity; java.util.Iterator<Long> it = r.take(); while (it.hasNext()) x = op.applyAsLong(x, it.next()); return x; }
    public lab.j8.OptionalLong reduce(LongBinaryOperator op) { java.util.Iterator<Long> it = r.take(); if (!it.hasNext()) return lab.j8.OptionalLong.empty(); long x = it.next(); while (it.hasNext()) x = op.applyAsLong(x, it.next()); return lab.j8.OptionalLong.of(x); }
    public <R> R collect(Supplier<R> supplier, ObjLongConsumer<R> acc, BiConsumer<R, R> combiner) { R x = supplier.get(); java.util.Iterator<Long> it = r.take(); while (it.hasNext()) acc.accept(x, it.next()); return x; }
    public long sum() { long s = 0; java.util.Iterator<Long> it = r.take(); while (it.hasNext()) s += it.next(); return s; }
    public lab.j8.OptionalLong min() { return reduce(new LongBinaryOperator() { public long applyAsLong(long a, long b) { return Math.min(a, b); } }); }
    public lab.j8.OptionalLong max() { return reduce(new LongBinaryOperator() { public long applyAsLong(long a, long b) { return Math.max(a, b); } }); }
    public long count() { return r.count(); }
    public lab.j8.OptionalDouble average() { long n = 0; double s = 0; java.util.Iterator<Long> it = r.take(); while (it.hasNext()) { s += it.next(); n++; } return n == 0 ? lab.j8.OptionalDouble.empty() : lab.j8.OptionalDouble.of(s / n); }
    public boolean anyMatch(final LongPredicate p) { return r.anyMatch(new Predicate<Long>() { public boolean test(Long v) { return p.test(v); } }); }
    public boolean allMatch(final LongPredicate p) { return r.allMatch(new Predicate<Long>() { public boolean test(Long v) { return p.test(v); } }); }
    public boolean noneMatch(final LongPredicate p) { return r.noneMatch(new Predicate<Long>() { public boolean test(Long v) { return p.test(v); } }); }
    public lab.j8.OptionalLong findFirst() { java.util.Iterator<Long> it = r.take(); return it.hasNext() ? lab.j8.OptionalLong.of(it.next()) : lab.j8.OptionalLong.empty(); }
    public lab.j8.OptionalLong findAny() { return findFirst(); }
    public DoubleStream asDoubleStream() { return mapToDouble(new LongToDoubleFunction() { public double applyAsDouble(long v) { return v; } }); }
    public Stream<Long> boxed() { return r; }
    public lab.j8.PrimitiveIterator.OfLong iterator() { final java.util.Iterator<Long> it = r.take(); return new lab.j8.PrimitiveIterator.OfLong() { public boolean hasNext() { return it.hasNext(); } public long nextLong() { return it.next(); } }; }
    public lab.j8.Spliterator<Long> spliterator() { return r.spliterator(); }
    public boolean isParallel() { return false; }
    public LongStream sequential() { return this; }
    public LongStream parallel() { return this; }
    public LongStream unordered() { return this; }
    public LongStream onClose(Runnable c) { r.onClose(c); return this; }
    public void close() { r.close(); }
}
