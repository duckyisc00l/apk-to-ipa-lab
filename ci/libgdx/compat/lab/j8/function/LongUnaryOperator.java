package lab.j8.function;

/** java.util.function.LongUnaryOperator, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface LongUnaryOperator {
    long applyAsLong(long operand);
    default LongUnaryOperator compose(final LongUnaryOperator before) { if (before == null) throw new NullPointerException(); return new LongUnaryOperator() { public long applyAsLong(long v) { return LongUnaryOperator.this.applyAsLong(before.applyAsLong(v)); } }; }
    default LongUnaryOperator andThen(final LongUnaryOperator after) { if (after == null) throw new NullPointerException(); return new LongUnaryOperator() { public long applyAsLong(long v) { return after.applyAsLong(LongUnaryOperator.this.applyAsLong(v)); } }; }
    static LongUnaryOperator identity() { return new LongUnaryOperator() { public long applyAsLong(long v) { return v; } }; }
}
