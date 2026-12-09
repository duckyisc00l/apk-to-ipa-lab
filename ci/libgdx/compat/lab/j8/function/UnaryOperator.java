package lab.j8.function;

/** java.util.function.UnaryOperator, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface UnaryOperator<T> extends Function<T, T> {
    static <T> UnaryOperator<T> identity() { return new UnaryOperator<T>() { public T apply(T t) { return t; } }; }
}
