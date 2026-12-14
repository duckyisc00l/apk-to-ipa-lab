package android.graphics;

public class Region {
    public enum Op { DIFFERENCE, INTERSECT, UNION, XOR, REVERSE_DIFFERENCE, REPLACE }
    private final Rect mBounds = new Rect();
    public Region() {}
    public Region(Rect r) { mBounds.set(r); }
    public Region(int l, int t, int r, int b) { mBounds.set(l, t, r, b); }
    public boolean set(Rect r) { mBounds.set(r); return !r.isEmpty(); }
    public boolean set(int l, int t, int r, int b) { mBounds.set(l, t, r, b); return !mBounds.isEmpty(); }
    public void setEmpty() { mBounds.setEmpty(); }
    public boolean setPath(Path p, Region clip) { RectF b = new RectF(); p.computeBounds(b, true); b.roundOut(mBounds); return !mBounds.isEmpty(); }
    public boolean isEmpty() { return mBounds.isEmpty(); }
    public boolean isRect() { return true; }
    public Rect getBounds() { return new Rect(mBounds); }
    public boolean getBounds(Rect r) { r.set(mBounds); return !mBounds.isEmpty(); }
    public boolean contains(int x, int y) { return mBounds.contains(x, y); }
    public boolean op(Region r, Op op) { return op(r == null ? new Rect() : r.getBounds(), op); }
    public boolean op(Rect r, Op op) { if (op == Op.UNION) mBounds.union(r); else if (op == Op.INTERSECT) return mBounds.intersect(r); else if (op == Op.REPLACE) mBounds.set(r); return !mBounds.isEmpty(); }
    public boolean op(int l, int t, int r, int b, Op op) { return op(new Rect(l, t, r, b), op); }
    public boolean union(Rect r) { return op(r, Op.UNION); }
    public boolean quickReject(Rect r) { return !Rect.intersects(mBounds, r); }
}
