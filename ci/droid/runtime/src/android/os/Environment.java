package android.os;

import java.io.File;
import lab.droid.Droid;

/** "External storage" is a folder inside the app's own data (shown in the Files app). */
public class Environment {
    public static final String MEDIA_MOUNTED = "mounted", MEDIA_MOUNTED_READ_ONLY = "mounted_ro", MEDIA_REMOVED = "removed", MEDIA_UNMOUNTED = "unmounted", MEDIA_SHARED = "shared", MEDIA_UNKNOWN = "unknown";
    public static String DIRECTORY_MUSIC = "Music", DIRECTORY_PODCASTS = "Podcasts", DIRECTORY_RINGTONES = "Ringtones", DIRECTORY_ALARMS = "Alarms", DIRECTORY_NOTIFICATIONS = "Notifications",
            DIRECTORY_PICTURES = "Pictures", DIRECTORY_MOVIES = "Movies", DIRECTORY_DOWNLOADS = "Download", DIRECTORY_DCIM = "DCIM", DIRECTORY_DOCUMENTS = "Documents",
            DIRECTORY_SCREENSHOTS = "Screenshots", DIRECTORY_AUDIOBOOKS = "Audiobooks", DIRECTORY_RECORDINGS = "Recordings";
    private static File d(String n) { File f = new File(Droid.be.dataDir(), n); f.mkdirs(); return f; }
    public static File getExternalStorageDirectory() { return d("external"); }
    public static File getExternalStoragePublicDirectory(String type) { return d("external/" + type); }
    public static File getDataDirectory() { return Droid.be.dataDir(); }
    public static File getRootDirectory() { return Droid.be.bundleDir(); }
    public static File getDownloadCacheDirectory() { return d("cache"); }
    public static File getStorageDirectory() { return d("external"); }
    public static String getExternalStorageState() { return MEDIA_MOUNTED; }
    public static String getExternalStorageState(File path) { return MEDIA_MOUNTED; }
    public static boolean isExternalStorageEmulated() { return true; }
    public static boolean isExternalStorageEmulated(File path) { return true; }
    public static boolean isExternalStorageRemovable() { return false; }
    public static boolean isExternalStorageRemovable(File path) { return false; }
    public static boolean isExternalStorageManager() { return true; }
    public static boolean isExternalStorageLegacy() { return false; }
}
