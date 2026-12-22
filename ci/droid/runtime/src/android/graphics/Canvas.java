package android.graphics;

import lab.droid.*;

/** Android's Canvas, drawing through the platform's native canvas (Core Graphics on iPhone). Sizes in pixels. */
public class Canvas {
    public static final int ALL_SAVE_FLAG = 31, MATRIX_SAVE_FLAG = 1, CLIP_SAVE_FLAG = 2;
    public enum EdgeType { BW, AA }
    public enum VertexMode { TRIANGLES, TRIANGLE_STRIP, TRIANGLE_FAN }
    private NCanvas mNc;
    private int mWidth, mHeight, mSaves = 1;
    private Bitmap mBitmap;
    private final java.util.ArrayList<Matrix> mStack = new java.util.ArrayList<Matrix>();
    private Matrix mMatrix = new Matrix();

    public Canvas(NCanvas nc, int w, int h) { mNc = nc; mWidth = w; mHeight = h; }
    public Canvas() { mNc = new Recorder(); }
    public Canvas(Bitmap b) { setBitmap(b); }
    public void setBitmap(Bitmap b) {
        mBitmap = b;
        if (b == null) { mNc = new Recorder(); mWidth = mHeight = 0; return; }
        if (b.lab$recording() == null) { Droid.missing("drawing onto a bitmap decoded from an image"); mNc = new Recorder(); }
        else mNc = b.lab$recording();
        mWidth = b.getWidth(); mHeight = b.getHeight();
    }
    public NCanvas lab$native() { return mNc; }
    /** as Android: the canvas a view draws on is hardware accelerated, a bitmap's is not (a keyboard view then draws its
     *  keys straight onto the view, not through a bitmap of its own that it patches one key at a time) */
    public boolean isHardwareAccelerated() { return mBitmap == null && !(mNc instanceof Recorder); }
    public boolean isOpaque() { return false; }
    public int getWidth() { return mWidth; }
    public int getHeight() { return mHeight; }
    public int getDensity() { return mBitmap != null ? mBitmap.getDensity() : Math.round(160 * Droid.res.density()); }
    public void setDensity(int d) {}
    public int getMaximumBitmapWidth() { return 8192; }
    public int getMaximumBitmapHeight() { return 8192; }

    // ---- state ----
    public int save() { mNc.save(); mStack.add(new Matrix(mMatrix)); mClipStack.add(mClipped); return mSaves++; }
    /** a clip smaller than the bitmap is in effect: an erase then clears only that part, which a recording can't do */
    private boolean mClipped; private final java.util.ArrayList<Boolean> mClipStack = new java.util.ArrayList<Boolean>();
    public int save(int flags) { return save(); }
    public int saveLayer(RectF b, Paint p) { int r = save(); if (p != null && p.getAlpha() < 255) mNc.setAlpha(p.getAlpha() / 255f); return r; }
    public int saveLayer(RectF b, Paint p, int flags) { return saveLayer(b, p); }
    public int saveLayer(float l, float t, float r, float b, Paint p) { return saveLayer(null, p); }
    public int saveLayer(float l, float t, float r, float b, Paint p, int flags) { return saveLayer(null, p); }
    public int saveLayerAlpha(RectF b, int alpha) { int r = save(); mNc.setAlpha(alpha / 255f); return r; }
    public int saveLayerAlpha(RectF b, int alpha, int flags) { return saveLayerAlpha(b, alpha); }
    public int saveLayerAlpha(float l, float t, float r, float b, int alpha) { return saveLayerAlpha(null, alpha); }
    public int saveLayerAlpha(float l, float t, float r, float b, int alpha, int flags) { return saveLayerAlpha(null, alpha); }
    public void restore() { if (mSaves <= 1) throw new IllegalStateException("Underflow in restore - more restores than saves"); mNc.restore(); mMatrix = mStack.remove(mStack.size() - 1); if (!mClipStack.isEmpty()) mClipped = mClipStack.remove(mClipStack.size() - 1); mSaves--; }
    public int getSaveCount() { return mSaves; }
    public void restoreToCount(int count) { while (mSaves > Math.max(1, count)) restore(); }
    public void translate(float dx, float dy) { if (dx == 0 && dy == 0) return; mNc.translate(dx, dy); mMatrix.preTranslate(dx, dy); }
    public void scale(float sx, float sy) { mNc.scale(sx, sy); mMatrix.preScale(sx, sy); }
    public final void scale(float sx, float sy, float px, float py) { translate(px, py); scale(sx, sy); translate(-px, -py); }
    public void rotate(float d) { mNc.rotate(d); mMatrix.preRotate(d); }
    public final void rotate(float d, float px, float py) { translate(px, py); rotate(d); translate(-px, -py); }
    public void skew(float sx, float sy) { concat(skewM(sx, sy)); }
    private static Matrix skewM(float sx, float sy) { Matrix m = new Matrix(); m.setSkew(sx, sy); return m; }
    public void concat(Matrix m) { if (m == null || m.isIdentity()) return; mNc.concat(m.v[0], m.v[3], m.v[1], m.v[4], m.v[2], m.v[5]); mMatrix.preConcat(m); }
    public void setMatrix(Matrix m) {
        Matrix inv = new Matrix(); if (mMatrix.invert(inv)) concat(inv);
        if (m != null) concat(m);
    }
    @Deprecated public final Matrix getMatrix() { return new Matrix(mMatrix); }
    @Deprecated public void getMatrix(Matrix out) { out.set(mMatrix); }

