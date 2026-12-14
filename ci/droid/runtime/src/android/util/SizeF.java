package android.util;

public final class SizeF {
    private final float mW, mH;
    public SizeF(float w, float h) { mW = w; mH = h; }
    public float getWidth() { return mW; }
    public float getHeight() { return mH; }
    public boolean equals(Object o) { return o instanceof SizeF && ((SizeF) o).mW == mW && ((SizeF) o).mH == mH; }
    public int hashCode() { return Float.floatToIntBits(mW) ^ Float.floatToIntBits(mH); }
    public String toString() { return mW + "x" + mH; }
}
