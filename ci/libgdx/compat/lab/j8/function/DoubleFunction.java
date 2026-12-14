package lab.j8.function;

/** java.util.function.DoubleFunction, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface DoubleFunction<R> {
    R apply(double value);
}
