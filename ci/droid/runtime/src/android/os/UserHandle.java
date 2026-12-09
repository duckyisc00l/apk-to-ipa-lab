package android.os;

public final class UserHandle implements Parcelable {
    private static final UserHandle ME = new UserHandle();
    static UserHandle lab$me() { return ME; }
    public static UserHandle getUserHandleForUid(int uid) { return ME; }
    public static UserHandle of(int userId) { return ME; }
    public boolean isSystem() { return true; }
    public boolean equals(Object o) { return o instanceof UserHandle; }
    public int hashCode() { return 0; }
    public String toString() { return "UserHandle{0}"; }
    public static final Creator<UserHandle> CREATOR = new Creator<UserHandle>() { public UserHandle createFromParcel(Parcel p) { return ME; } public UserHandle[] newArray(int n) { return new UserHandle[n]; } };
    public static int getUserId(int uid) { return 0; }
    public int getIdentifier() { return 0; }
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel p, int f) { p.lab$put(this); }
}
