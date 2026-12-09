package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.*;
import lab.droid.Attrs;

/** Children at fixed x/y (layout_x, layout_y); WebView's base class. */
@Deprecated
public class AbsoluteLayout extends ViewGroup {
    public static class LayoutParams extends ViewGroup.LayoutParams {
        public int x, y;
        public LayoutParams(int w, int h, int x, int y) { super(w, h); this.x = x; this.y = y; }
        public LayoutParams(ViewGroup.LayoutParams s) { super(s); }
        public LayoutParams(Context c, AttributeSet a) {
            super(c, a);
            if (a instanceof Attrs) { x = (int) ((Attrs) a).dimen("layout_x", 0); y = (int) ((Attrs) a).dimen("layout_y", 0); }
        }
        public String debug(String output) { return output + "Absolute.LayoutParams={width=" + width + ", height=" + height + " x=" + x + " y=" + y + "}"; }
    }
    public AbsoluteLayout(Context c) { super(c); }
    public AbsoluteLayout(Context c, AttributeSet a) { this(c, a, 0); }
    public AbsoluteLayout(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public AbsoluteLayout(Context c, AttributeSet a, int s, int r) { super(c, a, s, r); }

    @Override protected ViewGroup.LayoutParams generateDefaultLayoutParams() { return new LayoutParams(-2, -2, 0, 0); }
    @Override public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attrs) { return new LayoutParams(getContext(), attrs); }
    @Override protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams p) { return new LayoutParams(p); }
    @Override protected boolean checkLayoutParams(ViewGroup.LayoutParams p) { return p instanceof LayoutParams; }

    @Override protected void onMeasure(int widthSpec, int heightSpec) {
        int maxW = 0, maxH = 0;
        measureChildren(widthSpec, heightSpec);
        for (int i = 0; i < getChildCount(); i++) {
            View c = getChildAt(i); if (c.getVisibility() == GONE) continue;
            int x = 0, y = 0; ViewGroup.LayoutParams p = c.getLayoutParams();
            if (p instanceof LayoutParams) { x = ((LayoutParams) p).x; y = ((LayoutParams) p).y; }
            maxW = Math.max(maxW, x + c.getMeasuredWidth()); maxH = Math.max(maxH, y + c.getMeasuredHeight());
        }
        maxW += getPaddingLeft() + getPaddingRight(); maxH += getPaddingTop() + getPaddingBottom();
        maxW = Math.max(maxW, getSuggestedMinimumWidth()); maxH = Math.max(maxH, getSuggestedMinimumHeight());
        setMeasuredDimension(resolveSizeAndState(maxW, widthSpec, 0), resolveSizeAndState(maxH, heightSpec, 0));
    }
    @Override protected void onLayout(boolean changed, int l, int t, int r, int b) {
        for (int i = 0; i < getChildCount(); i++) {
            View c = getChildAt(i); if (c.getVisibility() == GONE) continue;
            int x = getPaddingLeft(), y = getPaddingTop(); ViewGroup.LayoutParams p = c.getLayoutParams();
            if (p instanceof LayoutParams) { x += ((LayoutParams) p).x; y += ((LayoutParams) p).y; }
            c.layout(x, y, x + c.getMeasuredWidth(), y + c.getMeasuredHeight());
        }
    }
    @Override public boolean shouldDelayChildPressedState() { return false; }
}
