package lab.droid.gms;

import android.os.*;
import lab.droid.Droid;

/** Play Install Referrer: an app from the App Store has no Play referrer, so it reports an organic App Store install. */
final class Referrer extends Aidl {
    static final String DESC = "com.google.android.finsky.externalreferrer.IGetInstallReferrerService";
    private Referrer() { super(DESC); }
    static IBinder binder() { return new Referrer(); }
    boolean call(int code, Parcel data, Parcel reply) {
        if (code != 1) return false;   // Bundle getInstallReferrer(in Bundle)
        if (data.readInt() != 0) Bundle.CREATOR.createFromParcel(data);
        long first = Droid.app.getSharedPreferences("lab.gms.referrer", 0).getLong("first", 0);
        if (first == 0) { first = System.currentTimeMillis() / 1000; Droid.app.getSharedPreferences("lab.gms.referrer", 0).edit().putLong("first", first).apply(); }
        Bundle b = new Bundle();
        b.putString("install_referrer", "utm_source=app_store&utm_medium=organic");
        b.putLong("referrer_click_timestamp_seconds", 0); b.putLong("install_begin_timestamp_seconds", first);
        b.putLong("referrer_click_timestamp_server_seconds", 0); b.putLong("install_begin_timestamp_server_seconds", first);
        b.putString("install_version", null); b.putBoolean("google_play_instant", false);
        Gms.flag("Install Referrer: no Play referrer on iPhone; reported as an organic App Store install");
        reply.writeNoException(); reply.writeInt(1); b.writeToParcel(reply, 0);
        return true;
    }
}
