package android.animation;

public abstract class Keyframe implements Cloneable {
    float mFraction; Object mValue; TimeInterpolator mInterp;
    public static Keyframe ofFloat(float f, float v) { Keyframe k = new Keyframe() {}; k.mFraction = f; k.mValue = v; return k; }
    public static Keyframe ofFloat(float f) { return ofFloat(f, 0); }
    public static Keyframe ofInt(float f, int v) { Keyframe k = new Keyframe() {}; k.mFraction = f; k.mValue = v; return k; }
    public static Keyframe ofObject(float f, Object v) { Keyframe k = new Keyframe() {}; k.mFraction = f; k.mValue = v; return k; }
    public Object getValue() { return mValue; }
    public void setValue(Object v) { mValue = v; }
    public float getFraction() { return mFraction; }
    public void setFraction(float f) { mFraction = f; }
    public void setInterpolator(TimeInterpolator i) { mInterp = i; }
    public Keyframe clone() { try { return (Keyframe) super.clone(); } catch (CloneNotSupportedException e) { throw new AssertionError(); } }
}
