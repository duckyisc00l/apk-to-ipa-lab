package lab.j8.function;

/** java.util.function.ObjLongConsumer, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface ObjLongConsumer<T> {
    void accept(T t, long value);
}
