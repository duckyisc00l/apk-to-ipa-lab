package lab.j8.function;

/** java.util.function.DoubleToIntFunction, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface DoubleToIntFunction {
    int applyAsInt(double value);
}
