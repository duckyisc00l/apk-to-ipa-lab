package lab.droid.gms;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.*;
import java.util.*;
import lab.droid.*;

/**
 * IGoogleLocationManagerService (the fused location provider) on Core Location, through lab.droid.Locations: last
 * location, current location, updates to a callback, listener or PendingIntent, availability and the settings check.
 * Field numbers are those of Google's SafeParcelable classes (as microG documents them).
 */
final class Location extends Aidl {
    static final String DESC = "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    static final String LISTENER = "com.google.android.gms.location.ILocationListener", CALLBACK = "com.google.android.gms.location.ILocationCallback",
            STATUS_CB = "com.google.android.gms.common.api.internal.IStatusCallback", LOC_STATUS_CB = "com.google.android.gms.location.internal.ILocationStatusCallback",
            AVAIL_CB = "com.google.android.gms.location.internal.ILocationAvailabilityStatusCallback", FUSED_CB = "com.google.android.gms.location.internal.IFusedLocationProviderCallback",
            SETTINGS_CB = "com.google.android.gms.location.internal.ISettingsCallbacks", CANCEL = "com.google.android.gms.common.internal.ICancelToken";
    static final String EXTRA_RESULT = "com.google.android.gms.location.EXTRA_LOCATION_RESULT", EXTRA_AVAILABILITY = "com.google.android.gms.location.EXTRA_LOCATION_AVAILABILITY",
            EXTRA_LOCATION = "com.google.android.location.LOCATION";
    static final String SETTINGS_ACTION = "lab.gms.LOCATION_SETTINGS";
    private static Location sInstance;
    private Location() { super(DESC); }
    static synchronized IBinder binder() { if (sInstance == null) sInstance = new Location(); return sInstance; }
    static void features(List<String[]> out) {
        for (String f : new String[] { "name_ulr_private:1", "get_current_location:2", "get_last_location_with_request:1", "location_updates_with_callback:1",
                "set_mock_mode_with_callback:1", "set_mock_location_with_callback:1", "support_context_feature_id:1", "user_service_location_accuracy:1" }) {
            int c = f.indexOf(':'); out.add(new String[] { f.substring(0, c), f.substring(c + 1) });
        }
    }

    // ---- reading Google's request objects ----
    /** {accuracy meters, interval, min interval, min distance, max fixes, duration} from a LocationRequest */
    static long[] request(SafeParcel.R r) {
        if (r == null) return new long[] { 100, 60000, 10000, 0, 0, Long.MAX_VALUE };
        int priority = r.i(1, 102);
        long interval = r.l(2, 3600000), min = r.l(3, -1);
        if (min < 0) min = interval / 6;   // Google's default fastest interval
        int max = r.i(6, Integer.MAX_VALUE);
        float dist = r.fl(7, 0);
        long dur = r.l(10, Long.MAX_VALUE);
        long expire = r.l(5, Long.MAX_VALUE);
        if (dur == Long.MAX_VALUE && expire != Long.MAX_VALUE && expire > 0) dur = Math.max(0, expire - SystemClock.elapsedRealtime());
        int gran = r.i(12, 0);   // 1 permission level, 2 coarse, 3 fine
        return new long[] { accuracy(priority, gran), interval, min, (long) dist, max, dur };
    }
    /** priority 100 high accuracy, 102 balanced, 104 low power, 105 passive -> Core Location accuracy */
    static int accuracy(int priority, int granularity) {
        if (granularity == 2) return 3000;
        return priority == 100 ? 0 : priority == 102 ? 100 : priority == 104 ? 3000 : priority == 105 ? 3000 : 100;
    }

    // ---- writing results ----
    static void writeLocation(Parcel p, android.location.Location l) { if (l == null) p.writeInt(0); else { p.writeInt(1); l.writeToParcel(p, 0); } }
    static void writeResult(SafeParcel.W w, List<android.location.Location> ls) { w.parcelables(1, ls); }
    static Object resultObject(List<android.location.Location> ls) { SafeParcel.W w = new SafeParcel.W(); writeResult(w, ls); return w.make("com.google.android.gms.location.LocationResult"); }
    static void writeAvailability(SafeParcel.W w, boolean ok) { w.i(1, 1).i(2, 1).l(3, SystemClock.elapsedRealtimeNanos()).i(4, ok ? 0 : 1000); }
    static boolean available() { Extras x = Gms.ex(); return x != null && x.locationPermission() >= 0; }

