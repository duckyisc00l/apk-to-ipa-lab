package lab.j8.function;

/** java.util.function.IntConsumer, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface IntConsumer {
    void accept(int value);
    default IntConsumer andThen(final IntConsumer after) { if (after == null) throw new NullPointerException(); return new IntConsumer() { public void accept(int v) { IntConsumer.this.accept(v); after.accept(v); } }; }
}
