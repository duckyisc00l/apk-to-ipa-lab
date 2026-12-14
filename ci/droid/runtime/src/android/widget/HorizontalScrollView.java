package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.*;
import lab.droid.Attrs;

public class HorizontalScrollView extends FrameLayout {
    private boolean mFill;
    public HorizontalScrollView(Context c) { super(c); }
    public HorizontalScrollView(Context c, AttributeSet a) { this(c, a, 0); }
    public HorizontalScrollView(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public HorizontalScrollView(Context c, AttributeSet a, int s, int r) { super(c, a, s, r); if (a instanceof Attrs) mFill = ((Attrs) a).bool("fillViewport", false); }
    protected String lab$kind() { return "hscroll"; }
    public void setFillViewport(boolean f) { mFill = f; requestLayout(); }
    public void setSmoothScrollingEnabled(boolean e) {}
    @Override protected void onMeasure(int widthSpec, int heightSpec) {
        int childH = 0, childW = 0;
        if (getChildCount() > 0) {
            View c = getChildAt(0); MarginLayoutParams lp = lab$margins(c);
            int hs = getChildMeasureSpec(heightSpec, getPaddingTop() + getPaddingBottom() + lp.topMargin + lp.bottomMargin, lp.height);
            c.measure(MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED), hs);
            int inner = MeasureSpec.getSize(widthSpec) - getPaddingLeft() - getPaddingRight() - lp.leftMargin - lp.rightMargin;
            if (mFill && MeasureSpec.getMode(widthSpec) != MeasureSpec.UNSPECIFIED && c.getMeasuredWidth() < inner)
                c.measure(MeasureSpec.makeMeasureSpec(inner, MeasureSpec.EXACTLY), hs);
            childH = c.getMeasuredHeight() + lp.topMargin + lp.bottomMargin; childW = c.getMeasuredWidth() + lp.leftMargin + lp.rightMargin;
        }
        setMeasuredDimension(resolveSize(childW + getPaddingLeft() + getPaddingRight(), widthSpec), resolveSize(childH + getPaddingTop() + getPaddingBottom(), heightSpec));
    }
    @Override protected void onLayout(boolean changed, int l, int t, int r, int b) {
        if (getChildCount() == 0) return;
        View c = getChildAt(0); MarginLayoutParams lp = lab$margins(c);
        int x = getPaddingLeft() + lp.leftMargin, y = getPaddingTop() + lp.topMargin;
        c.layout(x, y, x + c.getMeasuredWidth(), y + c.getMeasuredHeight());
        nv().setContentSize(c.getMeasuredWidth() + getPaddingLeft() + getPaddingRight() + lp.leftMargin + lp.rightMargin, b - t);
    }
    @Override public void scrollTo(int x, int y) { super.scrollTo(Math.max(0, x), y); nv().scrollTo(Math.max(0, x), y); }
    public final void smoothScrollTo(int x, int y) { scrollTo(x, y); }
    public final void smoothScrollBy(int dx, int dy) { scrollTo(getScrollX() + dx, getScrollY() + dy); }
    public boolean fullScroll(int d) { if (d == View.FOCUS_RIGHT && getChildCount() > 0) scrollTo(Math.max(0, getChildAt(0).getWidth() - getWidth()), 0); else scrollTo(0, 0); return true; }
    public boolean pageScroll(int d) { return fullScroll(d); }
    @Override public boolean canScrollHorizontally(int d) { return getChildCount() > 0 && getChildAt(0).getWidth() > getWidth(); }
    @Override protected FrameLayout.LayoutParams generateDefaultLayoutParams() { return new FrameLayout.LayoutParams(-2, -1); }
}
