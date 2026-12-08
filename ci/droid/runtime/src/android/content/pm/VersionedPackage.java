package android.content.pm;

public final class VersionedPackage implements android.os.Parcelable {
    private final String pkg; private final long version;
    public VersionedPackage(String pkg, int version) { this.pkg = pkg; this.version = version; }
    public VersionedPackage(String pkg, long version) { this.pkg = pkg; this.version = version; }
    public String getPackageName() { return pkg; }
    public int getVersionCode() { return (int) version; }
    public long getLongVersionCode() { return version; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int flags) {}
    public boolean equals(Object o) { return o instanceof VersionedPackage && ((VersionedPackage) o).version == version && String.valueOf(pkg).equals(((VersionedPackage) o).pkg); }
    public int hashCode() { return String.valueOf(pkg).hashCode() * 31 + (int) version; }
    public String toString() { return "VersionedPackage[" + pkg + "/" + version + "]"; }
}
