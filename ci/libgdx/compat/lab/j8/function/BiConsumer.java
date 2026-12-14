package lab.j8.function;

/** java.util.function.BiConsumer, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface BiConsumer<T, U> {
    void accept(T t, U u);
    default BiConsumer<T, U> andThen(final BiConsumer<? super T, ? super U> after) { if (after == null) throw new NullPointerException(); return new BiConsumer<T, U>() { public void accept(T t, U u) { BiConsumer.this.accept(t, u); after.accept(t, u); } }; }
}
