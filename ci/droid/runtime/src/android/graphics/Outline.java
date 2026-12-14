package android.graphics;

public final class Outline {
    public final Rect lab$rect = new Rect(); public float lab$radius; private float mAlpha = 1;
    public Outline() {}
    public Outline(Outline src) { set(src); }
    public void set(Outline src) { lab$rect.set(src.lab$rect); lab$radius = src.lab$radius; mAlpha = src.mAlpha; }
    public void setEmpty() { lab$rect.setEmpty(); }
    public boolean isEmpty() { return lab$rect.isEmpty(); }
    public void setRect(int l, int t, int r, int b) { lab$rect.set(l, t, r, b); lab$radius = 0; }
    public void setRect(Rect r) { setRect(r.left, r.top, r.right, r.bottom); }
    public void setRoundRect(int l, int t, int r, int b, float radius) { lab$rect.set(l, t, r, b); lab$radius = radius; }
    public void setRoundRect(Rect r, float radius) { setRoundRect(r.left, r.top, r.right, r.bottom, radius); }
    public void setOval(int l, int t, int r, int b) { setRoundRect(l, t, r, b, Math.min(r - l, b - t) / 2f); }
    public void setOval(Rect r) { setOval(r.left, r.top, r.right, r.bottom); }
    public void setConvexPath(Path p) {}
    public void setPath(Path p) {}
    public void setAlpha(float a) { mAlpha = a; }
    public float getAlpha() { return mAlpha; }
    public float getRadius() { return lab$radius; }
    public boolean getRect(Rect out) { out.set(lab$rect); return true; }
    public boolean canClip() { return true; }
    public void offset(int dx, int dy) { lab$rect.offset(dx, dy); }
}
