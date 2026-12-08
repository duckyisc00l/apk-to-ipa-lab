package android.graphics;

public final class Rect implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<Rect> CREATOR = new android.os.Parcel.lab$Ref<Rect>(Rect.class);
    public int left, top, right, bottom;
    public Rect() {}
    public Rect(int l, int t, int r, int b) { left = l; top = t; right = r; bottom = b; }
    public Rect(Rect r) { if (r != null) set(r); }
    public boolean isEmpty() { return left >= right || top >= bottom; }
    public final int width() { return right - left; }
    public final int height() { return bottom - top; }
    public final int centerX() { return (left + right) >> 1; }
    public final int centerY() { return (top + bottom) >> 1; }
    public final float exactCenterX() { return (left + right) * 0.5f; }
    public final float exactCenterY() { return (top + bottom) * 0.5f; }
    public void setEmpty() { left = right = top = bottom = 0; }
    public void set(int l, int t, int r, int b) { left = l; top = t; right = r; bottom = b; }
    public void set(Rect s) { left = s.left; top = s.top; right = s.right; bottom = s.bottom; }
    public void offset(int dx, int dy) { left += dx; top += dy; right += dx; bottom += dy; }
    public void offsetTo(int x, int y) { right += x - left; bottom += y - top; left = x; top = y; }
    public void inset(int dx, int dy) { left += dx; top += dy; right -= dx; bottom -= dy; }
    public void inset(int l, int t, int r, int b) { left += l; top += t; right -= r; bottom -= b; }
    public boolean contains(int x, int y) { return left < right && top < bottom && x >= left && x < right && y >= top && y < bottom; }
    public boolean contains(int l, int t, int r, int b) { return left < right && top < bottom && left <= l && top <= t && right >= r && bottom >= b; }
    public boolean contains(Rect r) { return contains(r.left, r.top, r.right, r.bottom); }
    public boolean intersect(int l, int t, int r, int b) { if (left < r && l < right && top < b && t < bottom) { if (left < l) left = l; if (top < t) top = t; if (right > r) right = r; if (bottom > b) bottom = b; return true; } return false; }
    public boolean intersect(Rect r) { return intersect(r.left, r.top, r.right, r.bottom); }
    public boolean intersects(int l, int t, int r, int b) { return left < r && l < right && top < b && t < bottom; }
    public static boolean intersects(Rect a, Rect b) { return a.left < b.right && b.left < a.right && a.top < b.bottom && b.top < a.bottom; }
    public boolean setIntersect(Rect a, Rect b) { if (intersects(a, b)) { set(Math.max(a.left, b.left), Math.max(a.top, b.top), Math.min(a.right, b.right), Math.min(a.bottom, b.bottom)); return true; } return false; }
    public void union(int l, int t, int r, int b) { if (l >= r || t >= b) return; if (isEmpty()) { set(l, t, r, b); return; } left = Math.min(left, l); top = Math.min(top, t); right = Math.max(right, r); bottom = Math.max(bottom, b); }
    public void union(Rect r) { union(r.left, r.top, r.right, r.bottom); }
    public void union(int x, int y) { if (x < left) left = x; else if (x > right) right = x; if (y < top) top = y; else if (y > bottom) bottom = y; }
    public void sort() { if (left > right) { int t = left; left = right; right = t; } if (top > bottom) { int t = top; top = bottom; bottom = t; } }
    public void scale(float s) { if (s != 1) { left = (int) (left * s + 0.5f); top = (int) (top * s + 0.5f); right = (int) (right * s + 0.5f); bottom = (int) (bottom * s + 0.5f); } }
    public String flattenToString() { return left + " " + top + " " + right + " " + bottom; }
    public static Rect unflattenFromString(String s) { String[] p = s.split(" "); return p.length != 4 ? null : new Rect(Integer.parseInt(p[0]), Integer.parseInt(p[1]), Integer.parseInt(p[2]), Integer.parseInt(p[3])); }
    public String toShortString() { return "[" + left + "," + top + "][" + right + "," + bottom + "]"; }
    public boolean equals(Object o) { if (!(o instanceof Rect)) return false; Rect r = (Rect) o; return left == r.left && top == r.top && right == r.right && bottom == r.bottom; }
    public int hashCode() { return 31 * (31 * (31 * left + top) + right) + bottom; }
    public String toString() { return "Rect(" + left + ", " + top + " - " + right + ", " + bottom + ")"; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); }
}
