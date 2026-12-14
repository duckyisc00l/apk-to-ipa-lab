package android.os;

/** WorkSource: who a piece of background work is done for. iPhone doesn't attribute battery use this way, so it only keeps the list. */
public class WorkSource implements Parcelable {
    private final java.util.ArrayList<String> mNames = new java.util.ArrayList<String>();
    private final java.util.ArrayList<Integer> mUids = new java.util.ArrayList<Integer>();
    public WorkSource() {}
    public WorkSource(WorkSource o) { if (o != null) { mNames.addAll(o.mNames); mUids.addAll(o.mUids); } }
    public WorkSource(int uid) { add(uid); }
    public WorkSource(int uid, String name) { add(uid, name); }
    public boolean add(int uid) { mUids.add(uid); mNames.add(null); return true; }
    public boolean add(int uid, String name) { mUids.add(uid); mNames.add(name); return true; }
    public boolean add(WorkSource o) { if (o == null) return false; mNames.addAll(o.mNames); mUids.addAll(o.mUids); return true; }
    public boolean remove(WorkSource o) { return false; }
    public void clear() { mNames.clear(); mUids.clear(); }
    public void set(WorkSource o) { clear(); add(o); }
    public int size() { return mUids.size(); }
    public int get(int i) { return mUids.get(i); }
    public String getName(int i) { return mNames.get(i); }
    public boolean isEmpty() { return mUids.isEmpty(); }
    public WorkChain createWorkChain() { return new WorkChain(); }
    public boolean diff(WorkSource o) { return !equals(o); }
    @Override public boolean equals(Object o) { return o instanceof WorkSource && ((WorkSource) o).mUids.equals(mUids) && ((WorkSource) o).mNames.equals(mNames); }
    @Override public int hashCode() { return mUids.hashCode(); }
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel p, int f) { p.writeInt(mUids.size()); for (int i = 0; i < mUids.size(); i++) { p.writeInt(mUids.get(i)); p.writeString(mNames.get(i)); } }
    public static final Creator<WorkSource> CREATOR = new Creator<WorkSource>() {
        public WorkSource createFromParcel(Parcel p) { WorkSource w = new WorkSource(); int n = p.readInt(); for (int i = 0; i < n; i++) w.add(p.readInt(), p.readString()); return w; }
        public WorkSource[] newArray(int n) { return new WorkSource[n]; }
    };
    public static final class WorkChain {
        private final java.util.ArrayList<Integer> uids = new java.util.ArrayList<Integer>();
        private final java.util.ArrayList<String> tags = new java.util.ArrayList<String>();
        public WorkChain addNode(int uid, String tag) { uids.add(uid); tags.add(tag); return this; }
        public int getAttributionUid() { return uids.isEmpty() ? -1 : uids.get(0); }
        public String getAttributionTag() { return tags.isEmpty() ? null : tags.get(0); }
        public int getSize() { return uids.size(); }
    }
}
