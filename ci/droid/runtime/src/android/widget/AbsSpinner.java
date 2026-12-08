package android.widget;

import android.content.Context;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.view.*;
import lab.droid.*;

public abstract class AbsSpinner extends AdapterView<SpinnerAdapter> {
    SpinnerAdapter mAdapter;
    int mSelected = INVALID_POSITION, mReported = INVALID_POSITION;
    private final DataSetObserver mObserver = new DataSetObserver() { public void onChanged() { lab$show(); } public void onInvalidated() { lab$show(); } };

    public AbsSpinner(Context c) { super(c); }
    public AbsSpinner(Context c, AttributeSet a) { this(c, a, 0); }
    public AbsSpinner(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public AbsSpinner(Context c, AttributeSet a, int s, int r) {
        super(c, a, s, r);
        if (a instanceof Attrs) {
            String e = ((Attrs) a).get("entries");
            if (e != null) { int id = Droid.res.refId(e); if (id != 0) { ArrayAdapter<CharSequence> ad = new ArrayAdapter<CharSequence>(c, 0x01090008, c.getResources().getTextArray(id)); ad.setDropDownViewResource(0x01090009); setAdapter(ad); } }
        }
        if (getBackground() == null) {
            android.graphics.drawable.GradientDrawable g = new android.graphics.drawable.GradientDrawable();
            g.setColor(0x0A000000); g.setCornerRadius(4 * Droid.res.density()); setBackground(g);
        }
        float d = Droid.res.density();
        setPadding(getPaddingLeft(), getPaddingTop(), Math.max(getPaddingRight(), Math.round(24 * d)), getPaddingBottom());
        setMinimumHeight(Math.round(48 * d));
    }
    @Override public SpinnerAdapter getAdapter() { return mAdapter; }
    @Override public void setAdapter(SpinnerAdapter adapter) {
        if (mAdapter != null) mAdapter.unregisterDataSetObserver(mObserver);
        mAdapter = adapter;
        if (adapter != null) adapter.registerDataSetObserver(mObserver);
        mSelected = adapter != null && adapter.getCount() > 0 ? 0 : INVALID_POSITION;
        lab$show();
    }
    void lab$show() {
        lab$clear();
        if (mAdapter != null && mAdapter.getCount() > 0) {
            if (mSelected < 0 || mSelected >= mAdapter.getCount()) mSelected = 0;
            View v = mAdapter.getView(mSelected, null, this);
            if (v != null) { if (v.getParent() != null) ((ViewGroup) v.getParent()).removeView(v); lab$add(v, new ViewGroup.LayoutParams(-1, -2)); }
        } else mSelected = INVALID_POSITION;
        requestLayout();
        if (mReported != mSelected) post(new Runnable() { public void run() { lab$report(); } });
    }
    void lab$report() {
        if (mReported == mSelected || mOnItemSelected == null) { mReported = mSelected; return; }
        mReported = mSelected;
        final AdapterView<?> self = this;
        Droid.guard("onItemSelected", new Runnable() { public void run() {
            if (mSelected < 0) mOnItemSelected.onNothingSelected(self);
            else mOnItemSelected.onItemSelected(self, getChildCount() > 0 ? getChildAt(0) : null, mSelected, mAdapter.getItemId(mSelected));
        }});
    }
    @Override public void setOnItemSelectedListener(OnItemSelectedListener l) { super.setOnItemSelectedListener(l); mReported = INVALID_POSITION; if (mSelected >= 0) post(new Runnable() { public void run() { lab$report(); } }); }
    @Override public void setSelection(int position) { if (position == mSelected) return; mSelected = position; lab$show(); }
    public void setSelection(int position, boolean animate) { setSelection(position); }
    @Override public int getSelectedItemPosition() { return mSelected; }
    @Override public View getSelectedView() { return getChildCount() > 0 ? getChildAt(0) : null; }
    @Override public int getCount() { return mAdapter == null ? 0 : mAdapter.getCount(); }
    @Override protected ViewGroup.LayoutParams generateDefaultLayoutParams() { return new ViewGroup.LayoutParams(-1, -2); }
    @Override protected void onMeasure(int widthSpec, int heightSpec) {
        int w = 0, h = 0;
        if (getChildCount() > 0) {
            View c = getChildAt(0);
            c.measure(getChildMeasureSpec(widthSpec, getPaddingLeft() + getPaddingRight(), -2), getChildMeasureSpec(heightSpec, getPaddingTop() + getPaddingBottom(), -2));
            w = c.getMeasuredWidth(); h = c.getMeasuredHeight();
        }
        w += getPaddingLeft() + getPaddingRight(); h += getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(resolveSize(Math.max(w, getSuggestedMinimumWidth()), widthSpec), resolveSize(Math.max(h, getSuggestedMinimumHeight()), heightSpec));
    }
    @Override protected void onLayout(boolean changed, int l, int t, int r, int b) {
        if (getChildCount() == 0) return;
        View c = getChildAt(0);
        int top = getPaddingTop() + (b - t - getPaddingTop() - getPaddingBottom() - c.getMeasuredHeight()) / 2;
        c.layout(getPaddingLeft(), top, getPaddingLeft() + Math.min(c.getMeasuredWidth(), r - l - getPaddingLeft() - getPaddingRight()), top + c.getMeasuredHeight());
    }
}
