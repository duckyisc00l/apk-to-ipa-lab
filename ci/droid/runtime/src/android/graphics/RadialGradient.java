package android.graphics;

public class RadialGradient extends Shader {
    private final int mColor;
    public RadialGradient(float cx, float cy, float r, int[] colors, float[] stops, TileMode t) { mColor = LinearGradient.mid(colors); }
    public RadialGradient(float cx, float cy, float r, int c0, int c1, TileMode t) { mColor = LinearGradient.blend(c0, c1); }
    public RadialGradient(float cx, float cy, float r, long[] colors, float[] stops, TileMode t) { mColor = colors.length > 0 ? Color.toArgb(colors[0]) : 0; }
    public RadialGradient(float cx, float cy, float r, long c0, long c1, TileMode t) { mColor = LinearGradient.blend(Color.toArgb(c0), Color.toArgb(c1)); }
    @Override public int lab$color() { return mColor; }
}
