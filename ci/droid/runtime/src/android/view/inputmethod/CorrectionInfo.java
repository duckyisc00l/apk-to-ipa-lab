package android.view.inputmethod;

/** An autocorrection the keyboard made (InputConnection.commitCorrection): where, what it was, what it became. */
public final class CorrectionInfo implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<CorrectionInfo> CREATOR = new android.os.Parcel.lab$Ref<CorrectionInfo>(CorrectionInfo.class);
    private final int mOffset; private final CharSequence mOld, mNew;
    public CorrectionInfo(int offset, CharSequence oldText, CharSequence newText) { mOffset = offset; mOld = oldText; mNew = newText; }
    public int getOffset() { return mOffset; }
    public CharSequence getOldText() { return mOld; }
    public CharSequence getNewText() { return mNew; }
    @Override public String toString() { return "CorrectionInfo{#" + mOffset + " \"" + mOld + "\" -> \"" + mNew + "\"}"; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.writeValue(this); }
}
