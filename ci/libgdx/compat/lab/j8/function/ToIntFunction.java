package lab.j8.function;

/** java.util.function.ToIntFunction, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface ToIntFunction<T> {
    int applyAsInt(T value);
}
