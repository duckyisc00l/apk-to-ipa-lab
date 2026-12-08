package android.os;

public final class UserHandle implements Parcelable {
    public static final android.os.Parcelable.Creator<UserHandle> CREATOR = new android.os.Parcel.lab$Ref<UserHandle>(UserHandle.class);
    private static final UserHandle ME = new UserHandle();
    static UserHandle lab$me() { return ME; }
    public static UserHandle getUserHandleForUid(int uid) { return ME; }
    public static int getUserId(int uid) { return 0; }
    public int getIdentifier() { return 0; }
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel p, int f) { p.lab$put(this); }
}
