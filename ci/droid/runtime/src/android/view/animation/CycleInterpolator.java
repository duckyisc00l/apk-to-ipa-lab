package android.view.animation;

public class CycleInterpolator extends BaseInterpolator {
    private final float mCycles;
    public CycleInterpolator(float cycles) { mCycles = cycles; }
    public float getInterpolation(float t) { return (float) Math.sin(2 * mCycles * Math.PI * t); }
}
