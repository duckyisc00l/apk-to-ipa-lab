package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.*;
import lab.droid.Attrs;

public class FrameLayout extends ViewGroup {
    private boolean mMeasureAllChildren;
    private int mForegroundGravity = Gravity.FILL;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public static final int UNSPECIFIED_GRAVITY = -1;
        public int gravity = UNSPECIFIED_GRAVITY;
        public LayoutParams(int w, int h) { super(w, h); }
        public LayoutParams(int w, int h, int gravity) { super(w, h); this.gravity = gravity; }
        public LayoutParams(ViewGroup.LayoutParams s) { super(s); if (s instanceof LayoutParams) gravity = ((LayoutParams) s).gravity; }
        public LayoutParams(ViewGroup.MarginLayoutParams s) { super(s); }
        public LayoutParams(LayoutParams s) { super(s); gravity = s.gravity; }
        public LayoutParams(Context c, AttributeSet attrs) {
            super(c, attrs);
            if (attrs instanceof Attrs) gravity = Gravity.lab$parse(((Attrs) attrs).get("layout_gravity"), UNSPECIFIED_GRAVITY);
        }
    }

    public FrameLayout(Context c) { super(c); }
    public FrameLayout(Context c, AttributeSet a) { this(c, a, 0); }
    public FrameLayout(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public FrameLayout(Context c, AttributeSet a, int s, int r) {
        super(c, a, s, r);
        if (a instanceof Attrs) { mMeasureAllChildren = ((Attrs) a).bool("measureAllChildren", false); mForegroundGravity = Gravity.lab$parse(((Attrs) a).get("foregroundGravity"), Gravity.FILL); }
    }
    public void setMeasureAllChildren(boolean m) { mMeasureAllChildren = m; }
    public boolean getMeasureAllChildren() { return mMeasureAllChildren; }
    public void setForegroundGravity(int g) { mForegroundGravity = g; }
    public int getForegroundGravity() { return mForegroundGravity; }

    @Override protected ViewGroup.LayoutParams generateDefaultLayoutParams() { return new LayoutParams(-1, -1); }
    @Override public LayoutParams generateLayoutParams(AttributeSet attrs) { return new LayoutParams(getContext(), attrs); }
    @Override protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams p) { return p instanceof MarginLayoutParams ? new LayoutParams((MarginLayoutParams) p) : new LayoutParams(p); }
    @Override protected boolean checkLayoutParams(ViewGroup.LayoutParams p) { return p instanceof LayoutParams; }

    @Override protected void onMeasure(int widthSpec, int heightSpec) {
        int n = getChildCount(), maxW = 0, maxH = 0, state = 0;
        boolean notExact = MeasureSpec.getMode(widthSpec) != MeasureSpec.EXACTLY || MeasureSpec.getMode(heightSpec) != MeasureSpec.EXACTLY;
        java.util.List<View> matchKids = new java.util.ArrayList<View>();
        for (int i = 0; i < n; i++) {
            View c = getChildAt(i);
            if (!mMeasureAllChildren && c.getVisibility() == GONE) continue;
            measureChildWithMargins(c, widthSpec, 0, heightSpec, 0);
            MarginLayoutParams lp = lab$margins(c);
            maxW = Math.max(maxW, c.getMeasuredWidth() + lp.leftMargin + lp.rightMargin);
            maxH = Math.max(maxH, c.getMeasuredHeight() + lp.topMargin + lp.bottomMargin);
            state = combineMeasuredStates(state, c.getMeasuredState());
            if (notExact && (lp.width == -1 || lp.height == -1)) matchKids.add(c);
        }
        maxW += getPaddingLeft() + getPaddingRight(); maxH += getPaddingTop() + getPaddingBottom();
        maxW = Math.max(maxW, getSuggestedMinimumWidth()); maxH = Math.max(maxH, getSuggestedMinimumHeight());
        setMeasuredDimension(resolveSizeAndState(maxW, widthSpec, state), resolveSizeAndState(maxH, heightSpec, state << MEASURED_HEIGHT_STATE_SHIFT));
        if (matchKids.size() > 1) for (View c : matchKids) {
            MarginLayoutParams lp = lab$margins(c);
            int ws = lp.width == -1 ? MeasureSpec.makeMeasureSpec(Math.max(0, getMeasuredWidth() - getPaddingLeft() - getPaddingRight() - lp.leftMargin - lp.rightMargin), MeasureSpec.EXACTLY)
                    : getChildMeasureSpec(widthSpec, getPaddingLeft() + getPaddingRight() + lp.leftMargin + lp.rightMargin, lp.width);
            int hs = lp.height == -1 ? MeasureSpec.makeMeasureSpec(Math.max(0, getMeasuredHeight() - getPaddingTop() - getPaddingBottom() - lp.topMargin - lp.bottomMargin), MeasureSpec.EXACTLY)
                    : getChildMeasureSpec(heightSpec, getPaddingTop() + getPaddingBottom() + lp.topMargin + lp.bottomMargin, lp.height);
            c.measure(ws, hs);
        }
    }

    @Override protected void onLayout(boolean changed, int l, int t, int r, int b) {
        int pl = getPaddingLeft(), pr = r - l - getPaddingRight(), pt = getPaddingTop(), pb = b - t - getPaddingBottom();
        for (int i = 0; i < getChildCount(); i++) {
            View c = getChildAt(i);
            if (c.getVisibility() == GONE) continue;
            int w = c.getMeasuredWidth(), h = c.getMeasuredHeight();
            ViewGroup.LayoutParams p = c.getLayoutParams();
            MarginLayoutParams lp = lab$margins(c);
            int g = p instanceof LayoutParams ? ((LayoutParams) p).gravity : -1;
            if (g == -1) g = Gravity.TOP | Gravity.START;
            int hg = g & Gravity.HORIZONTAL_GRAVITY_MASK, vg = g & Gravity.VERTICAL_GRAVITY_MASK, cl, ct;
            if (hg == Gravity.CENTER_HORIZONTAL) cl = pl + (pr - pl - w) / 2 + lp.leftMargin - lp.rightMargin;
            else if (hg == Gravity.RIGHT) cl = pr - w - lp.rightMargin;
            else cl = pl + lp.leftMargin;
            if (vg == Gravity.CENTER_VERTICAL) ct = pt + (pb - pt - h) / 2 + lp.topMargin - lp.bottomMargin;
            else if (vg == Gravity.BOTTOM) ct = pb - h - lp.bottomMargin;
            else ct = pt + lp.topMargin;
            c.layout(cl, ct, cl + w, ct + h);
        }
    }
}
