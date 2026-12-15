package android.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Rect;

/** Circular reveal. The view is shown through a growing (or shrinking) clip around the circle's centre; the clip is
 *  the circle's square, since views clip to rectangles here. As on Android, the clip comes off when the animation ends. */
public final class ViewAnimationUtils {
    ViewAnimationUtils() {}
    public static Animator createCircularReveal(final View view, final int cx, final int cy, float startRadius, float endRadius) {
        final ValueAnimator a = ValueAnimator.ofFloat(startRadius, endRadius);
        final Rect before = view.getClipBounds();
        a.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { public void onAnimationUpdate(ValueAnimator v) {
            int r = (int) Math.ceil(((Number) v.getAnimatedValue()).floatValue());
            view.setClipBounds(new Rect(cx - r, cy - r, cx + r, cy + r));
        } });
        a.addListener(new AnimatorListenerAdapter() {
            boolean done;
            void restore() { if (done) return; done = true; view.setClipBounds(before); }
            @Override public void onAnimationStart(Animator x) { done = false; }
            @Override public void onAnimationEnd(Animator x) { restore(); }
            @Override public void onAnimationCancel(Animator x) { restore(); }
        });
        return a;
    }
}