    // ---- clip ----
    public boolean clipRect(float l, float t, float r, float b) { mNc.clipRect(l, t, r, b); if (mBitmap != null && (l > 0 || t > 0 || r < mWidth || b < mHeight || !mMatrix.isIdentity())) mClipped = true; return r > l && b > t; }
    public boolean clipRect(int l, int t, int r, int b) { return clipRect((float) l, (float) t, (float) r, (float) b); }
    public boolean clipRect(RectF r) { return clipRect(r.left, r.top, r.right, r.bottom); }
    public boolean clipRect(Rect r) { return clipRect(r.left, r.top, r.right, r.bottom); }
    public boolean clipRect(RectF r, Region.Op op) { return op == Region.Op.INTERSECT ? clipRect(r) : true; }
    public boolean clipRect(Rect r, Region.Op op) { return op == Region.Op.INTERSECT ? clipRect(r) : true; }
    public boolean clipRect(float l, float t, float r, float b, Region.Op op) { return op == Region.Op.INTERSECT ? clipRect(l, t, r, b) : true; }
    public boolean clipOutRect(RectF r) { return true; }
    public boolean clipOutRect(Rect r) { return true; }
    public boolean clipOutRect(float l, float t, float r, float b) { return true; }
    public boolean clipOutRect(int l, int t, int r, int b) { return true; }
    public boolean clipPath(Path p) {
        int subs = p.subs.size(), total = 0, k = 0;
        for (int i = 0; i < subs; i++) if (p.subs.get(i).n > 2) total += p.subs.get(i).n;
        if (total == 0) { RectF b = new RectF(); p.computeBounds(b, true); return clipRect(b); }
        if (lab$pxy.length < total * 2) lab$pxy = new float[Math.max(total * 2, lab$pxy.length * 2)];
        if (lab$pend.length < subs) lab$pend = new int[Math.max(subs, lab$pend.length * 2)];
        int at = 0;
        for (int i = 0; i < subs; i++) { Path.Sub s = p.subs.get(i); if (s.n <= 2) continue; System.arraycopy(s.xy, 0, lab$pxy, at * 2, s.n * 2); at += s.n; lab$pend[k++] = at; }
        mNc.clipPaths(lab$pxy, lab$pend, k, p.getFillType() == Path.FillType.EVEN_ODD);
        return true;
    }
    public boolean clipPath(Path p, Region.Op op) { return op == Region.Op.INTERSECT ? clipPath(p) : true; }
    public boolean clipOutPath(Path p) { return true; }
    public boolean getClipBounds(Rect b) { b.set(0, 0, mWidth, mHeight); return true; }
    public final Rect getClipBounds() { Rect r = new Rect(); getClipBounds(r); return r; }
    public boolean quickReject(RectF r, EdgeType t) { return false; }
    public boolean quickReject(RectF r) { return false; }
    public boolean quickReject(float l, float t, float r, float b, EdgeType e) { return false; }
    public boolean quickReject(float l, float t, float r, float b) { return false; }
    public boolean quickReject(Path p, EdgeType t) { return false; }

