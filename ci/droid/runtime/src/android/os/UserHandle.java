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
    public static final int USER_SYSTEM = 0, USER_OWNER = 0, USER_ALL = -1, USER_CURRENT = -2, USER_NULL = -10000, PER_USER_RANGE = 100000;
    public static final UserHandle ALL = ME, CURRENT = ME, SYSTEM = ME, OWNER = ME;
    public static int getUserId(int uid) { return 0; }
    public static int myUserId() { return 0; }
    public static int getCallingUserId() { return 0; }
    public static UserHandle getCallingUserHandle() { return ME; }
    public static int getAppId(int uid) { return uid % PER_USER_RANGE; }
    public static int getUid(int userId, int appId) { return appId % PER_USER_RANGE; }
    public static boolean isApp(int uid) { int a = getAppId(uid); return a >= 10000 && a <= 19999; }
    public boolean isOwner() { return true; }
    public int getIdentifier() { return 0; }
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel p, int f) { p.lab$put(this); }
}
