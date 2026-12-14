package android.os;

public interface IBinder {
    int FIRST_CALL_TRANSACTION = 1, LAST_CALL_TRANSACTION = 0x00ffffff, FLAG_ONEWAY = 1;
    /** the token windows hand out (any non-null value works on this runtime) */
    IBinder TOKEN = new Binder();
    interface DeathRecipient { void binderDied(); }
    String getInterfaceDescriptor() throws RemoteException;
    boolean pingBinder();
    boolean isBinderAlive();
    IInterface queryLocalInterface(String descriptor);
    boolean transact(int code, Parcel data, Parcel reply, int flags) throws RemoteException;
    void linkToDeath(DeathRecipient recipient, int flags) throws RemoteException;
    boolean unlinkToDeath(DeathRecipient recipient, int flags);
}
