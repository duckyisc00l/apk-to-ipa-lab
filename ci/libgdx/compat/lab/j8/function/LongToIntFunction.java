package lab.j8.function;

/** java.util.function.LongToIntFunction, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface LongToIntFunction {
    int applyAsInt(long value);
}