    /** deliver fixes to one receiver: ILocationListener, ILocationCallback or PendingIntent */
    static final class Target implements Locations.Sink {
        final IBinder listener, callback; final PendingIntent intent;
        Target(IBinder listener, IBinder callback, PendingIntent intent) { this.listener = listener; this.callback = callback; this.intent = intent; }
        public void fix(final android.location.Location l) {
            if (listener != null) Gms.call(listener, LISTENER, 1, new Gms.Args() { public void write(Parcel p) { writeLocation(p, l); } }, true);
            if (callback != null) Gms.call(callback, CALLBACK, 1, new Gms.Args() { public void write(Parcel p) { p.writeInt(1); SafeParcel.W w = new SafeParcel.W(p); writeResult(w, Collections.singletonList(l)); w.end(); } }, true);
            if (intent != null) {
                Intent fill = new Intent();
                fill.putExtra(EXTRA_LOCATION, l);
                Object res = resultObject(Collections.singletonList(l));
                if (res instanceof Parcelable) fill.putExtra(EXTRA_RESULT, (Parcelable) res);
                try { intent.send(Droid.app, 0, fill); } catch (Exception e) { Droid.log("droid-gms: location PendingIntent " + e); }
            }
        }
        public void error(String why) { availability(false); }
        void availability(final boolean ok) {
            if (callback != null) Gms.call(callback, CALLBACK, 2, new Gms.Args() { public void write(Parcel p) { p.writeInt(1); SafeParcel.W w = new SafeParcel.W(p); writeAvailability(w, ok); w.end(); } }, true);
        }
    }
    static void subscribe(Object key, long[] req, Target t) {
        Locations.add(key, "fused", t, (int) req[0], req[1], req[2], req[3], req[4] >= Integer.MAX_VALUE ? 0 : (int) req[4]);
        final Object k = key;
        if (req[5] != Long.MAX_VALUE && req[5] > 0) Droid.be.post(new Runnable() { public void run() { Locations.remove(k); } }, req[5]);
        t.availability(available());
    }
    static void status(IBinder cb, final int code) {
        Gms.call(cb, STATUS_CB, 1, new Gms.Args() { public void write(Parcel p) { new SafeParcel.Status(code, null).writeIn(p); } }, false);
    }
    static void locationStatus(IBinder cb, final int code, final android.location.Location l) {
        Gms.call(cb, LOC_STATUS_CB, 1, new Gms.Args() { public void write(Parcel p) { new SafeParcel.Status(code, null).writeIn(p); writeLocation(p, l); } }, false);
    }
    static boolean permitted() { return Permissions.granted("android.permission.ACCESS_COARSE_LOCATION") || Permissions.granted("android.permission.ACCESS_FINE_LOCATION"); }
    static android.location.Location lastFix(long maxAgeMs) {
        android.location.Location l = Locations.last();
        if (l == null) return null;
        if (maxAgeMs > 0 && maxAgeMs != Long.MAX_VALUE && System.currentTimeMillis() - l.getTime() > maxAgeMs) return null;
        return l;
    }
    /** a single current fix, or null after the time limit; returns the cancel token */
    static IBinder current(SafeParcel.R req, final IBinder statusCb) {
        long maxAge = req == null ? 60000 : req.l(1, 60000);
        int gran = req == null ? 0 : req.i(2, 0), prio = req == null ? 102 : req.i(3, 102);
        long dur = req == null ? Long.MAX_VALUE : req.l(4, Long.MAX_VALUE);
        final Object key = new Object();
        final boolean[] done = new boolean[1];
        final android.location.Location recent = lastFix(maxAge);
        if (recent != null) { done[0] = true; locationStatus(statusCb, 0, recent); }
        else {
            Locations.add(key, "fused", new Locations.Sink() {
                public void fix(android.location.Location l) { if (done[0]) return; done[0] = true; Locations.remove(key); locationStatus(statusCb, 0, l); }
                public void error(String why) { if (done[0]) return; done[0] = true; Locations.remove(key); locationStatus(statusCb, 0, null); }
            }, accuracy(prio, gran), 0, 0, 0, 1);
            long limit = dur == Long.MAX_VALUE || dur <= 0 ? 30000 : Math.min(dur, 120000);
            Droid.be.post(new Runnable() { public void run() { if (done[0]) return; done[0] = true; Locations.remove(key); locationStatus(statusCb, 0, null); } }, limit);
        }
        return new Aidl(CANCEL) { boolean call(int code, Parcel d, Parcel r) {
            if (code != 1) return false;
            if (!done[0]) { done[0] = true; Locations.remove(key); locationStatus(statusCb, SafeParcel.CANCELED, null); }
            if (r != null) r.writeNoException();
            return true;
        }};
    }

