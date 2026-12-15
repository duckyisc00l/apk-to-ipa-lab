package android.animation;

import android.graphics.Rect;

public class RectEvaluator implements TypeEvaluator<Rect> {
    private Rect mRect;
    public RectEvaluator() {}
    public RectEvaluator(Rect reuseRect) { mRect = reuseRect; }
    public Rect evaluate(float f, Rect a, Rect b) {
        int l = a.left + (int) ((b.left - a.left) * f), t = a.top + (int) ((b.top - a.top) * f);
        int r = a.right + (int) ((b.right - a.right) * f), btm = a.bottom + (int) ((b.bottom - a.bottom) * f);
        if (mRect == null) return new Rect(l, t, r, btm);
        mRect.set(l, t, r, btm);
        return mRect;
    }
}
