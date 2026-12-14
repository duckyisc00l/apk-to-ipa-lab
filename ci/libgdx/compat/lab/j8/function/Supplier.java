package lab.j8.function;

/** java.util.function.Supplier, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface Supplier<T> {
    T get();
}
