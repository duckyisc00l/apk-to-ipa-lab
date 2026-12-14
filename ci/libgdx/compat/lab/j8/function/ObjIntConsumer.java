package lab.j8.function;

/** java.util.function.ObjIntConsumer, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface ObjIntConsumer<T> {
    void accept(T t, int value);
}
