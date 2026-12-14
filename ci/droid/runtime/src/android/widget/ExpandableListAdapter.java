package android.widget;

public interface ExpandableListAdapter {
    void registerDataSetObserver(android.database.DataSetObserver o);
    void unregisterDataSetObserver(android.database.DataSetObserver o);
    int getGroupCount();
    int getChildrenCount(int group);
    Object getGroup(int group);
    Object getChild(int group, int child);
    long getGroupId(int group);
    long getChildId(int group, int child);
    boolean hasStableIds();
    android.view.View getGroupView(int group, boolean expanded, android.view.View convert, android.view.ViewGroup parent);
    android.view.View getChildView(int group, int child, boolean last, android.view.View convert, android.view.ViewGroup parent);
    boolean isChildSelectable(int group, int child);
    boolean areAllItemsEnabled();
    boolean isEmpty();
    void onGroupExpanded(int group);
    void onGroupCollapsed(int group);
    long getCombinedChildId(long groupId, long childId);
    long getCombinedGroupId(long groupId);
}
