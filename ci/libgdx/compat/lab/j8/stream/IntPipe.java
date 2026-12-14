package lab.j8.stream;

import lab.j8.function.*;

/** IntStream over a boxed pipeline (see RefPipe) */
final class IntPipe implements IntStream {
    final RefPipe<Integer> r;
    IntPipe(java.util.Iterator<Integer> it) { r = new RefPipe<Integer>(it); }
    IntPipe(java.util.Iterator<Integer> it, RefPipe.Closers c) { r = new RefPipe<Integer>(it, c); }
    private IntPipe w(Stream<Integer> s) { return new IntPipe(s.iterator(), r.closers); }
    public IntStream filter(final IntPredicate p) { return w(r.filter(new Predicate<Integer>() { public boolean test(Integer v) { return p.test(v); } })); }
    public IntStream map(final IntUnaryOperator f) { return w(r.map(new Function<Integer, Integer>() { public Integer apply(Integer v) { return f.applyAsInt(v); } })); }
    public <U> Stream<U> mapToObj(final IntFunction<? extends U> f) { return r.map(new Function<Integer, U>() { public U apply(Integer v) { return f.apply(v); } }); }
    public LongStream mapToLong(final IntToLongFunction f) { return new LongPipe(r.map(new Function<Integer, Long>() { public Long apply(Integer v) { return f.applyAsLong(v); } }).iterator(), r.closers); }
    public DoubleStream mapToDouble(final IntToDoubleFunction f) { return new DoublePipe(r.map(new Function<Integer, Double>() { public Double apply(Integer v) { return f.applyAsDouble(v); } }).iterator(), r.closers); }
    public IntStream flatMap(final IntFunction<? extends IntStream> f) { return w(r.flatMap(new Function<Integer, Stream<Integer>>() { public Stream<Integer> apply(Integer v) { IntStream s = f.apply(v); return s == null ? null : s.boxed(); } })); }
    public IntStream distinct() { return w(r.distinct()); }
    public IntStream sorted() { return w(r.sorted()); }
    public IntStream peek(final IntConsumer c) { return w(r.peek(new Consumer<Integer>() { public void accept(Integer v) { c.accept(v); } })); }
    public IntStream limit(long n) { return w(r.limit(n)); }
    public IntStream skip(long n) { return w(r.skip(n)); }
    public IntStream takeWhile(final IntPredicate p) { return w(r.takeWhile(new Predicate<Integer>() { public boolean test(Integer v) { return p.test(v); } })); }
    public IntStream dropWhile(final IntPredicate p) { return w(r.dropWhile(new Predicate<Integer>() { public boolean test(Integer v) { return p.test(v); } })); }
    public void forEach(IntConsumer c) { java.util.Iterator<Integer> it = r.take(); while (it.hasNext()) c.accept(it.next()); }
    public void forEachOrdered(IntConsumer c) { forEach(c); }
    public int[] toArray() { java.util.ArrayList<Integer> l = r.drain(); int[] a = new int[l.size()]; for (int i = 0; i < a.length; i++) a[i] = l.get(i); return a; }
    public int reduce(int identity, IntBinaryOperator op) { int x = identity; java.util.Iterator<Integer> it = r.take(); while (it.hasNext()) x = op.applyAsInt(x, it.next()); return x; }
    public lab.j8.OptionalInt reduce(IntBinaryOperator op) { java.util.Iterator<Integer> it = r.take(); if (!it.hasNext()) return lab.j8.OptionalInt.empty(); int x = it.next(); while (it.hasNext()) x = op.applyAsInt(x, it.next()); return lab.j8.OptionalInt.of(x); }
    public <R> R collect(Supplier<R> supplier, ObjIntConsumer<R> acc, BiConsumer<R, R> combiner) { R x = supplier.get(); java.util.Iterator<Integer> it = r.take(); while (it.hasNext()) acc.accept(x, it.next()); return x; }
    public int sum() { int s = 0; java.util.Iterator<Integer> it = r.take(); while (it.hasNext()) s += it.next(); return s; }
    public lab.j8.OptionalInt min() { return reduce(new IntBinaryOperator() { public int applyAsInt(int a, int b) { return Math.min(a, b); } }); }
    public lab.j8.OptionalInt max() { return reduce(new IntBinaryOperator() { public int applyAsInt(int a, int b) { return Math.max(a, b); } }); }
    public long count() { return r.count(); }
    public lab.j8.OptionalDouble average() { long n = 0; double s = 0; java.util.Iterator<Integer> it = r.take(); while (it.hasNext()) { s += it.next(); n++; } return n == 0 ? lab.j8.OptionalDouble.empty() : lab.j8.OptionalDouble.of(s / n); }
    public boolean anyMatch(final IntPredicate p) { return r.anyMatch(new Predicate<Integer>() { public boolean test(Integer v) { return p.test(v); } }); }
    public boolean allMatch(final IntPredicate p) { return r.allMatch(new Predicate<Integer>() { public boolean test(Integer v) { return p.test(v); } }); }
    public boolean noneMatch(final IntPredicate p) { return r.noneMatch(new Predicate<Integer>() { public boolean test(Integer v) { return p.test(v); } }); }
    public lab.j8.OptionalInt findFirst() { java.util.Iterator<Integer> it = r.take(); return it.hasNext() ? lab.j8.OptionalInt.of(it.next()) : lab.j8.OptionalInt.empty(); }
    public lab.j8.OptionalInt findAny() { return findFirst(); }
    public LongStream asLongStream() { return mapToLong(new IntToLongFunction() { public long applyAsLong(int v) { return v; } }); }
    public DoubleStream asDoubleStream() { return mapToDouble(new IntToDoubleFunction() { public double applyAsDouble(int v) { return v; } }); }
    public Stream<Integer> boxed() { return r; }
    public lab.j8.PrimitiveIterator.OfInt iterator() { final java.util.Iterator<Integer> it = r.take(); return new lab.j8.PrimitiveIterator.OfInt() { public boolean hasNext() { return it.hasNext(); } public int nextInt() { return it.next(); } }; }
    public lab.j8.Spliterator<Integer> spliterator() { return r.spliterator(); }
    public boolean isParallel() { return false; }
    public IntStream sequential() { return this; }
    public IntStream parallel() { return this; }
    public IntStream unordered() { return this; }
    public IntStream onClose(Runnable c) { r.onClose(c); return this; }
    public void close() { r.close(); }
}
