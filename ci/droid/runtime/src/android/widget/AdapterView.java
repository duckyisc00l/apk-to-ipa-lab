package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.*;
import lab.droid.Droid;

public abstract class AdapterView<T extends Adapter> extends ViewGroup {
    public static final int INVALID_POSITION = -1, ITEM_VIEW_TYPE_IGNORE = -1, ITEM_VIEW_TYPE_HEADER_OR_FOOTER = -2;
    public static final long INVALID_ROW_ID = Long.MIN_VALUE;
    public interface OnItemClickListener { void onItemClick(AdapterView<?> parent, View view, int position, long id); }
    public interface OnItemLongClickListener { boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id); }
    public interface OnItemSelectedListener { void onItemSelected(AdapterView<?> parent, View view, int position, long id); void onNothingSelected(AdapterView<?> parent); }
    public static class AdapterContextMenuInfo implements ContextMenu.ContextMenuInfo {
        public View targetView; public int position; public long id;
        public AdapterContextMenuInfo(View v, int p, long id) { targetView = v; position = p; this.id = id; }
    }
    OnItemClickListener mOnItemClick;
    OnItemLongClickListener mOnItemLongClick;
    OnItemSelectedListener mOnItemSelected;
    View mEmptyView;

    public AdapterView(Context c) { super(c); }
    public AdapterView(Context c, AttributeSet a) { super(c, a); }
    public AdapterView(Context c, AttributeSet a, int s) { super(c, a, s); }
    public AdapterView(Context c, AttributeSet a, int s, int r) { super(c, a, s, r); }

    public abstract T getAdapter();
    public abstract void setAdapter(T adapter);
    public abstract View getSelectedView();
    public abstract void setSelection(int position);
    public void setOnItemClickListener(OnItemClickListener l) { mOnItemClick = l; }
    public final OnItemClickListener getOnItemClickListener() { return mOnItemClick; }
    public void setOnItemLongClickListener(OnItemLongClickListener l) { mOnItemLongClick = l; }
    public final OnItemLongClickListener getOnItemLongClickListener() { return mOnItemLongClick; }
    public void setOnItemSelectedListener(OnItemSelectedListener l) { mOnItemSelected = l; }
    public final OnItemSelectedListener getOnItemSelectedListener() { return mOnItemSelected; }
    public boolean performItemClick(final View view, final int position, final long id) {
        if (mOnItemClick == null) return false;
        final AdapterView<?> self = this;
        Droid.guard("onItemClick", new Runnable() { public void run() { mOnItemClick.onItemClick(self, view, position, id); } });
        return true;
    }
    boolean lab$itemLongClick(final View view, final int position, final long id) {
        if (mOnItemLongClick == null) return false;
        final AdapterView<?> self = this; final boolean[] r = new boolean[1];
        Droid.guard("onItemLongClick", new Runnable() { public void run() { r[0] = mOnItemLongClick.onItemLongClick(self, view, position, id); } });
        return r[0];
    }
    public int getCount() { T a = getAdapter(); return a == null ? 0 : a.getCount(); }
    public Object getItemAtPosition(int p) { T a = getAdapter(); return a == null || p < 0 ? null : a.getItem(p); }
    public long getItemIdAtPosition(int p) { T a = getAdapter(); return a == null || p < 0 ? INVALID_ROW_ID : a.getItemId(p); }
    public int getSelectedItemPosition() { return INVALID_POSITION; }
    public long getSelectedItemId() { return getItemIdAtPosition(getSelectedItemPosition()); }
    public Object getSelectedItem() { int p = getSelectedItemPosition(); return p >= 0 ? getItemAtPosition(p) : null; }
    public int getFirstVisiblePosition() { return 0; }
    public int getLastVisiblePosition() { return getCount() - 1; }
    public int getPositionForView(View v) { return INVALID_POSITION; }
    public void setEmptyView(View v) { mEmptyView = v; lab$updateEmpty(); }
    public View getEmptyView() { return mEmptyView; }
    void lab$updateEmpty() {
        boolean empty = getAdapter() == null || getAdapter().isEmpty();
        if (mEmptyView != null) { mEmptyView.setVisibility(empty ? VISIBLE : GONE); }
    }
    @Override public void addView(View child) { throw new UnsupportedOperationException("addView(View) is not supported in AdapterView"); }
    @Override public void removeView(View child) { throw new UnsupportedOperationException("removeView(View) is not supported in AdapterView"); }
    /** the list fills itself from the adapter */
    void lab$add(View child, ViewGroup.LayoutParams p) { super.addView(child, -1, p); }
    void lab$clear() { super.removeAllViews(); }
    @Override public void removeAllViews() { throw new UnsupportedOperationException("removeAllViews() is not supported in AdapterView"); }
}
