package lab.j8.stream;

import lab.j8.function.*;

/** java.util.stream.IntStream, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
public interface IntStream extends BaseStream<Integer, IntStream> {
    IntStream filter(IntPredicate p);
    IntStream map(IntUnaryOperator f);
    <U> Stream<U> mapToObj(IntFunction<? extends U> f);
    LongStream mapToLong(IntToLongFunction f);
    DoubleStream mapToDouble(IntToDoubleFunction f);
    IntStream flatMap(IntFunction<? extends IntStream> f);
    IntStream distinct();
    IntStream sorted();
    IntStream peek(IntConsumer c);
    IntStream limit(long n);
    IntStream skip(long n);
    IntStream takeWhile(IntPredicate p);
    IntStream dropWhile(IntPredicate p);
    void forEach(IntConsumer c);
    void forEachOrdered(IntConsumer c);
    int[] toArray();
    int reduce(int identity, IntBinaryOperator op);
    lab.j8.OptionalInt reduce(IntBinaryOperator op);
    <R> R collect(Supplier<R> supplier, ObjIntConsumer<R> acc, BiConsumer<R, R> combiner);
    int sum();
    lab.j8.OptionalInt min();
    lab.j8.OptionalInt max();
    long count();
    lab.j8.OptionalDouble average();
    boolean anyMatch(IntPredicate p);
    boolean allMatch(IntPredicate p);
    boolean noneMatch(IntPredicate p);
    lab.j8.OptionalInt findFirst();
    lab.j8.OptionalInt findAny();
    LongStream asLongStream();
    DoubleStream asDoubleStream();
    Stream<Integer> boxed();
    lab.j8.PrimitiveIterator.OfInt iterator();

    static IntStream empty() { return new IntPipe(java.util.Collections.<Integer>emptyList().iterator()); }
    static IntStream of(int v) { return new IntPipe(java.util.Collections.singletonList((Integer) v).iterator()); }
    static IntStream of(int... values) { java.util.ArrayList<Integer> l = new java.util.ArrayList<Integer>(values.length); for (int v : values) l.add(v); return new IntPipe(l.iterator()); }
    static IntStream range(final int from, final int to) { return rangeClosed0(from, to, false); }
    static IntStream rangeClosed(final int from, final int to) { return rangeClosed0(from, to, true); }
    static IntStream rangeClosed0(final int from, final int to, final boolean closed) {
        return new IntPipe(new java.util.Iterator<Integer>() {
            int next = from; boolean done = closed ? from > to : from >= to;
            public boolean hasNext() { return !done; }
            public Integer next() { if (done) throw new java.util.NoSuchElementException(); int v = next; if (closed ? v == to : v + 1 >= to) done = true; else next = v + 1; return v; }
            public void remove() { throw new UnsupportedOperationException(); }
        });
    }
    static IntStream iterate(final int seed, final IntUnaryOperator f) {
        return new IntPipe(Stream.iterate((Integer) seed, new UnaryOperator<Integer>() { public Integer apply(Integer v) { return f.applyAsInt(v); } }).iterator());
    }
    static IntStream iterate(final int seed, final IntPredicate hasNext, final IntUnaryOperator next) {
        return new IntPipe(Stream.iterate((Integer) seed, new Predicate<Integer>() { public boolean test(Integer v) { return hasNext.test(v); } }, new UnaryOperator<Integer>() { public Integer apply(Integer v) { return next.applyAsInt(v); } }).iterator());
    }
    static IntStream generate(final IntSupplier s) { return new IntPipe(Stream.generate(new Supplier<Integer>() { public Integer get() { return s.getAsInt(); } }).iterator()); }
    static IntStream concat(IntStream a, IntStream b) { return new IntPipe(Stream.concat(a.boxed(), b.boxed()).iterator()); }
}
