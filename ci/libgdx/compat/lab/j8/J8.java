package lab.j8;

import java.util.*;
import lab.j8.function.*;
import lab.j8.stream.*;

/** Stand-ins for the Java 8 and later methods of the runtime's own JDK classes (Iterable.forEach, Map.merge, Comparator.comparing ...),
 *  which MobiVM's runtime lacks. ci/libgdx/compat/Rewrite.java points apps' calls here, by the same name rule as lab.Compat:
 *  <owner with _>__<method>, an instance method taking its receiver first. A call through a subtype (ArrayList.forEach,
 *  HashMap.merge) finds the helper of the JDK type that declares the method. Only Java 7 APIs are used in here. */
public final class J8 {
    private J8() {}
    static boolean eq(Object a, Object b) { return a == null ? b == null : a.equals(b); }
    static int cmp(long a, long b) { return a < b ? -1 : a == b ? 0 : 1; }
    @SuppressWarnings({"unchecked", "rawtypes"})
    static final Comparator<Comparable> NATURAL = new Comparator<Comparable>() { public int compare(Comparable a, Comparable b) { return a.compareTo(b); } };
    static <T> Comparator<T> nulls(final boolean first, final Comparator<? super T> c) {
        return new Comparator<T>() { public int compare(T a, T b) { if (a == null) return b == null ? 0 : first ? -1 : 1; if (b == null) return first ? 1 : -1; return c == null ? 0 : c.compare(a, b); } };
    }
    static <E> List<E> listOf(Collection<? extends E> c) { ArrayList<E> l = new ArrayList<E>(c); for (E e : l) if (e == null) throw new NullPointerException(); return Collections.unmodifiableList(l); }
    @SuppressWarnings("unchecked")
    static <K, V> Map<K, V> mapOf(Object[] kv) {
        LinkedHashMap<K, V> m = new LinkedHashMap<K, V>();
        for (int i = 0; i < kv.length; i += 2) { if (kv[i] == null || kv[i + 1] == null) throw new NullPointerException(); if (m.put((K) kv[i], (V) kv[i + 1]) != null) throw new IllegalArgumentException("duplicate key: " + kv[i]); }
        return Collections.unmodifiableMap(m);
    }

