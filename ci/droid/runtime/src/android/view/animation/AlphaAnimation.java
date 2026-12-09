package android.view.animation;

import android.view.View;

public class AlphaAnimation extends Animation {
    private final float mFrom, mTo; private float mOld;
    public AlphaAnimation(float from, float to) { mFrom = from; mTo = to; }
    public AlphaAnimation(android.content.Context c, android.util.AttributeSet a) { this(1, 1); }
    void lab$begin(View v) { mOld = v.getAlpha(); }
    void lab$set(View v, float f) { v.setAlpha(mFrom + (mTo - mFrom) * f); }
    void lab$restore(View v) { v.setAlpha(mOld); }
}
