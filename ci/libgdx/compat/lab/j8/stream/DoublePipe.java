package lab.j8.stream;

import lab.j8.function.*;

/** DoubleStream over a boxed pipeline (see RefPipe) */
final class DoublePipe implements DoubleStream {
    final RefPipe<Double> r;
    DoublePipe(java.util.Iterator<Double> it) { r = new RefPipe<Double>(it); }
    DoublePipe(java.util.Iterator<Double> it, RefPipe.Closers c) { r = new RefPipe<Double>(it, c); }
    private DoublePipe w(Stream<Double> s) { return new DoublePipe(s.iterator(), r.closers); }
    public DoubleStream filter(final DoublePredicate p) { return w(r.filter(new Predicate<Double>() { public boolean test(Double v) { return p.test(v); } })); }
    public DoubleStream map(final DoubleUnaryOperator f) { return w(r.map(new Function<Double, Double>() { public Double apply(Double v) { return f.applyAsDouble(v); } })); }
    public <U> Stream<U> mapToObj(final DoubleFunction<? extends U> f) { return r.map(new Function<Double, U>() { public U apply(Double v) { return f.apply(v); } }); }
    public IntStream mapToInt(final DoubleToIntFunction f) { return new IntPipe(r.map(new Function<Double, Integer>() { public Integer apply(Double v) { return f.applyAsInt(v); } }).iterator(), r.closers); }
    public LongStream mapToLong(final DoubleToLongFunction f) { return new LongPipe(r.map(new Function<Double, Long>() { public Long apply(Double v) { return f.applyAsLong(v); } }).iterator(), r.closers); }
    public DoubleStream flatMap(final DoubleFunction<? extends DoubleStream> f) { return w(r.flatMap(new Function<Double, Stream<Double>>() { public Stream<Double> apply(Double v) { DoubleStream s = f.apply(v); return s == null ? null : s.boxed(); } })); }
    public DoubleStream distinct() { return w(r.distinct()); }
    public DoubleStream sorted() { return w(r.sorted()); }
    public DoubleStream peek(final DoubleConsumer c) { return w(r.peek(new Consumer<Double>() { public void accept(Double v) { c.accept(v); } })); }
    public DoubleStream limit(long n) { return w(r.limit(n)); }
    public DoubleStream skip(long n) { return w(r.skip(n)); }
    public DoubleStream takeWhile(final DoublePredicate p) { return w(r.takeWhile(new Predicate<Double>() { public boolean test(Double v) { return p.test(v); } })); }
    public DoubleStream dropWhile(final DoublePredicate p) { return w(r.dropWhile(new Predicate<Double>() { public boolean test(Double v) { return p.test(v); } })); }
    public void forEach(DoubleConsumer c) { java.util.Iterator<Double> it = r.take(); while (it.hasNext()) c.accept(it.next()); }
    public void forEachOrdered(DoubleConsumer c) { forEach(c); }
    public double[] toArray() { java.util.ArrayList<Double> l = r.drain(); double[] a = new double[l.size()]; for (int i = 0; i < a.length; i++) a[i] = l.get(i); return a; }
    public double reduce(double identity, DoubleBinaryOperator op) { double x = identity; java.util.Iterator<Double> it = r.take(); while (it.hasNext()) x = op.applyAsDouble(x, it.next()); return x; }
    public lab.j8.OptionalDouble reduce(DoubleBinaryOperator op) { java.util.Iterator<Double> it = r.take(); if (!it.hasNext()) return lab.j8.OptionalDouble.empty(); double x = it.next(); while (it.hasNext()) x = op.applyAsDouble(x, it.next()); return lab.j8.OptionalDouble.of(x); }
    public <R> R collect(Supplier<R> supplier, ObjDoubleConsumer<R> acc, BiConsumer<R, R> combiner) { R x = supplier.get(); java.util.Iterator<Double> it = r.take(); while (it.hasNext()) acc.accept(x, it.next()); return x; }
    public double sum() { double s = 0; java.util.Iterator<Double> it = r.take(); while (it.hasNext()) s += it.next(); return s; }
    public lab.j8.OptionalDouble min() { return reduce(new DoubleBinaryOperator() { public double applyAsDouble(double a, double b) { return Math.min(a, b); } }); }
    public lab.j8.OptionalDouble max() { return reduce(new DoubleBinaryOperator() { public double applyAsDouble(double a, double b) { return Math.max(a, b); } }); }
    public long count() { return r.count(); }
    public lab.j8.OptionalDouble average() { long n = 0; double s = 0; java.util.Iterator<Double> it = r.take(); while (it.hasNext()) { s += it.next(); n++; } return n == 0 ? lab.j8.OptionalDouble.empty() : lab.j8.OptionalDouble.of(s / n); }
    public boolean anyMatch(final DoublePredicate p) { return r.anyMatch(new Predicate<Double>() { public boolean test(Double v) { return p.test(v); } }); }
    public boolean allMatch(final DoublePredicate p) { return r.allMatch(new Predicate<Double>() { public boolean test(Double v) { return p.test(v); } }); }
    public boolean noneMatch(final DoublePredicate p) { return r.noneMatch(new Predicate<Double>() { public boolean test(Double v) { return p.test(v); } }); }
    public lab.j8.OptionalDouble findFirst() { java.util.Iterator<Double> it = r.take(); return it.hasNext() ? lab.j8.OptionalDouble.of(it.next()) : lab.j8.OptionalDouble.empty(); }
    public lab.j8.OptionalDouble findAny() { return findFirst(); }
    public Stream<Double> boxed() { return r; }
    public lab.j8.PrimitiveIterator.OfDouble iterator() { final java.util.Iterator<Double> it = r.take(); return new lab.j8.PrimitiveIterator.OfDouble() { public boolean hasNext() { return it.hasNext(); } public double nextDouble() { return it.next(); } }; }
    public lab.j8.Spliterator<Double> spliterator() { return r.spliterator(); }
    public boolean isParallel() { return false; }
    public DoubleStream sequential() { return this; }
    public DoubleStream parallel() { return this; }
    public DoubleStream unordered() { return this; }
    public DoubleStream onClose(Runnable c) { r.onClose(c); return this; }
    public void close() { r.close(); }
}
