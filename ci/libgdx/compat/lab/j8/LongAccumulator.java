package lab.j8;

import lab.j8.function.LongBinaryOperator;

/** java.util.concurrent.atomic.LongAccumulator (Java 8), over one atomic long. */
public class LongAccumulator extends Number implements java.io.Serializable {
    private static final long serialVersionUID = 7249069246863182397L;
    private final LongBinaryOperator f; private final long identity;
    private final java.util.concurrent.atomic.AtomicLong v;
    public LongAccumulator(LongBinaryOperator f, long identity) { this.f = f; this.identity = identity; v = new java.util.concurrent.atomic.AtomicLong(identity); }
    public void accumulate(long x) { long p, n; do { p = v.get(); n = f.applyAsLong(p, x); } while (p != n && !v.compareAndSet(p, n)); }
    public long get() { return v.get(); }
    public void reset() { v.set(identity); }
    public long getThenReset() { return v.getAndSet(identity); }
    public String toString() { return Long.toString(get()); }
    public long longValue() { return get(); }
    public int intValue() { return (int) get(); }
    public float floatValue() { return (float) get(); }
    public double doubleValue() { return (double) get(); }
}
