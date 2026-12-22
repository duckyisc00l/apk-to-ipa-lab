package lab.droid;

/** Counts what a view draws (a look at a screen that can't be seen from outside, like a keyboard extension's). */
public final class DrawCount implements NCanvas {
    int alphas, rects, ovals, lines, paths, arcs, texts, images, fills, clips, transparent;
    final StringBuilder sample = new StringBuilder();
    private void note(String s) { if (sample.length() < 300) sample.append(s).append(' '); }
    private void col(int argb) { if ((argb >>> 24) == 0) transparent++; }
    public void save() {} public void restore() {} public void translate(float dx, float dy) {} public void scale(float sx, float sy) { if (sx == 0 || sy == 0) note("scale0"); }
    public void rotate(float d) {} public void concat(float a, float b, float c, float d, float tx, float ty) {} public void setAlpha(float a) { alphas++; if (alphas <= 3) note("alpha" + a); }
    public void clipRect(float l, float t, float r, float b) { clips++; if (r <= l || b <= t) note("emptyclip"); }
    public void clipPaths(float[] xy, int[] ends, int count, boolean evenOdd) { clips++; }
    public void rect(float l, float t, float r, float b, float rad, int argb, int style, float sw) { rects++; col(argb); if (rects <= 3) note("rect#" + Integer.toHexString(argb)); }
    public void oval(float l, float t, float r, float b, int argb, int style, float sw) { ovals++; col(argb); }
    public void line(float x1, float y1, float x2, float y2, int argb, float w, boolean round) { lines++; col(argb); }
    public void path(float[] xy, int n, boolean close, int argb, int style, float sw) { paths++; col(argb); }
    public void fillPaths(float[] xy, int[] ends, int count, boolean evenOdd, int argb) { paths++; col(argb); }
    public void arc(float l, float t, float r, float b, float s, float sw0, boolean ctr, int argb, int style, float sw) { arcs++; col(argb); }
    public void text(String s, float x, float y, float size, int font, int argb, int align) { texts++; col(argb); if (texts <= 4) note("text'" + s + "'#" + Integer.toHexString(argb) + "@" + (int) x + "," + (int) y + "/" + (int) size); }
    public float textWidth(String s, float size, int font) { return Droid.be.measureText(s, size, font, 1000000, 1)[0]; }
    public void image(String p, float l, float t, float r, float b, int alpha, int tint) { images++; if (images <= 3) note("img:" + p.substring(Math.max(0, p.length() - 40)) + "/a" + alpha + "@" + (int) l + "," + (int) t + "-" + (int) r + "," + (int) b + (new java.io.File(p).isFile() ? "" : " MISSING")); }
    public void fill(int argb) { fills++; col(argb); note("fill#" + Integer.toHexString(argb)); }
    @Override public String toString() {
        return "alphas " + alphas + " rects " + rects + " texts " + texts + " images " + images + " fills " + fills + " paths " + paths + " lines " + lines + " clips " + clips + " transparent " + transparent + " | " + sample;
    }
    /** each view of the tree with what it draws by itself (children not counted) */
    public static String tree(android.view.View v, int depth) {
        StringBuilder b = new StringBuilder(); walk(v, depth, b); return b.toString();
    }
    private static void walk(android.view.View v, int depth, StringBuilder b) {
        if (b.length() > 3000) return;
        b.append(" || ").append(depth).append(':').append(v.getClass().getName().replaceAll(".*\\.", "")).append(' ').append(v.getWidth()).append('x').append(v.getHeight())
         .append(v.getVisibility() == 0 ? "" : " vis" + v.getVisibility())
         .append(v.getBackground() == null ? "" : " bg " + v.getBackground().getClass().getName().replaceAll(".*\\.", ""))
         .append(" (").append(v.getClass().getSuperclass() == null ? "" : v.getClass().getSuperclass().getName().replaceAll(".*\\.", ""))
         .append(v.getId() > 0 ? " id " + Integer.toHexString(v.getId()) : "");
        android.view.ViewGroup.LayoutParams lp = v.getLayoutParams();
        if (lp != null) { b.append(" lp ").append(lp.width).append('x').append(lp.height);
            if (lp instanceof android.widget.FrameLayout.LayoutParams) b.append(" g").append(Integer.toHexString(((android.widget.FrameLayout.LayoutParams) lp).gravity)); }
        b.append(')');
        if (!(v instanceof android.view.ViewGroup) && v.getWidth() > 0 && v.getHeight() > 0) {
            try {
                android.graphics.Bitmap bm = android.graphics.Bitmap.createBitmap(v.getWidth(), v.getHeight(), android.graphics.Bitmap.Config.ARGB_8888);
                v.draw(new android.graphics.Canvas(bm));
                DrawCount c = new DrawCount(); bm.lab$recording().replay(c);
                b.append(" draws: ").append(c);
            } catch (Throwable t) { b.append(" draw failed: ").append(t); }
        }
        if (v instanceof android.view.ViewGroup) { android.view.ViewGroup g = (android.view.ViewGroup) v; for (int i = 0; i < g.getChildCount(); i++) walk(g.getChildAt(i), depth + 1, b); }
    }
}
