package android.content;

public class IntentSender implements android.os.Parcelable {
    public static class SendIntentException extends android.util.AndroidException { public SendIntentException() {} public SendIntentException(String m) { super(m); } }
    public interface OnFinished { void onSendFinished(IntentSender s, Intent i, int resultCode, String resultData, android.os.Bundle resultExtras); }
    /** The PendingIntent this sender stands for, when it came from PendingIntent.getIntentSender. */
    public Object lab$target;
    public void sendIntent(Context c, int code, Intent fill, OnFinished f, android.os.Handler h) throws SendIntentException { sendIntent(c, code, fill, f, h, null); }
    public void sendIntent(Context c, int code, Intent fill, OnFinished f, android.os.Handler h, String permission) throws SendIntentException {
        if (lab$target instanceof android.app.PendingIntent) {
            try { ((android.app.PendingIntent) lab$target).send(c, code, fill); } catch (android.app.PendingIntent.CanceledException e) { throw new SendIntentException(e.getMessage()); }
        }
    }
    public String getCreatorPackage() { return lab$target instanceof android.app.PendingIntent ? ((android.app.PendingIntent) lab$target).getCreatorPackage() : null; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}
}
