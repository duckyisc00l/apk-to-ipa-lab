package android.util;

/** IEEE 754 half-precision floats, as Android keeps them in a short. */
public final class Half extends Number implements Comparable<Half> {
    public static final short EPSILON = 0x1400, LOWEST_VALUE = (short) 0xfbff, MAX_VALUE = 0x7bff, MIN_NORMAL = 0x0400, MIN_VALUE = 0x0001,
            NaN = 0x7e00, NEGATIVE_INFINITY = (short) 0xfc00, NEGATIVE_ZERO = (short) 0x8000, POSITIVE_INFINITY = 0x7c00, POSITIVE_ZERO = 0x0000;
    public static final int SIZE = 16, MAX_EXPONENT = 15, MIN_EXPONENT = -14;
    private final short mValue;
    public Half(short v) { mValue = v; }
    public Half(float v) { mValue = toHalf(v); }
    public Half(double v) { mValue = toHalf((float) v); }
    public short halfValue() { return mValue; }
    public float floatValue() { return toFloat(mValue); }
    public double doubleValue() { return toFloat(mValue); }
    public int intValue() { return (int) toFloat(mValue); }
    public long longValue() { return (long) toFloat(mValue); }
    public int compareTo(Half o) { return Float.compare(floatValue(), o.floatValue()); }
    public boolean equals(Object o) { return o instanceof Half && ((Half) o).mValue == mValue; }
    public int hashCode() { return mValue; }
    public static Half valueOf(short h) { return new Half(h); }
    public static Half valueOf(float f) { return new Half(f); }
    public static float toFloat(short h) {
        int bits = h & 0xffff, s = bits & 0x8000, e = (bits >>> 10) & 0x1f, m = bits & 0x3ff, out;
        if (e == 0) {
            if (m == 0) out = 0;
            else { float f = m / 1024f * (1f / 16384f); return s != 0 ? -f : f; }
        } else if (e == 0x1f) out = 0x7f800000 | (m << 13);
        else out = ((e - 15 + 127) << 23) | (m << 13);
        return Float.intBitsToFloat((s << 16) | out);
    }
    public static short toHalf(float f) {
        int bits = Float.floatToRawIntBits(f), s = (bits >>> 16) & 0x8000, e = ((bits >>> 23) & 0xff) - 127 + 15, m = bits & 0x7fffff;
        if (((bits >>> 23) & 0xff) == 0xff) return (short) (s | 0x7c00 | (m != 0 ? 0x200 : 0));
        if (e >= 0x1f) return (short) (s | 0x7c00);
        if (e <= 0) { if (e < -10) return (short) s; m = (m | 0x800000) >> (1 - e); return (short) (s | ((m + 0x1000) >> 13)); }
        return (short) (s | (e << 10) | ((m + 0x1000) >> 13));
    }
    public static int toIntBits(short h) { return h & 0xffff; }
    public static short intBitsToHalf(int b) { return (short) b; }
    public static boolean isNaN(short h) { return (h & 0x7fff) > 0x7c00; }
    public static boolean isInfinite(short h) { return (h & 0x7fff) == 0x7c00; }
    public static String toString(short h) { return Float.toString(toFloat(h)); }
}
