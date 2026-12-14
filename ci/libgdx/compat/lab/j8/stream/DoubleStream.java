package lab.j8.stream;

import lab.j8.function.*;

/** java.util.stream.DoubleStream, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
public interface DoubleStream extends BaseStream<Double, DoubleStream> {
    DoubleStream filter(DoublePredicate p);
    DoubleStream map(DoubleUnaryOperator f);
    <U> Stream<U> mapToObj(DoubleFunction<? extends U> f);
    IntStream mapToInt(DoubleToIntFunction f);
    LongStream mapToLong(DoubleToLongFunction f);
    DoubleStream flatMap(DoubleFunction<? extends DoubleStream> f);
    DoubleStream distinct();
    DoubleStream sorted();
    DoubleStream peek(DoubleConsumer c);
    DoubleStream limit(long n);
    DoubleStream skip(long n);
    DoubleStream takeWhile(DoublePredicate p);
    DoubleStream dropWhile(DoublePredicate p);
    void forEach(DoubleConsumer c);
    void forEachOrdered(DoubleConsumer c);
    double[] toArray();
    double reduce(double identity, DoubleBinaryOperator op);
    lab.j8.OptionalDouble reduce(DoubleBinaryOperator op);
    <R> R collect(Supplier<R> supplier, ObjDoubleConsumer<R> acc, BiConsumer<R, R> combiner);
    double sum();
    lab.j8.OptionalDouble min();
    lab.j8.OptionalDouble max();
    long count();
    lab.j8.OptionalDouble average();
    boolean anyMatch(DoublePredicate p);
    boolean allMatch(DoublePredicate p);
    boolean noneMatch(DoublePredicate p);
    lab.j8.OptionalDouble findFirst();
    lab.j8.OptionalDouble findAny();
    Stream<Double> boxed();
    lab.j8.PrimitiveIterator.OfDouble iterator();

    static DoubleStream empty() { return new DoublePipe(java.util.Collections.<Double>emptyList().iterator()); }
    static DoubleStream of(double v) { return new DoublePipe(java.util.Collections.singletonList((Double) v).iterator()); }
    static DoubleStream of(double... values) { java.util.ArrayList<Double> l = new java.util.ArrayList<Double>(values.length); for (double v : values) l.add(v); return new DoublePipe(l.iterator()); }
    static DoubleStream iterate(final double seed, final DoubleUnaryOperator f) {
        return new DoublePipe(Stream.iterate((Double) seed, new UnaryOperator<Double>() { public Double apply(Double v) { return f.applyAsDouble(v); } }).iterator());
    }
    static DoubleStream iterate(final double seed, final DoublePredicate hasNext, final DoubleUnaryOperator next) {
        return new DoublePipe(Stream.iterate((Double) seed, new Predicate<Double>() { public boolean test(Double v) { return hasNext.test(v); } }, new UnaryOperator<Double>() { public Double apply(Double v) { return next.applyAsDouble(v); } }).iterator());
    }
    static DoubleStream generate(final DoubleSupplier s) { return new DoublePipe(Stream.generate(new Supplier<Double>() { public Double get() { return s.getAsDouble(); } }).iterator()); }
    static DoubleStream concat(DoubleStream a, DoubleStream b) { return new DoublePipe(Stream.concat(a.boxed(), b.boxed()).iterator()); }
}
