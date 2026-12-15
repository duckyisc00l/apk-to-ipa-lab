package android.view.inputmethod;

/** Text around the cursor, with the selection in it and where it starts in the whole text (Android 12). */
public final class SurroundingText implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<SurroundingText> CREATOR = new android.os.Parcel.lab$Ref<SurroundingText>(SurroundingText.class);
    private final CharSequence mText; private final int mStart, mEnd, mOffset;
    public SurroundingText(CharSequence text, int selectionStart, int selectionEnd, int offset) { mText = text; mStart = selectionStart; mEnd = selectionEnd; mOffset = offset; }
    public CharSequence getText() { return mText; }
    public int getSelectionStart() { return mStart; }
    public int getSelectionEnd() { return mEnd; }
    public int getOffset() { return mOffset; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.writeValue(this); }
}
