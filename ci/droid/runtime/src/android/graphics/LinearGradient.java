package android.graphics;

public class LinearGradient extends Shader {
    private final int mColor;
    public LinearGradient(float x0, float y0, float x1, float y1, int[] colors, float[] positions, TileMode tile) { mColor = mid(colors); }
    public LinearGradient(float x0, float y0, float x1, float y1, long[] colors, float[] positions, TileMode tile) { mColor = colors.length > 0 ? Color.toArgb(colors[colors.length / 2]) : 0; }
    public LinearGradient(float x0, float y0, float x1, float y1, int c0, int c1, TileMode tile) { mColor = blend(c0, c1); }
    public LinearGradient(float x0, float y0, float x1, float y1, long c0, long c1, TileMode tile) { mColor = blend(Color.toArgb(c0), Color.toArgb(c1)); }
    static int mid(int[] c) { return c == null || c.length == 0 ? 0 : c.length % 2 == 1 ? c[c.length / 2] : blend(c[c.length / 2 - 1], c[c.length / 2]); }
    static int blend(int a, int b) { return Color.argb(((a >>> 24) + (b >>> 24)) / 2, (Color.red(a) + Color.red(b)) / 2, (Color.green(a) + Color.green(b)) / 2, (Color.blue(a) + Color.blue(b)) / 2); }
    @Override public int lab$color() { return mColor; }
}
