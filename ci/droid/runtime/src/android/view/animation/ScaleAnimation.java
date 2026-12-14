package android.view.animation;

import android.view.View;

public class ScaleAnimation extends Animation {
    private final float mFx, mTx, mFy, mTy; private float mOx, mOy;
    public ScaleAnimation(float fromX, float toX, float fromY, float toY) { mFx = fromX; mTx = toX; mFy = fromY; mTy = toY; }
    public ScaleAnimation(float fromX, float toX, float fromY, float toY, float px, float py) { this(fromX, toX, fromY, toY); }
    public ScaleAnimation(float fromX, float toX, float fromY, float toY, int pxt, float px, int pyt, float py) { this(fromX, toX, fromY, toY); }
    public ScaleAnimation(android.content.Context c, android.util.AttributeSet a) { this(1, 1, 1, 1); }
    void lab$begin(View v) { mOx = v.getScaleX(); mOy = v.getScaleY(); }
    void lab$set(View v, float f) { v.setScaleX(mFx + (mTx - mFx) * f); v.setScaleY(mFy + (mTy - mFy) * f); }
    void lab$restore(View v) { v.setScaleX(mOx); v.setScaleY(mOy); }
}
