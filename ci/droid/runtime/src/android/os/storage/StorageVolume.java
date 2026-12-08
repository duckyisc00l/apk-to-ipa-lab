package android.os.storage;

import java.io.File;

/** The one storage volume an iPhone app has: its own sandbox, shown as Android's primary, emulated, built-in volume. */
public final class StorageVolume implements android.os.Parcelable {
    final File dir;
    StorageVolume(File dir) { this.dir = dir; }
    public File getDirectory() { return dir; }
    public String getPath() { return dir.getPath(); }
    public String getUuid() { return null; }
    public String getMediaStoreVolumeName() { return "external_primary"; }
    public String getDescription(android.content.Context c) { return "Internal storage"; }
    public boolean isPrimary() { return true; }
    public boolean isRemovable() { return false; }
    public boolean isEmulated() { return true; }
    public String getState() { return android.os.Environment.MEDIA_MOUNTED; }
    public android.content.Intent createAccessIntent(String directoryName) { return null; }
    public android.content.Intent createOpenDocumentTreeIntent() { return new android.content.Intent("android.intent.action.OPEN_DOCUMENT_TREE"); }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}
    public boolean equals(Object o) { return o instanceof StorageVolume && ((StorageVolume) o).dir.equals(dir); }
    public int hashCode() { return dir.hashCode(); }
    public String toString() { return "StorageVolume: Internal storage"; }
}
