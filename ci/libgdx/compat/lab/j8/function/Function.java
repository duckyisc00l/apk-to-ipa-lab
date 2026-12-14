package lab.j8.function;

/** java.util.function.Function, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface Function<T, R> {
    R apply(T t);
    default <V> Function<V, R> compose(final Function<? super V, ? extends T> before) { if (before == null) throw new NullPointerException(); return new Function<V, R>() { public R apply(V v) { return Function.this.apply(before.apply(v)); } }; }
    default <V> Function<T, V> andThen(final Function<? super R, ? extends V> after) { if (after == null) throw new NullPointerException(); return new Function<T, V>() { public V apply(T t) { return after.apply(Function.this.apply(t)); } }; }
    static <T> Function<T, T> identity() { return new Function<T, T>() { public T apply(T t) { return t; } }; }
}
