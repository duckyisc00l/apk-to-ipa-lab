package lab.j8.function;

/** java.util.function.IntToLongFunction, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface IntToLongFunction {
    long applyAsLong(int value);
}
