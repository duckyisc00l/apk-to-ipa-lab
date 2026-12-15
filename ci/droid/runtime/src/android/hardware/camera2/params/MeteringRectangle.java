package android.hardware.camera2.params;

import android.graphics.Point;
import android.graphics.Rect;
import android.util.Size;

public final class MeteringRectangle {
    public static final int METERING_WEIGHT_MIN = 0, METERING_WEIGHT_MAX = 1000, METERING_WEIGHT_DONT_CARE = 0;
    private final int mX, mY, mW, mH, mWeight;
    public MeteringRectangle(int x, int y, int width, int height, int meteringWeight) {
        if (x < 0 || y < 0 || width < 0 || height < 0 || meteringWeight < 0 || meteringWeight > METERING_WEIGHT_MAX) throw new IllegalArgumentException("bad metering rectangle");
        mX = x; mY = y; mW = width; mH = height; mWeight = meteringWeight;
    }
    public MeteringRectangle(Point p, Size s, int w) { this(p.x, p.y, s.getWidth(), s.getHeight(), w); }
    public MeteringRectangle(Rect r, int w) { this(r.left, r.top, r.width(), r.height(), w); }
    public int getX() { return mX; }
    public int getY() { return mY; }
    public int getWidth() { return mW; }
    public int getHeight() { return mH; }
    public int getMeteringWeight() { return mWeight; }
    public Point getUpperLeftPoint() { return new Point(mX, mY); }
    public Size getSize() { return new Size(mW, mH); }
    public Rect getRect() { return new Rect(mX, mY, mX + mW, mY + mH); }
    public boolean equals(Object o) { return o instanceof MeteringRectangle && equals((MeteringRectangle) o); }
    public boolean equals(MeteringRectangle o) { return o != null && o.mX == mX && o.mY == mY && o.mW == mW && o.mH == mH && o.mWeight == mWeight; }
    public int hashCode() { return ((mX * 31 + mY) * 31 + mW) * 31 + mH * 7 + mWeight; }
    public String toString() { return "(x:" + mX + ", y:" + mY + ", w:" + mW + ", h:" + mH + ", wt:" + mWeight + ")"; }
}
