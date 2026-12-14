package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.*;
import lab.droid.Attrs;

/**
 * Android's GridLayout: children placed in cells (explicitly or in reading order), columns as wide as their widest
 * cell, rows as tall as their tallest, spans and weights shared out, gravity inside each cell.
 */
public class GridLayout extends ViewGroup {
    public static final int HORIZONTAL = 0, VERTICAL = 1, UNDEFINED = Integer.MIN_VALUE, ALIGN_BOUNDS = 0, ALIGN_MARGINS = 1;
    public static final Alignment UNDEFINED_ALIGNMENT = new Alignment(-1), TOP = new Alignment(Gravity.TOP), BOTTOM = new Alignment(Gravity.BOTTOM),
            START = new Alignment(Gravity.START), END = new Alignment(Gravity.END), LEFT = new Alignment(Gravity.LEFT), RIGHT = new Alignment(Gravity.RIGHT),
            CENTER = new Alignment(Gravity.CENTER), BASELINE = new Alignment(Gravity.TOP), FILL = new Alignment(Gravity.FILL);

    public static class Alignment { final int g; Alignment(int g) { this.g = g; } }
    public static class Spec {
        final int start, size; final Alignment align; final float weight;
        Spec(int start, int size, Alignment a, float w) { this.start = start; this.size = Math.max(1, size); align = a; weight = w; }
    }
    public static Spec spec(int start, int size, Alignment a, float w) { return new Spec(start, size, a, w); }
    public static Spec spec(int start, Alignment a, float w) { return new Spec(start, 1, a, w); }
    public static Spec spec(int start, int size, float w) { return new Spec(start, size, UNDEFINED_ALIGNMENT, w); }
    public static Spec spec(int start, float w) { return new Spec(start, 1, UNDEFINED_ALIGNMENT, w); }
    public static Spec spec(int start, int size, Alignment a) { return new Spec(start, size, a, 0); }
    public static Spec spec(int start, Alignment a) { return new Spec(start, 1, a, 0); }
    public static Spec spec(int start, int size) { return new Spec(start, size, UNDEFINED_ALIGNMENT, 0); }
    public static Spec spec(int start) { return new Spec(start, 1, UNDEFINED_ALIGNMENT, 0); }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public Spec rowSpec = spec(UNDEFINED), columnSpec = spec(UNDEFINED);
        int gravity = -1;
        public LayoutParams() { super(-2, -2); }
        public LayoutParams(Spec row, Spec col) { super(-2, -2); rowSpec = row; columnSpec = col; }
        public LayoutParams(ViewGroup.LayoutParams p) { super(p); }
        public LayoutParams(ViewGroup.MarginLayoutParams p) { super(p); }
        public LayoutParams(LayoutParams p) { super(p); rowSpec = p.rowSpec; columnSpec = p.columnSpec; gravity = p.gravity; }
        public LayoutParams(Context c, AttributeSet attrs) {
            super(c, attrs);
            if (width == 0 && height == 0 && !(attrs instanceof Attrs && ((Attrs) attrs).get("layout_width") != null)) { width = -2; height = -2; }
            if (attrs instanceof Attrs) {
                Attrs a = (Attrs) attrs;
                gravity = Gravity.lab$parse(a.get("layout_gravity"), -1);
                rowSpec = new Spec(a.integer("layout_row", UNDEFINED), a.integer("layout_rowSpan", 1), UNDEFINED_ALIGNMENT, a.number("layout_rowWeight", 0));
                columnSpec = new Spec(a.integer("layout_column", UNDEFINED), a.integer("layout_columnSpan", 1), UNDEFINED_ALIGNMENT, a.number("layout_columnWeight", 0));
            }
        }
        public void setGravity(int g) { gravity = g; }
    }

    private int mOrientation = HORIZONTAL, mRowCount = UNDEFINED, mColumnCount = UNDEFINED, mAlignmentMode = ALIGN_MARGINS;
    private boolean mUseDefaultMargins, mRowOrderPreserved = true, mColumnOrderPreserved = true;
    // the last measure: cell of each child and the size of every column and row
    private int[] mRow = new int[0], mCol = new int[0], mColW = new int[0], mRowH = new int[0];

    public GridLayout(Context c) { super(c); }
    public GridLayout(Context c, AttributeSet a) { this(c, a, 0); }
    public GridLayout(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public GridLayout(Context c, AttributeSet a, int s, int r) {
        super(c, a, s, r);
        if (a instanceof Attrs) {
            Attrs at = (Attrs) a;
            Object o = at.resolved("orientation");
            if (o != null) mOrientation = o.toString().equals("vertical") || o.toString().equals("1") ? VERTICAL : HORIZONTAL;
            mColumnCount = at.integer("columnCount", UNDEFINED); mRowCount = at.integer("rowCount", UNDEFINED);
            mUseDefaultMargins = at.bool("useDefaultMargins", false);
        }
    }
    public void setOrientation(int o) { mOrientation = o; requestLayout(); }
    public int getOrientation() { return mOrientation; }
    public void setColumnCount(int n) { mColumnCount = n; requestLayout(); }
    public int getColumnCount() { return mColumnCount == UNDEFINED ? mColW.length : mColumnCount; }
    public void setRowCount(int n) { mRowCount = n; requestLayout(); }
    public int getRowCount() { return mRowCount == UNDEFINED ? mRowH.length : mRowCount; }
    public void setUseDefaultMargins(boolean b) { mUseDefaultMargins = b; requestLayout(); }
    public boolean getUseDefaultMargins() { return mUseDefaultMargins; }
    public void setAlignmentMode(int m) { mAlignmentMode = m; }
    public int getAlignmentMode() { return mAlignmentMode; }
    public void setRowOrderPreserved(boolean b) { mRowOrderPreserved = b; }
    public boolean isRowOrderPreserved() { return mRowOrderPreserved; }
    public void setColumnOrderPreserved(boolean b) { mColumnOrderPreserved = b; }
    public boolean isColumnOrderPreserved() { return mColumnOrderPreserved; }
    public void setPrinter(Object p) {}

    @Override protected ViewGroup.LayoutParams generateDefaultLayoutParams() { return new LayoutParams(); }
    @Override public LayoutParams generateLayoutParams(AttributeSet attrs) { return new LayoutParams(getContext(), attrs); }
    @Override protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams p) {
        if (p instanceof LayoutParams) return new LayoutParams((LayoutParams) p);
        if (p instanceof MarginLayoutParams) return new LayoutParams((MarginLayoutParams) p);
        return new LayoutParams(p);
    }
    @Override protected boolean checkLayoutParams(ViewGroup.LayoutParams p) { return p instanceof LayoutParams; }

    private static LayoutParams lp(View c) { ViewGroup.LayoutParams p = c.getLayoutParams(); return p instanceof LayoutParams ? (LayoutParams) p : new LayoutParams(p); }
    private int defMargin() { return mUseDefaultMargins ? Math.round(8 * getResources().getDisplayMetrics().density) : 0; }

    /** each child's cell, Android-style: explicit cells first claim theirs, the rest flow in reading order around them */
    private void place() {
        int n = getChildCount(); mRow = new int[n]; mCol = new int[n];
        boolean horiz = mOrientation == HORIZONTAL;
        int major = horiz ? mColumnCount : mRowCount;   // cells across before wrapping
        java.util.Set<Long> used = new java.util.HashSet<Long>();
        int r = 0, c = 0;
        for (int i = 0; i < n; i++) {
            View v = getChildAt(i); LayoutParams p = lp(v);
            if (v.getVisibility() == GONE) { mRow[i] = -1; continue; }
            int rs = p.rowSpec.size, cs = p.columnSpec.size;
            int er = p.rowSpec.start, ec = p.columnSpec.start;
            if (horiz) {
                if (er != UNDEFINED) { if (er != r) c = 0; r = er; }
                if (ec != UNDEFINED) c = ec;
                else while (true) {
                    if (major != UNDEFINED && major > 0 && c + cs > major) { c = 0; r++; continue; }
                    if (free(used, r, c, rs, cs)) break;
                    c++;
                }
            } else {
                if (ec != UNDEFINED) { if (ec != c) r = 0; c = ec; }
                if (er != UNDEFINED) r = er;
                else while (true) {
                    if (major != UNDEFINED && major > 0 && r + rs > major) { r = 0; c++; continue; }
                    if (free(used, r, c, rs, cs)) break;
                    r++;
                }
            }
            mRow[i] = r; mCol[i] = c;
            for (int a = 0; a < rs; a++) for (int b = 0; b < cs; b++) used.add(((long) (r + a) << 32) | (c + b));
            if (horiz) c += cs; else r += rs;
        }
    }
    private static boolean free(java.util.Set<Long> used, int r, int c, int rs, int cs) {
        for (int a = 0; a < rs; a++) for (int b = 0; b < cs; b++) if (used.contains(((long) (r + a) << 32) | (c + b))) return false;
        return true;
    }

    /** sizes of the cells along one axis: single-span children first, then spans grow the cells they cross evenly */
    private static int[] sizes(int count, int n, int[] start, int[] span, int[] need, float[] weight, float[] laneWeight, int[] order) {
        int[] s = new int[count];
        for (int i = 0; i < n; i++) if (start[i] >= 0 && span[i] == 1) { s[start[i]] = Math.max(s[start[i]], need[i]); laneWeight[start[i]] = Math.max(laneWeight[start[i]], weight[i]); }
        for (int i = 0; i < n; i++) if (start[i] >= 0 && span[i] > 1) {
            int have = 0; for (int k = 0; k < span[i]; k++) have += s[start[i] + k];
            int extra = need[i] - have;
            for (int k = 0; k < span[i] && extra > 0; k++) { int add = extra / (span[i] - k); s[start[i] + k] += add; extra -= add; }
            for (int k = 0; k < span[i]; k++) laneWeight[start[i] + k] = Math.max(laneWeight[start[i] + k], weight[i] / span[i]);
        }
        return s;
    }
    private static void stretch(int[] s, float[] w, int total) {
        int sum = 0; float ws = 0; for (int i = 0; i < s.length; i++) { sum += s[i]; ws += w[i]; }
        int extra = total - sum; if (extra <= 0 || ws <= 0) return;
        for (int i = 0; i < s.length; i++) if (w[i] > 0) { int add = (int) (extra * w[i] / ws); s[i] += add; extra -= add; ws -= w[i]; }
    }

    @Override protected void onMeasure(int widthSpec, int heightSpec) {
        place();
        int n = getChildCount(), cols = Math.max(0, mColumnCount == UNDEFINED ? 0 : mColumnCount), rows = Math.max(0, mRowCount == UNDEFINED ? 0 : mRowCount);
        int[] rs = new int[n], cs = new int[n], needW = new int[n], needH = new int[n];
        float[] ww = new float[n], wh = new float[n];
        int dm = defMargin(), state = 0;
        int padW = getPaddingLeft() + getPaddingRight(), padH = getPaddingTop() + getPaddingBottom();
        for (int i = 0; i < n; i++) {
            View v = getChildAt(i); if (mRow[i] < 0) { mCol[i] = -1; continue; }
            LayoutParams p = lp(v);
            rs[i] = p.rowSpec.size; cs[i] = p.columnSpec.size; ww[i] = p.columnSpec.weight; wh[i] = p.rowSpec.weight;
            cols = Math.max(cols, mCol[i] + cs[i]); rows = Math.max(rows, mRow[i] + rs[i]);
            int mh = p.leftMargin + p.rightMargin + 2 * dm, mv = p.topMargin + p.bottomMargin + 2 * dm;
            // match_parent or 0 means "as wide as the cell": measure at its natural size first
            int cw = p.width >= 0 && !(p.width == 0 && ww[i] > 0) ? MeasureSpec.makeMeasureSpec(p.width, MeasureSpec.EXACTLY) : MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED);
            int ch = p.height >= 0 && !(p.height == 0 && wh[i] > 0) ? MeasureSpec.makeMeasureSpec(p.height, MeasureSpec.EXACTLY) : MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED);
            if (p.width == -2 && MeasureSpec.getMode(widthSpec) != MeasureSpec.UNSPECIFIED) cw = MeasureSpec.makeMeasureSpec(Math.max(0, MeasureSpec.getSize(widthSpec) - padW - mh), MeasureSpec.AT_MOST);
            v.measure(cw, ch);
            needW[i] = v.getMeasuredWidth() + mh; needH[i] = v.getMeasuredHeight() + mv;
            state = combineMeasuredStates(state, v.getMeasuredState());
        }
        float[] colW = new float[cols], rowW = new float[rows];
        mColW = sizes(cols, n, mCol, cs, needW, ww, colW, null);
        int wMode = MeasureSpec.getMode(widthSpec), hMode = MeasureSpec.getMode(heightSpec);
        if (wMode == MeasureSpec.EXACTLY) stretch(mColW, colW, MeasureSpec.getSize(widthSpec) - padW);
        // now that columns are known, children that fill their cell are measured at the cell's width so text wraps right
        for (int i = 0; i < n; i++) {
            if (mCol[i] < 0) continue; View v = getChildAt(i); LayoutParams p = lp(v);
            int cell = 0; for (int k = 0; k < cs[i]; k++) cell += mColW[mCol[i] + k];
            cell -= p.leftMargin + p.rightMargin + 2 * dm;
            boolean fill = p.width == -1 || (p.width == 0 && ww[i] > 0) || (p.gravity >= 0 && (p.gravity & Gravity.HORIZONTAL_GRAVITY_MASK) == Gravity.FILL_HORIZONTAL);
            if (fill || v.getMeasuredWidth() > cell) {
                int ch = p.height >= 0 && !(p.height == 0 && wh[i] > 0) ? MeasureSpec.makeMeasureSpec(p.height, MeasureSpec.EXACTLY) : MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED);
                v.measure(MeasureSpec.makeMeasureSpec(Math.max(0, cell), fill ? MeasureSpec.EXACTLY : MeasureSpec.AT_MOST), ch);
                needH[i] = v.getMeasuredHeight() + p.topMargin + p.bottomMargin + 2 * dm;
            }
        }
        mRowH = sizes(rows, n, mRow, rs, needH, wh, rowW, null);
        if (hMode == MeasureSpec.EXACTLY) stretch(mRowH, rowW, MeasureSpec.getSize(heightSpec) - padH);
        int w = padW, h = padH; for (int x : mColW) w += x; for (int x : mRowH) h += x;
        setMeasuredDimension(resolveSizeAndState(Math.max(w, getSuggestedMinimumWidth()), widthSpec, state),
                resolveSizeAndState(Math.max(h, getSuggestedMinimumHeight()), heightSpec, state << MEASURED_HEIGHT_STATE_SHIFT));
    }

    @Override protected void onLayout(boolean changed, int l, int t, int r, int b) {
        int n = Math.min(getChildCount(), mRow.length), dm = defMargin();
        int[] x = new int[mColW.length + 1], y = new int[mRowH.length + 1];
        x[0] = getPaddingLeft(); for (int i = 0; i < mColW.length; i++) x[i + 1] = x[i] + mColW[i];
        y[0] = getPaddingTop(); for (int i = 0; i < mRowH.length; i++) y[i + 1] = y[i] + mRowH[i];
        boolean rtl = getLayoutDirection() == LAYOUT_DIRECTION_RTL;
        for (int i = 0; i < n; i++) {
            if (mRow[i] < 0 || mCol[i] < 0) continue;
            View v = getChildAt(i); LayoutParams p = lp(v);
            int c0 = mCol[i], c1 = Math.min(mColW.length, c0 + p.columnSpec.size), r0 = mRow[i], r1 = Math.min(mRowH.length, r0 + p.rowSpec.size);
            int cl = x[c0] + p.leftMargin + dm, cr = x[c1] - p.rightMargin - dm, ct = y[r0] + p.topMargin + dm, cb = y[r1] - p.bottomMargin - dm;
            if (rtl) { int w = r - l; int a = w - cr, bb = w - cl; cl = a; cr = bb; }
            int g = p.gravity >= 0 ? p.gravity : (p.columnSpec.align != null ? Math.max(0, p.columnSpec.align.g) : 0) | (p.rowSpec.align != null ? Math.max(0, p.rowSpec.align.g) : 0);
            if (p.width == -1 || (p.width == 0 && p.columnSpec.weight > 0)) g = (g & ~Gravity.HORIZONTAL_GRAVITY_MASK) | Gravity.FILL_HORIZONTAL;
            if (p.height == -1 || (p.height == 0 && p.rowSpec.weight > 0)) g = (g & ~Gravity.VERTICAL_GRAVITY_MASK) | Gravity.FILL_VERTICAL;
            int w = v.getMeasuredWidth(), h = v.getMeasuredHeight(), left, top;
            int hg = Gravity.getAbsoluteGravity(g, getLayoutDirection()) & Gravity.HORIZONTAL_GRAVITY_MASK;
            if (hg == Gravity.FILL_HORIZONTAL) { left = cl; w = Math.max(0, cr - cl); }
            else if (hg == Gravity.CENTER_HORIZONTAL) left = cl + (cr - cl - w) / 2;
            else if (hg == Gravity.RIGHT) left = cr - w; else left = cl;
            int vg = g & Gravity.VERTICAL_GRAVITY_MASK;
            if (vg == Gravity.FILL_VERTICAL) { top = ct; h = Math.max(0, cb - ct); }
            else if (vg == Gravity.CENTER_VERTICAL) top = ct + (cb - ct - h) / 2;
            else if (vg == Gravity.BOTTOM) top = cb - h; else top = ct;
            if (w != v.getMeasuredWidth() || h != v.getMeasuredHeight())
                v.measure(MeasureSpec.makeMeasureSpec(w, MeasureSpec.EXACTLY), MeasureSpec.makeMeasureSpec(h, MeasureSpec.EXACTLY));
            v.layout(left, top, left + w, top + h);
        }
    }
}
