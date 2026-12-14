package android.content;

import java.util.*;

public class IntentFilter {
    public static final int SYSTEM_HIGH_PRIORITY = 1000, SYSTEM_LOW_PRIORITY = -1000;
    private final List<String> mActions = new ArrayList<String>();
    private final List<String> mCategories = new ArrayList<String>();
    public IntentFilter() {}
    public IntentFilter(String action) { addAction(action); }
    public IntentFilter(String action, String dataType) { addAction(action); }
    public IntentFilter(IntentFilter o) { mActions.addAll(o.mActions); mCategories.addAll(o.mCategories); }
    public final void addAction(String a) { if (a != null && !mActions.contains(a)) mActions.add(a); }
    public final boolean hasAction(String a) { return mActions.contains(a); }
    public final boolean matchAction(String a) { return mActions.contains(a); }
    public final int countActions() { return mActions.size(); }
    public final String getAction(int i) { return mActions.get(i); }
    public final Iterator<String> actionsIterator() { return mActions.iterator(); }
    public final void addCategory(String c) { mCategories.add(c); }
    public final void addDataScheme(String s) {}
    public final void addDataType(String t) {}
    public final void addDataAuthority(String h, String p) {}
    public final void addDataPath(String p, int t) {}
    public final void setPriority(int p) {}
    public final int getPriority() { return 0; }
}
