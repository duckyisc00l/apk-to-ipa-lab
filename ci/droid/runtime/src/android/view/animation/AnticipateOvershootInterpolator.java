package android.view.animation;

public class AnticipateOvershootInterpolator extends BaseInterpolator {
    private final float mT;
    public AnticipateOvershootInterpolator() { mT = 3; }
    public AnticipateOvershootInterpolator(float t) { mT = t * 1.5f; }
    public float getInterpolation(float t) { if (t < 0.5f) { t *= 2; return 0.5f * t * t * ((mT + 1) * t - mT); } t = t * 2 - 2; return 0.5f * (t * t * ((mT + 1) * t + mT) + 2); }
}
