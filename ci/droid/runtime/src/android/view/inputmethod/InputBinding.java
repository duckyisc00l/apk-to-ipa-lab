package android.view.inputmethod;

/** the link between a keyboard and the field it types into */
public final class InputBinding implements android.os.Parcelable {
    private final InputConnection mConn; private final android.os.IBinder mToken; private final int mUid, mPid;
    public InputBinding(InputConnection conn, android.os.IBinder connToken, int uid, int pid) { mConn = conn; mToken = connToken; mUid = uid; mPid = pid; }
    public InputBinding(InputConnection conn, InputBinding binding) { this(conn, binding.mToken, binding.mUid, binding.mPid); }
    public InputConnection getConnection() { return mConn; }
    public android.os.IBinder getConnectionToken() { return mToken; }
    public int getUid() { return mUid; }
    public int getPid() { return mPid; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel dest, int flags) {}
}
