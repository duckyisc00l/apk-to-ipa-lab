package android.graphics;

public class Point implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<Point> CREATOR = new android.os.Parcel.lab$Ref<Point>(Point.class);
    public int x, y;
    public Point() {}
    public Point(int x, int y) { this.x = x; this.y = y; }
    public Point(Point p) { x = p.x; y = p.y; }
    public void set(int x, int y) { this.x = x; this.y = y; }
    public final void negate() { x = -x; y = -y; }
    public final void offset(int dx, int dy) { x += dx; y += dy; }
    public final boolean equals(int x, int y) { return this.x == x && this.y == y; }
    public boolean equals(Object o) { return o instanceof Point && ((Point) o).x == x && ((Point) o).y == y; }
    public int hashCode() { return 31 * x + y; }
    public String toString() { return "Point(" + x + ", " + y + ")"; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); }
}
