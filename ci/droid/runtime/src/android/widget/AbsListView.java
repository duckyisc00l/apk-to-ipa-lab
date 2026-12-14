package android.widget;

import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseBooleanArray;
import android.view.*;
import java.util.*;
import lab.droid.*;

/**
 * Lists on the Android-lite runtime: every item view is made once from the adapter and placed in a native
 * scroll area (no recycling). Each item sits in a cell that turns taps into onItemClick.
 */
public abstract class AbsListView extends AdapterView<ListAdapter> implements Filter.FilterListener {
    public static final int CHOICE_MODE_NONE = 0, CHOICE_MODE_SINGLE = 1, CHOICE_MODE_MULTIPLE = 2, CHOICE_MODE_MULTIPLE_MODAL = 3;
    public static final int TRANSCRIPT_MODE_DISABLED = 0, TRANSCRIPT_MODE_NORMAL = 1, TRANSCRIPT_MODE_ALWAYS_SCROLL = 2;
    public interface OnScrollListener {
        int SCROLL_STATE_IDLE = 0, SCROLL_STATE_TOUCH_SCROLL = 1, SCROLL_STATE_FLING = 2;
        void onScrollStateChanged(AbsListView view, int scrollState);
        void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount);
    }
    public interface RecyclerListener { void onMovedToScrapHeap(View view); }
    public interface MultiChoiceModeListener {}
    public static class LayoutParams extends ViewGroup.LayoutParams {
        public LayoutParams(int w, int h) { super(w, h); }
        public LayoutParams(int w, int h, int viewType) { super(w, h); }
        public LayoutParams(Context c, AttributeSet a) { super(c, a); }
        public LayoutParams(ViewGroup.LayoutParams p) { super(p); }
    }

    ListAdapter mAdapter;
    private final DataSetObserver mObserver = new DataSetObserver() {
        public void onChanged() { lab$rebuild(); }
        public void onInvalidated() { lab$rebuild(); }
    };
    final List<View> mItemViews = new ArrayList<View>();
    final List<View> mHeaders = new ArrayList<View>(), mFooters = new ArrayList<View>();
    int mChoiceMode, mCheckedPosition = INVALID_POSITION;
    final SparseBooleanArray mChecked = new SparseBooleanArray();
    OnScrollListener mScrollListener;
    int mTranscript;
    boolean mStackFromBottom;

    public AbsListView(Context c) { super(c); }
    public AbsListView(Context c, AttributeSet a) { this(c, a, 0); }
    public AbsListView(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public AbsListView(Context c, AttributeSet a, int s, int r) {
        super(c, a, s, r);
        if (a instanceof Attrs) {
            Object cm = ((Attrs) a).resolved("choiceMode");
            if (cm != null) mChoiceMode = cm.toString().equals("singleChoice") || cm.toString().equals("1") ? 1 : cm.toString().startsWith("multiple") || cm.toString().equals("2") ? 2 : 0;
            mStackFromBottom = ((Attrs) a).bool("stackFromBottom", false);
        }
    }
    @Override protected String lab$kind() { return "scroll"; }
    @Override public ListAdapter getAdapter() { return mAdapter; }
    @Override public void setAdapter(ListAdapter adapter) {
        if (mAdapter != null) mAdapter.unregisterDataSetObserver(mObserver);
        mAdapter = adapter;
        if (adapter != null) adapter.registerDataSetObserver(mObserver);
        mChecked.clear(); mCheckedPosition = INVALID_POSITION;
        lab$rebuild();
    }
    /** wrap one item in a cell that reports taps */
    View lab$cell(final View item, final int position) {
        final FrameLayout cell = new FrameLayout(getContext());
        ViewGroup.LayoutParams ip = item.getLayoutParams();
        int h = ip == null ? -2 : ip.height;
        int w = ip == null ? -1 : ip.width;
        if (item.getParent() != null) ((ViewGroup) item.getParent()).removeView(item);
        cell.addView(item, new FrameLayout.LayoutParams(w == -2 ? -1 : w, h));
        final ListAdapter ad = mAdapter;
        boolean enabled = ad == null || ad.isEnabled(position);
        if (enabled) {
            cell.setOnClickListener(new View.OnClickListener() { public void onClick(View v) {
                if (mChoiceMode != CHOICE_MODE_NONE) setItemChecked(position, mChoiceMode == CHOICE_MODE_SINGLE || !isItemChecked(position));
                performItemClick(item, position, ad == null ? position : ad.getItemId(position));
            }});
            if (mOnItemLongClick != null) cell.setOnLongClickListener(new View.OnLongClickListener() { public boolean onLongClick(View v) { return lab$itemLongClick(item, position, ad == null ? position : ad.getItemId(position)); } });
        }
        cell.setTag(R_CELL, position);
        return cell;
    }
    static final int R_CELL = 0x7effff01;
    void lab$rebuild() {
        mItemViews.clear();
        lab$clear();
        for (View h : mHeaders) lab$addRow(h);
        int n = mAdapter == null ? 0 : Math.min(mAdapter.getCount(), 3000);
        if (mAdapter != null && mAdapter.getCount() > n) Droid.missing("lists longer than 3000 items (shows the first 3000)");
        lab$fillItems(n);
        for (View f : mFooters) lab$addRow(f);
        lab$updateEmpty();
        lab$updateChecked();
        requestLayout();
        if (mTranscript == TRANSCRIPT_MODE_ALWAYS_SCROLL || mStackFromBottom) post(new Runnable() { public void run() { lab$scrollToEnd(); } });
    }
    void lab$fillItems(int n) {
        for (int i = 0; i < n; i++) {
            View item = mAdapter.getView(i, null, this);
            if (item == null) continue;
            mItemViews.add(item);
            lab$addRow(lab$cell(item, i));
        }
    }
    void lab$addRow(View row) {
        if (row.getParent() != null) ((ViewGroup) row.getParent()).removeView(row);
        ViewGroup.LayoutParams p = row.getLayoutParams();
        lab$add(row, new LayoutParams(-1, p == null ? -2 : p.height));
    }
    void lab$scrollToEnd() { int h = 0; for (int i = 0; i < getChildCount(); i++) h = Math.max(h, lab$childAt(i).getBottom()); scrollTo(0, Math.max(0, h - getHeight())); }
    @Override public void scrollTo(int x, int y) { super.scrollTo(x, y); nv().scrollTo(x, y); }
    @Override protected ViewGroup.LayoutParams generateDefaultLayoutParams() { return new LayoutParams(-1, -2); }
    @Override public LayoutParams generateLayoutParams(AttributeSet attrs) { return new LayoutParams(getContext(), attrs); }
    @Override protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams p) { return new LayoutParams(p); }
    @Override protected boolean checkLayoutParams(ViewGroup.LayoutParams p) { return p instanceof LayoutParams; }

    @Override public View getSelectedView() { return null; }
    @Override public void setSelection(int position) { setSelectionFromTop(position, 0); }
    public void setSelectionFromTop(final int position, final int y) {
        post(new Runnable() { public void run() {
            int idx = mHeaders.size() + position;
            if (idx >= 0 && idx < getChildCount()) scrollTo(0, Math.max(0, lab$childAt(idx).getTop() - y));
        }});
    }
    public void smoothScrollToPosition(int position) { setSelection(position); }
    public void smoothScrollToPositionFromTop(int position, int offset) { setSelectionFromTop(position, offset); }
    public void smoothScrollBy(int distance, int duration) { scrollTo(0, getScrollY() + distance); }
    @Override public int getPositionForView(View v) {
        while (v != null) {
            Object t = v.getTag(R_CELL); if (t instanceof Integer) return (Integer) t;
            ViewParent p = v.getParent(); v = p instanceof View ? (View) p : null;
        }
        return INVALID_POSITION;
    }
    @Override public int getFirstVisiblePosition() { return 0; }
    @Override public View getChildAt(int index) {
        // apps read item views by position (getChildAt(i - getFirstVisiblePosition())): hand back the item, not its cell
        int h = mHeaders.size();
        if (index >= h && index - h < mItemViews.size()) return mItemViews.get(index - h);
        return super.getChildAt(index);
    }
    public void setChoiceMode(int m) { mChoiceMode = m; }
    public int getChoiceMode() { return mChoiceMode; }
    public void setItemChecked(int position, boolean value) {
        if (mChoiceMode == CHOICE_MODE_SINGLE) { mChecked.clear(); if (value) { mChecked.put(position, true); mCheckedPosition = position; } else if (mCheckedPosition == position) mCheckedPosition = INVALID_POSITION; }
        else mChecked.put(position, value);
        lab$updateChecked();
    }
    void lab$updateChecked() {
        for (int i = 0; i < mItemViews.size(); i++) {
            View v = mItemViews.get(i);
            if (v instanceof Checkable) ((Checkable) v).setChecked(mChecked.get(i));
            else if (mChoiceMode != CHOICE_MODE_NONE) v.setActivated(mChecked.get(i));
        }
    }
    public boolean isItemChecked(int position) { return mChecked.get(position); }
    public int getCheckedItemPosition() { return mChoiceMode == CHOICE_MODE_SINGLE ? mCheckedPosition : INVALID_POSITION; }
    public SparseBooleanArray getCheckedItemPositions() { return mChecked; }
    public long[] getCheckedItemIds() { List<Long> l = new ArrayList<Long>(); for (int i = 0; i < mChecked.size(); i++) if (mChecked.valueAt(i)) l.add(mAdapter.getItemId(mChecked.keyAt(i))); long[] r = new long[l.size()]; for (int i = 0; i < r.length; i++) r[i] = l.get(i); return r; }
    public int getCheckedItemCount() { int n = 0; for (int i = 0; i < mChecked.size(); i++) if (mChecked.valueAt(i)) n++; return n; }
    public void clearChoices() { mChecked.clear(); mCheckedPosition = INVALID_POSITION; lab$updateChecked(); }
    public void setOnScrollListener(OnScrollListener l) { mScrollListener = l; }
    public void setTranscriptMode(int m) { mTranscript = m; }
    public void setStackFromBottom(boolean s) { mStackFromBottom = s; }
    private Drawable lab$selector;
    public void setSelector(Drawable d) { lab$selector = d; }
    public void setSelector(int resId) { lab$selector = resId == 0 ? null : getContext().getDrawable(resId); }
    public Drawable getSelector() { if (lab$selector == null) lab$selector = new android.graphics.drawable.ColorDrawable(0); return lab$selector; }
    public boolean isSelectedChildViewEnabled() { return true; }
    public void setSelectedChildViewEnabled(boolean e) {}
    public int getListPaddingTop() { return getPaddingTop(); }
    public int getListPaddingBottom() { return getPaddingBottom(); }
    public int getListPaddingLeft() { return getPaddingLeft(); }
    public int getListPaddingRight() { return getPaddingRight(); }
    /** the adapter position of the row under a point in the list's own coordinates, or INVALID_POSITION */
    public int pointToPosition(int x, int y) {
        int sx = x + getScrollX(), sy = y + getScrollY();
        for (int i = 0, n = super.getChildCount(); i < n; i++) {
            View c = super.getChildAt(i);
            if (c.getVisibility() != VISIBLE || sx < c.getLeft() || sx >= c.getRight() || sy < c.getTop() || sy >= c.getBottom()) continue;
            int p = getPositionForView(c);
            if (p != INVALID_POSITION) return p;
            View it = c; while (it instanceof ViewGroup && ((ViewGroup) it).getChildCount() > 0) { it = ((ViewGroup) it).getChildAt(0); p = getPositionForView(it); if (p != INVALID_POSITION) return p; }
        }
        return INVALID_POSITION;
    }
    public long pointToRowId(int x, int y) { int p = pointToPosition(x, y); return p >= 0 && mAdapter != null ? mAdapter.getItemId(p) : INVALID_ROW_ID; }
    public void setDrawSelectorOnTop(boolean b) {}
    public void setFastScrollEnabled(boolean e) {}
    public void setFastScrollAlwaysVisible(boolean e) {}
    public void setScrollingCacheEnabled(boolean e) {}
    public void setSmoothScrollbarEnabled(boolean e) {}
    public void setCacheColorHint(int c) {}
    public void setTextFilterEnabled(boolean e) {}
    public void setFilterText(String t) {}
    public void clearTextFilter() {}
    public void setRecyclerListener(RecyclerListener l) {}
    public void setMultiChoiceModeListener(MultiChoiceModeListener l) {}
    public void setFriction(float f) {}
    public void invalidateViews() { lab$rebuild(); }
    public void onFilterComplete(int count) {}
    public boolean canScrollList(int d) { return canScrollVertically(d); }
    public void scrollListBy(int y) { scrollTo(0, getScrollY() + y); }
}
