package android.view.inputmethod;

/** A picture or GIF a keyboard hands an app (InputConnection.commitContent): where it is and what kind it is. */
public final class InputContentInfo implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<InputContentInfo> CREATOR = new android.os.Parcel.lab$Ref<InputContentInfo>(InputContentInfo.class);
    private final android.net.Uri mUri, mLink; private final android.content.ClipDescription mDesc;
    public InputContentInfo(android.net.Uri contentUri, android.content.ClipDescription description) { this(contentUri, description, null); }
    public InputContentInfo(android.net.Uri contentUri, android.content.ClipDescription description, android.net.Uri linkUri) {
        if (contentUri == null || description == null) throw new NullPointerException();
        mUri = contentUri; mDesc = description; mLink = linkUri;
    }
    public android.net.Uri getContentUri() { return mUri; }
    public android.content.ClipDescription getDescription() { return mDesc; }
    public android.net.Uri getLinkUri() { return mLink; }
    /** on Android this grants the app a temporary read of the keyboard's file; here the app may read it already */
    public void requestPermission() {}
    public void releasePermission() {}
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.writeValue(this); }
}
