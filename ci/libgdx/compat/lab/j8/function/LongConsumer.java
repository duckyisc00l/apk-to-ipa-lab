package lab.j8.function;

/** java.util.function.LongConsumer, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface LongConsumer {
    void accept(long value);
    default LongConsumer andThen(final LongConsumer after) { if (after == null) throw new NullPointerException(); return new LongConsumer() { public void accept(long v) { LongConsumer.this.accept(v); after.accept(v); } }; }
}
