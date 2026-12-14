package lab.j8.function;

/** java.util.function.ToLongFunction, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface ToLongFunction<T> {
    long applyAsLong(T value);
}
