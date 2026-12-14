package android.graphics;

public class SweepGradient extends Shader {
    private final int mColor;
    public SweepGradient(float cx, float cy, int[] colors, float[] positions) { mColor = LinearGradient.mid(colors); }
    public SweepGradient(float cx, float cy, int c0, int c1) { mColor = LinearGradient.blend(c0, c1); }
    @Override public int lab$color() { return mColor; }
}
