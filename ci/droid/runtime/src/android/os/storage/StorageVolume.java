package android.os.storage;

import java.io.File;

/** The one storage volume an iPhone app has: its own sandbox, shown as Android's primary, emulated, built-in volume. */
public final class StorageVolume implements android.os.Parcelable {
    final File dir;
    // Android's own private fields, which file managers read by reflection
    private final File mPath, mInternalPath;
    private final String mId = "emulated;0", mDescription = "Internal storage", mFsUuid = null, mUuid = null, mState = android.os.Environment.MEDIA_MOUNTED;
    private final boolean mPrimary = true, mRemovable = false, mEmulated = true, mAllowMassStorage = false, mExternallyManaged = false;
    private final long mMaxFileSize = 0;
    StorageVolume(File dir) { this.dir = dir; mPath = dir; mInternalPath = dir; }
    public File getPathFile() { return mPath; }
    public String getInternalPath() { return mInternalPath.getPath(); }
    public String getId() { return mId; }
    public String getFsUuid() { return mFsUuid; }
    public String getUserLabel() { return mDescription; }
    public boolean allowMassStorage() { return mAllowMassStorage; }
    public long getMaxFileSize() { return mMaxFileSize; }
    public boolean isExternallyManaged() { return mExternallyManaged; }
    public android.os.UserHandle getOwner() { return android.os.Process.myUserHandle(); }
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
