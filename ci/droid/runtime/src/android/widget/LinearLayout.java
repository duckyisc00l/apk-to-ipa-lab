package android.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.*;
import lab.droid.Attrs;
import lab.droid.Res;

public class LinearLayout extends ViewGroup {
    public static final int HORIZONTAL = 0, VERTICAL = 1;
    public static final int SHOW_DIVIDER_NONE = 0, SHOW_DIVIDER_BEGINNING = 1, SHOW_DIVIDER_MIDDLE = 2, SHOW_DIVIDER_END = 4;
    private int mOrientation = HORIZONTAL, mGravity = Gravity.START | Gravity.TOP, mTotalLength;
    private float mWeightSum = -1;
    private boolean mBaselineAligned = true;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public float weight;
        public int gravity = -1;
        public LayoutParams(int w, int h) { super(w, h); }
        public LayoutParams(int w, int h, float weight) { super(w, h); this.weight = weight; }
        public LayoutParams(ViewGroup.LayoutParams p) { super(p); }
        public LayoutParams(ViewGroup.MarginLayoutParams p) { super(p); }
        public LayoutParams(LayoutParams p) { super(p); weight = p.weight; gravity = p.gravity; }
        public LayoutParams(Context c, AttributeSet attrs) {
            super(c, attrs);
            if (attrs instanceof Attrs) { weight = ((Attrs) attrs).number("layout_weight", 0); gravity = Gravity.lab$parse(((Attrs) attrs).get("layout_gravity"), -1); }
        }
    }

    public LinearLayout(Context c) { super(c); }
    public LinearLayout(Context c, AttributeSet a) { this(c, a, 0); }
    public LinearLayout(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public LinearLayout(Context c, AttributeSet a, int s, int r) {
        super(c, a, s, r);
        if (a instanceof Attrs) {
            Attrs at = (Attrs) a;
            Object o = at.resolved("orientation");
            if (o != null) mOrientation = o.toString().equals("vertical") || o.toString().equals("1") ? VERTICAL : HORIZONTAL;
            mGravity = Gravity.lab$parse(at.get("gravity"), mGravity);
            mWeightSum = at.number("weightSum", -1);
            mBaselineAligned = at.bool("baselineAligned", true);
        }
    }
    public void setOrientation(int o) { mOrientation = o; requestLayout(); }
    public int getOrientation() { return mOrientation; }
    public void setGravity(int g) { mGravity = g; requestLayout(); }
    public int getGravity() { return mGravity; }
    public void setHorizontalGravity(int g) { mGravity = (mGravity & Gravity.VERTICAL_GRAVITY_MASK) | (g & Gravity.RELATIVE_HORIZONTAL_GRAVITY_MASK); requestLayout(); }
    public void setVerticalGravity(int g) { mGravity = (mGravity & ~Gravity.VERTICAL_GRAVITY_MASK) | (g & Gravity.VERTICAL_GRAVITY_MASK); requestLayout(); }
    public void setWeightSum(float w) { mWeightSum = w; requestLayout(); }
    public float getWeightSum() { return mWeightSum; }
    public void setBaselineAligned(boolean b) { mBaselineAligned = b; }
    public boolean isBaselineAligned() { return mBaselineAligned; }
    public void setDividerDrawable(Drawable d) {}
    public void setShowDividers(int s) {}
    public void setDividerPadding(int p) {}
    public void setMeasureWithLargestChildEnabled(boolean e) {}

    @Override protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return mOrientation == VERTICAL ? new LayoutParams(-1, -2) : new LayoutParams(-2, -2);
    }
    @Override public LayoutParams generateLayoutParams(AttributeSet attrs) { return new LayoutParams(getContext(), attrs); }
    @Override protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams p) {
        if (p instanceof LayoutParams) return new LayoutParams((LayoutParams) p);
        if (p instanceof MarginLayoutParams) return new LayoutParams((MarginLayoutParams) p);
        return new LayoutParams(p);
    }
    @Override protected boolean checkLayoutParams(ViewGroup.LayoutParams p) { return p instanceof LayoutParams; }

    static float weightOf(View c) { ViewGroup.LayoutParams p = c.getLayoutParams(); return p instanceof LayoutParams ? ((LayoutParams) p).weight : 0; }
    static int gravityOf(View c) { ViewGroup.LayoutParams p = c.getLayoutParams(); return p instanceof LayoutParams ? ((LayoutParams) p).gravity : -1; }

    @Override protected void onMeasure(int widthSpec, int heightSpec) {
        if (mOrientation == VERTICAL) measureVertical(widthSpec, heightSpec); else measureHorizontal(widthSpec, heightSpec);
    }

    void measureVertical(int widthSpec, int heightSpec) {
        int n = getChildCount(); mTotalLength = 0;
        int maxWidth = 0, state = 0; float totalWeight = 0;
        int heightMode = MeasureSpec.getMode(heightSpec), widthMode = MeasureSpec.getMode(widthSpec);
        boolean matchWidth = false; boolean skipped = false;
        for (int i = 0; i < n; i++) {
            View c = getChildAt(i); if (c.getVisibility() == GONE) continue;
            MarginLayoutParams lp = lab$margins(c); float w = weightOf(c); totalWeight += w;
            if (heightMode == MeasureSpec.EXACTLY && lp.height == 0 && w > 0) {
                mTotalLength += lp.topMargin + lp.bottomMargin; skipped = true;
            } else {
                int oldH = lp.height;
                if (lp.height == 0 && w > 0) lp.height = -2;
                measureChildWithMargins(c, widthSpec, 0, heightSpec, totalWeight == 0 ? mTotalLength : 0);
                lp.height = oldH;
                mTotalLength += c.getMeasuredHeight() + lp.topMargin + lp.bottomMargin;
            }
            if (widthMode != MeasureSpec.EXACTLY && lp.width == -1) matchWidth = true;
            maxWidth = Math.max(maxWidth, (skipped && lp.height == 0 && w > 0 && heightMode == MeasureSpec.EXACTLY ? 0 : c.getMeasuredWidth()) + lp.leftMargin + lp.rightMargin);
            state = combineMeasuredStates(state, c.getMeasuredState());
        }
        mTotalLength += getPaddingTop() + getPaddingBottom();
        int heightSize = resolveSizeAndState(Math.max(mTotalLength, getSuggestedMinimumHeight()), heightSpec, 0);
        int delta = (heightSize & MEASURED_SIZE_MASK) - mTotalLength;
        if (totalWeight > 0 && (skipped || delta != 0)) {
            float weightSum = mWeightSum > 0 ? mWeightSum : totalWeight;
            mTotalLength = 0; maxWidth = 0;
            for (int i = 0; i < n; i++) {
                View c = getChildAt(i); if (c.getVisibility() == GONE) continue;
                MarginLayoutParams lp = lab$margins(c); float w = weightOf(c);
                if (w > 0) {
                    int share = (int) (w * delta / weightSum); weightSum -= w; delta -= share;
                    int childH = (lp.height == 0 && heightMode == MeasureSpec.EXACTLY) ? Math.max(0, share) : Math.max(0, c.getMeasuredHeight() + share);
                    c.measure(getChildMeasureSpec(widthSpec, getPaddingLeft() + getPaddingRight() + lp.leftMargin + lp.rightMargin, lp.width),
                            MeasureSpec.makeMeasureSpec(childH, MeasureSpec.EXACTLY));
                }
                maxWidth = Math.max(maxWidth, c.getMeasuredWidth() + lp.leftMargin + lp.rightMargin);
                mTotalLength += c.getMeasuredHeight() + lp.topMargin + lp.bottomMargin;
            }
            mTotalLength += getPaddingTop() + getPaddingBottom();
        }
        maxWidth += getPaddingLeft() + getPaddingRight();
        maxWidth = Math.max(maxWidth, getSuggestedMinimumWidth());
        setMeasuredDimension(resolveSizeAndState(maxWidth, widthSpec, state), heightSize);
        if (matchWidth) {   // children with match_parent width get our final width
            int uniform = MeasureSpec.makeMeasureSpec(getMeasuredWidth(), MeasureSpec.EXACTLY);
            for (int i = 0; i < n; i++) {
                View c = getChildAt(i); if (c.getVisibility() == GONE) continue;
                MarginLayoutParams lp = lab$margins(c);
                if (lp.width == -1) {
                    int oldH = lp.height; lp.height = c.getMeasuredHeight();
                    measureChildWithMargins(c, uniform, 0, heightSpec, 0);
                    lp.height = oldH;
                }
            }
        }
    }

    void measureHorizontal(int widthSpec, int heightSpec) {
        int n = getChildCount(); mTotalLength = 0;
        int maxHeight = 0, state = 0; float totalWeight = 0;
        int widthMode = MeasureSpec.getMode(widthSpec), heightMode = MeasureSpec.getMode(heightSpec);
        boolean matchHeight = false, skipped = false;
        for (int i = 0; i < n; i++) {
            View c = getChildAt(i); if (c.getVisibility() == GONE) continue;
            MarginLayoutParams lp = lab$margins(c); float w = weightOf(c); totalWeight += w;
            if (widthMode == MeasureSpec.EXACTLY && lp.width == 0 && w > 0) {
                mTotalLength += lp.leftMargin + lp.rightMargin; skipped = true;
            } else {
                int oldW = lp.width;
                if (lp.width == 0 && w > 0) lp.width = -2;
                measureChildWithMargins(c, widthSpec, totalWeight == 0 ? mTotalLength : 0, heightSpec, 0);
                lp.width = oldW;
                mTotalLength += c.getMeasuredWidth() + lp.leftMargin + lp.rightMargin;
            }
            if (heightMode != MeasureSpec.EXACTLY && lp.height == -1) matchHeight = true;
            maxHeight = Math.max(maxHeight, c.getMeasuredHeight() + lp.topMargin + lp.bottomMargin);
            state = combineMeasuredStates(state, c.getMeasuredState());
        }
        mTotalLength += getPaddingLeft() + getPaddingRight();
        int widthSize = resolveSizeAndState(Math.max(mTotalLength, getSuggestedMinimumWidth()), widthSpec, 0);
        int delta = (widthSize & MEASURED_SIZE_MASK) - mTotalLength;
        if (totalWeight > 0 && (skipped || delta != 0)) {
            float weightSum = mWeightSum > 0 ? mWeightSum : totalWeight;
            mTotalLength = 0; maxHeight = 0;
            for (int i = 0; i < n; i++) {
                View c = getChildAt(i); if (c.getVisibility() == GONE) continue;
                MarginLayoutParams lp = lab$margins(c); float w = weightOf(c);
                if (w > 0) {
                    int share = (int) (w * delta / weightSum); weightSum -= w; delta -= share;
                    int childW = (lp.width == 0 && widthMode == MeasureSpec.EXACTLY) ? Math.max(0, share) : Math.max(0, c.getMeasuredWidth() + share);
                    c.measure(MeasureSpec.makeMeasureSpec(childW, MeasureSpec.EXACTLY),
                            getChildMeasureSpec(heightSpec, getPaddingTop() + getPaddingBottom() + lp.topMargin + lp.bottomMargin, lp.height));
                }
                maxHeight = Math.max(maxHeight, c.getMeasuredHeight() + lp.topMargin + lp.bottomMargin);
                mTotalLength += c.getMeasuredWidth() + lp.leftMargin + lp.rightMargin;
            }
            mTotalLength += getPaddingLeft() + getPaddingRight();
        }
        maxHeight += getPaddingTop() + getPaddingBottom();
        maxHeight = Math.max(maxHeight, getSuggestedMinimumHeight());
        setMeasuredDimension(widthSize, resolveSizeAndState(maxHeight, heightSpec, state << MEASURED_HEIGHT_STATE_SHIFT));
        if (matchHeight) {
            int uniform = MeasureSpec.makeMeasureSpec(getMeasuredHeight(), MeasureSpec.EXACTLY);
            for (int i = 0; i < n; i++) {
                View c = getChildAt(i); if (c.getVisibility() == GONE) continue;
                MarginLayoutParams lp = lab$margins(c);
                if (lp.height == -1) {
                    int oldW = lp.width; lp.width = c.getMeasuredWidth();
                    measureChildWithMargins(c, widthSpec, 0, uniform, 0);
                    lp.width = oldW;
                }
            }
        }
    }

    @Override protected void onLayout(boolean changed, int l, int t, int r, int b) {
        int n = getChildCount();
        if (mOrientation == VERTICAL) {
            int width = r - l, childRight = width - getPaddingRight(), space = childRight - getPaddingLeft();
            int childTop;
            switch (mGravity & Gravity.VERTICAL_GRAVITY_MASK) {
                case Gravity.BOTTOM: childTop = getPaddingTop() + b - t - mTotalLength; break;
                case Gravity.CENTER_VERTICAL: childTop = getPaddingTop() + (b - t - mTotalLength) / 2; break;
                default: childTop = getPaddingTop();
            }
            for (int i = 0; i < n; i++) {
                View c = getChildAt(i); if (c.getVisibility() == GONE) continue;
                MarginLayoutParams lp = lab$margins(c);
                int cw = c.getMeasuredWidth(), ch = c.getMeasuredHeight();
                int g = gravityOf(c); if (g < 0) g = mGravity;
                int cl;
                switch (g & Gravity.HORIZONTAL_GRAVITY_MASK) {
                    case Gravity.CENTER_HORIZONTAL: cl = getPaddingLeft() + (space - cw) / 2 + lp.leftMargin - lp.rightMargin; break;
                    case Gravity.RIGHT: cl = childRight - cw - lp.rightMargin; break;
                    default: cl = getPaddingLeft() + lp.leftMargin;
                }
                childTop += lp.topMargin;
                c.layout(cl, childTop, cl + cw, childTop + ch);
                childTop += ch + lp.bottomMargin;
            }
        } else {
            int height = b - t, childBottom = height - getPaddingBottom(), space = childBottom - getPaddingTop();
            int childLeft;
            switch (mGravity & Gravity.HORIZONTAL_GRAVITY_MASK) {
                case Gravity.RIGHT: childLeft = getPaddingLeft() + r - l - mTotalLength; break;
                case Gravity.CENTER_HORIZONTAL: childLeft = getPaddingLeft() + (r - l - mTotalLength) / 2; break;
                default: childLeft = getPaddingLeft();
            }
            for (int i = 0; i < n; i++) {
                View c = getChildAt(i); if (c.getVisibility() == GONE) continue;
                MarginLayoutParams lp = lab$margins(c);
                int cw = c.getMeasuredWidth(), ch = c.getMeasuredHeight();
                int g = gravityOf(c); if (g < 0) g = mGravity;
                int ct;
                switch (g & Gravity.VERTICAL_GRAVITY_MASK) {
                    case Gravity.CENTER_VERTICAL: ct = getPaddingTop() + (space - ch) / 2 + lp.topMargin - lp.bottomMargin; break;
                    case Gravity.BOTTOM: ct = childBottom - ch - lp.bottomMargin; break;
                    default: ct = getPaddingTop() + lp.topMargin;
                }
                childLeft += lp.leftMargin;
                c.layout(childLeft, ct, childLeft + cw, ct + ch);
                childLeft += cw + lp.rightMargin;
            }
        }
    }
}
