package android.widget;

public abstract class BaseExpandableListAdapter implements ExpandableListAdapter, HeterogeneousExpandableList {
    private final android.database.DataSetObservable mObservable = new android.database.DataSetObservable();
    public void registerDataSetObserver(android.database.DataSetObserver o) { mObservable.registerObserver(o); }
    public void unregisterDataSetObserver(android.database.DataSetObserver o) { mObservable.unregisterObserver(o); }
    public void notifyDataSetInvalidated() { mObservable.notifyInvalidated(); }
    public void notifyDataSetChanged() { mObservable.notifyChanged(); }
    public boolean areAllItemsEnabled() { return true; }
    public void onGroupCollapsed(int group) {}
    public void onGroupExpanded(int group) {}
    public long getCombinedChildId(long groupId, long childId) { return 0x8000000000000000L | ((groupId & 0x7FFFFFFF) << 32) | (childId & 0xFFFFFFFFL); }
    public long getCombinedGroupId(long groupId) { return (groupId & 0x7FFFFFFF) << 32; }
    public boolean isEmpty() { return getGroupCount() == 0; }
    public int getChildType(int group, int child) { return 0; }
    public int getChildTypeCount() { return 1; }
    public int getGroupType(int group) { return 0; }
    public int getGroupTypeCount() { return 1; }
}
