package android.util;

public final class Rational extends Number implements Comparable<Rational> {
    private final int mN, mD;
    public Rational(int n, int d) { mN = n; mD = d; }
    public int getNumerator() { return mN; }
    public int getDenominator() { return mD; }
    public double doubleValue() { return mD == 0 ? Double.NaN : (double) mN / mD; }
    public float floatValue() { return (float) doubleValue(); }
    public int intValue() { return mD == 0 ? 0 : mN / mD; }
    public long longValue() { return intValue(); }
    public int compareTo(Rational o) { return Double.compare(doubleValue(), o.doubleValue()); }
    public String toString() { return mN + "/" + mD; }
}
