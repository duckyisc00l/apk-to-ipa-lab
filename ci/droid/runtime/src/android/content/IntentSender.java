package android.content;

public class IntentSender implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<IntentSender> CREATOR = new android.os.Parcel.lab$Ref<IntentSender>(IntentSender.class);
    public static class SendIntentException extends android.util.AndroidException { public SendIntentException() {} public SendIntentException(String m) { super(m); } }
    /** the PendingIntent this sender starts */
    public final android.app.PendingIntent lab$pending;
    public IntentSender() { lab$pending = null; }
    public IntentSender(android.app.PendingIntent p) { lab$pending = p; }
    public String getCreatorPackage() { return lab$pending == null ? null : lab$pending.getCreatorPackage(); }
    public String getTargetPackage() { return getCreatorPackage(); }
    public void sendIntent(Context c, int code, Intent fill, OnFinished f, android.os.Handler h) throws SendIntentException {
        if (lab$pending == null) throw new SendIntentException("no target");
        try { lab$pending.send(c, code, fill); } catch (android.app.PendingIntent.CanceledException e) { throw new SendIntentException(e.getMessage()); }
    }
    public void sendIntent(Context c, int code, Intent fill, OnFinished f, android.os.Handler h, String perm) throws SendIntentException { sendIntent(c, code, fill, f, h); }
    public interface OnFinished { void onSendFinished(IntentSender s, Intent i, int resultCode, String resultData, android.os.Bundle resultExtras); }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); }
}
