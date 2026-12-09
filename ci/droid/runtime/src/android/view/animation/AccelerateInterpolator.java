package android.view.animation;

public class AccelerateInterpolator extends BaseInterpolator {
    private final float mFactor;
    public AccelerateInterpolator() { mFactor = 1; }
    public AccelerateInterpolator(float f) { mFactor = f; }
    public AccelerateInterpolator(android.content.Context c, android.util.AttributeSet a) { mFactor = 1; }
    public float getInterpolation(float t) { return mFactor == 1 ? t * t : (float) Math.pow(t, mFactor * 2); }
}
