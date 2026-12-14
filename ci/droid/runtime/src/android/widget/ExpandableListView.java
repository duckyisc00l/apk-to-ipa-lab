package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/** A ListView of groups that open to show their children: the groups and open children are laid out as one flat list. */
public class ExpandableListView extends ListView {
    public static final int PACKED_POSITION_TYPE_GROUP = 0, PACKED_POSITION_TYPE_CHILD = 1, PACKED_POSITION_TYPE_NULL = 2, CHILD_INDICATOR_INHERIT = -1;
    public static final long PACKED_POSITION_VALUE_NULL = 0x00000000FFFFFFFFL;
    public interface OnGroupClickListener { boolean onGroupClick(ExpandableListView parent, View v, int group, long id); }
    public interface OnChildClickListener { boolean onChildClick(ExpandableListView parent, View v, int group, int child, long id); }
    public interface OnGroupExpandListener { void onGroupExpand(int group); }
    public interface OnGroupCollapseListener { void onGroupCollapse(int group); }
    public static class ExpandableListContextMenuInfo implements android.view.ContextMenu.ContextMenuInfo {
        public View targetView; public long packedPosition, id;
        public ExpandableListContextMenuInfo(View v, long packed, long id) { targetView = v; packedPosition = packed; this.id = id; }
    }

    private ExpandableListAdapter mExp;
    private final java.util.Set<Integer> mOpen = new java.util.HashSet<Integer>();
    private OnGroupClickListener mGroupClick; private OnChildClickListener mChildClick;
    private OnGroupExpandListener mExpand; private OnGroupCollapseListener mCollapse;
    private long[] mFlat = new long[0];   // packed position of each list row

    public ExpandableListView(Context c) { super(c); }
    public ExpandableListView(Context c, AttributeSet a) { super(c, a); }
    public ExpandableListView(Context c, AttributeSet a, int s) { super(c, a, s); }
    public ExpandableListView(Context c, AttributeSet a, int s, int r) { super(c, a, s, r); }

    private final android.database.DataSetObserver mObs = new android.database.DataSetObserver() {
        public void onChanged() { flatten(); }
        public void onInvalidated() { flatten(); }
    };
    private final BaseAdapter mFlatAdapter = new BaseAdapter() {
        public int getCount() { return mFlat.length; }
        public Object getItem(int p) { long k = mFlat[p]; return getPackedPositionType(k) == PACKED_POSITION_TYPE_GROUP ? mExp.getGroup(getPackedPositionGroup(k)) : mExp.getChild(getPackedPositionGroup(k), getPackedPositionChild(k)); }
        public long getItemId(int p) {
            long k = mFlat[p]; int g = getPackedPositionGroup(k);
            return getPackedPositionType(k) == PACKED_POSITION_TYPE_GROUP ? mExp.getCombinedGroupId(mExp.getGroupId(g)) : mExp.getCombinedChildId(mExp.getGroupId(g), mExp.getChildId(g, getPackedPositionChild(k)));
        }
        public boolean hasStableIds() { return mExp.hasStableIds(); }
        public boolean isEnabled(int p) { long k = mFlat[p]; return getPackedPositionType(k) == PACKED_POSITION_TYPE_GROUP || mExp.isChildSelectable(getPackedPositionGroup(k), getPackedPositionChild(k)); }
        public View getView(int p, View convert, android.view.ViewGroup parent) {
            long k = mFlat[p]; int g = getPackedPositionGroup(k);
            if (getPackedPositionType(k) == PACKED_POSITION_TYPE_GROUP) return mExp.getGroupView(g, mOpen.contains(g), null, parent);
            int c = getPackedPositionChild(k);
            return mExp.getChildView(g, c, c == mExp.getChildrenCount(g) - 1, null, parent);
        }
    };

    private void flatten() {
        java.util.ArrayList<Long> l = new java.util.ArrayList<Long>();
        if (mExp != null) for (int g = 0; g < mExp.getGroupCount(); g++) {
            l.add(getPackedPositionForGroup(g));
            if (mOpen.contains(g)) for (int c = 0; c < mExp.getChildrenCount(g); c++) l.add(getPackedPositionForChild(g, c));
        }
        mFlat = new long[l.size()]; for (int i = 0; i < mFlat.length; i++) mFlat[i] = l.get(i);
        mFlatAdapter.notifyDataSetChanged();
    }

