package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.*;
import lab.droid.Attrs;

/** A vertical scroll area: a native scroll view holds the child; Android measures the child with unlimited height. */
public class ScrollView extends FrameLayout {
    private boolean mFill;
    public ScrollView(Context c) { super(c); }
    public ScrollView(Context c, AttributeSet a) { this(c, a, 0); }
    public ScrollView(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public ScrollView(Context c, AttributeSet a, int s, int r) { super(c, a, s, r); if (a instanceof Attrs) mFill = ((Attrs) a).bool("fillViewport", false); }
    protected String lab$kind() { return "scroll"; }
    public void setFillViewport(boolean f) { mFill = f; requestLayout(); }
    public boolean isFillViewport() { return mFill; }
    public void setSmoothScrollingEnabled(boolean e) {}
    @Override protected void onMeasure(int widthSpec, int heightSpec) {
        int w = MeasureSpec.getSize(widthSpec), h = MeasureSpec.getSize(heightSpec);
        int childH = 0, childW = 0;
        if (getChildCount() > 0) {
            View c = getChildAt(0); MarginLayoutParams lp = lab$margins(c);
            int ws = getChildMeasureSpec(widthSpec, getPaddingLeft() + getPaddingRight() + lp.leftMargin + lp.rightMargin, lp.width);
            c.measure(ws, MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED));
            int inner = h - getPaddingTop() - getPaddingBottom() - lp.topMargin - lp.bottomMargin;
            if (mFill && MeasureSpec.getMode(heightSpec) != MeasureSpec.UNSPECIFIED && c.getMeasuredHeight() < inner)
                c.measure(ws, MeasureSpec.makeMeasureSpec(inner, MeasureSpec.EXACTLY));
            childH = c.getMeasuredHeight() + lp.topMargin + lp.bottomMargin; childW = c.getMeasuredWidth() + lp.leftMargin + lp.rightMargin;
        }
        int mw = MeasureSpec.getMode(widthSpec) == MeasureSpec.UNSPECIFIED ? childW + getPaddingLeft() + getPaddingRight() : resolveSize(childW + getPaddingLeft() + getPaddingRight(), widthSpec);
        int mh = MeasureSpec.getMode(heightSpec) == MeasureSpec.UNSPECIFIED ? childH + getPaddingTop() + getPaddingBottom() : resolveSize(childH + getPaddingTop() + getPaddingBottom(), heightSpec);
        setMeasuredDimension(mw, mh);
    }
    @Override protected void onLayout(boolean changed, int l, int t, int r, int b) {
        if (getChildCount() == 0) return;
        View c = getChildAt(0); MarginLayoutParams lp = lab$margins(c);
        int x = getPaddingLeft() + lp.leftMargin, y = getPaddingTop() + lp.topMargin;
        c.layout(x, y, x + c.getMeasuredWidth(), y + c.getMeasuredHeight());
        nv().setContentSize(r - l, c.getMeasuredHeight() + getPaddingTop() + getPaddingBottom() + lp.topMargin + lp.bottomMargin);
    }
    @Override public void scrollTo(int x, int y) { super.scrollTo(x, Math.max(0, y)); nv().scrollTo(x, Math.max(0, y)); }
    public final void smoothScrollTo(int x, int y) { scrollTo(x, y); }
    /** Android's computeScrollDeltaToGetChildRectOnScreen (no fading edge): how far to scroll so rect, in content coordinates, shows */
    protected int computeScrollDeltaToGetChildRectOnScreen(android.graphics.Rect rect) {
        if (getChildCount() == 0) return 0;
        int height = getHeight() - getPaddingTop() - getPaddingBottom(), top = getScrollY(), bottom = top + height;
        int max = Math.max(0, getChildAt(0).getBottom() + getPaddingBottom() - getHeight());
        int delta = 0;
        if (rect.bottom > bottom && rect.top > top) delta = rect.height() > height ? rect.top - top : rect.bottom - bottom;
        else if (rect.top < top && rect.bottom < bottom) delta = rect.height() > height ? -(bottom - rect.bottom) : -(top - rect.top);
        return Math.max(-top, Math.min(delta, max - top));
    }
    @Override public boolean requestChildRectangleOnScreen(View child, android.graphics.Rect r, boolean immediate) {
        r.offset(child.getLeft() - child.getScrollX(), child.getTop() - child.getScrollY());
        int d = computeScrollDeltaToGetChildRectOnScreen(r);
        if (d != 0) scrollTo(getScrollX(), getScrollY() + d);
        return d != 0;
    }
    @Override public void requestChildFocus(View child, View focused) {
        if (focused != null && focused.getRevealOnFocusHint() && focused != this) {
            android.graphics.Rect r = new android.graphics.Rect(); focused.getDrawingRect(r); offsetDescendantRectToMyCoords(focused, r);
            int d = computeScrollDeltaToGetChildRectOnScreen(r); if (d != 0) scrollTo(getScrollX(), getScrollY() + d);
        }
        super.requestChildFocus(child, focused);
    }
    public final void smoothScrollBy(int dx, int dy) { scrollTo(getScrollX() + dx, getScrollY() + dy); }
    public boolean fullScroll(int direction) {
        if (direction == View.FOCUS_DOWN && getChildCount() > 0) scrollTo(0, Math.max(0, getChildAt(0).getHeight() - getHeight()));
        else scrollTo(0, 0);
        return true;
    }
    public boolean pageScroll(int direction) { return fullScroll(direction); }
    public boolean arrowScroll(int direction) { return false; }
    public void fling(int v) {}
    @Override public boolean canScrollVertically(int d) { return getChildCount() > 0 && getChildAt(0).getHeight() > getHeight(); }
    public int getMaxScrollAmount() { return getHeight() / 2; }
    @Override public void addView(View child) { if (getChildCount() > 0) throw new IllegalStateException("ScrollView can host only one direct child"); super.addView(child); }
    @Override public void addView(View child, int index, ViewGroup.LayoutParams p) { if (getChildCount() > 0) throw new IllegalStateException("ScrollView can host only one direct child"); super.addView(child, index, p); }
    @Override protected FrameLayout.LayoutParams generateDefaultLayoutParams() { return new FrameLayout.LayoutParams(-1, -2); }
}
