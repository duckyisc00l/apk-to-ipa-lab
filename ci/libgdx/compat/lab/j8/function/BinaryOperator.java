package lab.j8.function;

/** java.util.function.BinaryOperator, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface BinaryOperator<T> extends BiFunction<T, T, T> {
    static <T> BinaryOperator<T> minBy(final java.util.Comparator<? super T> c) { if (c == null) throw new NullPointerException(); return new BinaryOperator<T>() { public T apply(T a, T b) { return c.compare(a, b) <= 0 ? a : b; } }; }
    static <T> BinaryOperator<T> maxBy(final java.util.Comparator<? super T> c) { if (c == null) throw new NullPointerException(); return new BinaryOperator<T>() { public T apply(T a, T b) { return c.compare(a, b) >= 0 ? a : b; } }; }
}
