package lab.droid.gms;

import android.os.*;

/** The advertising ID service (AdvertisingIdClient binds to it directly, not through the broker). An iPhone app gets no
 *  Google advertising ID, so it answers as Android does for a user who deleted theirs: all zeros, ad tracking limited. */
final class AdId extends Aidl {
    static final String DESC = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService";
    static final String ACTION = "com.google.android.gms.ads.identifier.service.START";
    private AdId() { super(DESC); }
    static IBinder binder() { Gms.flag("advertising ID asked for: none on iPhone, answered as a deleted one (zeros, tracking limited)"); return new AdId(); }
    boolean call(int code, Parcel data, Parcel reply) {
        if (code == 1) { reply.writeNoException(); reply.writeString("00000000-0000-0000-0000-000000000000"); return true; }   // String getId()
        if (code == 2) { data.readInt(); reply.writeNoException(); reply.writeInt(1); return true; }                            // boolean isLimitAdTrackingEnabled(boolean)
        return false;
    }
}
