package android.view.inputmethod;

/** Extra facts a keyboard sends with text it commits (Android 13): suggestion hints and an extras bundle. */
public final class TextAttribute implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<TextAttribute> CREATOR = new android.os.Parcel.lab$Ref<TextAttribute>(TextAttribute.class);
    private final java.util.List<String> mHints; private final android.os.PersistableBundle mExtras;
    private TextAttribute(Builder b) { mHints = b.hints; mExtras = b.extras; }
    public java.util.List<String> getTextConversionSuggestions() { return mHints; }
    public android.os.PersistableBundle getExtras() { return mExtras; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.writeValue(this); }
    public static final class Builder {
        java.util.List<String> hints = new java.util.ArrayList<String>(); android.os.PersistableBundle extras = new android.os.PersistableBundle();
        public Builder setTextConversionSuggestions(java.util.List<String> s) { hints = new java.util.ArrayList<String>(s); return this; }
        public Builder setExtras(android.os.PersistableBundle e) { extras = e; return this; }
        public TextAttribute build() { return new TextAttribute(this); }
    }
}
