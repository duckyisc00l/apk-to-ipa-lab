package lab.j8.function;

/** java.util.function.LongFunction, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface LongFunction<R> {
    R apply(long value);
}
