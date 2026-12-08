package android.util;

public final class Range<T extends Comparable<? super T>> {
    private final T mLower, mUpper;
    public Range(T lower, T upper) { if (lower == null || upper == null) throw new NullPointerException(); if (lower.compareTo(upper) > 0) throw new IllegalArgumentException("lower must be less than or equal to upper"); mLower = lower; mUpper = upper; }
    public static <T extends Comparable<? super T>> Range<T> create(T lower, T upper) { return new Range<T>(lower, upper); }
    public T getLower() { return mLower; }
    public T getUpper() { return mUpper; }
    public boolean contains(T v) { return v.compareTo(mLower) >= 0 && v.compareTo(mUpper) <= 0; }
    public boolean contains(Range<T> r) { return r.mLower.compareTo(mLower) >= 0 && r.mUpper.compareTo(mUpper) <= 0; }
    public T clamp(T v) { return v.compareTo(mLower) < 0 ? mLower : v.compareTo(mUpper) > 0 ? mUpper : v; }
    public Range<T> intersect(Range<T> r) { T lo = mLower.compareTo(r.mLower) >= 0 ? mLower : r.mLower, hi = mUpper.compareTo(r.mUpper) <= 0 ? mUpper : r.mUpper; return new Range<T>(lo, hi); }
    public Range<T> intersect(T lower, T upper) { return intersect(new Range<T>(lower, upper)); }
    public Range<T> extend(Range<T> r) { T lo = mLower.compareTo(r.mLower) <= 0 ? mLower : r.mLower, hi = mUpper.compareTo(r.mUpper) >= 0 ? mUpper : r.mUpper; return new Range<T>(lo, hi); }
    public Range<T> extend(T v) { return extend(new Range<T>(v, v)); }
    @Override public boolean equals(Object o) { return o instanceof Range && ((Range<?>) o).mLower.equals(mLower) && ((Range<?>) o).mUpper.equals(mUpper); }
    @Override public int hashCode() { return mLower.hashCode() * 31 + mUpper.hashCode(); }
    @Override public String toString() { return "[" + mLower + ", " + mUpper + "]"; }
}
