package android.widget;

import java.util.List;
import java.util.Map;

public class SimpleExpandableListAdapter extends BaseExpandableListAdapter {
    private final List<? extends Map<String, ?>> mGroups; private final List<? extends List<? extends Map<String, ?>>> mChildren;
    private final int mGroupLayout, mExpandedLayout, mChildLayout, mLastChildLayout; private final String[] mGroupFrom, mChildFrom; private final int[] mGroupTo, mChildTo;
    private final android.view.LayoutInflater mInflater;
    public SimpleExpandableListAdapter(android.content.Context c, List<? extends Map<String, ?>> groups, int groupLayout, String[] groupFrom, int[] groupTo,
            List<? extends List<? extends Map<String, ?>>> children, int childLayout, String[] childFrom, int[] childTo) {
        this(c, groups, groupLayout, groupLayout, groupFrom, groupTo, children, childLayout, childLayout, childFrom, childTo);
    }
    public SimpleExpandableListAdapter(android.content.Context c, List<? extends Map<String, ?>> groups, int expandedLayout, int collapsedLayout, String[] groupFrom, int[] groupTo,
            List<? extends List<? extends Map<String, ?>>> children, int childLayout, String[] childFrom, int[] childTo) {
        this(c, groups, expandedLayout, collapsedLayout, groupFrom, groupTo, children, childLayout, childLayout, childFrom, childTo);
    }
    public SimpleExpandableListAdapter(android.content.Context c, List<? extends Map<String, ?>> groups, int expandedLayout, int collapsedLayout, String[] groupFrom, int[] groupTo,
            List<? extends List<? extends Map<String, ?>>> children, int childLayout, int lastChildLayout, String[] childFrom, int[] childTo) {
        mGroups = groups; mExpandedLayout = expandedLayout; mGroupLayout = collapsedLayout; mGroupFrom = groupFrom; mGroupTo = groupTo;
        mChildren = children; mChildLayout = childLayout; mLastChildLayout = lastChildLayout; mChildFrom = childFrom; mChildTo = childTo;
        mInflater = android.view.LayoutInflater.from(c);
    }
    public Object getChild(int g, int c) { return mChildren.get(g).get(c); }
    public long getChildId(int g, int c) { return c; }
    public android.view.View getChildView(int g, int c, boolean last, android.view.View v, android.view.ViewGroup parent) {
        if (v == null) v = mInflater.inflate(last ? mLastChildLayout : mChildLayout, parent, false);
        bind(v, mChildren.get(g).get(c), mChildFrom, mChildTo); return v;
    }
    public int getChildrenCount(int g) { return mChildren.get(g).size(); }
    public Object getGroup(int g) { return mGroups.get(g); }
    public int getGroupCount() { return mGroups.size(); }
    public long getGroupId(int g) { return g; }
    public android.view.View getGroupView(int g, boolean expanded, android.view.View v, android.view.ViewGroup parent) {
        if (v == null) v = mInflater.inflate(expanded ? mExpandedLayout : mGroupLayout, parent, false);
        bind(v, mGroups.get(g), mGroupFrom, mGroupTo); return v;
    }
    public boolean isChildSelectable(int g, int c) { return true; }
    public boolean hasStableIds() { return true; }
    private static void bind(android.view.View v, Map<String, ?> data, String[] from, int[] to) {
        for (int i = 0; i < Math.min(from.length, to.length); i++) {
            android.view.View t = v.findViewById(to[i]);
            if (t instanceof TextView) { Object o = data.get(from[i]); ((TextView) t).setText(o == null ? "" : o.toString()); }
        }
    }
}
