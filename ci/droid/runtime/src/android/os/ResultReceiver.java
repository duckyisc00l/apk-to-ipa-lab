package android.os;

public class ResultReceiver implements Parcelable {
    public static final android.os.Parcelable.Creator<ResultReceiver> CREATOR = new android.os.Parcel.lab$Ref<ResultReceiver>(ResultReceiver.class);
    private final Handler mHandler;
    public ResultReceiver(Handler h) { mHandler = h; }
    public void send(final int code, final Bundle data) { if (mHandler != null) mHandler.post(new Runnable() { public void run() { onReceiveResult(code, data); } }); else onReceiveResult(code, data); }
    protected void onReceiveResult(int code, Bundle data) {}
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel p, int f) { p.lab$put(this); }
}
