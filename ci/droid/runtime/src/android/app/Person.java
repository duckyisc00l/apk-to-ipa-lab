package android.app;

import android.graphics.drawable.Icon;
import android.os.Parcel;
import android.os.Parcelable;

/** Someone a notification is about (MessagingStyle senders, CallStyle callers, shortcuts). */
public final class Person implements Parcelable {
    private final CharSequence mName; private final Icon mIcon; private final String mUri, mKey; private final boolean mBot, mImportant;
    Person(Builder b) { mName = b.mName; mIcon = b.mIcon; mUri = b.mUri; mKey = b.mKey; mBot = b.mBot; mImportant = b.mImportant; }
    public CharSequence getName() { return mName; }
    public Icon getIcon() { return mIcon; }
    public String getUri() { return mUri; }
    public String getKey() { return mKey; }
    public boolean isBot() { return mBot; }
    public boolean isImportant() { return mImportant; }
    public Builder toBuilder() { return new Builder(this); }
    public boolean equals(Object o) {
        if (!(o instanceof Person)) return false; Person p = (Person) o;
        return eq(mName == null ? null : mName.toString(), p.mName == null ? null : p.mName.toString()) && eq(mUri, p.mUri) && eq(mKey, p.mKey) && mBot == p.mBot && mImportant == p.mImportant;
    }
    private static boolean eq(Object a, Object b) { return a == null ? b == null : a.equals(b); }
    public int hashCode() { return (mKey != null ? mKey : mName != null ? mName.toString() : "").hashCode(); }
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel p, int f) {}
    public static final Parcelable.Creator<Person> CREATOR = new Parcelable.Creator<Person>() {
        public Person createFromParcel(Parcel p) { return new Builder().build(); }
        public Person[] newArray(int n) { return new Person[n]; }
    };
    public static class Builder {
        CharSequence mName; Icon mIcon; String mUri, mKey; boolean mBot, mImportant;
        public Builder() {}
        Builder(Person p) { mName = p.mName; mIcon = p.mIcon; mUri = p.mUri; mKey = p.mKey; mBot = p.mBot; mImportant = p.mImportant; }
        public Builder setName(CharSequence n) { mName = n; return this; }
        public Builder setIcon(Icon i) { mIcon = i; return this; }
        public Builder setUri(String u) { mUri = u; return this; }
        public Builder setKey(String k) { mKey = k; return this; }
        public Builder setBot(boolean b) { mBot = b; return this; }
        public Builder setImportant(boolean i) { mImportant = i; return this; }
        public Person build() { return new Person(this); }
    }
}
