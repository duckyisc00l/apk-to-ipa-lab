package android.os;

/**
 * Binders here are all in one process: transact calls onTransact directly. Like Android, the call reads data from its
 * start and the caller reads the reply from its start, so generated AIDL stubs and proxies (Google Play services clients)
 * talk to the runtime's stand-ins byte for byte.
 */
public class Binder implements IBinder {
    private IInterface mOwner; private String mDescriptor;
    public Binder() {}
    public Binder(String descriptor) { mDescriptor = descriptor; }
    public void attachInterface(IInterface owner, String descriptor) { mOwner = owner; mDescriptor = descriptor; }
    public String getInterfaceDescriptor() { return mDescriptor; }
    public boolean pingBinder() { return true; }
    public boolean isBinderAlive() { return true; }
    public IInterface queryLocalInterface(String d) { return mDescriptor != null && mDescriptor.equals(d) ? mOwner : null; }
    public final boolean transact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
        if (data != null) data.setDataPosition(0);
        boolean r = onTransact(code, data, reply, flags);
        if (reply != null) reply.setDataPosition(0);
        return r;
    }
    protected boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
        if (code == INTERFACE_TRANSACTION) { if (reply != null) reply.writeString(getInterfaceDescriptor()); return true; }
        return code == PING_TRANSACTION;
    }
    public void linkToDeath(DeathRecipient r, int f) {}
    public boolean unlinkToDeath(DeathRecipient r, int f) { return true; }
    public void dump(java.io.FileDescriptor fd, String[] args) {}
    public void dumpAsync(java.io.FileDescriptor fd, String[] args) {}
    public static int getCallingUid() { return Process.myUid(); }
    public static int getCallingPid() { return Process.myPid(); }
    public static UserHandle getCallingUserHandle() { return Process.myUserHandle(); }
    public static long clearCallingIdentity() { return 0; }
    public static void restoreCallingIdentity(long t) {}
    public static void flushPendingCommands() {}
    public static boolean isProxy(IInterface i) { return false; }
}
