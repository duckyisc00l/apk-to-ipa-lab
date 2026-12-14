package lab.j8.function;

/** java.util.function.BiFunction, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface BiFunction<T, U, R> {
    R apply(T t, U u);
    default <V> BiFunction<T, U, V> andThen(final Function<? super R, ? extends V> after) { if (after == null) throw new NullPointerException(); return new BiFunction<T, U, V>() { public V apply(T t, U u) { return after.apply(BiFunction.this.apply(t, u)); } }; }
}
