package lab.j8.function;

/** java.util.function.DoubleToLongFunction, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface DoubleToLongFunction {
    long applyAsLong(double value);
}
