package lab.j8;

/** java.util.concurrent.atomic.DoubleAdder (Java 8), over one atomic long holding the double's bits. */
public class DoubleAdder extends Number implements java.io.Serializable {
    private static final long serialVersionUID = 7249069246863182397L;
    final java.util.concurrent.atomic.AtomicLong v = new java.util.concurrent.atomic.AtomicLong(Double.doubleToRawLongBits(0.0));
    public DoubleAdder() {}
    public void add(double x) { long p, n; do { p = v.get(); n = Double.doubleToRawLongBits(Double.longBitsToDouble(p) + x); } while (!v.compareAndSet(p, n)); }
    public double sum() { return Double.longBitsToDouble(v.get()); }
    public void reset() { v.set(Double.doubleToRawLongBits(0.0)); }
    public double sumThenReset() { return Double.longBitsToDouble(v.getAndSet(Double.doubleToRawLongBits(0.0))); }
    public String toString() { return Double.toString(sum()); }
    public double doubleValue() { return sum(); }
    public long longValue() { return (long) sum(); }
    public int intValue() { return (int) sum(); }
    public float floatValue() { return (float) sum(); }
}
