package android.util;

public final class Size {
    private final int mW, mH;
    public Size(int w, int h) { mW = w; mH = h; }
    public int getWidth() { return mW; }
    public int getHeight() { return mH; }
    public static Size parseSize(String s) { String[] p = s.split("[x*]"); return new Size(Integer.parseInt(p[0].trim()), Integer.parseInt(p[1].trim())); }
    public boolean equals(Object o) { return o instanceof Size && ((Size) o).mW == mW && ((Size) o).mH == mH; }
    public int hashCode() { return mH ^ ((mW << 16) | (mW >>> 16)); }
    public String toString() { return mW + "x" + mH; }
}
