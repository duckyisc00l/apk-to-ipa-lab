package lab.j8;

import lab.j8.function.DoubleBinaryOperator;

/** java.util.concurrent.atomic.DoubleAccumulator (Java 8), over one atomic long holding the double's bits. */
public class DoubleAccumulator extends Number implements java.io.Serializable {
    private static final long serialVersionUID = 7249069246863182397L;
    private final DoubleBinaryOperator f; private final long identity;
    private final java.util.concurrent.atomic.AtomicLong v;
    public DoubleAccumulator(DoubleBinaryOperator f, double identity) { this.f = f; this.identity = Double.doubleToRawLongBits(identity); v = new java.util.concurrent.atomic.AtomicLong(this.identity); }
    public void accumulate(double x) { long p, n; do { p = v.get(); n = Double.doubleToRawLongBits(f.applyAsDouble(Double.longBitsToDouble(p), x)); } while (p != n && !v.compareAndSet(p, n)); }
    public double get() { return Double.longBitsToDouble(v.get()); }
    public void reset() { v.set(identity); }
    public double getThenReset() { return Double.longBitsToDouble(v.getAndSet(identity)); }
    public String toString() { return Double.toString(get()); }
    public double doubleValue() { return get(); }
    public long longValue() { return (long) get(); }
    public int intValue() { return (int) get(); }
    public float floatValue() { return (float) get(); }
}
