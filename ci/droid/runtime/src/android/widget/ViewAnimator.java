package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import lab.droid.Attrs;

/** Shows one child at a time. In/out animations are kept for the app to read back; switches happen at once. */
public class ViewAnimator extends FrameLayout {
    int mWhichChild;
    boolean mFirstTime = true, mAnimateFirstTime = true;
    Animation mInAnimation, mOutAnimation;

    public ViewAnimator(Context c) { super(c); }
    public ViewAnimator(Context c, AttributeSet a) {
        super(c, a);
        if (a instanceof Attrs) {
            Attrs t = (Attrs) a;
            int in = t.getAttributeResourceValue(Attrs.NS_ANDROID, "inAnimation", 0), out = t.getAttributeResourceValue(Attrs.NS_ANDROID, "outAnimation", 0);
            try { if (in != 0) mInAnimation = AnimationUtils.loadAnimation(c, in); if (out != 0) mOutAnimation = AnimationUtils.loadAnimation(c, out); } catch (RuntimeException e) {}
            mAnimateFirstTime = t.bool("animateFirstView", true);
        }
    }

    public void setDisplayedChild(int which) {
        int n = getChildCount();
        mWhichChild = n == 0 ? 0 : which >= n ? 0 : which < 0 ? n - 1 : which;
        showOnly(mWhichChild);
    }
    public int getDisplayedChild() { return mWhichChild; }
    public void showNext() { setDisplayedChild(mWhichChild + 1); }
    public void showPrevious() { setDisplayedChild(mWhichChild - 1); }
    void showOnly(int childIndex, boolean animate) { showOnly(childIndex); }
    void showOnly(int childIndex) {
        for (int i = 0; i < getChildCount(); i++) getChildAt(i).setVisibility(i == childIndex ? View.VISIBLE : View.GONE);
        mFirstTime = false;
        requestLayout(); invalidate();
    }

    @Override public void addView(View child, int index, ViewGroup.LayoutParams params) {
        super.addView(child, index, params);
        if (getChildCount() == 1) child.setVisibility(View.VISIBLE); else child.setVisibility(View.GONE);
        if (index >= 0 && mWhichChild >= index) setDisplayedChild(mWhichChild + 1);
    }
    @Override public void removeAllViews() { super.removeAllViews(); mWhichChild = 0; mFirstTime = true; }
    @Override public void removeView(View v) { int i = indexOfChild(v); if (i >= 0) removeViewAt(i); }
    @Override public void removeViewAt(int index) {
        super.removeViewAt(index);
        int n = getChildCount();
        if (n == 0) { mWhichChild = 0; mFirstTime = true; }
        else if (mWhichChild >= n) setDisplayedChild(n - 1);
        else if (mWhichChild == index) setDisplayedChild(mWhichChild);
    }
    public View getCurrentView() { return getChildAt(mWhichChild); }
    public Animation getInAnimation() { return mInAnimation; }
    public void setInAnimation(Animation a) { mInAnimation = a; }
    public Animation getOutAnimation() { return mOutAnimation; }
    public void setOutAnimation(Animation a) { mOutAnimation = a; }
    public void setInAnimation(Context c, int id) { setInAnimation(AnimationUtils.loadAnimation(c, id)); }
    public void setOutAnimation(Context c, int id) { setOutAnimation(AnimationUtils.loadAnimation(c, id)); }
    public boolean getAnimateFirstView() { return mAnimateFirstTime; }
    public void setAnimateFirstView(boolean f) { mAnimateFirstTime = f; }
    @Override public int getBaseline() { View v = getCurrentView(); return v != null ? v.getBaseline() : super.getBaseline(); }
    @Override public CharSequence getAccessibilityClassName() { return ViewAnimator.class.getName(); }
}
