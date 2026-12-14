package lab.j8.stream;

import lab.j8.function.*;

/** java.util.stream.LongStream, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
public interface LongStream extends BaseStream<Long, LongStream> {
    LongStream filter(LongPredicate p);
    LongStream map(LongUnaryOperator f);
    <U> Stream<U> mapToObj(LongFunction<? extends U> f);
    IntStream mapToInt(LongToIntFunction f);
    DoubleStream mapToDouble(LongToDoubleFunction f);
    LongStream flatMap(LongFunction<? extends LongStream> f);
    LongStream distinct();
    LongStream sorted();
    LongStream peek(LongConsumer c);
    LongStream limit(long n);
    LongStream skip(long n);
    LongStream takeWhile(LongPredicate p);
    LongStream dropWhile(LongPredicate p);
    void forEach(LongConsumer c);
    void forEachOrdered(LongConsumer c);
    long[] toArray();
    long reduce(long identity, LongBinaryOperator op);
    lab.j8.OptionalLong reduce(LongBinaryOperator op);
    <R> R collect(Supplier<R> supplier, ObjLongConsumer<R> acc, BiConsumer<R, R> combiner);
    long sum();
    lab.j8.OptionalLong min();
    lab.j8.OptionalLong max();
    long count();
    lab.j8.OptionalDouble average();
    boolean anyMatch(LongPredicate p);
    boolean allMatch(LongPredicate p);
    boolean noneMatch(LongPredicate p);
    lab.j8.OptionalLong findFirst();
    lab.j8.OptionalLong findAny();
    DoubleStream asDoubleStream();
    Stream<Long> boxed();
    lab.j8.PrimitiveIterator.OfLong iterator();

    static LongStream empty() { return new LongPipe(java.util.Collections.<Long>emptyList().iterator()); }
    static LongStream of(long v) { return new LongPipe(java.util.Collections.singletonList((Long) v).iterator()); }
    static LongStream of(long... values) { java.util.ArrayList<Long> l = new java.util.ArrayList<Long>(values.length); for (long v : values) l.add(v); return new LongPipe(l.iterator()); }
    static LongStream range(final long from, final long to) { return rangeClosed0(from, to, false); }
    static LongStream rangeClosed(final long from, final long to) { return rangeClosed0(from, to, true); }
    static LongStream rangeClosed0(final long from, final long to, final boolean closed) {
        return new LongPipe(new java.util.Iterator<Long>() {
            long next = from; boolean done = closed ? from > to : from >= to;
            public boolean hasNext() { return !done; }
            public Long next() { if (done) throw new java.util.NoSuchElementException(); long v = next; if (closed ? v == to : v + 1 >= to) done = true; else next = v + 1; return v; }
            public void remove() { throw new UnsupportedOperationException(); }
        });
    }
    static LongStream iterate(final long seed, final LongUnaryOperator f) {
        return new LongPipe(Stream.iterate((Long) seed, new UnaryOperator<Long>() { public Long apply(Long v) { return f.applyAsLong(v); } }).iterator());
    }
    static LongStream iterate(final long seed, final LongPredicate hasNext, final LongUnaryOperator next) {
        return new LongPipe(Stream.iterate((Long) seed, new Predicate<Long>() { public boolean test(Long v) { return hasNext.test(v); } }, new UnaryOperator<Long>() { public Long apply(Long v) { return next.applyAsLong(v); } }).iterator());
    }
    static LongStream generate(final LongSupplier s) { return new LongPipe(Stream.generate(new Supplier<Long>() { public Long get() { return s.getAsLong(); } }).iterator()); }
    static LongStream concat(LongStream a, LongStream b) { return new LongPipe(Stream.concat(a.boxed(), b.boxed()).iterator()); }
}