    public void setAdapter(ExpandableListAdapter a) {
        if (mExp != null) mExp.unregisterDataSetObserver(mObs);
        mExp = a; mOpen.clear();
        if (a != null) a.registerDataSetObserver(mObs);
        flatten();
        super.setAdapter(mFlatAdapter);
    }
    @Override public void setAdapter(ListAdapter a) { throw new RuntimeException("For ExpandableListView, use setAdapter(ExpandableListAdapter) instead of setAdapter(ListAdapter)"); }
    public ExpandableListAdapter getExpandableListAdapter() { return mExp; }

    @Override public boolean performItemClick(View v, int position, long id) {
        int p = position;   // this runtime numbers list rows by adapter position
        if (p < 0 || p >= mFlat.length) return super.performItemClick(v, position, id);
        long k = mFlat[p]; final int g = getPackedPositionGroup(k);
        if (getPackedPositionType(k) == PACKED_POSITION_TYPE_GROUP) {
            if (mGroupClick != null && mGroupClick.onGroupClick(this, v, g, id)) return true;
            if (mOpen.contains(g)) collapseGroup(g); else expandGroup(g);
            return true;
        }
        if (mChildClick != null) return mChildClick.onChildClick(this, v, g, getPackedPositionChild(k), id);
        return false;
    }
    public boolean expandGroup(int g) { return expandGroup(g, false); }
    public boolean expandGroup(int g, boolean animate) {
        if (mExp == null || g < 0 || g >= mExp.getGroupCount() || !mOpen.add(g)) return false;
        mExp.onGroupExpanded(g); flatten(); if (mExpand != null) mExpand.onGroupExpand(g); return true;
    }
    public boolean collapseGroup(int g) {
        if (!mOpen.remove(g)) return false;
        if (mExp != null) mExp.onGroupCollapsed(g); flatten(); if (mCollapse != null) mCollapse.onGroupCollapse(g); return true;
    }
    public boolean isGroupExpanded(int g) { return mOpen.contains(g); }
    public void setOnGroupClickListener(OnGroupClickListener l) { mGroupClick = l; }
    public void setOnChildClickListener(OnChildClickListener l) { mChildClick = l; }
    public void setOnGroupExpandListener(OnGroupExpandListener l) { mExpand = l; }
    public void setOnGroupCollapseListener(OnGroupCollapseListener l) { mCollapse = l; }
    public long getExpandableListPosition(int flat) { int p = flat; return p >= 0 && p < mFlat.length ? mFlat[p] : PACKED_POSITION_VALUE_NULL; }
    public int getFlatListPosition(long packed) { for (int i = 0; i < mFlat.length; i++) if (mFlat[i] == packed) return i; return -1; }
    public long getSelectedPosition() { return PACKED_POSITION_VALUE_NULL; }
    public long getSelectedId() { return -1; }
    public void setSelectedGroup(int g) { int p = getFlatListPosition(getPackedPositionForGroup(g)); if (p >= 0) setSelection(p); }
    public boolean setSelectedChild(int g, int c, boolean expand) { if (expand) expandGroup(g); int p = getFlatListPosition(getPackedPositionForChild(g, c)); if (p >= 0) setSelection(p); return p >= 0; }
    public void setGroupIndicator(android.graphics.drawable.Drawable d) {}
    public void setChildIndicator(android.graphics.drawable.Drawable d) {}
    public void setIndicatorBounds(int l, int r) {}
    public void setIndicatorBoundsRelative(int s, int e) {}
    public void setChildIndicatorBounds(int l, int r) {}
    public void setChildIndicatorBoundsRelative(int s, int e) {}
    public void setChildDivider(android.graphics.drawable.Drawable d) {}

    public static int getPackedPositionType(long p) { return p == PACKED_POSITION_VALUE_NULL ? PACKED_POSITION_TYPE_NULL : (p & 0x8000000000000000L) != 0 ? PACKED_POSITION_TYPE_CHILD : PACKED_POSITION_TYPE_GROUP; }
    public static int getPackedPositionGroup(long p) { return p == PACKED_POSITION_VALUE_NULL ? -1 : (int) ((p & 0x7FFFFFFF00000000L) >> 32); }
    public static int getPackedPositionChild(long p) { return p == PACKED_POSITION_VALUE_NULL || (p & 0x8000000000000000L) == 0 ? -1 : (int) (p & 0xFFFFFFFFL); }
    public static long getPackedPositionForChild(int g, int c) { return 0x8000000000000000L | (((long) g & 0x7FFFFFFF) << 32) | (c & 0xFFFFFFFFL); }
    public static long getPackedPositionForGroup(int g) { return ((long) g & 0x7FFFFFFF) << 32; }
}
