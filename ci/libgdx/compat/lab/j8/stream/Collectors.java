package lab.j8.stream;

import java.util.*;
import lab.j8.Optional;
import lab.j8.function.*;

/** java.util.stream.Collectors, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
public final class Collectors {
    private Collectors() {}

    static final Set<Collector.Characteristics> ID = Collections.unmodifiableSet(EnumSet.of(Collector.Characteristics.IDENTITY_FINISH));
    static final Set<Collector.Characteristics> NONE = Collections.unmodifiableSet(EnumSet.noneOf(Collector.Characteristics.class));

    static final class Impl<T, A, R> implements Collector<T, A, R> {
        final Supplier<A> s; final BiConsumer<A, T> a; final BinaryOperator<A> c; final Function<A, R> f; final Set<Characteristics> ch;
        Impl(Supplier<A> s, BiConsumer<A, T> a, BinaryOperator<A> c, Function<A, R> f, Set<Characteristics> ch) { this.s = s; this.a = a; this.c = c; this.f = f; this.ch = ch; }
        public Supplier<A> supplier() { return s; }
        public BiConsumer<A, T> accumulator() { return a; }
        public BinaryOperator<A> combiner() { return c; }
        public Function<A, R> finisher() { return f; }
        public Set<Characteristics> characteristics() { return ch; }
    }
    @SuppressWarnings("unchecked") static <I, R> Function<I, R> castingIdentity() { return new Function<I, R>() { public R apply(I i) { return (R) i; } }; }
    /** runs a collector's finisher, or casts when it has none */
    @SuppressWarnings("unchecked") static <A, R> R finish(Collector<?, A, R> c, A a) { return c.characteristics().contains(Collector.Characteristics.IDENTITY_FINISH) ? (R) a : c.finisher().apply(a); }
    private static <T, C extends Collection<T>> BinaryOperator<C> addAll() { return new BinaryOperator<C>() { public C apply(C x, C y) { x.addAll(y); return x; } }; }
    /** a one-slot box, as the JDK's own collectors use */
    static final class Box<V> { V v; boolean set; }

    public static <T, C extends Collection<T>> Collector<T, ?, C> toCollection(Supplier<C> f) {
        return new Impl<T, C, C>(f, new BiConsumer<C, T>() { public void accept(C c, T t) { c.add(t); } }, Collectors.<T, C>addAll(), Collectors.<C, C>castingIdentity(), ID);
    }
    public static <T> Collector<T, ?, List<T>> toList() { return toCollection(new Supplier<List<T>>() { public List<T> get() { return new ArrayList<T>(); } }); }
    public static <T> Collector<T, ?, Set<T>> toSet() { return toCollection(new Supplier<Set<T>>() { public Set<T> get() { return new HashSet<T>(); } }); }
    public static <T> Collector<T, ?, List<T>> toUnmodifiableList() { return collectingAndThen(Collectors.<T>toList(), new Function<List<T>, List<T>>() { public List<T> apply(List<T> l) { for (T t : l) if (t == null) throw new NullPointerException(); return Collections.unmodifiableList(l); } }); }
    public static <T> Collector<T, ?, Set<T>> toUnmodifiableSet() { return collectingAndThen(Collectors.<T>toSet(), new Function<Set<T>, Set<T>>() { public Set<T> apply(Set<T> s) { for (T t : s) if (t == null) throw new NullPointerException(); return Collections.unmodifiableSet(s); } }); }

    public static Collector<CharSequence, ?, String> joining() { return joining("", "", ""); }
    public static Collector<CharSequence, ?, String> joining(CharSequence d) { return joining(d, "", ""); }
    public static Collector<CharSequence, ?, String> joining(final CharSequence d, final CharSequence prefix, final CharSequence suffix) {
        return new Impl<CharSequence, lab.j8.StringJoiner, String>(
            new Supplier<lab.j8.StringJoiner>() { public lab.j8.StringJoiner get() { return new lab.j8.StringJoiner(d, prefix, suffix); } },
            new BiConsumer<lab.j8.StringJoiner, CharSequence>() { public void accept(lab.j8.StringJoiner j, CharSequence s) { j.add(s); } },
            new BinaryOperator<lab.j8.StringJoiner>() { public lab.j8.StringJoiner apply(lab.j8.StringJoiner a, lab.j8.StringJoiner b) { return a.merge(b); } },
            new Function<lab.j8.StringJoiner, String>() { public String apply(lab.j8.StringJoiner j) { return j.toString(); } }, NONE);
    }

    public static <T, U, A, R> Collector<T, ?, R> mapping(final Function<? super T, ? extends U> m, final Collector<? super U, A, R> down) {
        final BiConsumer<A, ? super U> acc = down.accumulator();
        return new Impl<T, A, R>(down.supplier(), new BiConsumer<A, T>() { @SuppressWarnings("unchecked") public void accept(A a, T t) { ((BiConsumer<A, U>) acc).accept(a, m.apply(t)); } }, down.combiner(), down.finisher(), down.characteristics());
    }
    public static <T, U, A, R> Collector<T, ?, R> flatMapping(final Function<? super T, ? extends Stream<? extends U>> m, final Collector<? super U, A, R> down) {
        final BiConsumer<A, ? super U> acc = down.accumulator();
        return new Impl<T, A, R>(down.supplier(), new BiConsumer<A, T>() {
            @SuppressWarnings("unchecked") public void accept(A a, T t) { Stream<? extends U> s = m.apply(t); if (s == null) return; try { Iterator<? extends U> it = s.iterator(); while (it.hasNext()) ((BiConsumer<A, U>) acc).accept(a, it.next()); } finally { s.close(); } }
        }, down.combiner(), down.finisher(), down.characteristics());
    }
    public static <T, A, R> Collector<T, ?, R> filtering(final Predicate<? super T> p, final Collector<? super T, A, R> down) {
        final BiConsumer<A, ? super T> acc = down.accumulator();
        return new Impl<T, A, R>(down.supplier(), new BiConsumer<A, T>() { @SuppressWarnings("unchecked") public void accept(A a, T t) { if (p.test(t)) ((BiConsumer<A, T>) acc).accept(a, t); } }, down.combiner(), down.finisher(), down.characteristics());
    }
    public static <T, A, R, RR> Collector<T, A, RR> collectingAndThen(final Collector<T, A, R> down, final Function<R, RR> then) {
        Set<Collector.Characteristics> ch = down.characteristics();
        if (ch.contains(Collector.Characteristics.IDENTITY_FINISH)) { EnumSet<Collector.Characteristics> e = EnumSet.noneOf(Collector.Characteristics.class); e.addAll(ch); e.remove(Collector.Characteristics.IDENTITY_FINISH); ch = Collections.unmodifiableSet(e); }
        return new Impl<T, A, RR>(down.supplier(), down.accumulator(), down.combiner(), new Function<A, RR>() { public RR apply(A a) { return then.apply(finish(down, a)); } }, ch);
    }
    public static <T> Collector<T, ?, Long> counting() { return summingLong(new ToLongFunction<T>() { public long applyAsLong(T t) { return 1L; } }); }
    public static <T> Collector<T, ?, Optional<T>> minBy(final Comparator<? super T> c) { return reducing(BinaryOperator.<T>minBy(c)); }
    public static <T> Collector<T, ?, Optional<T>> maxBy(final Comparator<? super T> c) { return reducing(BinaryOperator.<T>maxBy(c)); }

    public static <T> Collector<T, ?, Integer> summingInt(final ToIntFunction<? super T> f) {
        return new Impl<T, int[], Integer>(new Supplier<int[]>() { public int[] get() { return new int[1]; } }, new BiConsumer<int[], T>() { public void accept(int[] a, T t) { a[0] += f.applyAsInt(t); } },
            new BinaryOperator<int[]>() { public int[] apply(int[] a, int[] b) { a[0] += b[0]; return a; } }, new Function<int[], Integer>() { public Integer apply(int[] a) { return a[0]; } }, NONE);
    }
    public static <T> Collector<T, ?, Long> summingLong(final ToLongFunction<? super T> f) {
        return new Impl<T, long[], Long>(new Supplier<long[]>() { public long[] get() { return new long[1]; } }, new BiConsumer<long[], T>() { public void accept(long[] a, T t) { a[0] += f.applyAsLong(t); } },
            new BinaryOperator<long[]>() { public long[] apply(long[] a, long[] b) { a[0] += b[0]; return a; } }, new Function<long[], Long>() { public Long apply(long[] a) { return a[0]; } }, NONE);
    }
    public static <T> Collector<T, ?, Double> summingDouble(final ToDoubleFunction<? super T> f) {
        return new Impl<T, double[], Double>(new Supplier<double[]>() { public double[] get() { return new double[1]; } }, new BiConsumer<double[], T>() { public void accept(double[] a, T t) { a[0] += f.applyAsDouble(t); } },
            new BinaryOperator<double[]>() { public double[] apply(double[] a, double[] b) { a[0] += b[0]; return a; } }, new Function<double[], Double>() { public Double apply(double[] a) { return a[0]; } }, NONE);
    }
    public static <T> Collector<T, ?, Double> averagingInt(final ToIntFunction<? super T> f) { return averagingDouble(new ToDoubleFunction<T>() { public double applyAsDouble(T t) { return f.applyAsInt(t); } }); }
    public static <T> Collector<T, ?, Double> averagingLong(final ToLongFunction<? super T> f) { return averagingDouble(new ToDoubleFunction<T>() { public double applyAsDouble(T t) { return f.applyAsLong(t); } }); }
    public static <T> Collector<T, ?, Double> averagingDouble(final ToDoubleFunction<? super T> f) {
        return new Impl<T, double[], Double>(new Supplier<double[]>() { public double[] get() { return new double[2]; } }, new BiConsumer<double[], T>() { public void accept(double[] a, T t) { a[0] += f.applyAsDouble(t); a[1]++; } },
            new BinaryOperator<double[]>() { public double[] apply(double[] a, double[] b) { a[0] += b[0]; a[1] += b[1]; return a; } }, new Function<double[], Double>() { public Double apply(double[] a) { return a[1] == 0 ? 0.0 : a[0] / a[1]; } }, NONE);
    }

    public static <T> Collector<T, ?, T> reducing(final T identity, final BinaryOperator<T> op) {
        return new Impl<T, Box<T>, T>(new Supplier<Box<T>>() { public Box<T> get() { Box<T> b = new Box<T>(); b.v = identity; return b; } },
            new BiConsumer<Box<T>, T>() { public void accept(Box<T> b, T t) { b.v = op.apply(b.v, t); } },
            new BinaryOperator<Box<T>>() { public Box<T> apply(Box<T> a, Box<T> b) { a.v = op.apply(a.v, b.v); return a; } },
            new Function<Box<T>, T>() { public T apply(Box<T> b) { return b.v; } }, NONE);
    }
    public static <T> Collector<T, ?, Optional<T>> reducing(final BinaryOperator<T> op) {
        return new Impl<T, Box<T>, Optional<T>>(new Supplier<Box<T>>() { public Box<T> get() { return new Box<T>(); } },
            new BiConsumer<Box<T>, T>() { public void accept(Box<T> b, T t) { if (b.set) b.v = op.apply(b.v, t); else { b.v = t; b.set = true; } } },
            new BinaryOperator<Box<T>>() { public Box<T> apply(Box<T> a, Box<T> b) { if (b.set) { if (a.set) a.v = op.apply(a.v, b.v); else { a.v = b.v; a.set = true; } } return a; } },
            new Function<Box<T>, Optional<T>>() { public Optional<T> apply(Box<T> b) { return b.set ? Optional.ofNullable(b.v) : Optional.<T>empty(); } }, NONE);
    }
    public static <T, U> Collector<T, ?, U> reducing(final U identity, final Function<? super T, ? extends U> m, final BinaryOperator<U> op) {
        return mapping(m, reducing(identity, op));
    }

    public static <T, K> Collector<T, ?, Map<K, List<T>>> groupingBy(Function<? super T, ? extends K> f) { return groupingBy(f, Collectors.<T>toList()); }
    public static <T, K, A, D> Collector<T, ?, Map<K, D>> groupingBy(Function<? super T, ? extends K> f, Collector<? super T, A, D> down) {
        return groupingBy(f, new Supplier<Map<K, D>>() { public Map<K, D> get() { return new HashMap<K, D>(); } }, down);
    }
    public static <T, K, A, D> Collector<T, ?, Map<K, D>> groupingByConcurrent(Function<? super T, ? extends K> f, Collector<? super T, A, D> down) {
        return groupingBy(f, new Supplier<Map<K, D>>() { public Map<K, D> get() { return new java.util.concurrent.ConcurrentHashMap<K, D>(); } }, down);
    }
    public static <T, K> Collector<T, ?, Map<K, List<T>>> groupingByConcurrent(Function<? super T, ? extends K> f) { return groupingByConcurrent(f, Collectors.<T>toList()); }
    @SuppressWarnings("unchecked")
    public static <T, K, D, A, M extends Map<K, D>> Collector<T, ?, M> groupingBy(final Function<? super T, ? extends K> f, final Supplier<M> mapFactory, final Collector<? super T, A, D> down) {
        final Supplier<A> ds = down.supplier(); final BiConsumer<A, ? super T> da = down.accumulator();
        return new Impl<T, Map<K, A>, M>((Supplier<Map<K, A>>) (Supplier<?>) mapFactory,
            new BiConsumer<Map<K, A>, T>() {
                public void accept(Map<K, A> m, T t) {
                    K k = f.apply(t); if (k == null) throw new NullPointerException("element cannot be mapped to a null key");
                    A a = m.get(k); if (a == null) { a = ds.get(); m.put(k, a); }
                    ((BiConsumer<A, T>) da).accept(a, t);
                }
            },
            new BinaryOperator<Map<K, A>>() { public Map<K, A> apply(Map<K, A> x, Map<K, A> y) { for (Map.Entry<K, A> e : y.entrySet()) { A a = x.get(e.getKey()); x.put(e.getKey(), a == null ? e.getValue() : down.combiner().apply(a, e.getValue())); } return x; } },
            new Function<Map<K, A>, M>() {
                public M apply(Map<K, A> m) {
                    if (down.characteristics().contains(Collector.Characteristics.IDENTITY_FINISH)) return (M) m;
                    for (Map.Entry<K, A> e : m.entrySet()) ((Map.Entry<K, Object>) (Map.Entry<K, ?>) e).setValue(down.finisher().apply(e.getValue()));
                    return (M) m;
                }
            }, NONE);
    }

    public static <T> Collector<T, ?, Map<Boolean, List<T>>> partitioningBy(Predicate<? super T> p) { return partitioningBy(p, Collectors.<T>toList()); }
    @SuppressWarnings("unchecked")
    public static <T, D, A> Collector<T, ?, Map<Boolean, D>> partitioningBy(final Predicate<? super T> p, final Collector<? super T, A, D> down) {
        final BiConsumer<A, ? super T> da = down.accumulator();
        return new Impl<T, Object[], Map<Boolean, D>>(new Supplier<Object[]>() { public Object[] get() { return new Object[] { down.supplier().get(), down.supplier().get() }; } },
            new BiConsumer<Object[], T>() { public void accept(Object[] a, T t) { ((BiConsumer<A, T>) da).accept((A) a[p.test(t) ? 1 : 0], t); } },
            new BinaryOperator<Object[]>() { public Object[] apply(Object[] x, Object[] y) { x[0] = down.combiner().apply((A) x[0], (A) y[0]); x[1] = down.combiner().apply((A) x[1], (A) y[1]); return x; } },
            new Function<Object[], Map<Boolean, D>>() { public Map<Boolean, D> apply(Object[] a) { Map<Boolean, D> m = new LinkedHashMap<Boolean, D>(); m.put(Boolean.FALSE, finish(down, (A) a[0])); m.put(Boolean.TRUE, finish(down, (A) a[1])); return m; } }, NONE);
    }

    public static <T, K, U> Collector<T, ?, Map<K, U>> toMap(Function<? super T, ? extends K> k, Function<? super T, ? extends U> v) {
        return toMap(k, v, null, new Supplier<Map<K, U>>() { public Map<K, U> get() { return new HashMap<K, U>(); } });
    }
    public static <T, K, U> Collector<T, ?, Map<K, U>> toMap(Function<? super T, ? extends K> k, Function<? super T, ? extends U> v, BinaryOperator<U> merge) {
        return toMap(k, v, merge, new Supplier<Map<K, U>>() { public Map<K, U> get() { return new HashMap<K, U>(); } });
    }
    public static <T, K, U> Collector<T, ?, Map<K, U>> toUnmodifiableMap(Function<? super T, ? extends K> k, Function<? super T, ? extends U> v) {
        return collectingAndThen(Collectors.<T, K, U>toMap(k, v), new Function<Map<K, U>, Map<K, U>>() { public Map<K, U> apply(Map<K, U> m) { return Collections.unmodifiableMap(m); } });
    }
    public static <T, K, U> Collector<T, ?, Map<K, U>> toConcurrentMap(Function<? super T, ? extends K> k, Function<? super T, ? extends U> v) {
        return toMap(k, v, null, new Supplier<Map<K, U>>() { public Map<K, U> get() { return new java.util.concurrent.ConcurrentHashMap<K, U>(); } });
    }
    public static <T, K, U, M extends Map<K, U>> Collector<T, ?, M> toMap(final Function<? super T, ? extends K> k, final Function<? super T, ? extends U> v, final BinaryOperator<U> merge, Supplier<M> mapFactory) {
        final BiConsumer<M, T> acc = new BiConsumer<M, T>() {
            public void accept(M m, T t) {
                K key = k.apply(t); U val = v.apply(t);
                if (val == null) throw new NullPointerException("toMap: null value for key " + key);
                U old = m.get(key);
                if (old == null && !m.containsKey(key)) { m.put(key, val); return; }
                if (merge == null) throw new IllegalStateException("Duplicate key " + key + " (attempted merging values " + old + " and " + val + ")");
                U nv = merge.apply(old, val); if (nv == null) m.remove(key); else m.put(key, nv);
            }
        };
        return new Impl<T, M, M>(mapFactory, acc, new BinaryOperator<M>() { public M apply(M x, M y) { for (Map.Entry<K, U> e : y.entrySet()) x.put(e.getKey(), e.getValue()); return x; } }, Collectors.<M, M>castingIdentity(), ID);
    }
}
