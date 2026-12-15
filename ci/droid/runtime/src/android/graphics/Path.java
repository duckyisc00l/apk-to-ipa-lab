package android.graphics;

import java.util.*;

/** A path kept as sub-paths of points (curves and arcs are flattened into short lines). */
public class Path {
    public enum FillType { WINDING, EVEN_ODD, INVERSE_WINDING, INVERSE_EVEN_ODD }
    public enum Direction { CW, CCW }
    public enum Op { DIFFERENCE, INTERSECT, UNION, XOR, REVERSE_DIFFERENCE }
    static final class Sub { float[] xy = new float[32]; int n; boolean closed; void add(float x, float y) { if (n * 2 + 2 > xy.length) xy = Arrays.copyOf(xy, xy.length * 2); xy[n * 2] = x; xy[n * 2 + 1] = y; n++; } }
    final List<Sub> subs = new ArrayList<Sub>();
    private float lx, ly;
    private FillType mFill = FillType.WINDING;
    public Path() {}
    public Path(Path src) { set(src); }
    public void set(Path src) { subs.clear(); for (Sub s : src.subs) { Sub c = new Sub(); c.xy = Arrays.copyOf(s.xy, s.xy.length); c.n = s.n; c.closed = s.closed; subs.add(c); } lx = src.lx; ly = src.ly; mFill = src.mFill; }
    public void reset() { subs.clear(); lx = ly = 0; }
    public void rewind() { reset(); }
    public boolean isEmpty() { for (Sub s : subs) if (s.n > 0) return false; return true; }
    public boolean isRect(RectF r) { return false; }
    public boolean isConvex() { return true; }
    public FillType getFillType() { return mFill; }
    public void setFillType(FillType f) { mFill = f; }
    public boolean isInverseFillType() { return false; }
    public void toggleInverseFillType() {}
    private Sub cur() { if (subs.isEmpty() || subs.get(subs.size() - 1).closed) { Sub s = new Sub(); s.add(lx, ly); subs.add(s); } return subs.get(subs.size() - 1); }
    public void moveTo(float x, float y) { Sub s = new Sub(); s.add(x, y); subs.add(s); lx = x; ly = y; }
    public void rMoveTo(float dx, float dy) { moveTo(lx + dx, ly + dy); }
    public void lineTo(float x, float y) { cur().add(x, y); lx = x; ly = y; }
    public void rLineTo(float dx, float dy) { lineTo(lx + dx, ly + dy); }
    public void quadTo(float x1, float y1, float x2, float y2) {
        Sub s = cur(); float x0 = lx, y0 = ly;
        for (int i = 1; i <= 16; i++) { float t = i / 16f, u = 1 - t; s.add(u * u * x0 + 2 * u * t * x1 + t * t * x2, u * u * y0 + 2 * u * t * y1 + t * t * y2); }
        lx = x2; ly = y2;
    }
    public void rQuadTo(float dx1, float dy1, float dx2, float dy2) { quadTo(lx + dx1, ly + dy1, lx + dx2, ly + dy2); }
    public void cubicTo(float x1, float y1, float x2, float y2, float x3, float y3) {
        Sub s = cur(); float x0 = lx, y0 = ly;
        for (int i = 1; i <= 24; i++) { float t = i / 24f, u = 1 - t; s.add(u * u * u * x0 + 3 * u * u * t * x1 + 3 * u * t * t * x2 + t * t * t * x3, u * u * u * y0 + 3 * u * u * t * y1 + 3 * u * t * t * y2 + t * t * t * y3); }
        lx = x3; ly = y3;
    }
    public void rCubicTo(float a, float b, float c, float d, float e, float f) { cubicTo(lx + a, ly + b, lx + c, ly + d, lx + e, ly + f); }
    public void arcTo(RectF oval, float startAngle, float sweepAngle, boolean forceMoveTo) { arcTo(oval.left, oval.top, oval.right, oval.bottom, startAngle, sweepAngle, forceMoveTo); }
    public void arcTo(RectF oval, float startAngle, float sweepAngle) { arcTo(oval, startAngle, sweepAngle, false); }
    public void arcTo(float l, float t, float r, float b, float start, float sweep, boolean forceMoveTo) {
        float cx = (l + r) / 2, cy = (t + b) / 2, rx = (r - l) / 2, ry = (b - t) / 2;
        int steps = Math.max(2, (int) Math.ceil(Math.abs(sweep) / 6));
        for (int i = 0; i <= steps; i++) {
            double a = Math.toRadians(start + sweep * i / steps);
            float x = cx + (float) (rx * Math.cos(a)), y = cy + (float) (ry * Math.sin(a));
            if (i == 0 && (forceMoveTo || subs.isEmpty())) moveTo(x, y); else lineTo(x, y);
        }
    }
    public void close() { if (!subs.isEmpty()) { Sub s = subs.get(subs.size() - 1); s.closed = true; if (s.n > 0) { lx = s.xy[0]; ly = s.xy[1]; } } }
    public void addRect(float l, float t, float r, float b, Direction d) { moveTo(l, t); lineTo(r, t); lineTo(r, b); lineTo(l, b); close(); }
    public void addRect(RectF r, Direction d) { addRect(r.left, r.top, r.right, r.bottom, d); }
    public void addOval(float l, float t, float r, float b, Direction d) { arcTo(l, t, r, b, 0, 360, true); close(); }
    public void addOval(RectF o, Direction d) { addOval(o.left, o.top, o.right, o.bottom, d); }
    public void addCircle(float x, float y, float r, Direction d) { addOval(x - r, y - r, x + r, y + r, d); }
    public void addArc(RectF o, float start, float sweep) { arcTo(o, start, sweep, true); }
    public void addArc(float l, float t, float r, float b, float start, float sweep) { arcTo(l, t, r, b, start, sweep, true); }
    public void addRoundRect(RectF rect, float rx, float ry, Direction d) { addRoundRect(rect.left, rect.top, rect.right, rect.bottom, rx, ry, d); }
    public void addRoundRect(float l, float t, float r, float b, float rx, float ry, Direction d) {
        rx = Math.min(rx, (r - l) / 2); ry = Math.min(ry, (b - t) / 2);
        moveTo(l + rx, t); lineTo(r - rx, t); arcTo(r - 2 * rx, t, r, t + 2 * ry, -90, 90, false); lineTo(r, b - ry);
        arcTo(r - 2 * rx, b - 2 * ry, r, b, 0, 90, false); lineTo(l + rx, b); arcTo(l, b - 2 * ry, l + 2 * rx, b, 90, 90, false);
        lineTo(l, t + ry); arcTo(l, t, l + 2 * rx, t + 2 * ry, 180, 90, false); close();
    }
    public void addRoundRect(RectF rect, float[] radii, Direction d) { addRoundRect(rect, radii.length > 0 ? radii[0] : 0, radii.length > 1 ? radii[1] : 0, d); }
    public void addRoundRect(float l, float t, float r, float b, float[] radii, Direction d) { addRoundRect(new RectF(l, t, r, b), radii, d); }
    /** API 34: the outline as moves, lines and closes (curves are kept as short lines here) */
    public PathIterator getPathIterator() { return new PathIterator(this); }
    public void addPath(Path src) { for (Sub s : src.subs) { Sub c = new Sub(); c.xy = Arrays.copyOf(s.xy, s.xy.length); c.n = s.n; c.closed = s.closed; subs.add(c); } }
    public void addPath(Path src, float dx, float dy) { Path p = new Path(src); p.offset(dx, dy); addPath(p); }
    public void addPath(Path src, Matrix m) { Path p = new Path(src); p.transform(m); addPath(p); }
    public void offset(float dx, float dy) { for (Sub s : subs) for (int i = 0; i < s.n; i++) { s.xy[i * 2] += dx; s.xy[i * 2 + 1] += dy; } lx += dx; ly += dy; }
    public void offset(float dx, float dy, Path dst) { if (dst != null) { dst.set(this); dst.offset(dx, dy); } else offset(dx, dy); }
    public void transform(Matrix m) { for (Sub s : subs) m.mapPoints(s.xy, 0, s.xy, 0, s.n); }
    public void transform(Matrix m, Path dst) { if (dst != null) { dst.set(this); dst.transform(m); } else transform(m); }
    public void setLastPoint(float x, float y) { if (!subs.isEmpty()) { Sub s = subs.get(subs.size() - 1); if (s.n > 0) { s.xy[s.n * 2 - 2] = x; s.xy[s.n * 2 - 1] = y; } } lx = x; ly = y; }
    public void computeBounds(RectF b, boolean exact) {
        float l = Float.MAX_VALUE, t = Float.MAX_VALUE, r = -Float.MAX_VALUE, bo = -Float.MAX_VALUE; boolean any = false;
        for (Sub s : subs) for (int i = 0; i < s.n; i++) { any = true; l = Math.min(l, s.xy[i * 2]); r = Math.max(r, s.xy[i * 2]); t = Math.min(t, s.xy[i * 2 + 1]); bo = Math.max(bo, s.xy[i * 2 + 1]); }
        if (any) b.set(l, t, r, bo); else b.setEmpty();
    }
    public boolean op(Path p, Op op) { if (op == Op.UNION) addPath(p); return true; }
    public boolean op(Path a, Path b, Op op) { set(a); return op(b, op); }
    public void incReserve(int n) {}
    public float[] approximate(float acceptableError) { List<Float> l = new ArrayList<Float>(); for (Sub s : subs) for (int i = 0; i < s.n; i++) { l.add(0f); l.add(s.xy[i * 2]); l.add(s.xy[i * 2 + 1]); } float[] r = new float[l.size()]; for (int i = 0; i < r.length; i++) r[i] = l.get(i); return r; }
}
