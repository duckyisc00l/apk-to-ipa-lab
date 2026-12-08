package android.os.storage;

import android.os.Environment;
import java.io.File;
import java.util.*;

/** Storage on iPhone: one primary volume (the app's sandbox); no OBBs to mount, no encryption to report, space from the file system. */
public class StorageManager {
    public static final String ACTION_MANAGE_STORAGE = "android.os.storage.action.MANAGE_STORAGE";
    public static final String EXTRA_REQUESTED_BYTES = "android.os.storage.extra.REQUESTED_BYTES";
    public static final String EXTRA_UUID = "android.os.storage.extra.UUID";
    public static final UUID UUID_DEFAULT = UUID.fromString("41217664-9172-527a-b3d5-edabb50a7d69");
    private StorageVolume primary;
    public StorageVolume getPrimaryStorageVolume() { if (primary == null) primary = new StorageVolume(Environment.getExternalStorageDirectory()); return primary; }
    public List<StorageVolume> getStorageVolumes() { return Collections.singletonList(getPrimaryStorageVolume()); }
    public List<StorageVolume> getRecentStorageVolumes() { return getStorageVolumes(); }
    public StorageVolume getStorageVolume(File file) { return file == null ? null : getPrimaryStorageVolume(); }
    public StorageVolume getStorageVolume(android.net.Uri uri) { return getPrimaryStorageVolume(); }
    public UUID getUuidForPath(File path) { return UUID_DEFAULT; }
    public long getAllocatableBytes(UUID uuid) { return Environment.getExternalStorageDirectory().getUsableSpace(); }
    public void allocateBytes(UUID uuid, long bytes) {}
    public void allocateBytes(java.io.FileDescriptor fd, long bytes) {}
    public long getCacheQuotaBytes(UUID uuid) { return 256L << 20; }
    public long getCacheSizeBytes(UUID uuid) { return 0; }
    public boolean isEncrypted(File file) { return true; }
    public boolean isCacheBehaviorGroup(File path) { return false; }
    public boolean isCacheBehaviorTombstone(File path) { return false; }
    public void setCacheBehaviorGroup(File path, boolean group) {}
    public void setCacheBehaviorTombstone(File path, boolean tombstone) {}
    public boolean isObbMounted(String rawPath) { return false; }
    public String getMountedObbPath(String rawPath) { return null; }
    public boolean mountObb(String rawPath, String key, OnObbStateChangeListener listener) { return false; }
    public boolean unmountObb(String rawPath, boolean force, OnObbStateChangeListener listener) { return false; }
    public void registerStorageVolumeCallback(java.util.concurrent.Executor e, StorageVolumeCallback cb) {}
    public void unregisterStorageVolumeCallback(StorageVolumeCallback cb) {}
    public static class StorageVolumeCallback { public void onStateChanged(StorageVolume volume) {} }
    public static abstract class OnObbStateChangeListener {
        public static final int MOUNTED = 1, UNMOUNTED = 2, ERROR_INTERNAL = 20, ERROR_COULD_NOT_MOUNT = 21, ERROR_COULD_NOT_UNMOUNT = 22, ERROR_NOT_MOUNTED = 23, ERROR_ALREADY_MOUNTED = 24, ERROR_PERMISSION_DENIED = 25;
        public void onObbStateChange(String path, int state) {}
    }
}
