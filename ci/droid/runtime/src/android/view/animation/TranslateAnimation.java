package android.view.animation;

import android.view.View;

public class TranslateAnimation extends Animation {
    private final int mFxT, mTxT, mFyT, mTyT; private final float mFx, mTx, mFy, mTy; private float mOx, mOy;
    public TranslateAnimation(float fromX, float toX, float fromY, float toY) { this(ABSOLUTE, fromX, ABSOLUTE, toX, ABSOLUTE, fromY, ABSOLUTE, toY); }
    public TranslateAnimation(int fxt, float fx, int txt, float tx, int fyt, float fy, int tyt, float ty) { mFxT = fxt; mFx = fx; mTxT = txt; mTx = tx; mFyT = fyt; mFy = fy; mTyT = tyt; mTy = ty; }
    public TranslateAnimation(android.content.Context c, android.util.AttributeSet a) { this(0, 0, 0, 0); }
    void lab$begin(View v) { mOx = v.getTranslationX(); mOy = v.getTranslationY(); }
    void lab$set(View v, float f) {
        int pw = v.getParent() instanceof View ? ((View) v.getParent()).getWidth() : v.getWidth(), ph = v.getParent() instanceof View ? ((View) v.getParent()).getHeight() : v.getHeight();
        float fx = resolveSize(mFxT, mFx, v.getWidth(), pw), tx = resolveSize(mTxT, mTx, v.getWidth(), pw), fy = resolveSize(mFyT, mFy, v.getHeight(), ph), ty = resolveSize(mTyT, mTy, v.getHeight(), ph);
        v.setTranslationX(mOx + fx + (tx - fx) * f); v.setTranslationY(mOy + fy + (ty - fy) * f);
    }
    void lab$restore(View v) { v.setTranslationX(mOx); v.setTranslationY(mOy); }
}
