package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.*;
import lab.droid.*;

/** A grid: items in rows of numColumns, each column the same width. */
public class GridView extends AbsListView {
    public static final int AUTO_FIT = -1, NO_STRETCH = 0, STRETCH_SPACING = 1, STRETCH_COLUMN_WIDTH = 2, STRETCH_SPACING_UNIFORM = 3;
    private int mNumColumns = 1, mColumnWidth, mHSpacing, mVSpacing, mStretch = STRETCH_COLUMN_WIDTH, mCols = 1;
    private int mGravity = Gravity.START;

    public GridView(Context c) { this(c, null); }
    public GridView(Context c, AttributeSet a) { this(c, a, 0); }
    public GridView(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public GridView(Context c, AttributeSet a, int s, int r) {
        super(c, a, s, r);
        if (a instanceof Attrs) {
            Attrs at = (Attrs) a;
            Object nc = at.resolved("numColumns");
            if (nc != null) mNumColumns = nc.toString().equals("auto_fit") ? AUTO_FIT : Res.parseInt(nc.toString());
            mColumnWidth = Math.round(at.dimen("columnWidth", 0));
            mHSpacing = Math.round(at.dimen("horizontalSpacing", 0));
            mVSpacing = Math.round(at.dimen("verticalSpacing", 0));
            mGravity = Gravity.lab$parse(at.get("gravity"), mGravity);
        }
    }
    public void setNumColumns(int n) { mNumColumns = n; requestLayout(); }
    public int getNumColumns() { return mCols; }
    public void setColumnWidth(int w) { mColumnWidth = w; requestLayout(); }
    public int getColumnWidth() { return mColumnWidth; }
    public void setHorizontalSpacing(int s) { mHSpacing = s; requestLayout(); }
    public void setVerticalSpacing(int s) { mVSpacing = s; requestLayout(); }
    public int getHorizontalSpacing() { return mHSpacing; }
    public int getVerticalSpacing() { return mVSpacing; }
    public void setStretchMode(int m) { mStretch = m; requestLayout(); }
    public int getStretchMode() { return mStretch; }
    public void setGravity(int g) { mGravity = g; }

    private int cols(int inner) {
        if (mNumColumns != AUTO_FIT) return Math.max(1, mNumColumns);
        int cw = mColumnWidth > 0 ? mColumnWidth : Math.round(100 * Droid.res.density());
        return Math.max(1, (inner + mHSpacing) / (cw + mHSpacing));
    }
    @Override protected void onMeasure(int widthSpec, int heightSpec) {
        int w = MeasureSpec.getSize(widthSpec), inner = Math.max(0, w - getPaddingLeft() - getPaddingRight());
        mCols = cols(inner);
        int colW = mStretch == NO_STRETCH && mColumnWidth > 0 ? mColumnWidth : (inner - (mCols - 1) * mHSpacing) / mCols;
        int h = getPaddingTop() + getPaddingBottom(), n = getChildCount(), rowH = 0;
        for (int i = 0; i < n; i++) {
            View c = lab$childAt(i);
            ViewGroup.LayoutParams lp = c.getLayoutParams();
            c.measure(MeasureSpec.makeMeasureSpec(colW, MeasureSpec.EXACTLY), lp != null && lp.height >= 0 ? MeasureSpec.makeMeasureSpec(lp.height, MeasureSpec.EXACTLY) : MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED));
            rowH = Math.max(rowH, c.getMeasuredHeight());
            if (i % mCols == mCols - 1 || i == n - 1) { h += rowH + (i == n - 1 ? 0 : mVSpacing); rowH = 0; }
        }
        // rows share the tallest item's height
        setMeasuredDimension(w, MeasureSpec.getMode(heightSpec) == MeasureSpec.UNSPECIFIED ? h : resolveSize(h, heightSpec));
    }
    @Override protected void onLayout(boolean changed, int l, int t, int r, int b) {
        int inner = r - l - getPaddingLeft() - getPaddingRight();
        int colW = mStretch == NO_STRETCH && mColumnWidth > 0 ? mColumnWidth : (inner - (mCols - 1) * mHSpacing) / mCols;
        int y = getPaddingTop(), n = getChildCount();
        for (int row = 0; row * mCols < n; row++) {
            int rowH = 0;
            for (int k = 0; k < mCols && row * mCols + k < n; k++) rowH = Math.max(rowH, lab$childAt(row * mCols + k).getMeasuredHeight());
            for (int k = 0; k < mCols && row * mCols + k < n; k++) {
                View c = lab$childAt(row * mCols + k);
                int x = getPaddingLeft() + k * (colW + mHSpacing);
                c.layout(x, y, x + colW, y + c.getMeasuredHeight());
            }
            y += rowH + mVSpacing;
        }
        nv().setContentSize(r - l, y + getPaddingBottom());
    }
}