    boolean call(int code, Parcel data, Parcel reply) throws Exception {
        switch (code) {
            case 7: case 21: case 80: {   // getLastLocation(), getLastLocationWithPackage(String), getLastLocationWith(String)
                check(); reply.writeNoException(); writeLocation(reply, Locations.last()); return true;
            }
            case 82: {   // getLastLocationWithRequest(LastLocationRequest, ILocationStatusCallback)
                SafeParcel.R req = SafeParcel.readIn(data); IBinder cb = data.readStrongBinder();
                reply.writeNoException();
                if (!permitted()) { locationStatus(cb, SafeParcel.ERROR, null); return true; }
                locationStatus(cb, 0, lastFix(req == null ? Long.MAX_VALUE : req.l(1, Long.MAX_VALUE)));
                return true;
            }
            case 90: {   // getLastLocationWithReceiver(LastLocationRequest, LocationReceiver)
                SafeParcel.R req = SafeParcel.readIn(data), rec = SafeParcel.readIn(data);
                reply.writeNoException();
                IBinder cb = rec == null ? null : rec.binder(3) != null ? rec.binder(3) : rec.binder(2);
                if (!permitted()) { locationStatus(cb, SafeParcel.ERROR, null); return true; }
                locationStatus(cb, 0, lastFix(req == null ? Long.MAX_VALUE : req.l(1, Long.MAX_VALUE)));
                return true;
            }
            case 87: case 92: {   // getCurrentLocation(CurrentLocationRequest, ILocationStatusCallback) / ...WithReceiver(req, LocationReceiver)
                SafeParcel.R req = SafeParcel.readIn(data);
                IBinder cb;
                if (code == 87) cb = data.readStrongBinder(); else { SafeParcel.R rec = SafeParcel.readIn(data); cb = rec == null ? null : rec.binder(3) != null ? rec.binder(3) : rec.binder(2); }
                reply.writeNoException();
                if (!permitted()) { locationStatus(cb, SafeParcel.ERROR, null); reply.writeStrongBinder(null); return true; }
                reply.writeStrongBinder(current(req, cb));
                return true;
            }
            case 88: {   // requestLocationUpdatesWithCallback(LocationReceiver, LocationRequest, IStatusCallback)
                SafeParcel.R rec = SafeParcel.readIn(data), req = SafeParcel.readIn(data); IBinder cb = data.readStrongBinder();
                reply.writeNoException();
                if (!permitted()) { status(cb, SafeParcel.ERROR); return true; }
                Object key = receiverKey(rec); Target t = receiverTarget(rec);
                if (key == null || t == null) { status(cb, SafeParcel.DEVELOPER_ERROR); return true; }
                subscribe(key, request(req), t);
                status(cb, 0);
                return true;
            }
            case 89: {   // removeLocationUpdatesWithCallback(LocationReceiver, IStatusCallback)
                SafeParcel.R rec = SafeParcel.readIn(data); IBinder cb = data.readStrongBinder();
                reply.writeNoException();
                Object key = receiverKey(rec); if (key != null) Locations.remove(key);
                status(cb, 0);
                return true;
            }
            case 59: {   // updateLocationRequest(LocationRequestUpdateData)
                SafeParcel.R u = SafeParcel.readIn(data);
                reply.writeNoException();
                if (u == null) return true;
                int op = u.i(1, 1);
                IBinder listener = u.binder(3), callback = u.binder(5), fused = u.binder(6);
                PendingIntent pi = u.parcelable(4, PendingIntent.CREATOR);
                Object key = listener != null ? listener : callback != null ? callback : pi;
                int result = 0;
                if (op == 2) { if (key != null) Locations.remove(key); }
                else if (!permitted()) result = SafeParcel.ERROR;
                else if (key == null) result = SafeParcel.DEVELOPER_ERROR;
                else { SafeParcel.R internal = u.obj(2); subscribe(key, request(internal == null ? null : internal.obj(1)), new Target(listener, callback, pi)); }
                final int res = result;
                if (fused != null) Gms.call(fused, FUSED_CB, 1, new Gms.Args() { public void write(Parcel p) { p.writeInt(1); SafeParcel.W w = new SafeParcel.W(p); w.obj(1).i(1000, 1).i(1, res).end(); w.end(); } }, true);
                return true;
            }
            case 8: case 20: case 52: {   // requestLocationUpdatesWithListener(LocationRequest, ILocationListener[, String]) / Internal
                SafeParcel.R req = SafeParcel.readIn(data); IBinder l = data.readStrongBinder();
                check(); reply.writeNoException();
                if (code == 52 && req != null) req = req.obj(1);
                subscribe(l, request(req), new Target(l, null, null));
                return true;
            }
            case 9: case 53: {   // requestLocationUpdatesWithIntent(LocationRequest, PendingIntent) / Internal
                SafeParcel.R req = SafeParcel.readIn(data);
                PendingIntent pi = data.readInt() != 0 ? PendingIntent.CREATOR.createFromParcel(data) : null;
                check(); reply.writeNoException();
                if (code == 53 && req != null) req = req.obj(1);
                if (pi != null) subscribe(pi, request(req), new Target(null, null, pi));
                return true;
            }
            case 10: { IBinder l = data.readStrongBinder(); reply.writeNoException(); Locations.remove(l); return true; }
            case 11: { PendingIntent pi = data.readInt() != 0 ? PendingIntent.CREATOR.createFromParcel(data) : null; reply.writeNoException(); if (pi != null) Locations.remove(pi); return true; }
            case 34: {   // getLocationAvailabilityWithPackage(String)
                reply.writeNoException(); reply.writeInt(1); SafeParcel.W w = new SafeParcel.W(reply); writeAvailability(w, available()); w.end(); return true;
            }
            case 91: {   // getLocationAvailabilityWithReceiver(LocationAvailabilityRequest, LocationReceiver)
                SafeParcel.readIn(data); SafeParcel.R rec = SafeParcel.readIn(data);
                reply.writeNoException();
                IBinder cb = rec == null ? null : rec.binder(3) != null ? rec.binder(3) : rec.binder(2);
                final boolean ok = available();
                Gms.call(cb, AVAIL_CB, 1, new Gms.Args() { public void write(Parcel p) { new SafeParcel.Status(0, null).writeIn(p); p.writeInt(1); SafeParcel.W w = new SafeParcel.W(p); writeAvailability(w, ok); w.end(); } }, false);
                return true;
            }
            case 67: {   // flushLocations(IFusedLocationProviderCallback)
                IBinder cb = data.readStrongBinder(); reply.writeNoException();
                Gms.call(cb, FUSED_CB, 1, new Gms.Args() { public void write(Parcel p) { p.writeInt(1); SafeParcel.W w = new SafeParcel.W(p); w.obj(1).i(1000, 1).i(1, 0).end(); w.end(); } }, true);
                return true;
            }
            case 63: {   // requestLocationSettingsDialog(LocationSettingsRequest, ISettingsCallbacks, String)
                SafeParcel.readIn(data); IBinder cb = data.readStrongBinder();
                reply.writeNoException();
                settings(cb);
                return true;
            }
            case 12: case 13: reply.writeNoException(); Gms.flag("mock locations: ignored on iPhone"); return true;
            case 84: case 85: {   // setMockModeWithCallback(boolean, IStatusCallback) / setMockLocationWithCallback(Location, IStatusCallback)
                if (code == 84) data.readInt(); else if (data.readInt() != 0) android.location.Location.CREATOR.createFromParcel(data);
                IBinder cb = data.readStrongBinder(); reply.writeNoException();
                Gms.flag("mock locations: ignored on iPhone"); status(cb, 0); return true;
            }
            case 97: case 57: case 98: case 74:
                Gms.flag("geofencing: not yet on iPhone (Core Location regions could stand in later)"); return false;
            case 5: case 6: case 70: case 72: case 73: case 79: case 69:
                Gms.flag("activity recognition / sleep: not available on iPhone"); return false;
        }
        return false;
    }
    private static void check() { if (!permitted()) throw new SecurityException("Client must have ACCESS_COARSE_LOCATION or ACCESS_FINE_LOCATION permission"); }
    static Object receiverKey(SafeParcel.R rec) {
        if (rec == null) return null;
        IBinder b = rec.binder(3) != null ? rec.binder(3) : rec.binder(2);
        if (b != null) return b;
        PendingIntent pi = rec.parcelable(4, PendingIntent.CREATOR);
        if (pi != null) return pi;
        String id = rec.s(6);
        return id == null ? null : "listener:" + id;
    }
    static Target receiverTarget(SafeParcel.R rec) {
        if (rec == null) return null;
        int type = rec.i(1, 2);
        IBinder b = rec.binder(3) != null ? rec.binder(3) : rec.binder(2);
        PendingIntent pi = rec.parcelable(4, PendingIntent.CREATOR);
        if (type == 1) return new Target(b, null, null);
        if (type == 3 || (b == null && pi != null)) return new Target(null, null, pi);
        return new Target(null, b, null);
    }

