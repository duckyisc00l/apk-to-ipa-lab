package android.widget;

import android.content.Context;
import android.graphics.drawable.*;
import android.util.AttributeSet;
import android.view.*;
import lab.droid.*;

public class ListView extends AbsListView {
    public class FixedViewInfo { public View view; public Object data; public boolean isSelectable; }
    private int mDividerHeight = 1;
    private int mDividerColor = 0x1F000000;

    public ListView(Context c) { this(c, null); }
    public ListView(Context c, AttributeSet a) { this(c, a, 0); }
    public ListView(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public ListView(Context c, AttributeSet a, int s, int r) {
        super(c, a, s, r);
        mDividerHeight = Math.max(1, Math.round(Droid.res.density() / 2));
        if (a instanceof Attrs) {
            Attrs at = (Attrs) a;
            if (at.has("dividerHeight")) mDividerHeight = Math.round(at.dimen("dividerHeight", mDividerHeight));
            if (at.has("divider")) { Object d = Droid.res.resolve(at.get("divider")); if (d == null) mDividerHeight = 0; else mDividerColor = Drawables.toBg(Drawables.from(at.get("divider"))) != null ? Drawables.toBg(Drawables.from(at.get("divider"))).color : mDividerColor; }
            Object entries = at.get("entries");
            if (entries != null) { int id = Droid.res.refId(entries.toString()); if (id != 0) setAdapter(new ArrayAdapter<CharSequence>(c, 0x01090003, c.getResources().getTextArray(id))); }
        }
    }
    public void addHeaderView(View v) { addHeaderView(v, null, true); }
    public void addHeaderView(View v, Object data, boolean selectable) { mHeaders.add(v); lab$rebuild(); }
    public void addFooterView(View v) { addFooterView(v, null, true); }
    public void addFooterView(View v, Object data, boolean selectable) { mFooters.add(v); lab$rebuild(); }
    public boolean removeHeaderView(View v) { boolean r = mHeaders.remove(v); lab$rebuild(); return r; }
    public boolean removeFooterView(View v) { boolean r = mFooters.remove(v); lab$rebuild(); return r; }
    public int getHeaderViewsCount() { return mHeaders.size(); }
    public int getFooterViewsCount() { return mFooters.size(); }
    public void setDivider(Drawable d) { Bg b = Drawables.toBg(d); if (d == null) mDividerHeight = 0; else if (b != null) mDividerColor = b.color; lab$rebuild(); }
    public Drawable getDivider() { return new ColorDrawable(mDividerColor); }
    public void setDividerHeight(int h) { mDividerHeight = h; requestLayout(); }
    public int getDividerHeight() { return mDividerHeight; }
    public void setHeaderDividersEnabled(boolean e) {}
    public void setFooterDividersEnabled(boolean e) {}
    public void setItemsCanFocus(boolean f) {}
    public void setOverscrollFooter(Drawable d) {}
    public void setOverscrollHeader(Drawable d) {}

    @Override protected void onMeasure(int widthSpec, int heightSpec) {
        int w = MeasureSpec.getSize(widthSpec), inner = Math.max(0, w - getPaddingLeft() - getPaddingRight()), total = getPaddingTop() + getPaddingBottom(), maxW = 0;
        int n = super.getChildCount();
        for (int i = 0; i < n; i++) {
            View c = lab$childAt(i); if (c.getVisibility() == GONE) continue;
            ViewGroup.LayoutParams lp = c.getLayoutParams();
            int ws = MeasureSpec.getMode(widthSpec) == MeasureSpec.UNSPECIFIED ? MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED) : MeasureSpec.makeMeasureSpec(inner, MeasureSpec.EXACTLY);
            int hs = lp != null && lp.height >= 0 ? MeasureSpec.makeMeasureSpec(lp.height, MeasureSpec.EXACTLY) : MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED);
            c.measure(ws, hs);
            total += c.getMeasuredHeight();
            maxW = Math.max(maxW, c.getMeasuredWidth());
        }
        int mw = MeasureSpec.getMode(widthSpec) == MeasureSpec.UNSPECIFIED ? maxW + getPaddingLeft() + getPaddingRight() : w;
        int mh = MeasureSpec.getMode(heightSpec) == MeasureSpec.UNSPECIFIED ? total : resolveSize(total, heightSpec);
        setMeasuredDimension(mw, mh);
    }
    @Override protected void onLayout(boolean changed, int l, int t, int r, int b) {
        int y = getPaddingTop(), n = super.getChildCount();
        for (int i = 0; i < n; i++) {
            View c = lab$childAt(i); if (c.getVisibility() == GONE) continue;
            c.layout(getPaddingLeft(), y, getPaddingLeft() + c.getMeasuredWidth(), y + c.getMeasuredHeight());
            y += c.getMeasuredHeight();
        }
        y += getPaddingBottom();
        nv().setContentSize(r - l, y);
        nv().setBackground(lab$withDivider());
    }
    /** dividers are the list's background colour showing through the gaps; items get a plain background */
    private Bg lab$withDivider() {
        Bg own = Drawables.toBg(getBackground());
        return own;
    }
    @Override View lab$cell(View item, int position) {
        View cell = super.lab$cell(item, position);
        if (mDividerHeight > 0) cell.setTag(0x7effff02, "cell");
        return cell;
    }
    @Override void lab$rebuild() {
        super.lab$rebuild();
        // thin divider lines: give each row after the first a top line drawn by a 1-row View
        if (mDividerHeight <= 0) return;
        int n = super.getChildCount();
        for (int i = 0; i < n - 1; i++) {
            View row = lab$childAt(i);
            if (row instanceof FrameLayout && "cell".equals(row.getTag(0x7effff02))) {
                View line = new View(getContext()); line.setBackgroundColor(mDividerColor);
                ((FrameLayout) row).addView(line, new FrameLayout.LayoutParams(-1, mDividerHeight, Gravity.BOTTOM));
                FrameLayout.LayoutParams ip = (FrameLayout.LayoutParams) ((FrameLayout) row).getChildAt(0).getLayoutParams();
                ip.bottomMargin = mDividerHeight;
            }
        }
        mDividerApplied = true;
    }
    private boolean mDividerApplied;
}
