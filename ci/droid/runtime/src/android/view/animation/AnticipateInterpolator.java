package android.view.animation;

public class AnticipateInterpolator extends BaseInterpolator {
    private final float mT;
    public AnticipateInterpolator() { mT = 2; }
    public AnticipateInterpolator(float t) { mT = t; }
    public float getInterpolation(float t) { return t * t * ((mT + 1) * t - mT); }
}
