package android.app;

import android.content.*;
import android.os.*;

/** A deferred intent: send() starts the activity/service/broadcast it was made for. */
public final class PendingIntent implements Parcelable {
    public static final int FLAG_ONE_SHOT = 0x40000000, FLAG_NO_CREATE = 0x20000000, FLAG_CANCEL_CURRENT = 0x10000000, FLAG_UPDATE_CURRENT = 0x08000000, FLAG_IMMUTABLE = 0x04000000, FLAG_MUTABLE = 0x02000000;
    public static class CanceledException extends android.util.AndroidException { public CanceledException() {} public CanceledException(String m) { super(m); } }
    public interface OnFinished { void onSendFinished(PendingIntent p, Intent i, int resultCode, String resultData, Bundle resultExtras); }
    private final Context mContext; private final Intent mIntent; private final int mKind;
    private PendingIntent(Context c, Intent i, int kind) { mContext = c; mIntent = i; mKind = kind; }
    public static PendingIntent getActivity(Context c, int req, Intent i, int flags) { return new PendingIntent(c, i, 0); }
    public static PendingIntent getActivity(Context c, int req, Intent i, int flags, Bundle o) { return new PendingIntent(c, i, 0); }
    public static PendingIntent getActivities(Context c, int req, Intent[] i, int flags) { return new PendingIntent(c, i[i.length - 1], 0); }
    public static PendingIntent getBroadcast(Context c, int req, Intent i, int flags) { return new PendingIntent(c, i, 1); }
    public static PendingIntent getService(Context c, int req, Intent i, int flags) { return new PendingIntent(c, i, 2); }
    public static PendingIntent getForegroundService(Context c, int req, Intent i, int flags) { return new PendingIntent(c, i, 2); }
    public void send() throws CanceledException { lab$send(mIntent); }
    private void lab$send(Intent i) { if (mKind == 0) mContext.startActivity(i); else if (mKind == 1) mContext.sendBroadcast(i); else mContext.startService(i); }
    public void send(int code) throws CanceledException { send(); }
    public void send(Context c, int code, Intent fill) throws CanceledException { if (fill == null) { send(); return; } Intent i = new Intent(mIntent); i.putExtras(fill); lab$send(i); }
    public void send(int code, OnFinished f, Handler h) throws CanceledException { send(); }
    public void cancel() {}
    public IntentSender getIntentSender() { IntentSender s = new IntentSender(); s.lab$target = this; return s; }
    public String getCreatorPackage() { return mContext.getPackageName(); }
    public String getTargetPackage() { return mContext.getPackageName(); }
    public boolean isActivity() { return mKind == 0; }
    public boolean isBroadcast() { return mKind == 1; }
    public boolean isImmutable() { return true; }
    public Intent lab$intent() { return mIntent; }
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel p, int f) {}
}
