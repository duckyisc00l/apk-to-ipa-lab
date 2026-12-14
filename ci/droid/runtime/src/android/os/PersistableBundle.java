package android.os;

public final class PersistableBundle extends BaseBundle implements Cloneable, Parcelable {
    public static final PersistableBundle EMPTY = new PersistableBundle();
    public PersistableBundle() {}
    public PersistableBundle(int capacity) {}
    public PersistableBundle(PersistableBundle b) { mMap.putAll(b.mMap); }
    public Object clone() { return new PersistableBundle(this); }
    public void putPersistableBundle(String k, PersistableBundle v) { mMap.put(k, v); }
    public PersistableBundle getPersistableBundle(String k) { Object o = mMap.get(k); return o instanceof PersistableBundle ? (PersistableBundle) o : null; }
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel p, int f) {}
}
