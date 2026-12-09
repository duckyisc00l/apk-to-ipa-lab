package lab.j8.function;

/** java.util.function.DoubleConsumer, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface DoubleConsumer {
    void accept(double value);
    default DoubleConsumer andThen(final DoubleConsumer after) { if (after == null) throw new NullPointerException(); return new DoubleConsumer() { public void accept(double v) { DoubleConsumer.this.accept(v); after.accept(v); } }; }
}
