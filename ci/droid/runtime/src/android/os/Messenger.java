package android.os;

public final class Messenger implements Parcelable {
    private final Handler mHandler;
    public Messenger(Handler h) { mHandler = h; }
    public Messenger(IBinder b) { mHandler = null; }
    public void send(Message m) throws RemoteException { if (mHandler != null) mHandler.sendMessage(m); }
    public IBinder getBinder() { return new Binder(); }
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel p, int f) {}
}
