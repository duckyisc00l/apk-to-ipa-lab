package android.os.storage;

import java.io.File;
import java.io.IOException;
import java.util.*;

/** Storage on iPhone: one volume (the app's shared storage), space read from the file system. */
public class StorageManager {
    public static final String ACTION_CLEAR_APP_CACHE = "android.os.storage.action.CLEAR_APP_CACHE", ACTION_MANAGE_STORAGE = "android.os.storage.action.MANAGE_STORAGE",
        EXTRA_REQUESTED_BYTES = "android.os.storage.extra.REQUESTED_BYTES", EXTRA_UUID = "android.os.storage.extra.UUID";
    public static final UUID UUID_DEFAULT = UUID.fromString("41217664-9172-527a-b3d5-edabb50a7d69");
    static StorageVolume primary() { return new StorageVolume(android.os.Environment.getExternalStorageDirectory()); }
    public List<StorageVolume> getStorageVolumes() { return new ArrayList<StorageVolume>(Collections.singletonList(primary())); }
    public List<StorageVolume> getStorageVolumesIncludingSharedProfiles() { return getStorageVolumes(); }
    public List<StorageVolume> getRecentStorageVolumes() { return getStorageVolumes(); }
    public StorageVolume getPrimaryStorageVolume() { return primary(); }
    /** every path the app can reach is on the one volume */
    public StorageVolume getStorageVolume(File f) { return primary(); }
    public StorageVolume getStorageVolume(android.net.Uri uri) { return primary(); }
    public UUID getUuidForPath(File f) throws IOException { return UUID_DEFAULT; }
    public boolean isEncrypted(File f) { return true; }
    public boolean isAllocationSupported(java.io.FileDescriptor fd) { return false; }
    public long getAllocatableBytes(UUID uuid) throws IOException { return android.os.Environment.getDataDirectory().getUsableSpace(); }
    public void allocateBytes(UUID uuid, long bytes) throws IOException { if (bytes > getAllocatableBytes(uuid)) throw new IOException("Not enough space"); }
    public void allocateBytes(java.io.FileDescriptor fd, long bytes) throws IOException {}
    public long getCacheQuotaBytes(UUID uuid) throws IOException { return 256L * 1024 * 1024; }
    public long getCacheSizeBytes(UUID uuid) throws IOException { return size(new File(lab.droid.Droid.be.dataDir(), "cache")); }
    static long size(File f) { if (f.isFile()) return f.length(); long s = 0; File[] l = f.listFiles(); if (l != null) for (File c : l) s += size(c); return s; }
    public void setCacheBehaviorGroup(File f, boolean b) {}
    public boolean isCacheBehaviorGroup(File f) { return false; }
    public void setCacheBehaviorTombstone(File f, boolean b) {}
    public boolean isCacheBehaviorTombstone(File f) { return false; }
    public boolean isCheckpointSupported() { return false; }
    public boolean isObbMounted(String path) { return false; }
    public String getMountedObbPath(String path) { return null; }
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
