package lab.droid;

import java.util.*;

/** An NCanvas that remembers drawing calls, for Canvas(Bitmap): the bitmap replays them wherever it is drawn. */
public final class Recorder implements NCanvas {
    public interface Op { void run(NCanvas c); }
    /** record a call that runs at replay time (a render node drawn inside another one stays live) */
    public void op(Op o) { ops.add(o); }
    private final List<Op> ops = new ArrayList<Op>();
    /** a call that changes state (transform, clip, alpha) rather than drawing: kept when the drawing is erased */
    private static final class State implements Op { final int kind; final Op d; State(int k, Op d) { kind = k; this.d = d; } public void run(NCanvas c) { d.run(c); } }
    private static final int SAVE = 1, RESTORE = 2, SET = 0;
    private void st(int kind, Op o) { ops.add(new State(kind, o)); }
    /** erase the drawing (an erasing paint over the whole bitmap). The saves still open, and the transforms and clips
     *  in effect, stay: the code erasing usually sits inside its own save()/restore(), and dropping that save would
     *  leave an unmatched restore that unwinds the canvas it is replayed into, moving everything drawn after it. */
    private int clears;
    /** changes whenever the drawing does (drawing only appends; clear() rebuilds): Bitmap caches its pixels by it */
    public long lab$version() { return ((long) clears << 32) | ops.size(); }
    public void clear() {
        if (ops.isEmpty()) return;
        clears++;
        List<List<Op>> lv = new ArrayList<List<Op>>(); lv.add(new ArrayList<Op>());
        for (Op o : ops) {
            if (!(o instanceof State)) continue;
            int k = ((State) o).kind;
            if (k == SAVE) { List<Op> l = new ArrayList<Op>(); l.add(o); lv.add(l); }
            else if (k == RESTORE) { if (lv.size() > 1) lv.remove(lv.size() - 1); }
            else lv.get(lv.size() - 1).add(o);
        }
        ops.clear(); for (List<Op> l : lv) ops.addAll(l);
    }
    public boolean isEmpty() { return ops.isEmpty(); }
    /** replay into c, kept balanced: a restore with no save of its own is skipped and saves left open are closed,
     *  so a recording can never unwind or leak into the canvas around it */
    public void replay(NCanvas c) {
        int depth = 0;
        for (int i = 0, n = ops.size(); i < n; i++) {
            Op o = ops.get(i);
            if (o instanceof State) { int k = ((State) o).kind; if (k == SAVE) depth++; else if (k == RESTORE) { if (depth == 0) continue; depth--; } }
            o.run(c);
        }
        while (depth-- > 0) c.restore();
    }
    public void save() { st(SAVE, new Op() { public void run(NCanvas c) { c.save(); } }); }
    public void restore() { st(RESTORE, new Op() { public void run(NCanvas c) { c.restore(); } }); }
    public void translate(final float dx, final float dy) { st(SET, new Op() { public void run(NCanvas c) { c.translate(dx, dy); } }); }
    public void scale(final float sx, final float sy) { st(SET, new Op() { public void run(NCanvas c) { c.scale(sx, sy); } }); }
    public void rotate(final float d) { st(SET, new Op() { public void run(NCanvas c) { c.rotate(d); } }); }
    public void concat(final float a, final float b, final float cc, final float d, final float tx, final float ty) { st(SET, new Op() { public void run(NCanvas c) { c.concat(a, b, cc, d, tx, ty); } }); }
    public void setAlpha(final float a) { st(SET, new Op() { public void run(NCanvas c) { c.setAlpha(a); } }); }
    public void clipRect(final float l, final float t, final float r, final float b) { st(SET, new Op() { public void run(NCanvas c) { c.clipRect(l, t, r, b); } }); }
    public void clipPaths(float[] xy, final int[] ends, final int count, final boolean evenOdd) {
        if (count <= 0) return;
        final float[] p = Arrays.copyOf(xy, ends[count - 1] * 2); final int[] e = Arrays.copyOf(ends, count);
        st(SET, new Op() { public void run(NCanvas c) { c.clipPaths(p, e, count, evenOdd); } }); }
    public void rect(final float l, final float t, final float r, final float b, final float rad, final int argb, final int style, final float sw) { ops.add(new Op() { public void run(NCanvas c) { c.rect(l, t, r, b, rad, argb, style, sw); } }); }
    public void oval(final float l, final float t, final float r, final float b, final int argb, final int style, final float sw) { ops.add(new Op() { public void run(NCanvas c) { c.oval(l, t, r, b, argb, style, sw); } }); }
    public void line(final float x1, final float y1, final float x2, final float y2, final int argb, final float w, final boolean round) { ops.add(new Op() { public void run(NCanvas c) { c.line(x1, y1, x2, y2, argb, w, round); } }); }
    public void path(final float[] xy, final int n, final boolean close, final int argb, final int style, final float sw) { final float[] copy = Arrays.copyOf(xy, n * 2); ops.add(new Op() { public void run(NCanvas c) { c.path(copy, n, close, argb, style, sw); } }); }
    public void fillPaths(float[] xy, final int[] ends, final int count, final boolean evenOdd, final int argb) {
        final float[] p = Arrays.copyOf(xy, ends[count - 1] * 2); final int[] e = Arrays.copyOf(ends, count);
        ops.add(new Op() { public void run(NCanvas c) { c.fillPaths(p, e, count, evenOdd, argb); } }); }
    public void arc(final float l, final float t, final float r, final float b, final float s, final float sw0, final boolean ctr, final int argb, final int style, final float sw) { ops.add(new Op() { public void run(NCanvas c) { c.arc(l, t, r, b, s, sw0, ctr, argb, style, sw); } }); }
    public void text(final String s, final float x, final float y, final float size, final int font, final int argb, final int align) { ops.add(new Op() { public void run(NCanvas c) { c.text(s, x, y, size, font, argb, align); } }); }
    public float textWidth(String s, float size, int font) { return Droid.be.measureText(s, size, font, 1000000, 1)[0]; }
    public void image(final String p, final float l, final float t, final float r, final float b, final int alpha, final int tint) { ops.add(new Op() { public void run(NCanvas c) { c.image(p, l, t, r, b, alpha, tint); } }); }
    public void fill(final int argb) { ops.add(new Op() { public void run(NCanvas c) { c.fill(argb); } }); }
}
