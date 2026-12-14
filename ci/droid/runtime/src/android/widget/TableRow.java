package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.*;

/** A row of a TableLayout: a horizontal LinearLayout whose cells take the widths the table worked out for its columns. */
public class TableRow extends LinearLayout {
    int[] lab$widths;   // set by the table before it measures the row
    public static class LayoutParams extends LinearLayout.LayoutParams {
        public int column = -1, span = 1;
        public LayoutParams() { super(-1, -2); }
        public LayoutParams(int w, int h) { super(w, h); }
        public LayoutParams(int w, int h, float weight) { super(w, h, weight); }
        public LayoutParams(int column) { this(); this.column = column; }
        public LayoutParams(ViewGroup.LayoutParams p) { super(p); }
        public LayoutParams(ViewGroup.MarginLayoutParams p) { super(p); }
        public LayoutParams(Context c, AttributeSet a) {
            super(c, a);
            if (a instanceof lab.droid.Attrs) { lab.droid.Attrs at = (lab.droid.Attrs) a; column = at.integer("layout_column", -1); span = Math.max(1, at.integer("layout_span", 1));
                if (at.get("layout_width") == null) width = -1; if (at.get("layout_height") == null) height = -2; }
        }
    }
    public TableRow(Context c) { super(c); setOrientation(HORIZONTAL); }
    public TableRow(Context c, AttributeSet a) { super(c, a); setOrientation(HORIZONTAL); }
    public View getVirtualChildAt(int i) { return getChildAt(i); }
    public int getVirtualChildCount() { return getChildCount(); }
    @Override protected LinearLayout.LayoutParams generateDefaultLayoutParams() { return new LayoutParams(); }
    @Override public LayoutParams generateLayoutParams(AttributeSet attrs) { return new LayoutParams(getContext(), attrs); }
    @Override protected LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams p) {
        if (p instanceof MarginLayoutParams) return new LayoutParams((MarginLayoutParams) p); return new LayoutParams(p);
    }
    @Override protected boolean checkLayoutParams(ViewGroup.LayoutParams p) { return p instanceof TableRow.LayoutParams; }
    static int spanOf(View c) { ViewGroup.LayoutParams p = c.getLayoutParams(); return p instanceof LayoutParams ? ((LayoutParams) p).span : 1; }
    static int columnOf(View c) { ViewGroup.LayoutParams p = c.getLayoutParams(); return p instanceof LayoutParams ? ((LayoutParams) p).column : -1; }

    @Override protected void onMeasure(int widthSpec, int heightSpec) {
        if (lab$widths == null) { super.onMeasure(widthSpec, heightSpec); return; }
        int n = getChildCount(), col = 0, x = getPaddingLeft() + getPaddingRight(), maxH = 0;
        for (int i = 0; i < n; i++) {
            View c = getChildAt(i); if (c.getVisibility() == GONE) continue;
            if (columnOf(c) >= col) col = columnOf(c);
            MarginLayoutParams lp = lab$margins(c);
            int w = 0; for (int k = 0; k < spanOf(c) && col + k < lab$widths.length; k++) w += lab$widths[col + k];
            col += spanOf(c);
            c.measure(MeasureSpec.makeMeasureSpec(Math.max(0, w - lp.leftMargin - lp.rightMargin), MeasureSpec.EXACTLY),
                    getChildMeasureSpec(heightSpec, getPaddingTop() + getPaddingBottom() + lp.topMargin + lp.bottomMargin, lp.height));
            x += w; maxH = Math.max(maxH, c.getMeasuredHeight() + lp.topMargin + lp.bottomMargin);
        }
        setMeasuredDimension(resolveSize(x, widthSpec), resolveSize(maxH + getPaddingTop() + getPaddingBottom(), heightSpec));
    }
    @Override protected void onLayout(boolean changed, int l, int t, int r, int b) {
        if (lab$widths == null) { super.onLayout(changed, l, t, r, b); return; }
        int n = getChildCount(), col = 0, x = getPaddingLeft();
        for (int i = 0; i < n; i++) {
            View c = getChildAt(i); if (c.getVisibility() == GONE) continue;
            if (columnOf(c) >= col) { for (int k = col; k < columnOf(c) && k < lab$widths.length; k++) x += lab$widths[k]; col = columnOf(c); }
            MarginLayoutParams lp = lab$margins(c);
            int w = 0; for (int k = 0; k < spanOf(c) && col + k < lab$widths.length; k++) w += lab$widths[col + k];
            col += spanOf(c);
            int top = getPaddingTop() + lp.topMargin, h = c.getMeasuredHeight();
            int g = gravityOf(c); if (g < 0) g = getGravity();
            int vg = g & Gravity.VERTICAL_GRAVITY_MASK, space = b - t - getPaddingTop() - getPaddingBottom();
            if (vg == Gravity.CENTER_VERTICAL) top = getPaddingTop() + (space - h) / 2; else if (vg == Gravity.BOTTOM) top = b - t - getPaddingBottom() - lp.bottomMargin - h;
            c.layout(x + lp.leftMargin, top, x + lp.leftMargin + c.getMeasuredWidth(), top + h);
            x += w;
        }
    }
}
