package lab.j8.function;

/** java.util.function.IntFunction, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface IntFunction<R> {
    R apply(int value);
}
