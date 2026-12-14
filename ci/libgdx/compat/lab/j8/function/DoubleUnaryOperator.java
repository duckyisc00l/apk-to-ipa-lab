package lab.j8.function;

/** java.util.function.DoubleUnaryOperator, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface DoubleUnaryOperator {
    double applyAsDouble(double operand);
    default DoubleUnaryOperator compose(final DoubleUnaryOperator before) { if (before == null) throw new NullPointerException(); return new DoubleUnaryOperator() { public double applyAsDouble(double v) { return DoubleUnaryOperator.this.applyAsDouble(before.applyAsDouble(v)); } }; }
    default DoubleUnaryOperator andThen(final DoubleUnaryOperator after) { if (after == null) throw new NullPointerException(); return new DoubleUnaryOperator() { public double applyAsDouble(double v) { return after.applyAsDouble(DoubleUnaryOperator.this.applyAsDouble(v)); } }; }
    static DoubleUnaryOperator identity() { return new DoubleUnaryOperator() { public double applyAsDouble(double v) { return v; } }; }
}
