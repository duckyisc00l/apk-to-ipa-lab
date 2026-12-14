package lab.j8;

/** java.util.concurrent.atomic.LongAdder (Java 8), which MobiVM's library lacks: one atomic long. Sums are exact; the
 *  JDK's version spreads writes over cells only to cut contention between many cores. */
public class LongAdder extends Number implements java.io.Serializable {
    private static final long serialVersionUID = 7249069246863182397L;
    final java.util.concurrent.atomic.AtomicLong v = new java.util.concurrent.atomic.AtomicLong();
    public LongAdder() {}
    public void add(long x) { v.addAndGet(x); }
    public void increment() { v.incrementAndGet(); }
    public void decrement() { v.decrementAndGet(); }
    public long sum() { return v.get(); }
    public void reset() { v.set(0); }
    public long sumThenReset() { return v.getAndSet(0); }
    public String toString() { return Long.toString(sum()); }
    public long longValue() { return sum(); }
    public int intValue() { return (int) sum(); }
    public float floatValue() { return (float) sum(); }
    public double doubleValue() { return (double) sum(); }
}
