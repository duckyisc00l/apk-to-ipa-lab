package lab.j8.function;

/** java.util.function.Consumer, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface Consumer<T> {
    void accept(T t);
    default Consumer<T> andThen(final Consumer<? super T> after) { if (after == null) throw new NullPointerException(); return new Consumer<T>() { public void accept(T t) { Consumer.this.accept(t); after.accept(t); } }; }
}
