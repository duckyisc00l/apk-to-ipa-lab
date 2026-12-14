package android.os;

/** A Messenger: a Handler that other code can send to by its binder (android.os.IMessenger, all in one process). */
public final class Messenger implements Parcelable {
    public static final Parcelable.Creator<Messenger> CREATOR = new Parcel.lab$Ref<Messenger>(Messenger.class);
    static final String DESCRIPTOR = "android.os.IMessenger";
    /** the binder side of a Messenger: transaction 1 = send(Message) */
    static final class Target extends Binder implements IInterface {
        final Handler handler;
        Target(Handler h) { handler = h; attachInterface(this, DESCRIPTOR); }
        public IBinder asBinder() { return this; }
        @Override protected boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code == FIRST_CALL_TRANSACTION) {
                data.enforceInterface(null);
                Message m = data.readInt() != 0 ? Message.CREATOR.createFromParcel(data) : null;
                if (m != null) handler.sendMessage(Message.obtain(m));
                return true;
            }
            return super.onTransact(code, data, reply, flags);
        }
    }
    private final Target mTarget;
    private final IBinder mRemote;
    public Messenger(Handler h) { mTarget = new Target(h); mRemote = null; }
    public Messenger(IBinder b) { mTarget = b instanceof Target ? (Target) b : null; mRemote = mTarget == null ? b : null; }
    public void send(Message m) throws RemoteException {
        if (mTarget != null) { mTarget.handler.sendMessage(m); return; }
        if (mRemote == null) throw new DeadObjectException();
        Parcel d = Parcel.obtain();
        d.writeInterfaceToken(mRemote.getInterfaceDescriptor() == null ? DESCRIPTOR : mRemote.getInterfaceDescriptor());
        d.writeInt(1); m.writeToParcel(d, 0);
        mRemote.transact(IBinder.FIRST_CALL_TRANSACTION, d, null, IBinder.FLAG_ONEWAY);
    }
    public IBinder getBinder() { return mTarget != null ? mTarget : mRemote; }
    @Override public boolean equals(Object o) { return o instanceof Messenger && ((Messenger) o).getBinder() == getBinder(); }
    @Override public int hashCode() { return System.identityHashCode(getBinder()); }
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel p, int f) { p.lab$put(this); }
    public static void writeMessengerOrNullToParcel(Messenger m, Parcel p) { p.writeStrongBinder(m == null ? null : m.getBinder()); }
    public static Messenger readMessengerOrNullFromParcel(Parcel p) { IBinder b = p.readStrongBinder(); return b == null ? null : new Messenger(b); }
}
