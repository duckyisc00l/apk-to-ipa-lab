package lab.j8.function;

/** java.util.function.LongToDoubleFunction, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface LongToDoubleFunction {
    double applyAsDouble(long value);
}