    // ---- drawing ----
    private static int style(Paint p) { return p.mStyle == Paint.Style.FILL ? 0 : p.mStyle == Paint.Style.STROKE ? 1 : 2; }
    private static float sw(Paint p) { return p.mStrokeWidth <= 0 ? 1 : p.mStrokeWidth; }
    private static int color(Paint p) {
        int c = p.mColor;
        if (p.mShader != null) { int sc = p.mShader.lab$color(); if (sc != 0) c = (sc & 0xFFFFFF) | ((((sc >>> 24) * (c >>> 24)) / 255) << 24); }
        if (p.mColorFilter instanceof PorterDuffColorFilter) { PorterDuffColorFilter pf = (PorterDuffColorFilter) p.mColorFilter; c = lab$filter(c, pf.lab$color(), pf.lab$mode()); }
        return c;
    }
    /** a PorterDuffColorFilter applied to one paint colour (a tint): SRC_IN, the usual tint, keeps the paint's coverage */
    public static int lab$filter(int c, int f, PorterDuff.Mode m) {
        int fa = f >>> 24, ca = c >>> 24;
        if (m == null || m == PorterDuff.Mode.SRC_IN) return (f & 0xFFFFFF) | ((fa * ca / 255) << 24);
        switch (m) {
            case SRC: return f;
            case DST: case DST_OVER: return c;
            case CLEAR: return 0;
            case SRC_ATOP: case SRC_OVER: {
                int r = 0;
                for (int sh = 0; sh <= 16; sh += 8) r |= ((((f >> sh) & 255) * fa + ((c >> sh) & 255) * (255 - fa)) / 255) << sh;
                return r | ((m == PorterDuff.Mode.SRC_ATOP ? ca : Math.min(255, fa + ca * (255 - fa) / 255)) << 24);
            }
            case MULTIPLY: {
                int r = 0;
                for (int sh = 0; sh <= 16; sh += 8) r |= (((f >> sh) & 255) * ((c >> sh) & 255) / 255) << sh;
                return r | ((fa * ca / 255) << 24);
            }
            default: return (f & 0xFFFFFF) | ((fa * ca / 255) << 24);
        }
    }
    public void drawColor(int c) { mNc.fill(c); }
    public void drawColor(long c) { drawColor(Color.toArgb(c)); }
    public void drawColor(int c, PorterDuff.Mode m) {
        if (m == PorterDuff.Mode.CLEAR) {
            // a bitmap's recording can only be erased whole: under a smaller clip (one key of a keyboard redrawn) the erase is
            // left out, and what is drawn next covers that part
            if (mNc instanceof Recorder && mBitmap != null) { if (!mClipped) ((Recorder) mNc).clear(); }
            else mNc.fill(0);
        } else mNc.fill(c);
    }
    public void drawColor(int c, BlendMode m) { if (m == BlendMode.CLEAR) drawColor(c, PorterDuff.Mode.CLEAR); else drawColor(c); }
    public void drawRGB(int r, int g, int b) { drawColor(Color.rgb(r, g, b)); }
    public void drawARGB(int a, int r, int g, int b) { drawColor(Color.argb(a, r, g, b)); }
    public void drawPaint(Paint p) { if (p.lab$clears()) { lab$clear(); return; } mNc.fill(color(p)); }
    /** erase: a bitmap's drawing starts over; elsewhere there's nothing under a view's own drawing to erase to */
    private void lab$clear() { if (mNc instanceof Recorder && mBitmap != null) ((Recorder) mNc).clear(); }
    public void drawRect(float l, float t, float r, float b, Paint p) {
        if (p.lab$clears()) { if (mBitmap != null && l <= 0 && t <= 0 && r >= mBitmap.getWidth() && b >= mBitmap.getHeight()) lab$clear(); return; }
        mNc.rect(l, t, r, b, 0, color(p), style(p), sw(p)); }
    public void drawRect(RectF r, Paint p) { drawRect(r.left, r.top, r.right, r.bottom, p); }
    public void drawRect(Rect r, Paint p) { drawRect(r.left, r.top, r.right, r.bottom, p); }
    public void drawRoundRect(float l, float t, float r, float b, float rx, float ry, Paint p) { mNc.rect(l, t, r, b, Math.min(rx, ry), color(p), style(p), sw(p)); }
    public void drawRoundRect(RectF r, float rx, float ry, Paint p) { drawRoundRect(r.left, r.top, r.right, r.bottom, rx, ry, p); }
    public void drawDoubleRoundRect(RectF o, float orx, float ory, RectF i, float irx, float iry, Paint p) { drawRoundRect(o, orx, ory, p); }
    public void drawCircle(float cx, float cy, float r, Paint p) { mNc.oval(cx - r, cy - r, cx + r, cy + r, color(p), style(p), sw(p)); }
    public void drawOval(float l, float t, float r, float b, Paint p) { mNc.oval(l, t, r, b, color(p), style(p), sw(p)); }
    public void drawOval(RectF r, Paint p) { drawOval(r.left, r.top, r.right, r.bottom, p); }
    public void drawArc(float l, float t, float r, float b, float start, float sweep, boolean useCenter, Paint p) { if (sweep == 0) return; /* Android draws nothing for an empty arc, even with round caps */ mNc.arc(l, t, r, b, start, sweep, useCenter, color(p), style(p), sw(p)); }
    public void drawArc(RectF o, float start, float sweep, boolean useCenter, Paint p) { drawArc(o.left, o.top, o.right, o.bottom, start, sweep, useCenter, p); }
    public void drawLine(float x1, float y1, float x2, float y2, Paint p) { mNc.line(x1, y1, x2, y2, color(p), sw(p), p.mCap == Paint.Cap.ROUND); }
    public void drawLines(float[] pts, int off, int count, Paint p) { for (int i = off; i + 3 < off + count; i += 4) drawLine(pts[i], pts[i + 1], pts[i + 2], pts[i + 3], p); }
    public void drawLines(float[] pts, Paint p) { drawLines(pts, 0, pts.length, p); }
    public void drawPoint(float x, float y, Paint p) { float r = sw(p) / 2; if (p.mCap == Paint.Cap.ROUND) mNc.oval(x - r, y - r, x + r, y + r, color(p), 0, 0); else mNc.rect(x - r, y - r, x + r, y + r, 0, color(p), 0, 0); }
    public void drawPoints(float[] pts, int off, int count, Paint p) { for (int i = off; i + 1 < off + count; i += 2) drawPoint(pts[i], pts[i + 1], p); }
    public void drawPoints(float[] pts, Paint p) { drawPoints(pts, 0, pts.length, p); }
    public void drawPath(Path path, Paint p) {
        int subs = path.subs.size();
        if (subs > 1 && p.mStyle != Paint.Style.STROKE) {
            // filled with several outlines: one shape, so the inner ones cut holes (Android's winding / even-odd rule)
            int total = 0, k = 0;
            for (int i = 0; i < subs; i++) total += path.subs.get(i).n;
            if (lab$pxy.length < total * 2) lab$pxy = new float[Math.max(total * 2, lab$pxy.length * 2)];
            if (lab$pend.length < subs) lab$pend = new int[Math.max(subs, lab$pend.length * 2)];
            int at = 0;
            for (int i = 0; i < subs; i++) { Path.Sub s = path.subs.get(i); System.arraycopy(s.xy, 0, lab$pxy, at * 2, s.n * 2); at += s.n; lab$pend[k++] = at; }
            if (total > 0) mNc.fillPaths(lab$pxy, lab$pend, k, path.getFillType() == Path.FillType.EVEN_ODD || path.getFillType() == Path.FillType.INVERSE_EVEN_ODD, color(p));
            if (p.mStyle == Paint.Style.FILL) return;
            for (int i = 0; i < subs; i++) { Path.Sub s = path.subs.get(i); if (s.n > 0) mNc.path(s.xy, s.n, s.closed, color(p), 1, sw(p)); }
            return;
        }
        for (Path.Sub s : path.subs) if (s.n > 0) mNc.path(s.xy, s.n, s.closed || p.mStyle != Paint.Style.STROKE, color(p), style(p), sw(p));
    }
    private float[] lab$pxy = new float[64]; private int[] lab$pend = new int[8];
    public void drawText(String text, float x, float y, Paint p) { if (text == null || text.isEmpty()) return; mNc.text(text, x, y, p.mTextSize, p.lab$font(), color(p), p.mAlign.ordinal()); }
    public void drawText(String text, int start, int end, float x, float y, Paint p) { drawText(text.substring(start, end), x, y, p); }
    public void drawText(CharSequence text, int start, int end, float x, float y, Paint p) { drawText(text.subSequence(start, end).toString(), x, y, p); }
    public void drawText(char[] text, int index, int count, float x, float y, Paint p) { drawText(new String(text, index, count), x, y, p); }
    public void drawTextRun(CharSequence text, int s, int e, int cs, int ce, float x, float y, boolean rtl, Paint p) { drawText(text, s, e, x, y, p); }
    public void drawTextRun(char[] text, int i, int c, int cs, int cc, float x, float y, boolean rtl, Paint p) { drawText(text, i, c, x, y, p); }
    public void drawTextOnPath(String text, Path path, float h, float v, Paint p) { RectF b = new RectF(); path.computeBounds(b, true); drawText(text, b.left + h, b.top + v, p); }
    @Deprecated public void drawPosText(String text, float[] pos, Paint p) { for (int i = 0; i < text.length() && i * 2 + 1 < pos.length; i++) drawText(text.substring(i, i + 1), pos[i * 2], pos[i * 2 + 1], p); }
    private static int alpha(Paint p) { return p == null ? 255 : p.getAlpha(); }
    public void drawBitmap(Bitmap b, float left, float top, Paint p) { b.lab$draw(lab$tinted(p), left, top, left + b.getWidth(), top + b.getHeight(), alpha(p)); }
    public void drawBitmap(Bitmap b, Rect src, RectF dst, Paint p) { Bitmap s = src == null ? b : Bitmap.createBitmap(b, src.left, src.top, src.width(), src.height()); s.lab$draw(lab$tinted(p), dst.left, dst.top, dst.right, dst.bottom, alpha(p)); }
    private lab.droid.TintCanvas lab$tintC; private NCanvas lab$tintOn; private int lab$tintColor;
    private NCanvas lab$tinted(Paint p) {
        int t = p == null ? 0 : p.lab$tint(); if (t == 0) return mNc;
        if (lab$tintC == null || lab$tintOn != mNc || lab$tintColor != t) { lab$tintC = new lab.droid.TintCanvas(mNc, t); lab$tintOn = mNc; lab$tintColor = t; }
        return lab$tintC;
    }
    public void drawBitmap(Bitmap b, Rect src, Rect dst, Paint p) { drawBitmap(b, src, new RectF(dst), p); }
    public void drawBitmap(Bitmap b, Matrix m, Paint p) { save(); concat(m); drawBitmap(b, 0, 0, p); restore(); }
    public void drawBitmap(int[] colors, int off, int stride, float x, float y, int w, int h, boolean alpha, Paint p) { Droid.missing("Canvas.drawBitmap(int[])"); }
    public void drawBitmapMesh(Bitmap b, int mw, int mh, float[] verts, int vo, int[] colors, int co, Paint p) { drawBitmap(b, 0, 0, p); }
    public void drawPicture(Picture pic) { pic.draw(this); }
    public void drawPicture(Picture pic, RectF dst) { save(); translate(dst.left, dst.top); if (pic.getWidth() > 0 && pic.getHeight() > 0) scale(dst.width() / pic.getWidth(), dst.height() / pic.getHeight()); clipRect(0, 0, pic.getWidth(), pic.getHeight()); pic.draw(this); restore(); }
    public void drawPicture(Picture pic, Rect dst) { drawPicture(pic, new RectF(dst)); }
    public void drawVertices(VertexMode m, int vc, float[] v, int vo, float[] t, int to, int[] c, int co, short[] i, int io, int ic, Paint p) {}
    /** draw a render node's recording with its position, transform, alpha and clip; inside another recording the node is drawn live at replay */
    public void drawRenderNode(final RenderNode node) {
        if (node == null) return;
        if (mNc instanceof Recorder) ((Recorder) mNc).op(new Recorder.Op() { public void run(NCanvas c) { node.lab$draw(c); } });
        else node.lab$draw(mNc);
    }
    public void enableZ() {}
    public void disableZ() {}
    public void setDrawFilter(DrawFilter f) {}
}
