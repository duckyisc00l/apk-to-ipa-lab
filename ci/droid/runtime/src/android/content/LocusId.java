package android.content;

/** Identifies a piece of app content (a chat, a document) across shortcuts and notifications. */
public final class LocusId implements android.os.Parcelable {
    private final String mId;
    public LocusId(String id) { if (id == null || id.isEmpty()) throw new IllegalArgumentException("id cannot be empty"); mId = id; }
    public String getId() { return mId; }
    public boolean equals(Object o) { return o instanceof LocusId && ((LocusId) o).mId.equals(mId); }
    public int hashCode() { return mId.hashCode(); }
    public String toString() { return "LocusId[" + mId + "]"; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}
}
