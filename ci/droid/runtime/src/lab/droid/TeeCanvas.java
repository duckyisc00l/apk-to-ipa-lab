package lab.droid;

/** Passes drawing on to a canvas and counts it on the way (a look at what reaches the screen). */
public final class TeeCanvas implements NCanvas {
    final NCanvas c; public final DrawCount n = new DrawCount();
    public TeeCanvas(NCanvas c) { this.c = c; }
    public void save() { c.save(); } public void restore() { c.restore(); }
    public void translate(float dx, float dy) { c.translate(dx, dy); } public void scale(float sx, float sy) { n.scale(sx, sy); c.scale(sx, sy); }
    public void rotate(float d) { c.rotate(d); } public void concat(float a, float b, float cc, float d, float tx, float ty) { c.concat(a, b, cc, d, tx, ty); }
    public void setAlpha(float a) { n.setAlpha(a); c.setAlpha(a); }
    public void clipRect(float l, float t, float r, float b) { n.clipRect(l, t, r, b); c.clipRect(l, t, r, b); }
    public void clipPaths(float[] xy, int[] e, int k, boolean eo) { n.clipPaths(xy, e, k, eo); c.clipPaths(xy, e, k, eo); }
    public void rect(float l, float t, float r, float b, float rad, int argb, int st, float sw) { n.rect(l, t, r, b, rad, argb, st, sw); c.rect(l, t, r, b, rad, argb, st, sw); }
    public void oval(float l, float t, float r, float b, int argb, int st, float sw) { n.oval(l, t, r, b, argb, st, sw); c.oval(l, t, r, b, argb, st, sw); }
    public void line(float x1, float y1, float x2, float y2, int argb, float w, boolean rd) { n.line(x1, y1, x2, y2, argb, w, rd); c.line(x1, y1, x2, y2, argb, w, rd); }
    public void path(float[] xy, int k, boolean cl, int argb, int st, float sw) { n.path(xy, k, cl, argb, st, sw); c.path(xy, k, cl, argb, st, sw); }
    public void fillPaths(float[] xy, int[] e, int k, boolean eo, int argb) { n.fillPaths(xy, e, k, eo, argb); c.fillPaths(xy, e, k, eo, argb); }
    public void arc(float l, float t, float r, float b, float s, float sw0, boolean ctr, int argb, int st, float sw) { n.arc(l, t, r, b, s, sw0, ctr, argb, st, sw); c.arc(l, t, r, b, s, sw0, ctr, argb, st, sw); }
    public void text(String s, float x, float y, float size, int font, int argb, int al) { n.text(s, x, y, size, font, argb, al); c.text(s, x, y, size, font, argb, al); }
    public float textWidth(String s, float size, int font) { return c.textWidth(s, size, font); }
    public void image(String p, float l, float t, float r, float b, int a, int tint) { n.image(p, l, t, r, b, a, tint); c.image(p, l, t, r, b, a, tint); }
    public void fill(int argb) { n.fill(argb); c.fill(argb); }
}
