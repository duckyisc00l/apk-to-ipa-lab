package android.os;

import java.util.UUID;

/** A UUID that can travel in a Parcel (Bluetooth service ids and the like). */
public final class ParcelUuid implements Parcelable {
    private final UUID mUuid;
    public ParcelUuid(UUID uuid) { mUuid = uuid; }
    public static ParcelUuid fromString(String uuid) { return new ParcelUuid(UUID.fromString(uuid)); }
    public UUID getUuid() { return mUuid; }
    @Override public String toString() { return mUuid.toString(); }
    @Override public int hashCode() { return mUuid.hashCode(); }
    @Override public boolean equals(Object o) { return o instanceof ParcelUuid && mUuid.equals(((ParcelUuid) o).mUuid); }
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel d, int flags) { d.writeLong(mUuid.getMostSignificantBits()); d.writeLong(mUuid.getLeastSignificantBits()); }
    public static final Creator<ParcelUuid> CREATOR = new Creator<ParcelUuid>() {
        public ParcelUuid createFromParcel(Parcel s) { long m = s.readLong(), l = s.readLong(); return new ParcelUuid(new UUID(m, l)); }
        public ParcelUuid[] newArray(int n) { return new ParcelUuid[n]; }
    };
}
