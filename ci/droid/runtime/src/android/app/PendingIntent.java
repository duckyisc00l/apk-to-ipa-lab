package android.app;

import android.content.*;
import android.os.*;

/** A deferred intent: send() starts the activity/service/broadcast it was made for. */
public final class PendingIntent implements Parcelable {
    public static final android.os.Parcelable.Creator<PendingIntent> CREATOR = new android.os.Parcel.lab$Ref<PendingIntent>(PendingIntent.class);
    public static final int FLAG_ONE_SHOT = 0x40000000, FLAG_NO_CREATE = 0x20000000, FLAG_CANCEL_CURRENT = 0x10000000, FLAG_UPDATE_CURRENT = 0x08000000, FLAG_IMMUTABLE = 0x04000000, FLAG_MUTABLE = 0x02000000;
    public static class CanceledException extends android.util.AndroidException { public CanceledException() {} public CanceledException(String m) { super(m); } }
    public interface OnFinished { void onSendFinished(PendingIntent p, Intent i, int resultCode, String resultData, Bundle resultExtras); }
    private final Context mContext; private final Intent mIntent; private final int mKind;
    private PendingIntent(Context c, Intent i, int kind) { mContext = c; mIntent = i; mKind = kind; }
    public static PendingIntent getActivity(Context c, int req, Intent i, int flags) { return new PendingIntent(c, i, 0); }
    public static PendingIntent getActivity(Context c, int req, Intent i, int flags, Bundle o) { return new PendingIntent(c, i, 0); }
    public static PendingIntent getActivities(Context c, int req, Intent[] i, int flags) { return new PendingIntent(c, i[i.length - 1], 0); }
    public static PendingIntent getActivities(Context c, int req, Intent[] i, int flags, android.os.Bundle options) { return getActivities(c, req, i, flags); }
    public static PendingIntent getBroadcast(Context c, int req, Intent i, int flags) { return new PendingIntent(c, i, 1); }
    public static PendingIntent getService(Context c, int req, Intent i, int flags) { return new PendingIntent(c, i, 2); }
    public static PendingIntent getForegroundService(Context c, int req, Intent i, int flags) { return new PendingIntent(c, i, 2); }
    public void send() throws CanceledException { lab$send(mIntent); }
    private void lab$send(Intent i) { if (mKind == 0) mContext.startActivity(i); else if (mKind == 1) mContext.sendBroadcast(i); else mContext.startService(i); }
    public void send(int code) throws CanceledException { send(); }
    public void send(android.os.Bundle options) throws CanceledException { send(); }
    public void send(Context c, int code, Intent i) throws CanceledException { send(lab$filled(i)); }
    public void send(Context c, int code, Intent i, OnFinished f, Handler h) throws CanceledException { send(lab$filled(i)); }
    public void send(Context c, int code, Intent i, OnFinished f, Handler h, String perm) throws CanceledException { send(lab$filled(i)); }
    public void send(Context c, int code, Intent i, OnFinished f, Handler h, String perm, Bundle o) throws CanceledException { send(lab$filled(i)); }
    /** the intent with fill-in's extras (and data, if it had none) added, as Android's fillIn does for a mutable PendingIntent */
    public Intent lab$filled(Intent fill) {
        if (fill == null) return mIntent;
        Intent x = new Intent(mIntent);
        if (fill.getExtras() != null) x.putExtras(fill.getExtras());
        if (x.getData() == null && fill.getData() != null) x.setData(fill.getData());
        return x;
    }
    private void send(Intent i) { if (mKind == 0) mContext.startActivity(i); else if (mKind == 1) mContext.sendBroadcast(i); else mContext.startService(i); }
    public void send(int code, OnFinished f, Handler h) throws CanceledException { send(); }
    public void cancel() {}
    public IntentSender getIntentSender() { return new IntentSender(this); }
    public String getCreatorPackage() { return mContext.getPackageName(); }
    public String getTargetPackage() { return mContext.getPackageName(); }
    public boolean isActivity() { return mKind == 0; }
    public boolean isBroadcast() { return mKind == 1; }
    public boolean isImmutable() { return true; }
    public Intent lab$intent() { return mIntent; }
    public int lab$kind() { return mKind; }
    @Override public boolean equals(Object o) { return o instanceof PendingIntent && ((PendingIntent) o).mIntent == mIntent; }
    @Override public int hashCode() { return System.identityHashCode(mIntent); }
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel p, int f) { p.lab$put(this); }
}