    public static <T> void java_lang_Iterable__forEach(Iterable<T> it, Consumer<? super T> c) { if (c == null) throw new NullPointerException(); for (T t : it) c.accept(t); }
    public static <T> Spliterator<T> java_lang_Iterable__spliterator(Iterable<T> it) { return Spliterators.spliteratorUnknownSize(it.iterator(), 0); }
    public static <T> void java_util_Iterator__forEachRemaining(Iterator<T> it, Consumer<? super T> c) { if (c == null) throw new NullPointerException(); while (it.hasNext()) c.accept(it.next()); }
    public static <T> boolean java_util_Collection__removeIf(Collection<T> c, Predicate<? super T> p) { if (p == null) throw new NullPointerException(); boolean any = false; for (Iterator<T> it = c.iterator(); it.hasNext();) if (p.test(it.next())) { it.remove(); any = true; } return any; }
    // ConcurrentHashMap's KeySetView, which MobiVM's ConcurrentHashMap names but its runtime lacks
    public static <K, V> KeySetView<K, V> java_util_concurrent_ConcurrentHashMap__keySet(java.util.concurrent.ConcurrentHashMap<K, V> m) { return new KeySetView<K, V>(m, null); }
    public static <K, V> KeySetView<K, V> java_util_concurrent_ConcurrentHashMap__keySet(java.util.concurrent.ConcurrentHashMap<K, V> m, V v) { if (v == null) throw new NullPointerException(); return new KeySetView<K, V>(m, v); }
    public static <K> KeySetView<K, Boolean> java_util_concurrent_ConcurrentHashMap__newKeySet() { return new KeySetView<K, Boolean>(new java.util.concurrent.ConcurrentHashMap<K, Boolean>(), Boolean.TRUE); }
    public static <K> KeySetView<K, Boolean> java_util_concurrent_ConcurrentHashMap__newKeySet(int n) { return new KeySetView<K, Boolean>(new java.util.concurrent.ConcurrentHashMap<K, Boolean>(n), Boolean.TRUE); }
    public static <T> Stream<T> java_util_Collection__stream(Collection<T> c) { return StreamSupport.stream(Spliterators.spliterator(c, Spliterator.ORDERED), false); }
    public static <T> Stream<T> java_util_Collection__parallelStream(Collection<T> c) { return java_util_Collection__stream(c); }
    public static <T> Spliterator<T> java_util_Collection__spliterator(Collection<T> c) { return Spliterators.spliterator(c, 0); }
    public static <T> Object[] java_util_Collection__toArray(Collection<T> c, IntFunction<Object[]> gen) { return c.toArray(gen.apply(0)); }
    @SuppressWarnings("unchecked") public static <T> void java_util_List__sort(List<T> l, Comparator<? super T> c) { Object[] a = l.toArray(); Arrays.sort(a, (Comparator<Object>) c); ListIterator<T> it = l.listIterator(); for (Object o : a) { it.next(); it.set((T) o); } }
    public static <T> void java_util_List__replaceAll(List<T> l, UnaryOperator<T> f) { if (f == null) throw new NullPointerException(); ListIterator<T> it = l.listIterator(); while (it.hasNext()) it.set(f.apply(it.next())); }
    public static <K, V> V java_util_Map__getOrDefault(Map<K, V> m, Object k, V d) { V v = m.get(k); return v != null || m.containsKey(k) ? v : d; }
    public static <K, V> void java_util_Map__forEach(Map<K, V> m, BiConsumer<? super K, ? super V> c) { if (c == null) throw new NullPointerException(); for (Map.Entry<K, V> e : m.entrySet()) c.accept(e.getKey(), e.getValue()); }
    public static <K, V> void java_util_Map__replaceAll(Map<K, V> m, BiFunction<? super K, ? super V, ? extends V> f) { if (f == null) throw new NullPointerException(); for (Map.Entry<K, V> e : m.entrySet()) e.setValue(f.apply(e.getKey(), e.getValue())); }
    public static <K, V> V java_util_Map__putIfAbsent(Map<K, V> m, K k, V v) { if (m instanceof java.util.concurrent.ConcurrentMap) return ((java.util.concurrent.ConcurrentMap<K, V>) m).putIfAbsent(k, v); V old = m.get(k); if (old == null) old = m.put(k, v); return old; }
    public static <K, V> boolean java_util_Map__remove(Map<K, V> m, Object k, Object v) { if (m instanceof java.util.concurrent.ConcurrentMap) return ((java.util.concurrent.ConcurrentMap<K, V>) m).remove(k, v); Object cur = m.get(k); if (!eq(cur, v) || (cur == null && !m.containsKey(k))) return false; m.remove(k); return true; }
    public static <K, V> boolean java_util_Map__replace(Map<K, V> m, K k, V o, V n) { if (m instanceof java.util.concurrent.ConcurrentMap) return ((java.util.concurrent.ConcurrentMap<K, V>) m).replace(k, o, n); Object cur = m.get(k); if (!eq(cur, o) || (cur == null && !m.containsKey(k))) return false; m.put(k, n); return true; }
    public static <K, V> V java_util_Map__replace(Map<K, V> m, K k, V v) { if (m instanceof java.util.concurrent.ConcurrentMap) return ((java.util.concurrent.ConcurrentMap<K, V>) m).replace(k, v); V cur = m.get(k); if (cur != null || m.containsKey(k)) cur = m.put(k, v); return cur; }
    public static <K, V> V java_util_Map__computeIfAbsent(Map<K, V> m, K k, Function<? super K, ? extends V> f) { if (f == null) throw new NullPointerException(); V v = m.get(k); if (v == null) { V nv = f.apply(k); if (nv != null) { if (m instanceof java.util.concurrent.ConcurrentMap) { V raced = ((java.util.concurrent.ConcurrentMap<K, V>) m).putIfAbsent(k, nv); return raced != null ? raced : nv; } m.put(k, nv); return nv; } } return v; }
    public static <K, V> V java_util_Map__computeIfPresent(Map<K, V> m, K k, BiFunction<? super K, ? super V, ? extends V> f) { if (f == null) throw new NullPointerException(); V old = m.get(k); if (old != null) { V nv = f.apply(k, old); if (nv != null) m.put(k, nv); else m.remove(k); return nv; } return null; }
    public static <K, V> V java_util_Map__compute(Map<K, V> m, K k, BiFunction<? super K, ? super V, ? extends V> f) { if (f == null) throw new NullPointerException(); V old = m.get(k); V nv = f.apply(k, old); if (nv == null) { if (old != null || m.containsKey(k)) m.remove(k); return null; } m.put(k, nv); return nv; }
    public static <K, V> V java_util_Map__merge(Map<K, V> m, K k, V v, BiFunction<? super V, ? super V, ? extends V> f) { if (f == null || v == null) throw new NullPointerException(); V old = m.get(k); V nv = old == null ? v : f.apply(old, v); if (nv == null) m.remove(k); else m.put(k, nv); return nv; }
    @SuppressWarnings({"unchecked", "rawtypes"}) public static <K extends Comparable<? super K>, V> Comparator<Map.Entry<K, V>> java_util_Map$Entry__comparingByKey() { return new Comparator<Map.Entry<K, V>>() { public int compare(Map.Entry<K, V> a, Map.Entry<K, V> b) { return a.getKey().compareTo(b.getKey()); } }; }
    @SuppressWarnings({"unchecked", "rawtypes"}) public static <K, V extends Comparable<? super V>> Comparator<Map.Entry<K, V>> java_util_Map$Entry__comparingByValue() { return new Comparator<Map.Entry<K, V>>() { public int compare(Map.Entry<K, V> a, Map.Entry<K, V> b) { return a.getValue().compareTo(b.getValue()); } }; }
    public static <K, V> Comparator<Map.Entry<K, V>> java_util_Map$Entry__comparingByKey(final Comparator<? super K> c) { return new Comparator<Map.Entry<K, V>>() { public int compare(Map.Entry<K, V> a, Map.Entry<K, V> b) { return c.compare(a.getKey(), b.getKey()); } }; }
    public static <K, V> Comparator<Map.Entry<K, V>> java_util_Map$Entry__comparingByValue(final Comparator<? super V> c) { return new Comparator<Map.Entry<K, V>>() { public int compare(Map.Entry<K, V> a, Map.Entry<K, V> b) { return c.compare(a.getValue(), b.getValue()); } }; }
    @SuppressWarnings("unchecked") public static <T, U extends Comparable<? super U>> Comparator<T> java_util_Comparator__comparing(final Function<? super T, ? extends U> f) { if (f == null) throw new NullPointerException(); return new Comparator<T>() { public int compare(T a, T b) { return f.apply(a).compareTo(f.apply(b)); } }; }
    public static <T, U> Comparator<T> java_util_Comparator__comparing(final Function<? super T, ? extends U> f, final Comparator<? super U> c) { if (f == null || c == null) throw new NullPointerException(); return new Comparator<T>() { public int compare(T a, T b) { return c.compare(f.apply(a), f.apply(b)); } }; }
    public static <T> Comparator<T> java_util_Comparator__comparingInt(final ToIntFunction<? super T> f) { if (f == null) throw new NullPointerException(); return new Comparator<T>() { public int compare(T a, T b) { return cmp(f.applyAsInt(a), f.applyAsInt(b)); } }; }
    public static <T> Comparator<T> java_util_Comparator__thenComparingInt(Comparator<T> self, ToIntFunction<? super T> f) { return java_util_Comparator__thenComparing(self, java_util_Comparator__comparingInt(f)); }
    public static <T> Comparator<T> java_util_Comparator__comparingLong(final ToLongFunction<? super T> f) { if (f == null) throw new NullPointerException(); return new Comparator<T>() { public int compare(T a, T b) { return cmp(f.applyAsLong(a), f.applyAsLong(b)); } }; }
    public static <T> Comparator<T> java_util_Comparator__thenComparingLong(Comparator<T> self, ToLongFunction<? super T> f) { return java_util_Comparator__thenComparing(self, java_util_Comparator__comparingLong(f)); }
    public static <T> Comparator<T> java_util_Comparator__comparingDouble(final ToDoubleFunction<? super T> f) { if (f == null) throw new NullPointerException(); return new Comparator<T>() { public int compare(T a, T b) { return Double.compare(f.applyAsDouble(a), f.applyAsDouble(b)); } }; }
    public static <T> Comparator<T> java_util_Comparator__thenComparingDouble(Comparator<T> self, ToDoubleFunction<? super T> f) { return java_util_Comparator__thenComparing(self, java_util_Comparator__comparingDouble(f)); }
    @SuppressWarnings({"unchecked", "rawtypes"}) public static <T extends Comparable<? super T>> Comparator<T> java_util_Comparator__naturalOrder() { return (Comparator<T>) (Comparator<?>) NATURAL; }
    public static <T extends Comparable<? super T>> Comparator<T> java_util_Comparator__reverseOrder() { return Collections.<T>reverseOrder(); }
    public static <T> Comparator<T> java_util_Comparator__nullsFirst(final Comparator<? super T> c) { return nulls(true, c); }
    public static <T> Comparator<T> java_util_Comparator__nullsLast(final Comparator<? super T> c) { return nulls(false, c); }
    public static <T> Comparator<T> java_util_Comparator__reversed(Comparator<T> self) { return Collections.reverseOrder(self); }
    public static <T> Comparator<T> java_util_Comparator__thenComparing(final Comparator<T> self, final Comparator<? super T> o) { if (o == null) throw new NullPointerException(); return new Comparator<T>() { public int compare(T a, T b) { int r = self.compare(a, b); return r != 0 ? r : o.compare(a, b); } }; }
    public static <T, U extends Comparable<? super U>> Comparator<T> java_util_Comparator__thenComparing(Comparator<T> self, Function<? super T, ? extends U> f) { return java_util_Comparator__thenComparing(self, java_util_Comparator__comparing(f)); }
    public static <T, U> Comparator<T> java_util_Comparator__thenComparing(Comparator<T> self, Function<? super T, ? extends U> f, Comparator<? super U> c) { return java_util_Comparator__thenComparing(self, java_util_Comparator__comparing(f, c)); }
    public static long java_lang_Thread__threadId(Thread t) { return t.getId(); }
    public static <T> T java_util_Objects__requireNonNull(T o, Supplier<String> msg) { if (o == null) throw new NullPointerException(msg == null ? null : msg.get()); return o; }
    public static boolean java_util_Objects__isNull(Object o) { return o == null; }
    public static boolean java_util_Objects__nonNull(Object o) { return o != null; }
    public static <T> T java_util_Objects__requireNonNullElse(T o, T d) { if (o != null) return o; if (d == null) throw new NullPointerException("defaultObj"); return d; }
    public static <T> T java_util_Objects__requireNonNullElseGet(T o, Supplier<? extends T> s) { if (o != null) return o; T d = s.get(); if (d == null) throw new NullPointerException("supplier.get()"); return d; }
    public static int java_util_Objects__checkIndex(int i, int n) { if (i < 0 || i >= n) throw new IndexOutOfBoundsException("Index " + i + " out of bounds for length " + n); return i; }
    public static int java_util_Objects__checkFromToIndex(int from, int to, int n) { if (from < 0 || from > to || to > n) throw new IndexOutOfBoundsException("Range [" + from + ", " + to + ") out of bounds for length " + n); return from; }
    public static int java_util_Objects__checkFromIndexSize(int from, int size, int n) { if ((n | from | size) < 0 || size > n - from) throw new IndexOutOfBoundsException("Range [" + from + ", " + from + " + " + size + ") out of bounds for length " + n); return from; }
    public static <S> ThreadLocal<S> java_lang_ThreadLocal__withInitial(final Supplier<? extends S> s) { if (s == null) throw new NullPointerException(); return new ThreadLocal<S>() { @Override protected S initialValue() { return s.get(); } }; }
    public static int java_util_concurrent_atomic_AtomicInteger__getAndUpdate(java.util.concurrent.atomic.AtomicInteger a, IntUnaryOperator f) { int prev, next; do { prev = a.get(); next = f.applyAsInt(prev); } while (!a.compareAndSet(prev, next)); return prev; }
    public static int java_util_concurrent_atomic_AtomicInteger__updateAndGet(java.util.concurrent.atomic.AtomicInteger a, IntUnaryOperator f) { int prev, next; do { prev = a.get(); next = f.applyAsInt(prev); } while (!a.compareAndSet(prev, next)); return next; }
    public static int java_util_concurrent_atomic_AtomicInteger__getAndAccumulate(java.util.concurrent.atomic.AtomicInteger a, int x, IntBinaryOperator f) { int prev, next; do { prev = a.get(); next = f.applyAsInt(prev, x); } while (!a.compareAndSet(prev, next)); return prev; }
    public static int java_util_concurrent_atomic_AtomicInteger__accumulateAndGet(java.util.concurrent.atomic.AtomicInteger a, int x, IntBinaryOperator f) { int prev, next; do { prev = a.get(); next = f.applyAsInt(prev, x); } while (!a.compareAndSet(prev, next)); return next; }
    public static long java_util_concurrent_atomic_AtomicLong__getAndUpdate(java.util.concurrent.atomic.AtomicLong a, LongUnaryOperator f) { long prev, next; do { prev = a.get(); next = f.applyAsLong(prev); } while (!a.compareAndSet(prev, next)); return prev; }
    public static long java_util_concurrent_atomic_AtomicLong__updateAndGet(java.util.concurrent.atomic.AtomicLong a, LongUnaryOperator f) { long prev, next; do { prev = a.get(); next = f.applyAsLong(prev); } while (!a.compareAndSet(prev, next)); return next; }
    public static long java_util_concurrent_atomic_AtomicLong__getAndAccumulate(java.util.concurrent.atomic.AtomicLong a, long x, LongBinaryOperator f) { long prev, next; do { prev = a.get(); next = f.applyAsLong(prev, x); } while (!a.compareAndSet(prev, next)); return prev; }
    public static long java_util_concurrent_atomic_AtomicLong__accumulateAndGet(java.util.concurrent.atomic.AtomicLong a, long x, LongBinaryOperator f) { long prev, next; do { prev = a.get(); next = f.applyAsLong(prev, x); } while (!a.compareAndSet(prev, next)); return next; }
    public static <V> V java_util_concurrent_atomic_AtomicReference__getAndUpdate(java.util.concurrent.atomic.AtomicReference<V> a, UnaryOperator<V> f) { V prev, next; do { prev = a.get(); next = f.apply(prev); } while (!a.compareAndSet(prev, next)); return prev; }
    public static <V> V java_util_concurrent_atomic_AtomicReference__updateAndGet(java.util.concurrent.atomic.AtomicReference<V> a, UnaryOperator<V> f) { V prev, next; do { prev = a.get(); next = f.apply(prev); } while (!a.compareAndSet(prev, next)); return next; }
    public static <V> V java_util_concurrent_atomic_AtomicReference__getAndAccumulate(java.util.concurrent.atomic.AtomicReference<V> a, V x, BinaryOperator<V> f) { V prev, next; do { prev = a.get(); next = f.apply(prev, x); } while (!a.compareAndSet(prev, next)); return prev; }
    public static <V> V java_util_concurrent_atomic_AtomicReference__accumulateAndGet(java.util.concurrent.atomic.AtomicReference<V> a, V x, BinaryOperator<V> f) { V prev, next; do { prev = a.get(); next = f.apply(prev, x); } while (!a.compareAndSet(prev, next)); return next; }
    public static <T> void java_util_Arrays__setAll(T[] a, IntFunction<? extends T> f) { if (f == null) throw new NullPointerException(); for (int i = 0; i < a.length; i++) a[i] = f.apply(i); }
    public static void java_util_Arrays__setAll(int[] a, IntUnaryOperator f) { if (f == null) throw new NullPointerException(); for (int i = 0; i < a.length; i++) a[i] = f.applyAsInt(i); }
    public static void java_util_Arrays__setAll(long[] a, IntToLongFunction f) { if (f == null) throw new NullPointerException(); for (int i = 0; i < a.length; i++) a[i] = f.applyAsLong(i); }
    public static void java_util_Arrays__setAll(double[] a, IntToDoubleFunction f) { if (f == null) throw new NullPointerException(); for (int i = 0; i < a.length; i++) a[i] = f.applyAsDouble(i); }
    public static <T> Stream<T> java_util_Arrays__stream(T[] a) { return Stream.of(a); }
    public static <T> Stream<T> java_util_Arrays__stream(T[] a, int from, int to) { return Stream.of(Arrays.copyOfRange(a, from, to)); }
    public static IntStream java_util_Arrays__stream(int[] a) { return IntStream.of(a); }
    public static IntStream java_util_Arrays__stream(int[] a, int from, int to) { return IntStream.of(Arrays.copyOfRange(a, from, to)); }
    public static LongStream java_util_Arrays__stream(long[] a) { return LongStream.of(a); }
    public static LongStream java_util_Arrays__stream(long[] a, int from, int to) { return LongStream.of(Arrays.copyOfRange(a, from, to)); }
    public static DoubleStream java_util_Arrays__stream(double[] a) { return DoubleStream.of(a); }
    public static DoubleStream java_util_Arrays__stream(double[] a, int from, int to) { return DoubleStream.of(Arrays.copyOfRange(a, from, to)); }
    public static IntStream java_lang_CharSequence__chars(final CharSequence s) { return IntStream.range(0, s.length()).map(new IntUnaryOperator() { public int applyAsInt(int i) { return s.charAt(i); } }); }
    public static IntStream java_lang_CharSequence__codePoints(CharSequence cs) { String s = cs.toString(); int[] cp = new int[s.codePointCount(0, s.length())]; for (int i = 0, j = 0; i < s.length(); j++) { int c = s.codePointAt(i); cp[j] = c; i += Character.charCount(c); } return IntStream.of(cp); }
    public static String java_lang_String__join(CharSequence d, CharSequence... parts) { StringBuilder b = new StringBuilder(); for (int i = 0; i < parts.length; i++) { if (i > 0) b.append(d); b.append(parts[i]); } return b.toString(); }
    public static String java_lang_String__join(CharSequence d, Iterable<? extends CharSequence> parts) { StringBuilder b = new StringBuilder(); boolean first = true; for (CharSequence p : parts) { if (!first) b.append(d); first = false; b.append(p); } return b.toString(); }
    public static boolean java_lang_String__isBlank(String s) { for (int i = 0; i < s.length(); i++) if (!Character.isWhitespace(s.charAt(i))) return false; return true; }
    public static String java_lang_String__strip(String s) { return java_lang_String__stripTrailing(java_lang_String__stripLeading(s)); }
    public static String java_lang_String__stripLeading(String s) { int i = 0; while (i < s.length() && Character.isWhitespace(s.charAt(i))) i++; return s.substring(i); }
    public static String java_lang_String__stripTrailing(String s) { int i = s.length(); while (i > 0 && Character.isWhitespace(s.charAt(i - 1))) i--; return s.substring(0, i); }
    public static String java_lang_String__repeat(String s, int n) { if (n < 0) throw new IllegalArgumentException("count is negative: " + n); StringBuilder b = new StringBuilder(s.length() * n); for (int i = 0; i < n; i++) b.append(s); return b.toString(); }
    public static Stream<String> java_lang_String__lines(String s) { java.util.ArrayList<String> l = new java.util.ArrayList<String>(); int st = 0; for (int i = 0; i < s.length(); i++) { char c = s.charAt(i); if (c == 10 || c == 13) { l.add(s.substring(st, i)); if (c == 13 && i + 1 < s.length() && s.charAt(i + 1) == 10) i++; st = i + 1; } } if (st < s.length()) l.add(s.substring(st)); return new java.util.ArrayList<String>(l).isEmpty() ? Stream.<String>empty() : Stream.of(l.toArray(new String[0])); }
    public static Stream<String> java_io_BufferedReader__lines(final java.io.BufferedReader r) { return StreamSupport.stream(Spliterators.spliteratorUnknownSize(new Iterator<String>() { String next; boolean ready; public boolean hasNext() { if (!ready) { try { next = r.readLine(); } catch (java.io.IOException e) { throw new RuntimeException(e); } ready = true; } return next != null; } public String next() { if (!hasNext()) throw new java.util.NoSuchElementException(); ready = false; return next; } public void remove() { throw new UnsupportedOperationException(); } }, Spliterator.ORDERED | Spliterator.NONNULL), false); }
    public static int java_lang_Integer__sum(int a, int b) { return a + b; }
    public static int java_lang_Integer__max(int a, int b) { return Math.max(a, b); }
    public static int java_lang_Integer__min(int a, int b) { return Math.min(a, b); }
    public static long java_lang_Long__sum(long a, long b) { return a + b; }
    public static long java_lang_Long__max(long a, long b) { return Math.max(a, b); }
    public static long java_lang_Long__min(long a, long b) { return Math.min(a, b); }
    public static double java_lang_Double__sum(double a, double b) { return a + b; }
    public static double java_lang_Double__max(double a, double b) { return Math.max(a, b); }
    public static double java_lang_Double__min(double a, double b) { return Math.min(a, b); }
    public static int java_lang_Integer__hashCode(int v) { return v; }
    public static int java_lang_Long__hashCode(long v) { return (int) (v ^ (v >>> 32)); }
    public static int java_lang_Double__hashCode(double v) { long b = Double.doubleToLongBits(v); return (int) (b ^ (b >>> 32)); }
    public static boolean java_lang_Double__isFinite(double v) { return Math.abs(v) <= Double.MAX_VALUE; }
    public static int java_lang_Boolean__hashCode(boolean v) { return v ? 1231 : 1237; }
    public static boolean java_lang_Boolean__logicalAnd(boolean a, boolean b) { return a && b; }
    public static boolean java_lang_Boolean__logicalOr(boolean a, boolean b) { return a || b; }
    public static boolean java_lang_Boolean__logicalXor(boolean a, boolean b) { return a ^ b; }
    public static int java_lang_Character__hashCode(char v) { return v; }
    public static long java_lang_Integer__toUnsignedLong(int v) { return v & 0xffffffffL; }
    public static String java_lang_Integer__toUnsignedString(int v) { return Long.toString(v & 0xffffffffL); }
    public static int java_lang_Integer__compareUnsigned(int a, int b) { return Integer.compare(a + Integer.MIN_VALUE, b + Integer.MIN_VALUE); }
    public static int java_lang_Integer__divideUnsigned(int a, int b) { return (int) ((a & 0xffffffffL) / (b & 0xffffffffL)); }
    public static int java_lang_Integer__remainderUnsigned(int a, int b) { return (int) ((a & 0xffffffffL) % (b & 0xffffffffL)); }
    public static int java_lang_Integer__parseUnsignedInt(String s) { long v = Long.parseLong(s); if (v < 0 || v > 0xffffffffL) throw new NumberFormatException(s); return (int) v; }
    public static int java_lang_Long__compareUnsigned(long a, long b) { return Long.compare(a + Long.MIN_VALUE, b + Long.MIN_VALUE); }
    public static String java_lang_Long__toUnsignedString(long v) { if (v >= 0) return Long.toString(v); long q = (v >>> 1) / 5; return Long.toString(q) + (v - q * 10); }
    public static int java_lang_Math__floorMod(int a, int b) { int m = a % b; return (m != 0 && ((m ^ b) < 0)) ? m + b : m; }
    public static long java_lang_Math__floorMod(long a, long b) { long m = a % b; return (m != 0 && ((m ^ b) < 0)) ? m + b : m; }
    public static int java_lang_Math__floorMod(long a, int b) { return (int) java_lang_Math__floorMod(a, (long) b); }
    public static int java_lang_Math__floorDiv(int a, int b) { int q = a / b; return ((a ^ b) < 0 && q * b != a) ? q - 1 : q; }
    public static long java_lang_Math__floorDiv(long a, long b) { long q = a / b; return ((a ^ b) < 0 && q * b != a) ? q - 1 : q; }
    public static int java_lang_Math__addExact(int a, int b) { int r = a + b; if (((a ^ r) & (b ^ r)) < 0) throw new ArithmeticException("integer overflow"); return r; }
    public static long java_lang_Math__addExact(long a, long b) { long r = a + b; if (((a ^ r) & (b ^ r)) < 0) throw new ArithmeticException("long overflow"); return r; }
    public static int java_lang_Math__subtractExact(int a, int b) { int r = a - b; if (((a ^ b) & (a ^ r)) < 0) throw new ArithmeticException("integer overflow"); return r; }
    public static long java_lang_Math__subtractExact(long a, long b) { long r = a - b; if (((a ^ b) & (a ^ r)) < 0) throw new ArithmeticException("long overflow"); return r; }
    public static int java_lang_Math__multiplyExact(int a, int b) { long r = (long) a * b; if ((int) r != r) throw new ArithmeticException("integer overflow"); return (int) r; }
    public static long java_lang_Math__multiplyExact(long a, long b) { long r = a * b; if (((Math.abs(a) | Math.abs(b)) >>> 31 != 0) && ((b != 0 && r / b != a) || (a == Long.MIN_VALUE && b == -1))) throw new ArithmeticException("long overflow"); return r; }
    public static int java_lang_Math__toIntExact(long v) { if ((int) v != v) throw new ArithmeticException("integer overflow"); return (int) v; }
    public static int java_lang_Math__negateExact(int v) { if (v == Integer.MIN_VALUE) throw new ArithmeticException("integer overflow"); return -v; }
    public static long java_lang_Math__negateExact(long v) { if (v == Long.MIN_VALUE) throw new ArithmeticException("long overflow"); return -v; }
    public static int java_lang_Math__incrementExact(int v) { if (v == Integer.MAX_VALUE) throw new ArithmeticException("integer overflow"); return v + 1; }
    public static long java_lang_Math__incrementExact(long v) { if (v == Long.MAX_VALUE) throw new ArithmeticException("long overflow"); return v + 1; }
    public static int java_lang_Math__decrementExact(int v) { if (v == Integer.MIN_VALUE) throw new ArithmeticException("integer overflow"); return v - 1; }
    public static long java_lang_Math__decrementExact(long v) { if (v == Long.MIN_VALUE) throw new ArithmeticException("long overflow"); return v - 1; }
    @SafeVarargs public static <E> List<E> java_util_List__of(E... e) { for (E x : e) if (x == null) throw new NullPointerException(); return Collections.unmodifiableList(new ArrayList<E>(Arrays.asList(e))); }
    public static <E> List<E> java_util_List__copyOf(Collection<? extends E> c) { return listOf(c); }
    @SafeVarargs public static <E> Set<E> java_util_Set__of(E... e) { LinkedHashSet<E> s = new LinkedHashSet<E>(); for (E x : e) { if (x == null) throw new NullPointerException(); if (!s.add(x)) throw new IllegalArgumentException("duplicate element: " + x); } return Collections.unmodifiableSet(s); }
    public static <E> Set<E> java_util_Set__copyOf(Collection<? extends E> c) { LinkedHashSet<E> s = new LinkedHashSet<E>(); for (E x : c) { if (x == null) throw new NullPointerException(); s.add(x); } return Collections.unmodifiableSet(s); }
    @SuppressWarnings("unchecked") public static <E> List<E> java_util_List__of() { return java_util_List__of((E[]) new Object[] {  }); }
    @SuppressWarnings("unchecked") public static <E> Set<E> java_util_Set__of() { return java_util_Set__of((E[]) new Object[] {  }); }
    public static <K, V> Map<K, V> java_util_Map__of() { return mapOf(new Object[] {  }); }
    @SuppressWarnings("unchecked") public static <E> List<E> java_util_List__of(E e0) { return java_util_List__of((E[]) new Object[] { e0 }); }
    @SuppressWarnings("unchecked") public static <E> Set<E> java_util_Set__of(E e0) { return java_util_Set__of((E[]) new Object[] { e0 }); }
    public static <K, V> Map<K, V> java_util_Map__of(K k0, V v0) { return mapOf(new Object[] { k0, v0 }); }
    @SuppressWarnings("unchecked") public static <E> List<E> java_util_List__of(E e0, E e1) { return java_util_List__of((E[]) new Object[] { e0, e1 }); }
    @SuppressWarnings("unchecked") public static <E> Set<E> java_util_Set__of(E e0, E e1) { return java_util_Set__of((E[]) new Object[] { e0, e1 }); }
    public static <K, V> Map<K, V> java_util_Map__of(K k0, V v0, K k1, V v1) { return mapOf(new Object[] { k0, v0, k1, v1 }); }
    @SuppressWarnings("unchecked") public static <E> List<E> java_util_List__of(E e0, E e1, E e2) { return java_util_List__of((E[]) new Object[] { e0, e1, e2 }); }
    @SuppressWarnings("unchecked") public static <E> Set<E> java_util_Set__of(E e0, E e1, E e2) { return java_util_Set__of((E[]) new Object[] { e0, e1, e2 }); }
    public static <K, V> Map<K, V> java_util_Map__of(K k0, V v0, K k1, V v1, K k2, V v2) { return mapOf(new Object[] { k0, v0, k1, v1, k2, v2 }); }
    @SuppressWarnings("unchecked") public static <E> List<E> java_util_List__of(E e0, E e1, E e2, E e3) { return java_util_List__of((E[]) new Object[] { e0, e1, e2, e3 }); }
    @SuppressWarnings("unchecked") public static <E> Set<E> java_util_Set__of(E e0, E e1, E e2, E e3) { return java_util_Set__of((E[]) new Object[] { e0, e1, e2, e3 }); }
    public static <K, V> Map<K, V> java_util_Map__of(K k0, V v0, K k1, V v1, K k2, V v2, K k3, V v3) { return mapOf(new Object[] { k0, v0, k1, v1, k2, v2, k3, v3 }); }
    @SuppressWarnings("unchecked") public static <E> List<E> java_util_List__of(E e0, E e1, E e2, E e3, E e4) { return java_util_List__of((E[]) new Object[] { e0, e1, e2, e3, e4 }); }
    @SuppressWarnings("unchecked") public static <E> Set<E> java_util_Set__of(E e0, E e1, E e2, E e3, E e4) { return java_util_Set__of((E[]) new Object[] { e0, e1, e2, e3, e4 }); }
    public static <K, V> Map<K, V> java_util_Map__of(K k0, V v0, K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4) { return mapOf(new Object[] { k0, v0, k1, v1, k2, v2, k3, v3, k4, v4 }); }
    @SuppressWarnings("unchecked") public static <E> List<E> java_util_List__of(E e0, E e1, E e2, E e3, E e4, E e5) { return java_util_List__of((E[]) new Object[] { e0, e1, e2, e3, e4, e5 }); }
    @SuppressWarnings("unchecked") public static <E> Set<E> java_util_Set__of(E e0, E e1, E e2, E e3, E e4, E e5) { return java_util_Set__of((E[]) new Object[] { e0, e1, e2, e3, e4, e5 }); }
    public static <K, V> Map<K, V> java_util_Map__of(K k0, V v0, K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) { return mapOf(new Object[] { k0, v0, k1, v1, k2, v2, k3, v3, k4, v4, k5, v5 }); }
    @SuppressWarnings("unchecked") public static <E> List<E> java_util_List__of(E e0, E e1, E e2, E e3, E e4, E e5, E e6) { return java_util_List__of((E[]) new Object[] { e0, e1, e2, e3, e4, e5, e6 }); }
    @SuppressWarnings("unchecked") public static <E> Set<E> java_util_Set__of(E e0, E e1, E e2, E e3, E e4, E e5, E e6) { return java_util_Set__of((E[]) new Object[] { e0, e1, e2, e3, e4, e5, e6 }); }
    public static <K, V> Map<K, V> java_util_Map__of(K k0, V v0, K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6) { return mapOf(new Object[] { k0, v0, k1, v1, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6 }); }
    @SuppressWarnings("unchecked") public static <E> List<E> java_util_List__of(E e0, E e1, E e2, E e3, E e4, E e5, E e6, E e7) { return java_util_List__of((E[]) new Object[] { e0, e1, e2, e3, e4, e5, e6, e7 }); }
    @SuppressWarnings("unchecked") public static <E> Set<E> java_util_Set__of(E e0, E e1, E e2, E e3, E e4, E e5, E e6, E e7) { return java_util_Set__of((E[]) new Object[] { e0, e1, e2, e3, e4, e5, e6, e7 }); }
    public static <K, V> Map<K, V> java_util_Map__of(K k0, V v0, K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7) { return mapOf(new Object[] { k0, v0, k1, v1, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7 }); }
    @SuppressWarnings("unchecked") public static <E> List<E> java_util_List__of(E e0, E e1, E e2, E e3, E e4, E e5, E e6, E e7, E e8) { return java_util_List__of((E[]) new Object[] { e0, e1, e2, e3, e4, e5, e6, e7, e8 }); }
    @SuppressWarnings("unchecked") public static <E> Set<E> java_util_Set__of(E e0, E e1, E e2, E e3, E e4, E e5, E e6, E e7, E e8) { return java_util_Set__of((E[]) new Object[] { e0, e1, e2, e3, e4, e5, e6, e7, e8 }); }
    public static <K, V> Map<K, V> java_util_Map__of(K k0, V v0, K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8) { return mapOf(new Object[] { k0, v0, k1, v1, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8 }); }
    @SuppressWarnings("unchecked") public static <E> List<E> java_util_List__of(E e0, E e1, E e2, E e3, E e4, E e5, E e6, E e7, E e8, E e9) { return java_util_List__of((E[]) new Object[] { e0, e1, e2, e3, e4, e5, e6, e7, e8, e9 }); }
    @SuppressWarnings("unchecked") public static <E> Set<E> java_util_Set__of(E e0, E e1, E e2, E e3, E e4, E e5, E e6, E e7, E e8, E e9) { return java_util_Set__of((E[]) new Object[] { e0, e1, e2, e3, e4, e5, e6, e7, e8, e9 }); }
    public static <K, V> Map<K, V> java_util_Map__of(K k0, V v0, K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9) { return mapOf(new Object[] { k0, v0, k1, v1, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8, k9, v9 }); }
    public static <K, V> Map.Entry<K, V> java_util_Map__entry(K k, V v) { if (k == null || v == null) throw new NullPointerException(); return new AbstractMap.SimpleImmutableEntry<K, V>(k, v); }
    @SafeVarargs public static <K, V> Map<K, V> java_util_Map__ofEntries(Map.Entry<? extends K, ? extends V>... es) { Object[] kv = new Object[es.length * 2]; for (int i = 0; i < es.length; i++) { kv[2 * i] = es[i].getKey(); kv[2 * i + 1] = es[i].getValue(); } return mapOf(kv); }
    @SuppressWarnings("unchecked") public static <K, V> Map<K, V> java_util_Map__copyOf(Map<? extends K, ? extends V> m) { LinkedHashMap<K, V> c = new LinkedHashMap<K, V>(); for (Map.Entry<? extends K, ? extends V> e : m.entrySet()) { if (e.getKey() == null || e.getValue() == null) throw new NullPointerException(); c.put(e.getKey(), e.getValue()); } return Collections.unmodifiableMap(c); }
    // Java 8 array/updater updates and Java 9 memory-order variants of the atomics. MobiVM's atomics are volatile and
    // sequentially consistent, so the weaker orders read and write the same way.
    public static int java_util_concurrent_atomic_AtomicInteger__getPlain(java.util.concurrent.atomic.AtomicInteger a) { return a.get(); }
    public static void java_util_concurrent_atomic_AtomicInteger__setPlain(java.util.concurrent.atomic.AtomicInteger a, int v) { a.set(v); }
    public static int java_util_concurrent_atomic_AtomicInteger__getOpaque(java.util.concurrent.atomic.AtomicInteger a) { return a.get(); }
    public static void java_util_concurrent_atomic_AtomicInteger__setOpaque(java.util.concurrent.atomic.AtomicInteger a, int v) { a.set(v); }
    public static int java_util_concurrent_atomic_AtomicInteger__getAcquire(java.util.concurrent.atomic.AtomicInteger a) { return a.get(); }
    public static void java_util_concurrent_atomic_AtomicInteger__setRelease(java.util.concurrent.atomic.AtomicInteger a, int v) { a.set(v); }
    public static int java_util_concurrent_atomic_AtomicInteger__compareAndExchange(java.util.concurrent.atomic.AtomicInteger a, int e, int v) { for (;;) { int c = a.get(); if (c != e) return c; if (a.compareAndSet(e, v)) return e; } }
    public static int java_util_concurrent_atomic_AtomicInteger__compareAndExchangeAcquire(java.util.concurrent.atomic.AtomicInteger a, int e, int v) { for (;;) { int c = a.get(); if (c != e) return c; if (a.compareAndSet(e, v)) return e; } }
    public static int java_util_concurrent_atomic_AtomicInteger__compareAndExchangeRelease(java.util.concurrent.atomic.AtomicInteger a, int e, int v) { for (;;) { int c = a.get(); if (c != e) return c; if (a.compareAndSet(e, v)) return e; } }
    public static boolean java_util_concurrent_atomic_AtomicInteger__weakCompareAndSetPlain(java.util.concurrent.atomic.AtomicInteger a, int e, int v) { return a.compareAndSet(e, v); }
    public static boolean java_util_concurrent_atomic_AtomicInteger__weakCompareAndSetVolatile(java.util.concurrent.atomic.AtomicInteger a, int e, int v) { return a.compareAndSet(e, v); }
    public static boolean java_util_concurrent_atomic_AtomicInteger__weakCompareAndSetAcquire(java.util.concurrent.atomic.AtomicInteger a, int e, int v) { return a.compareAndSet(e, v); }
    public static boolean java_util_concurrent_atomic_AtomicInteger__weakCompareAndSetRelease(java.util.concurrent.atomic.AtomicInteger a, int e, int v) { return a.compareAndSet(e, v); }
    public static long java_util_concurrent_atomic_AtomicLong__getPlain(java.util.concurrent.atomic.AtomicLong a) { return a.get(); }
    public static void java_util_concurrent_atomic_AtomicLong__setPlain(java.util.concurrent.atomic.AtomicLong a, long v) { a.set(v); }
    public static long java_util_concurrent_atomic_AtomicLong__getOpaque(java.util.concurrent.atomic.AtomicLong a) { return a.get(); }
    public static void java_util_concurrent_atomic_AtomicLong__setOpaque(java.util.concurrent.atomic.AtomicLong a, long v) { a.set(v); }
    public static long java_util_concurrent_atomic_AtomicLong__getAcquire(java.util.concurrent.atomic.AtomicLong a) { return a.get(); }
    public static void java_util_concurrent_atomic_AtomicLong__setRelease(java.util.concurrent.atomic.AtomicLong a, long v) { a.set(v); }
    public static long java_util_concurrent_atomic_AtomicLong__compareAndExchange(java.util.concurrent.atomic.AtomicLong a, long e, long v) { for (;;) { long c = a.get(); if (c != e) return c; if (a.compareAndSet(e, v)) return e; } }
    public static long java_util_concurrent_atomic_AtomicLong__compareAndExchangeAcquire(java.util.concurrent.atomic.AtomicLong a, long e, long v) { for (;;) { long c = a.get(); if (c != e) return c; if (a.compareAndSet(e, v)) return e; } }
    public static long java_util_concurrent_atomic_AtomicLong__compareAndExchangeRelease(java.util.concurrent.atomic.AtomicLong a, long e, long v) { for (;;) { long c = a.get(); if (c != e) return c; if (a.compareAndSet(e, v)) return e; } }
    public static boolean java_util_concurrent_atomic_AtomicLong__weakCompareAndSetPlain(java.util.concurrent.atomic.AtomicLong a, long e, long v) { return a.compareAndSet(e, v); }
    public static boolean java_util_concurrent_atomic_AtomicLong__weakCompareAndSetVolatile(java.util.concurrent.atomic.AtomicLong a, long e, long v) { return a.compareAndSet(e, v); }
    public static boolean java_util_concurrent_atomic_AtomicLong__weakCompareAndSetAcquire(java.util.concurrent.atomic.AtomicLong a, long e, long v) { return a.compareAndSet(e, v); }
    public static boolean java_util_concurrent_atomic_AtomicLong__weakCompareAndSetRelease(java.util.concurrent.atomic.AtomicLong a, long e, long v) { return a.compareAndSet(e, v); }
    public static boolean java_util_concurrent_atomic_AtomicBoolean__getPlain(java.util.concurrent.atomic.AtomicBoolean a) { return a.get(); }
    public static void java_util_concurrent_atomic_AtomicBoolean__setPlain(java.util.concurrent.atomic.AtomicBoolean a, boolean v) { a.set(v); }
    public static boolean java_util_concurrent_atomic_AtomicBoolean__getOpaque(java.util.concurrent.atomic.AtomicBoolean a) { return a.get(); }
    public static void java_util_concurrent_atomic_AtomicBoolean__setOpaque(java.util.concurrent.atomic.AtomicBoolean a, boolean v) { a.set(v); }
    public static boolean java_util_concurrent_atomic_AtomicBoolean__getAcquire(java.util.concurrent.atomic.AtomicBoolean a) { return a.get(); }
    public static void java_util_concurrent_atomic_AtomicBoolean__setRelease(java.util.concurrent.atomic.AtomicBoolean a, boolean v) { a.set(v); }
    public static boolean java_util_concurrent_atomic_AtomicBoolean__compareAndExchange(java.util.concurrent.atomic.AtomicBoolean a, boolean e, boolean v) { for (;;) { boolean c = a.get(); if (c != e) return c; if (a.compareAndSet(e, v)) return e; } }
    public static boolean java_util_concurrent_atomic_AtomicBoolean__compareAndExchangeAcquire(java.util.concurrent.atomic.AtomicBoolean a, boolean e, boolean v) { for (;;) { boolean c = a.get(); if (c != e) return c; if (a.compareAndSet(e, v)) return e; } }
    public static boolean java_util_concurrent_atomic_AtomicBoolean__compareAndExchangeRelease(java.util.concurrent.atomic.AtomicBoolean a, boolean e, boolean v) { for (;;) { boolean c = a.get(); if (c != e) return c; if (a.compareAndSet(e, v)) return e; } }
    public static boolean java_util_concurrent_atomic_AtomicBoolean__weakCompareAndSetPlain(java.util.concurrent.atomic.AtomicBoolean a, boolean e, boolean v) { return a.compareAndSet(e, v); }
    public static boolean java_util_concurrent_atomic_AtomicBoolean__weakCompareAndSetVolatile(java.util.concurrent.atomic.AtomicBoolean a, boolean e, boolean v) { return a.compareAndSet(e, v); }
    public static boolean java_util_concurrent_atomic_AtomicBoolean__weakCompareAndSetAcquire(java.util.concurrent.atomic.AtomicBoolean a, boolean e, boolean v) { return a.compareAndSet(e, v); }
    public static boolean java_util_concurrent_atomic_AtomicBoolean__weakCompareAndSetRelease(java.util.concurrent.atomic.AtomicBoolean a, boolean e, boolean v) { return a.compareAndSet(e, v); }
    public static Object java_util_concurrent_atomic_AtomicReference__getPlain(java.util.concurrent.atomic.AtomicReference a) { return a.get(); }
    public static void java_util_concurrent_atomic_AtomicReference__setPlain(java.util.concurrent.atomic.AtomicReference a, Object v) { a.set(v); }
    public static Object java_util_concurrent_atomic_AtomicReference__getOpaque(java.util.concurrent.atomic.AtomicReference a) { return a.get(); }
    public static void java_util_concurrent_atomic_AtomicReference__setOpaque(java.util.concurrent.atomic.AtomicReference a, Object v) { a.set(v); }
    public static Object java_util_concurrent_atomic_AtomicReference__getAcquire(java.util.concurrent.atomic.AtomicReference a) { return a.get(); }
    public static void java_util_concurrent_atomic_AtomicReference__setRelease(java.util.concurrent.atomic.AtomicReference a, Object v) { a.set(v); }
    public static Object java_util_concurrent_atomic_AtomicReference__compareAndExchange(java.util.concurrent.atomic.AtomicReference a, Object e, Object v) { for (;;) { Object c = a.get(); if (c != e) return c; if (a.compareAndSet(e, v)) return e; } }
    public static Object java_util_concurrent_atomic_AtomicReference__compareAndExchangeAcquire(java.util.concurrent.atomic.AtomicReference a, Object e, Object v) { for (;;) { Object c = a.get(); if (c != e) return c; if (a.compareAndSet(e, v)) return e; } }
    public static Object java_util_concurrent_atomic_AtomicReference__compareAndExchangeRelease(java.util.concurrent.atomic.AtomicReference a, Object e, Object v) { for (;;) { Object c = a.get(); if (c != e) return c; if (a.compareAndSet(e, v)) return e; } }
    public static boolean java_util_concurrent_atomic_AtomicReference__weakCompareAndSetPlain(java.util.concurrent.atomic.AtomicReference a, Object e, Object v) { return a.compareAndSet(e, v); }
    public static boolean java_util_concurrent_atomic_AtomicReference__weakCompareAndSetVolatile(java.util.concurrent.atomic.AtomicReference a, Object e, Object v) { return a.compareAndSet(e, v); }
    public static boolean java_util_concurrent_atomic_AtomicReference__weakCompareAndSetAcquire(java.util.concurrent.atomic.AtomicReference a, Object e, Object v) { return a.compareAndSet(e, v); }
    public static boolean java_util_concurrent_atomic_AtomicReference__weakCompareAndSetRelease(java.util.concurrent.atomic.AtomicReference a, Object e, Object v) { return a.compareAndSet(e, v); }
    public static int java_util_concurrent_atomic_AtomicIntegerArray__getAndUpdate(java.util.concurrent.atomic.AtomicIntegerArray a, int i, IntUnaryOperator f) { int prev, next; do { prev = a.get(i); next = f.applyAsInt(prev); } while (!a.compareAndSet(i, prev, next)); return prev; }
    public static int java_util_concurrent_atomic_AtomicIntegerArray__updateAndGet(java.util.concurrent.atomic.AtomicIntegerArray a, int i, IntUnaryOperator f) { int prev, next; do { prev = a.get(i); next = f.applyAsInt(prev); } while (!a.compareAndSet(i, prev, next)); return next; }
    public static int java_util_concurrent_atomic_AtomicIntegerArray__getAndAccumulate(java.util.concurrent.atomic.AtomicIntegerArray a, int i, int x, IntBinaryOperator f) { int prev, next; do { prev = a.get(i); next = f.applyAsInt(prev, x); } while (!a.compareAndSet(i, prev, next)); return prev; }
    public static int java_util_concurrent_atomic_AtomicIntegerArray__accumulateAndGet(java.util.concurrent.atomic.AtomicIntegerArray a, int i, int x, IntBinaryOperator f) { int prev, next; do { prev = a.get(i); next = f.applyAsInt(prev, x); } while (!a.compareAndSet(i, prev, next)); return next; }
    public static int java_util_concurrent_atomic_AtomicIntegerArray__getPlain(java.util.concurrent.atomic.AtomicIntegerArray a, int i) { return a.get(i); }
    public static int java_util_concurrent_atomic_AtomicIntegerArray__getOpaque(java.util.concurrent.atomic.AtomicIntegerArray a, int i) { return a.get(i); }
    public static int java_util_concurrent_atomic_AtomicIntegerArray__getAcquire(java.util.concurrent.atomic.AtomicIntegerArray a, int i) { return a.get(i); }
    public static void java_util_concurrent_atomic_AtomicIntegerArray__setPlain(java.util.concurrent.atomic.AtomicIntegerArray a, int i, int v) { a.set(i, v); }
    public static void java_util_concurrent_atomic_AtomicIntegerArray__setOpaque(java.util.concurrent.atomic.AtomicIntegerArray a, int i, int v) { a.set(i, v); }
    public static void java_util_concurrent_atomic_AtomicIntegerArray__setRelease(java.util.concurrent.atomic.AtomicIntegerArray a, int i, int v) { a.set(i, v); }
    public static int java_util_concurrent_atomic_AtomicIntegerArray__compareAndExchange(java.util.concurrent.atomic.AtomicIntegerArray a, int i, int e, int v) { for (;;) { int c = a.get(i); if (c != e) return c; if (a.compareAndSet(i, e, v)) return e; } }
    public static int java_util_concurrent_atomic_AtomicIntegerArray__compareAndExchangeAcquire(java.util.concurrent.atomic.AtomicIntegerArray a, int i, int e, int v) { for (;;) { int c = a.get(i); if (c != e) return c; if (a.compareAndSet(i, e, v)) return e; } }
    public static int java_util_concurrent_atomic_AtomicIntegerArray__compareAndExchangeRelease(java.util.concurrent.atomic.AtomicIntegerArray a, int i, int e, int v) { for (;;) { int c = a.get(i); if (c != e) return c; if (a.compareAndSet(i, e, v)) return e; } }
    public static boolean java_util_concurrent_atomic_AtomicIntegerArray__weakCompareAndSetPlain(java.util.concurrent.atomic.AtomicIntegerArray a, int i, int e, int v) { return a.compareAndSet(i, e, v); }
    public static boolean java_util_concurrent_atomic_AtomicIntegerArray__weakCompareAndSetVolatile(java.util.concurrent.atomic.AtomicIntegerArray a, int i, int e, int v) { return a.compareAndSet(i, e, v); }
    public static boolean java_util_concurrent_atomic_AtomicIntegerArray__weakCompareAndSetAcquire(java.util.concurrent.atomic.AtomicIntegerArray a, int i, int e, int v) { return a.compareAndSet(i, e, v); }
    public static boolean java_util_concurrent_atomic_AtomicIntegerArray__weakCompareAndSetRelease(java.util.concurrent.atomic.AtomicIntegerArray a, int i, int e, int v) { return a.compareAndSet(i, e, v); }
    public static long java_util_concurrent_atomic_AtomicLongArray__getAndUpdate(java.util.concurrent.atomic.AtomicLongArray a, int i, LongUnaryOperator f) { long prev, next; do { prev = a.get(i); next = f.applyAsLong(prev); } while (!a.compareAndSet(i, prev, next)); return prev; }
    public static long java_util_concurrent_atomic_AtomicLongArray__updateAndGet(java.util.concurrent.atomic.AtomicLongArray a, int i, LongUnaryOperator f) { long prev, next; do { prev = a.get(i); next = f.applyAsLong(prev); } while (!a.compareAndSet(i, prev, next)); return next; }
    public static long java_util_concurrent_atomic_AtomicLongArray__getAndAccumulate(java.util.concurrent.atomic.AtomicLongArray a, int i, long x, LongBinaryOperator f) { long prev, next; do { prev = a.get(i); next = f.applyAsLong(prev, x); } while (!a.compareAndSet(i, prev, next)); return prev; }
    public static long java_util_concurrent_atomic_AtomicLongArray__accumulateAndGet(java.util.concurrent.atomic.AtomicLongArray a, int i, long x, LongBinaryOperator f) { long prev, next; do { prev = a.get(i); next = f.applyAsLong(prev, x); } while (!a.compareAndSet(i, prev, next)); return next; }
    public static long java_util_concurrent_atomic_AtomicLongArray__getPlain(java.util.concurrent.atomic.AtomicLongArray a, int i) { return a.get(i); }
    public static long java_util_concurrent_atomic_AtomicLongArray__getOpaque(java.util.concurrent.atomic.AtomicLongArray a, int i) { return a.get(i); }
    public static long java_util_concurrent_atomic_AtomicLongArray__getAcquire(java.util.concurrent.atomic.AtomicLongArray a, int i) { return a.get(i); }
    public static void java_util_concurrent_atomic_AtomicLongArray__setPlain(java.util.concurrent.atomic.AtomicLongArray a, int i, long v) { a.set(i, v); }
    public static void java_util_concurrent_atomic_AtomicLongArray__setOpaque(java.util.concurrent.atomic.AtomicLongArray a, int i, long v) { a.set(i, v); }
    public static void java_util_concurrent_atomic_AtomicLongArray__setRelease(java.util.concurrent.atomic.AtomicLongArray a, int i, long v) { a.set(i, v); }
    public static long java_util_concurrent_atomic_AtomicLongArray__compareAndExchange(java.util.concurrent.atomic.AtomicLongArray a, int i, long e, long v) { for (;;) { long c = a.get(i); if (c != e) return c; if (a.compareAndSet(i, e, v)) return e; } }
    public static long java_util_concurrent_atomic_AtomicLongArray__compareAndExchangeAcquire(java.util.concurrent.atomic.AtomicLongArray a, int i, long e, long v) { for (;;) { long c = a.get(i); if (c != e) return c; if (a.compareAndSet(i, e, v)) return e; } }
    public static long java_util_concurrent_atomic_AtomicLongArray__compareAndExchangeRelease(java.util.concurrent.atomic.AtomicLongArray a, int i, long e, long v) { for (;;) { long c = a.get(i); if (c != e) return c; if (a.compareAndSet(i, e, v)) return e; } }
    public static boolean java_util_concurrent_atomic_AtomicLongArray__weakCompareAndSetPlain(java.util.concurrent.atomic.AtomicLongArray a, int i, long e, long v) { return a.compareAndSet(i, e, v); }
    public static boolean java_util_concurrent_atomic_AtomicLongArray__weakCompareAndSetVolatile(java.util.concurrent.atomic.AtomicLongArray a, int i, long e, long v) { return a.compareAndSet(i, e, v); }
    public static boolean java_util_concurrent_atomic_AtomicLongArray__weakCompareAndSetAcquire(java.util.concurrent.atomic.AtomicLongArray a, int i, long e, long v) { return a.compareAndSet(i, e, v); }
    public static boolean java_util_concurrent_atomic_AtomicLongArray__weakCompareAndSetRelease(java.util.concurrent.atomic.AtomicLongArray a, int i, long e, long v) { return a.compareAndSet(i, e, v); }
    public static Object java_util_concurrent_atomic_AtomicReferenceArray__getAndUpdate(java.util.concurrent.atomic.AtomicReferenceArray a, int i, UnaryOperator f) { Object prev, next; do { prev = a.get(i); next = f.apply(prev); } while (!a.compareAndSet(i, prev, next)); return prev; }
    public static Object java_util_concurrent_atomic_AtomicReferenceArray__updateAndGet(java.util.concurrent.atomic.AtomicReferenceArray a, int i, UnaryOperator f) { Object prev, next; do { prev = a.get(i); next = f.apply(prev); } while (!a.compareAndSet(i, prev, next)); return next; }
    public static Object java_util_concurrent_atomic_AtomicReferenceArray__getAndAccumulate(java.util.concurrent.atomic.AtomicReferenceArray a, int i, Object x, BinaryOperator f) { Object prev, next; do { prev = a.get(i); next = f.apply(prev, x); } while (!a.compareAndSet(i, prev, next)); return prev; }
    public static Object java_util_concurrent_atomic_AtomicReferenceArray__accumulateAndGet(java.util.concurrent.atomic.AtomicReferenceArray a, int i, Object x, BinaryOperator f) { Object prev, next; do { prev = a.get(i); next = f.apply(prev, x); } while (!a.compareAndSet(i, prev, next)); return next; }
    public static Object java_util_concurrent_atomic_AtomicReferenceArray__getPlain(java.util.concurrent.atomic.AtomicReferenceArray a, int i) { return a.get(i); }
    public static Object java_util_concurrent_atomic_AtomicReferenceArray__getOpaque(java.util.concurrent.atomic.AtomicReferenceArray a, int i) { return a.get(i); }
    public static Object java_util_concurrent_atomic_AtomicReferenceArray__getAcquire(java.util.concurrent.atomic.AtomicReferenceArray a, int i) { return a.get(i); }
    public static void java_util_concurrent_atomic_AtomicReferenceArray__setPlain(java.util.concurrent.atomic.AtomicReferenceArray a, int i, Object v) { a.set(i, v); }
    public static void java_util_concurrent_atomic_AtomicReferenceArray__setOpaque(java.util.concurrent.atomic.AtomicReferenceArray a, int i, Object v) { a.set(i, v); }
    public static void java_util_concurrent_atomic_AtomicReferenceArray__setRelease(java.util.concurrent.atomic.AtomicReferenceArray a, int i, Object v) { a.set(i, v); }
    public static Object java_util_concurrent_atomic_AtomicReferenceArray__compareAndExchange(java.util.concurrent.atomic.AtomicReferenceArray a, int i, Object e, Object v) { for (;;) { Object c = a.get(i); if (c != e) return c; if (a.compareAndSet(i, e, v)) return e; } }
    public static Object java_util_concurrent_atomic_AtomicReferenceArray__compareAndExchangeAcquire(java.util.concurrent.atomic.AtomicReferenceArray a, int i, Object e, Object v) { for (;;) { Object c = a.get(i); if (c != e) return c; if (a.compareAndSet(i, e, v)) return e; } }
    public static Object java_util_concurrent_atomic_AtomicReferenceArray__compareAndExchangeRelease(java.util.concurrent.atomic.AtomicReferenceArray a, int i, Object e, Object v) { for (;;) { Object c = a.get(i); if (c != e) return c; if (a.compareAndSet(i, e, v)) return e; } }
    public static boolean java_util_concurrent_atomic_AtomicReferenceArray__weakCompareAndSetPlain(java.util.concurrent.atomic.AtomicReferenceArray a, int i, Object e, Object v) { return a.compareAndSet(i, e, v); }
    public static boolean java_util_concurrent_atomic_AtomicReferenceArray__weakCompareAndSetVolatile(java.util.concurrent.atomic.AtomicReferenceArray a, int i, Object e, Object v) { return a.compareAndSet(i, e, v); }
    public static boolean java_util_concurrent_atomic_AtomicReferenceArray__weakCompareAndSetAcquire(java.util.concurrent.atomic.AtomicReferenceArray a, int i, Object e, Object v) { return a.compareAndSet(i, e, v); }
    public static boolean java_util_concurrent_atomic_AtomicReferenceArray__weakCompareAndSetRelease(java.util.concurrent.atomic.AtomicReferenceArray a, int i, Object e, Object v) { return a.compareAndSet(i, e, v); }
    @SuppressWarnings({"unchecked", "rawtypes"}) public static int java_util_concurrent_atomic_AtomicIntegerFieldUpdater__getAndUpdate(java.util.concurrent.atomic.AtomicIntegerFieldUpdater a, Object o, IntUnaryOperator f) { int prev, next; do { prev = (int) a.get(o); next = (int) f.applyAsInt(prev); } while (!a.compareAndSet(o, prev, next)); return prev; }
    @SuppressWarnings({"unchecked", "rawtypes"}) public static int java_util_concurrent_atomic_AtomicIntegerFieldUpdater__updateAndGet(java.util.concurrent.atomic.AtomicIntegerFieldUpdater a, Object o, IntUnaryOperator f) { int prev, next; do { prev = (int) a.get(o); next = (int) f.applyAsInt(prev); } while (!a.compareAndSet(o, prev, next)); return next; }
    @SuppressWarnings({"unchecked", "rawtypes"}) public static int java_util_concurrent_atomic_AtomicIntegerFieldUpdater__getAndAccumulate(java.util.concurrent.atomic.AtomicIntegerFieldUpdater a, Object o, int x, IntBinaryOperator f) { int prev, next; do { prev = (int) a.get(o); next = (int) f.applyAsInt(prev, x); } while (!a.compareAndSet(o, prev, next)); return prev; }
    @SuppressWarnings({"unchecked", "rawtypes"}) public static int java_util_concurrent_atomic_AtomicIntegerFieldUpdater__accumulateAndGet(java.util.concurrent.atomic.AtomicIntegerFieldUpdater a, Object o, int x, IntBinaryOperator f) { int prev, next; do { prev = (int) a.get(o); next = (int) f.applyAsInt(prev, x); } while (!a.compareAndSet(o, prev, next)); return next; }
    @SuppressWarnings({"unchecked", "rawtypes"}) public static long java_util_concurrent_atomic_AtomicLongFieldUpdater__getAndUpdate(java.util.concurrent.atomic.AtomicLongFieldUpdater a, Object o, LongUnaryOperator f) { long prev, next; do { prev = (long) a.get(o); next = (long) f.applyAsLong(prev); } while (!a.compareAndSet(o, prev, next)); return prev; }
    @SuppressWarnings({"unchecked", "rawtypes"}) public static long java_util_concurrent_atomic_AtomicLongFieldUpdater__updateAndGet(java.util.concurrent.atomic.AtomicLongFieldUpdater a, Object o, LongUnaryOperator f) { long prev, next; do { prev = (long) a.get(o); next = (long) f.applyAsLong(prev); } while (!a.compareAndSet(o, prev, next)); return next; }
    @SuppressWarnings({"unchecked", "rawtypes"}) public static long java_util_concurrent_atomic_AtomicLongFieldUpdater__getAndAccumulate(java.util.concurrent.atomic.AtomicLongFieldUpdater a, Object o, long x, LongBinaryOperator f) { long prev, next; do { prev = (long) a.get(o); next = (long) f.applyAsLong(prev, x); } while (!a.compareAndSet(o, prev, next)); return prev; }
    @SuppressWarnings({"unchecked", "rawtypes"}) public static long java_util_concurrent_atomic_AtomicLongFieldUpdater__accumulateAndGet(java.util.concurrent.atomic.AtomicLongFieldUpdater a, Object o, long x, LongBinaryOperator f) { long prev, next; do { prev = (long) a.get(o); next = (long) f.applyAsLong(prev, x); } while (!a.compareAndSet(o, prev, next)); return next; }
    @SuppressWarnings({"unchecked", "rawtypes"}) public static Object java_util_concurrent_atomic_AtomicReferenceFieldUpdater__getAndUpdate(java.util.concurrent.atomic.AtomicReferenceFieldUpdater a, Object o, UnaryOperator f) { Object prev, next; do { prev = (Object) a.get(o); next = (Object) f.apply(prev); } while (!a.compareAndSet(o, prev, next)); return prev; }
    @SuppressWarnings({"unchecked", "rawtypes"}) public static Object java_util_concurrent_atomic_AtomicReferenceFieldUpdater__updateAndGet(java.util.concurrent.atomic.AtomicReferenceFieldUpdater a, Object o, UnaryOperator f) { Object prev, next; do { prev = (Object) a.get(o); next = (Object) f.apply(prev); } while (!a.compareAndSet(o, prev, next)); return next; }
    @SuppressWarnings({"unchecked", "rawtypes"}) public static Object java_util_concurrent_atomic_AtomicReferenceFieldUpdater__getAndAccumulate(java.util.concurrent.atomic.AtomicReferenceFieldUpdater a, Object o, Object x, BinaryOperator f) { Object prev, next; do { prev = (Object) a.get(o); next = (Object) f.apply(prev, x); } while (!a.compareAndSet(o, prev, next)); return prev; }
    @SuppressWarnings({"unchecked", "rawtypes"}) public static Object java_util_concurrent_atomic_AtomicReferenceFieldUpdater__accumulateAndGet(java.util.concurrent.atomic.AtomicReferenceFieldUpdater a, Object o, Object x, BinaryOperator f) { Object prev, next; do { prev = (Object) a.get(o); next = (Object) f.apply(prev, x); } while (!a.compareAndSet(o, prev, next)); return next; }

}
