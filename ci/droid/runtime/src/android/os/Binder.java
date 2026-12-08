package android.os;

public class Binder implements IBinder {
    private IInterface mOwner; private String mDescriptor;
    public Binder() {}
    public Binder(String descriptor) { mDescriptor = descriptor; }
    public void attachInterface(IInterface owner, String descriptor) { mOwner = owner; mDescriptor = descriptor; }
    public String getInterfaceDescriptor() { return mDescriptor; }
    public boolean pingBinder() { return true; }
    public boolean isBinderAlive() { return true; }
    public IInterface queryLocalInterface(String d) { return mDescriptor != null && mDescriptor.equals(d) ? mOwner : null; }
    public final boolean transact(int code, Parcel data, Parcel reply, int flags) throws RemoteException { return onTransact(code, data, reply, flags); }
    protected boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException { return false; }
    public void linkToDeath(DeathRecipient r, int f) {}
    public boolean unlinkToDeath(DeathRecipient r, int f) { return true; }
    public static int getCallingUid() { return Process.myUid(); }
    public static int getCallingPid() { return Process.myPid(); }
    public static long clearCallingIdentity() { return 0; }
    public static void restoreCallingIdentity(long t) {}
    public static void flushPendingCommands() {}
}
