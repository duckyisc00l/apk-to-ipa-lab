package lab.droid;

import java.util.*;

/** An NCanvas that remembers drawing calls, for Canvas(Bitmap): the bitmap replays them wherever it is drawn. */
public final class Recorder implements NCanvas {
    interface Op { void run(NCanvas c); }
    private final List<Op> ops = new ArrayList<Op>();
    public void clear() { ops.clear(); }
    public boolean isEmpty() { return ops.isEmpty(); }
    public void replay(NCanvas c) { for (Op o : ops) o.run(c); }
    public void save() { ops.add(new Op() { public void run(NCanvas c) { c.save(); } }); }
    public void restore() { ops.add(new Op() { public void run(NCanvas c) { c.restore(); } }); }
    public void translate(final float dx, final float dy) { ops.add(new Op() { public void run(NCanvas c) { c.translate(dx, dy); } }); }
    public void scale(final float sx, final float sy) { ops.add(new Op() { public void run(NCanvas c) { c.scale(sx, sy); } }); }
    public void rotate(final float d) { ops.add(new Op() { public void run(NCanvas c) { c.rotate(d); } }); }
    public void concat(final float a, final float b, final float cc, final float d, final float tx, final float ty) { ops.add(new Op() { public void run(NCanvas c) { c.concat(a, b, cc, d, tx, ty); } }); }
    public void setAlpha(final float a) { ops.add(new Op() { public void run(NCanvas c) { c.setAlpha(a); } }); }
    public void clipRect(final float l, final float t, final float r, final float b) { ops.add(new Op() { public void run(NCanvas c) { c.clipRect(l, t, r, b); } }); }
    public void rect(final float l, final float t, final float r, final float b, final float rad, final int argb, final int style, final float sw) { ops.add(new Op() { public void run(NCanvas c) { c.rect(l, t, r, b, rad, argb, style, sw); } }); }
    public void oval(final float l, final float t, final float r, final float b, final int argb, final int style, final float sw) { ops.add(new Op() { public void run(NCanvas c) { c.oval(l, t, r, b, argb, style, sw); } }); }
    public void line(final float x1, final float y1, final float x2, final float y2, final int argb, final float w, final boolean round) { ops.add(new Op() { public void run(NCanvas c) { c.line(x1, y1, x2, y2, argb, w, round); } }); }
    public void path(final float[] xy, final int n, final boolean close, final int argb, final int style, final float sw) { final float[] copy = Arrays.copyOf(xy, n * 2); ops.add(new Op() { public void run(NCanvas c) { c.path(copy, n, close, argb, style, sw); } }); }
    public void arc(final float l, final float t, final float r, final float b, final float s, final float sw0, final boolean ctr, final int argb, final int style, final float sw) { ops.add(new Op() { public void run(NCanvas c) { c.arc(l, t, r, b, s, sw0, ctr, argb, style, sw); } }); }
    public void text(final String s, final float x, final float y, final float size, final boolean bold, final int argb, final int align) { ops.add(new Op() { public void run(NCanvas c) { c.text(s, x, y, size, bold, argb, align); } }); }
    public float textWidth(String s, float size, boolean bold) { return Droid.be.measureText(s, size, bold, 1000000, 1)[0]; }
    public void tinted(final String p, final float l, final float t, final float r, final float b, final int argb) { ops.add(new Op() { public void run(NCanvas c) { c.tinted(p, l, t, r, b, argb); } }); }
    public void image(final String p, final float l, final float t, final float r, final float b, final int alpha) { ops.add(new Op() { public void run(NCanvas c) { c.image(p, l, t, r, b, alpha); } }); }
    public void fill(final int argb) { ops.add(new Op() { public void run(NCanvas c) { c.fill(argb); } }); }
}
