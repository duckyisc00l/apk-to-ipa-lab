package android.content;

public class IntentSender implements android.os.Parcelable {
    public static class SendIntentException extends android.util.AndroidException { public SendIntentException() {} public SendIntentException(String m) { super(m); } }
    public String getCreatorPackage() { return null; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}
}
