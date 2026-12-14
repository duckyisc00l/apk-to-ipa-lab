package lab.droid.gms;

import android.os.*;
import java.util.*;
import lab.droid.Droid;

/**
 * IGmsServiceBroker: Play services clients (GmsClient) bind to it and ask for a service by number; it answers through
 * the client's IGmsCallbacks with that service's binder, and the features it supports (newer clients won't call a
 * method whose feature isn't listed).
 */
final class Broker extends Aidl {
    static final String DESC = "com.google.android.gms.common.internal.IGmsServiceBroker", CALLBACKS = "com.google.android.gms.common.internal.IGmsCallbacks";
    static final int LOCATION_MANAGER = 23, AUTH_GOOGLE_SIGN_IN = 91, AUTH_SIGN_IN = 87, SIGN_IN = 44, AUTH_PROXY = 16;
    final String action;
    private Broker(String action) { super(DESC); this.action = action; }
    static IBinder binder(String action) { return new Broker(action); }

    boolean call(int code, Parcel data, Parcel reply) {
        if (code == 46) {   // getService(IGmsCallbacks, in GetServiceRequest)
            IBinder cb = data.readStrongBinder();
            SafeParcel.R req = SafeParcel.readIn(data);
            int id = req == null ? -1 : req.i(2, -1);
            boolean info = req != null && req.b(12, false);
            reply.writeNoException();
            answer(cb, id, info);
            return true;
        }
        if (code >= 1 && code <= 42) {   // the old per-service getXxxService(callbacks, ...) methods
            IBinder cb = data.readStrongBinder();
            reply.writeNoException();
            int id = code == 8 ? LOCATION_MANAGER : -1;
            answer(cb, id, false);
            return true;
        }
        return false;
    }

    private void answer(final IBinder cb, final int id, final boolean withInfo) {
        final IBinder service; final List<String[]> features = new ArrayList<String[]>();
        switch (id) {
            case LOCATION_MANAGER: service = Location.binder(); Location.features(features); break;
            case AUTH_GOOGLE_SIGN_IN: service = SignIn.service(); break;
            default: service = null;
        }
        if (service == null) Gms.flag("Play services API " + id + " (" + action + "): not available on iPhone, the app's call fails cleanly");
        final int status = service == null ? 16 : 0;   // ConnectionResult.API_UNAVAILABLE
        Droid.be.post(new Runnable() { public void run() {
            if (withInfo) {
                Gms.call(cb, CALLBACKS, 3, new Gms.Args() { public void write(Parcel p) {
                    p.writeInt(status); p.writeStrongBinder(service);
                    p.writeInt(1);
                    SafeParcel.W w = new SafeParcel.W(p);
                    w.bundle(1, new Bundle());
                    w.objs(2, features, new SafeParcel.W.Item<String[]>() { public void write(SafeParcel.W f, String[] x) { f.s(1, x[0]).i(2, Integer.parseInt(x[1])).l(3, Long.parseLong(x[1])); } });
                    w.i(3, 0);
                    w.end();
                }}, false);
            } else {
                Gms.call(cb, CALLBACKS, 1, new Gms.Args() { public void write(Parcel p) { p.writeInt(status); p.writeStrongBinder(service); p.writeInt(1); new Bundle().writeToParcel(p, 0); } }, false);
            }
        }}, 0);
    }
}
