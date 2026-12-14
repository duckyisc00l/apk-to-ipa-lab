package lab.j8.function;

/** java.util.function.IntUnaryOperator, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface IntUnaryOperator {
    int applyAsInt(int operand);
    default IntUnaryOperator compose(final IntUnaryOperator before) { if (before == null) throw new NullPointerException(); return new IntUnaryOperator() { public int applyAsInt(int v) { return IntUnaryOperator.this.applyAsInt(before.applyAsInt(v)); } }; }
    default IntUnaryOperator andThen(final IntUnaryOperator after) { if (after == null) throw new NullPointerException(); return new IntUnaryOperator() { public int applyAsInt(int v) { return after.applyAsInt(IntUnaryOperator.this.applyAsInt(v)); } }; }
    static IntUnaryOperator identity() { return new IntUnaryOperator() { public int applyAsInt(int v) { return v; } }; }
}
