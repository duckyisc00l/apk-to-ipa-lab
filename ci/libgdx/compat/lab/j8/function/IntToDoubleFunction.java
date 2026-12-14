package lab.j8.function;

/** java.util.function.IntToDoubleFunction, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface IntToDoubleFunction {
    double applyAsDouble(int value);
}
