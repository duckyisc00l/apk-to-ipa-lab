package android.os;

public interface IBinder {
    int FIRST_CALL_TRANSACTION = 1, LAST_CALL_TRANSACTION = 0x00ffffff, FLAG_ONEWAY = 1,
        PING_TRANSACTION = 0x5f504e47, DUMP_TRANSACTION = 0x5f444d50, SHELL_COMMAND_TRANSACTION = 0x5f434d44, INTERFACE_TRANSACTION = 0x5f4e5446,
        TWEET_TRANSACTION = 0x5f545754, LIKE_TRANSACTION = 0x5f4c494b;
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
    /** Android's 64 KB: Media3 splits big lists by it (0 divided by zero and crashed the player's position updates) */
    static int getSuggestedMaxIpcSizeBytes() { return 64 * 1024; }
}
