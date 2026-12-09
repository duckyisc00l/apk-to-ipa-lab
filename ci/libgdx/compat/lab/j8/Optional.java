package lab.j8;

import java.util.NoSuchElementException;
import lab.j8.function.*;

/** java.util.Optional, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
public final class Optional<T> {
    private static final Optional<?> EMPTY = new Optional<Object>(null);
    private final T value;
    private Optional(T v) { value = v; }
    @SuppressWarnings("unchecked") public static <T> Optional<T> empty() { return (Optional<T>) EMPTY; }
    public static <T> Optional<T> of(T v) { if (v == null) throw new NullPointerException(); return new Optional<T>(v); }
    public static <T> Optional<T> ofNullable(T v) { return v == null ? Optional.<T>empty() : new Optional<T>(v); }
    public T get() { if (value == null) throw new NoSuchElementException("No value present"); return value; }
    public T orElseThrow() { return get(); }
    public boolean isPresent() { return value != null; }
    public boolean isEmpty() { return value == null; }
    public void ifPresent(Consumer<? super T> c) { if (value != null) c.accept(value); }
    public void ifPresentOrElse(Consumer<? super T> c, Runnable r) { if (value != null) c.accept(value); else r.run(); }
    public Optional<T> filter(Predicate<? super T> p) { if (p == null) throw new NullPointerException(); return value == null || p.test(value) ? this : Optional.<T>empty(); }
    public <U> Optional<U> map(Function<? super T, ? extends U> f) { if (f == null) throw new NullPointerException(); return value == null ? Optional.<U>empty() : Optional.<U>ofNullable(f.apply(value)); }
    @SuppressWarnings("unchecked")
    public <U> Optional<U> flatMap(Function<? super T, ? extends Optional<? extends U>> f) { if (f == null) throw new NullPointerException(); if (value == null) return empty(); Optional<U> r = (Optional<U>) f.apply(value); if (r == null) throw new NullPointerException(); return r; }
    @SuppressWarnings("unchecked")
    public Optional<T> or(Supplier<? extends Optional<? extends T>> s) { if (value != null) return this; Optional<T> r = (Optional<T>) s.get(); if (r == null) throw new NullPointerException(); return r; }
    public lab.j8.stream.Stream<T> stream() { return value == null ? lab.j8.stream.Stream.<T>empty() : lab.j8.stream.Stream.of(value); }
    public T orElse(T other) { return value != null ? value : other; }
    public T orElseGet(Supplier<? extends T> s) { return value != null ? value : s.get(); }
    public <X extends Throwable> T orElseThrow(Supplier<? extends X> s) throws X { if (value != null) return value; throw s.get(); }
    @Override public boolean equals(Object o) { if (this == o) return true; if (!(o instanceof Optional)) return false; Object v = ((Optional<?>) o).value; return value == null ? v == null : value.equals(v); }
    @Override public int hashCode() { return value == null ? 0 : value.hashCode(); }
    @Override public String toString() { return value != null ? "Optional[" + value + "]" : "Optional.empty"; }
}
