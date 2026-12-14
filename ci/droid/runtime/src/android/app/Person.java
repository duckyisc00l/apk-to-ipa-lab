package android.app;

import android.graphics.drawable.Icon;

/** Someone in a conversation (messaging notifications, conversation shortcuts). */
public final class Person implements android.os.Parcelable {
    CharSequence mName; Icon mIcon; String mUri, mKey; boolean mBot, mImportant;
    Person() {}
    public CharSequence getName() { return mName; }
    public Icon getIcon() { return mIcon; }
    public String getUri() { return mUri; }
    public String getKey() { return mKey; }
    public boolean isBot() { return mBot; }
    public boolean isImportant() { return mImportant; }
    public Builder toBuilder() { Builder b = new Builder(); b.p.mName = mName; b.p.mIcon = mIcon; b.p.mUri = mUri; b.p.mKey = mKey; b.p.mBot = mBot; b.p.mImportant = mImportant; return b; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}
    public static class Builder {
        final Person p = new Person();
        public Builder() {}
        public Builder setName(CharSequence n) { p.mName = n; return this; }
        public Builder setIcon(Icon i) { p.mIcon = i; return this; }
        public Builder setUri(String u) { p.mUri = u; return this; }
        public Builder setKey(String k) { p.mKey = k; return this; }
        public Builder setBot(boolean b) { p.mBot = b; return this; }
        public Builder setImportant(boolean b) { p.mImportant = b; return this; }
        public Person build() { Person r = new Person(); r.mName = p.mName; r.mIcon = p.mIcon; r.mUri = p.mUri; r.mKey = p.mKey; r.mBot = p.mBot; r.mImportant = p.mImportant; return r; }
    }
}
