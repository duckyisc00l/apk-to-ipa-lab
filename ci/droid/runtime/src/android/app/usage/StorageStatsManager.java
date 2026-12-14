package android.app.usage;

/** Sizes come from the app's own folders and the volume's free space, as on Android. */
public final class StorageStatsManager {
    public long getTotalBytes(java.util.UUID volume) { return lab.droid.Droid.app == null ? 0 : new java.io.File(lab.droid.Droid.app.getFilesDir(), ".").getTotalSpace(); }
    public long getFreeBytes(java.util.UUID volume) { return lab.droid.Droid.app == null ? 0 : new java.io.File(lab.droid.Droid.app.getFilesDir(), ".").getUsableSpace(); }
    public boolean isQuotaSupported(java.util.UUID volume) { return false; }
    public boolean isReservedSupported(java.util.UUID volume) { return false; }
    public StorageStats queryStatsForPackage(java.util.UUID volume, String pkg, android.os.UserHandle user) { return StorageStats.ofApp(); }
    public StorageStats queryStatsForUid(java.util.UUID volume, int uid) { return StorageStats.ofApp(); }
    public StorageStats queryStatsForUser(java.util.UUID volume, android.os.UserHandle user) { return StorageStats.ofApp(); }
    public ExternalStorageStats queryExternalStatsForUser(java.util.UUID volume, android.os.UserHandle user) { return new ExternalStorageStats(); }
}
