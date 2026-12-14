package android.graphics;

public class PointF implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<PointF> CREATOR = new android.os.Parcel.lab$Ref<PointF>(PointF.class);
    public float x, y;
    public PointF() {}
    public PointF(float x, float y) { this.x = x; this.y = y; }
    public PointF(Point p) { x = p.x; y = p.y; }
    public PointF(PointF p) { x = p.x; y = p.y; }
    public final void set(float x, float y) { this.x = x; this.y = y; }
    public final void set(PointF p) { x = p.x; y = p.y; }
    public final void negate() { x = -x; y = -y; }
    public final void offset(float dx, float dy) { x += dx; y += dy; }
    public final boolean equals(float x, float y) { return this.x == x && this.y == y; }
    public final float length() { return (float) Math.hypot(x, y); }
    public static float length(float x, float y) { return (float) Math.hypot(x, y); }
    public boolean equals(Object o) { return o instanceof PointF && ((PointF) o).x == x && ((PointF) o).y == y; }
    public int hashCode() { return Float.floatToIntBits(x) * 31 + Float.floatToIntBits(y); }
    public String toString() { return "PointF(" + x + ", " + y + ")"; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); }
}
