package android.view.animation;

import android.view.View;

public class RotateAnimation extends Animation {
    private final float mFrom, mTo; private float mOld;
    public RotateAnimation(float from, float to) { mFrom = from; mTo = to; }
    public RotateAnimation(float from, float to, float px, float py) { this(from, to); }
    public RotateAnimation(float from, float to, int pxt, float px, int pyt, float py) { this(from, to); }
    public RotateAnimation(android.content.Context c, android.util.AttributeSet a) { this(0, 0); }
    void lab$begin(View v) { mOld = v.getRotation(); }
    void lab$set(View v, float f) { v.setRotation(mFrom + (mTo - mFrom) * f); }
    void lab$restore(View v) { v.setRotation(mOld); }
}