    /** LocationSettingsResult: fine when location is allowed; otherwise RESOLUTION_REQUIRED with a "dialog" that asks iPhone */
    static void settings(IBinder cb) {
        Extras x = Gms.ex();
        final int perm = x == null ? -1 : x.locationPermission();
        final boolean ok = perm > 0 && permitted();
        Gms.call(cb, SETTINGS_CB, 1, new Gms.Args() { public void write(Parcel p) {
            p.writeInt(1);
            SafeParcel.W w = new SafeParcel.W(p);
            w.i(1000, 1);
            SafeParcel.W st = w.obj(1); st.i(1000, 1).i(1, ok ? 0 : SafeParcel.RESOLUTION_REQUIRED).s(2, ok ? null : "location not allowed yet");
            if (!ok) st.parcelable(3, PendingIntent.getActivity(Droid.app, 0, new Intent(SETTINGS_ACTION), PendingIntent.FLAG_IMMUTABLE));
            st.end();
            w.obj(2).b(1, ok).b(2, ok).b(3, false).b(4, true).b(5, true).b(6, true).end();
            w.end();
        }}, false);
    }
    /** the settings "dialog": iPhone's own location prompt if not asked yet, otherwise this app's page in Settings */
    static void settingsDialog(final int requestCode, final android.app.Activity from) {
        Extras x = Gms.ex();
        if (x != null && x.locationPermission() == 0) {
            Permissions.request(new String[] { "android.permission.ACCESS_FINE_LOCATION" }, new Permissions.Result() { public void done(int[] g) {
                if (from != null) from.deliverResult(requestCode, g.length > 0 && g[0] == 0 ? android.app.Activity.RESULT_OK : android.app.Activity.RESULT_CANCELED, null);
            }});
            return;
        }
        if (x != null) x.openSettings();
        if (from != null) from.deliverResult(requestCode, android.app.Activity.RESULT_CANCELED, null);
    }
}
