package android.view.animation;

public class DecelerateInterpolator extends BaseInterpolator {
    private final float mFactor;
    public DecelerateInterpolator() { mFactor = 1; }
    public DecelerateInterpolator(float f) { mFactor = f; }
    public DecelerateInterpolator(android.content.Context c, android.util.AttributeSet a) { mFactor = 1; }
    public float getInterpolation(float t) { return mFactor == 1 ? 1 - (1 - t) * (1 - t) : (float) (1 - Math.pow(1 - t, 2 * mFactor)); }
}
