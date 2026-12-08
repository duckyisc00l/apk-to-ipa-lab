package lab.droid;

/** Replays a drawing in one colour, keeping each call's own alpha: a tinted bitmap (PorterDuff SRC_IN / SRC_ATOP), as Compose and AppCompat tint icons. */
public final class TintCanvas implements NCanvas {
    private final NCanvas c; private final int rgb, a;
    public TintCanvas(NCanvas c, int argb) { this.c = c; rgb = argb & 0xFFFFFF; a = argb >>> 24; }
    private int t(int argb) { return (((argb >>> 24) * a / 255) << 24) | rgb; }
    public void save() { c.save(); }
    public void restore() { c.restore(); }
    public void translate(float dx, float dy) { c.translate(dx, dy); }
    public void scale(float sx, float sy) { c.scale(sx, sy); }
    public void rotate(float d) { c.rotate(d); }
    public void concat(float a1, float b, float cc, float d, float tx, float ty) { c.concat(a1, b, cc, d, tx, ty); }
    public void setAlpha(float al) { c.setAlpha(al); }
    public void clipRect(float l, float tp, float r, float b) { c.clipRect(l, tp, r, b); }
    public void clipPaths(float[] xy, int[] ends, int count, boolean evenOdd) { c.clipPaths(xy, ends, count, evenOdd); }
    public void rect(float l, float tp, float r, float b, float rad, int argb, int style, float sw) { c.rect(l, tp, r, b, rad, t(argb), style, sw); }
    public void oval(float l, float tp, float r, float b, int argb, int style, float sw) { c.oval(l, tp, r, b, t(argb), style, sw); }
    public void line(float x1, float y1, float x2, float y2, int argb, float w, boolean round) { c.line(x1, y1, x2, y2, t(argb), w, round); }
    public void path(float[] xy, int n, boolean close, int argb, int style, float sw) { c.path(xy, n, close, t(argb), style, sw); }
    public void fillPaths(float[] xy, int[] ends, int count, boolean evenOdd, int argb) { c.fillPaths(xy, ends, count, evenOdd, t(argb)); }
    public void arc(float l, float tp, float r, float b, float s, float sw0, boolean ctr, int argb, int style, float sw) { c.arc(l, tp, r, b, s, sw0, ctr, t(argb), style, sw); }
    public void text(String s, float x, float y, float size, int font, int argb, int align) { c.text(s, x, y, size, font, t(argb), align); }
    public float textWidth(String s, float size, int font) { return c.textWidth(s, size, font); }
    public void image(String p, float l, float tp, float r, float b, int alpha, int tint) { c.image(p, l, tp, r, b, alpha, tint == 0 ? (a << 24) | rgb : t(tint)); }
    public void fill(int argb) { c.fill(t(argb)); }
}
