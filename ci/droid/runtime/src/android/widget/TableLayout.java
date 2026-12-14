package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.*;

/** Rows stacked vertically; each column as wide as its widest cell, with stretchColumns sharing out any room left. */
public class TableLayout extends LinearLayout {
    private final java.util.Set<Integer> mStretch = new java.util.HashSet<Integer>(), mShrink = new java.util.HashSet<Integer>(), mCollapsed = new java.util.HashSet<Integer>();
    private boolean mStretchAll, mShrinkAll;
    public static class LayoutParams extends LinearLayout.LayoutParams {
        public LayoutParams() { super(-1, -2); }
        public LayoutParams(int w, int h) { super(-1, h); }
        public LayoutParams(int w, int h, float weight) { super(-1, h, weight); }
        public LayoutParams(ViewGroup.LayoutParams p) { super(p); width = -1; }
        public LayoutParams(ViewGroup.MarginLayoutParams p) { super(p); width = -1; }
        public LayoutParams(Context c, AttributeSet a) { super(c, a); width = -1; if (a instanceof lab.droid.Attrs && ((lab.droid.Attrs) a).get("layout_height") == null) height = -2; }
    }
    public TableLayout(Context c) { super(c); setOrientation(VERTICAL); }
    public TableLayout(Context c, AttributeSet a) {
        super(c, a); setOrientation(VERTICAL);
        if (a instanceof lab.droid.Attrs) { lab.droid.Attrs at = (lab.droid.Attrs) a; mStretchAll = parse(at.get("stretchColumns"), mStretch); mShrinkAll = parse(at.get("shrinkColumns"), mShrink); parse(at.get("collapseColumns"), mCollapsed); }
    }
    private static boolean parse(String s, java.util.Set<Integer> into) {
        if (s == null) return false; if (s.trim().equals("*")) return true;
        for (String p : s.split(",")) try { into.add(Integer.parseInt(p.trim())); } catch (NumberFormatException e) {}
        return false;
    }
    public void setStretchAllColumns(boolean b) { mStretchAll = b; requestLayout(); }
    public boolean isStretchAllColumns() { return mStretchAll; }
    public void setShrinkAllColumns(boolean b) { mShrinkAll = b; requestLayout(); }
    public boolean isShrinkAllColumns() { return mShrinkAll; }
    public void setColumnStretchable(int i, boolean b) { if (b) mStretch.add(i); else mStretch.remove(i); requestLayout(); }
    public boolean isColumnStretchable(int i) { return mStretchAll || mStretch.contains(i); }
    public void setColumnShrinkable(int i, boolean b) { if (b) mShrink.add(i); else mShrink.remove(i); requestLayout(); }
    public boolean isColumnShrinkable(int i) { return mShrinkAll || mShrink.contains(i); }
    public void setColumnCollapsed(int i, boolean b) { if (b) mCollapsed.add(i); else mCollapsed.remove(i); requestLayout(); }
    public boolean isColumnCollapsed(int i) { return mCollapsed.contains(i); }
    @Override protected LinearLayout.LayoutParams generateDefaultLayoutParams() { return new LayoutParams(); }
    @Override public LayoutParams generateLayoutParams(AttributeSet attrs) { return new LayoutParams(getContext(), attrs); }
    @Override protected LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams p) {
        if (p instanceof MarginLayoutParams) return new LayoutParams((MarginLayoutParams) p); return new LayoutParams(p);
    }
    @Override protected boolean checkLayoutParams(ViewGroup.LayoutParams p) { return p instanceof TableLayout.LayoutParams; }

    @Override protected void onMeasure(int widthSpec, int heightSpec) {
        int[] w = new int[0];
        int unspec = MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED);
        for (int i = 0; i < getChildCount(); i++) {
            View v = getChildAt(i); if (!(v instanceof TableRow) || v.getVisibility() == GONE) continue;
            TableRow row = (TableRow) v; row.lab$widths = null; int col = 0;
            for (int j = 0; j < row.getChildCount(); j++) {
                View c = row.getChildAt(j); if (c.getVisibility() == GONE) continue;
                if (TableRow.columnOf(c) >= col) col = TableRow.columnOf(c);
                MarginLayoutParams lp = lab$margins(c);
                c.measure(lp.width >= 0 ? MeasureSpec.makeMeasureSpec(lp.width, MeasureSpec.EXACTLY) : unspec, unspec);
                int span = TableRow.spanOf(c);
                if (col + span > w.length) w = java.util.Arrays.copyOf(w, col + span);
                if (span == 1) w[col] = Math.max(w[col], c.getMeasuredWidth() + lp.leftMargin + lp.rightMargin);
                col += span;
            }
        }
        for (int k : mCollapsed) if (k < w.length) w[k] = 0;
        int avail = MeasureSpec.getSize(widthSpec) - getPaddingLeft() - getPaddingRight(), total = 0;
        for (int x : w) total += x;
        if (MeasureSpec.getMode(widthSpec) != MeasureSpec.UNSPECIFIED && w.length > 0) {
            if (total < avail && (MeasureSpec.getMode(widthSpec) == MeasureSpec.EXACTLY || mStretchAll || !mStretch.isEmpty())) {
                java.util.List<Integer> s = new java.util.ArrayList<Integer>();
                for (int k = 0; k < w.length; k++) if (isColumnStretchable(k) && !mCollapsed.contains(k)) s.add(k);
                int extra = avail - total;
                for (int q = 0; q < s.size(); q++) { int add = extra / (s.size() - q); w[s.get(q)] += add; extra -= add; }
            } else if (total > avail) {
                java.util.List<Integer> s = new java.util.ArrayList<Integer>();
                for (int k = 0; k < w.length; k++) if (isColumnShrinkable(k)) s.add(k);
                if (s.isEmpty()) for (int k = w.length - 1; k >= 0; k--) if (w[k] > 0) { s.add(k); break; }   // Android clips; shrink the last so text wraps
                int over = total - avail;
                for (int q = 0; q < s.size(); q++) { int cut = Math.min(w[s.get(q)], over / (s.size() - q)); w[s.get(q)] -= cut; over -= cut; }
            }
        }
        for (int i = 0; i < getChildCount(); i++) { View v = getChildAt(i); if (v instanceof TableRow) ((TableRow) v).lab$widths = w; }
        super.onMeasure(widthSpec, heightSpec);
    }
}
