package android.view.inputmethod;

/** What a keyboard asks an editor for when it wants a copy of the text (see InputConnection.getExtractedText). */
public class ExtractedTextRequest implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<ExtractedTextRequest> CREATOR = new android.os.Parcel.lab$Ref<ExtractedTextRequest>(ExtractedTextRequest.class);
    public int token, flags, hintMaxLines, hintMaxChars;
    public ExtractedTextRequest() {}
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.writeValue(this); }
}
