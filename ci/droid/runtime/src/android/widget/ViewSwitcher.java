package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/** A ViewAnimator with exactly two children, which a ViewFactory can make. */
public class ViewSwitcher extends ViewAnimator {
    public interface ViewFactory { View makeView(); }
    ViewFactory mFactory;
    public ViewSwitcher(Context c) { super(c); }
    public ViewSwitcher(Context c, AttributeSet a) { super(c, a); }
    @Override public void addView(View child, int index, ViewGroup.LayoutParams params) {
        if (getChildCount() >= 2) throw new IllegalStateException("Can't add more than 2 views to a ViewSwitcher");
        super.addView(child, index, params);
    }
    public View getNextView() { return getChildAt(mWhichChild == 0 ? 1 : 0); }
    private View obtainView() {
        View v = mFactory.makeView();
        FrameLayout.LayoutParams lp = v.getLayoutParams() instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) v.getLayoutParams() : new FrameLayout.LayoutParams(-1, -2);
        addView(v, lp);
        return v;
    }
    public void setFactory(ViewFactory f) { mFactory = f; obtainView(); obtainView(); }
    public void reset() { mFirstTime = true; for (int i = 0; i < getChildCount(); i++) getChildAt(i).setVisibility(View.GONE); }
    @Override public CharSequence getAccessibilityClassName() { return ViewSwitcher.class.getName(); }
}
