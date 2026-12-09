package lab.droid.gms;

import android.os.*;
import lab.droid.Droid;

/** a binder that answers an AIDL interface by transaction code (codes are the AIDL "= N" numbers plus one) */
abstract class Aidl extends Binder {
    final String descriptor;
    Aidl(String descriptor) { super(descriptor); this.descriptor = descriptor; }
    /** handle one call; false if the method isn't supported here */
    abstract boolean call(int code, Parcel data, Parcel reply) throws Exception;
    @Override protected boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
        if (code == INTERFACE_TRANSACTION || code == PING_TRANSACTION || code > LAST_CALL_TRANSACTION) return super.onTransact(code, data, reply, flags);
        try {
            data.enforceInterface(descriptor);
            if (call(code, data, reply)) return true;
            Gms.flag(descriptor.substring(descriptor.lastIndexOf('.') + 1) + " method " + (code - 1) + ": not available on iPhone");
            if (reply != null) reply.writeException(new UnsupportedOperationException("not available on iPhone"));
        } catch (Exception e) {
            Droid.log("droid-gms: " + descriptor + "#" + code + " failed: " + e);
            if (reply != null) { reply.setDataPosition(0); reply.writeException(e instanceof RuntimeException ? (RuntimeException) e : new IllegalStateException(String.valueOf(e))); }
        }
        return true;
    }
}
