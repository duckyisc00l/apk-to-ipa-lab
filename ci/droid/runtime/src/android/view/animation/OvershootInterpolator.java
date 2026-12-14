package android.view.animation;

public class OvershootInterpolator extends BaseInterpolator {
    private final float mT;
    public OvershootInterpolator() { mT = 2; }
    public OvershootInterpolator(float t) { mT = t; }
    public OvershootInterpolator(android.content.Context c, android.util.AttributeSet a) { mT = 2; }
    public float getInterpolation(float t) { t -= 1.0f; return t * t * ((mT + 1) * t + mT) + 1.0f; }
}
