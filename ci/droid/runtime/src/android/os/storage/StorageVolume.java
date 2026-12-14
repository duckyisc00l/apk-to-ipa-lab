package android.os.storage;

import android.content.Context;
import android.content.Intent;
import java.io.File;

/** The one storage volume on iPhone: the app's own shared storage (the folders the Files app shows). */
public final class StorageVolume implements android.os.Parcelable {
    public static final String EXTRA_STORAGE_VOLUME = "android.os.storage.extra.STORAGE_VOLUME";
    private final File dir;
    // Android's own private fields, which file managers read by reflection (Amaze reads mPath)
    private final File mPath, mInternalPath;
    private final String mId = "emulated;0", mDescription = "Internal storage", mFsUuid = null, mUuid = null, mState = android.os.Environment.MEDIA_MOUNTED;
    private final boolean mPrimary = true, mRemovable = false, mEmulated = true, mAllowMassStorage = false, mExternallyManaged = false;
    private final long mMaxFileSize = 0;
    StorageVolume(File dir) { this.dir = dir; mPath = dir; mInternalPath = dir; }
    public String getInternalPath() { return mInternalPath.getPath(); }
    public String getId() { return mId; }
    public String getFsUuid() { return mFsUuid; }
    public String getUserLabel() { return mDescription; }
    public boolean allowMassStorage() { return mAllowMassStorage; }
    public long getMaxFileSize() { return mMaxFileSize; }
    public boolean isExternallyManaged() { return mExternallyManaged; }
    public File getDirectory() { return dir; }
    public String getDescription(Context c) { return "Internal storage"; }
    public boolean isPrimary() { return true; }
    public boolean isRemovable() { return false; }
    public boolean isEmulated() { return true; }
    public android.os.UserHandle getOwner() { return android.os.Process.myUserHandle(); }
    public java.util.UUID getStorageUuid() { return StorageManager.UUID_DEFAULT; }
    public String getUuid() { return null; }
    public String getMediaStoreVolumeName() { return android.provider.MediaStore.VOLUME_EXTERNAL_PRIMARY; }
    public String getState() { return android.os.Environment.MEDIA_MOUNTED; }
    public Intent createAccessIntent(String directoryName) { return null; }
    public Intent createOpenDocumentTreeIntent() { return new Intent("android.intent.action.OPEN_DOCUMENT_TREE"); }
    public String getPath() { return dir.getPath(); }
    public File getPathFile() { return dir; }
    @Override public boolean equals(Object o) { return o instanceof StorageVolume && ((StorageVolume) o).dir.equals(dir); }
    @Override public int hashCode() { return dir.hashCode(); }
    @Override public String toString() { return "StorageVolume: Internal storage"; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int flags) { p.writeString(dir.getPath()); }
    public static final android.os.Parcelable.Creator<StorageVolume> CREATOR = new android.os.Parcelable.Creator<StorageVolume>() {
        public StorageVolume createFromParcel(android.os.Parcel p) { return new StorageVolume(new File(p.readString())); }
        public StorageVolume[] newArray(int n) { return new StorageVolume[n]; }
    };
}
