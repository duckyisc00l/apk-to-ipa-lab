package android.accounts;

public class Account implements android.os.Parcelable {
    public final String name, type;
    public Account(String name, String type) {
        if (name == null || name.length() == 0) throw new IllegalArgumentException("the name must not be empty: " + name);
        if (type == null || type.length() == 0) throw new IllegalArgumentException("the type must not be empty: " + type);
        this.name = name; this.type = type;
    }
    public Account(android.os.Parcel p) { this(p.readString(), p.readString()); }
    public boolean equals(Object o) { return o instanceof Account && name.equals(((Account) o).name) && type.equals(((Account) o).type); }
    public int hashCode() { return 31 * (527 + name.hashCode()) + type.hashCode(); }
    public String toString() { return "Account {name=" + name + ", type=" + type + "}"; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.writeString(name); p.writeString(type); }
    public static final Creator<Account> CREATOR = new Creator<Account>() {
        public Account createFromParcel(android.os.Parcel p) { return new Account(p); }
        public Account[] newArray(int n) { return new Account[n]; }
    };
}
