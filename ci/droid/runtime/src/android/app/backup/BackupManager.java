package android.app.backup;

import android.content.Context;

/** iPhone backs the app's data folder up to iCloud or the computer by itself, so asking for a backup has nothing to do. */
public class BackupManager {
    public static final int SUCCESS = 0, ERROR_BACKUP_NOT_ALLOWED = -2001, ERROR_PACKAGE_NOT_FOUND = -2002, ERROR_TRANSPORT_ABORTED = -1000;
    final Context mContext;
    public BackupManager(Context c) { mContext = c; }
    public void dataChanged() {}
    public static void dataChanged(String pkg) {}
    public int requestRestore(RestoreObserver o) { return ERROR_BACKUP_NOT_ALLOWED; }
    public android.os.UserHandle getUserForAncestralSerialNumber(long serial) { return null; }
}
