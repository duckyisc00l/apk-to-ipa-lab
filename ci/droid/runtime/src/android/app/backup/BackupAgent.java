package android.app.backup;

import android.os.ParcelFileDescriptor;
import java.io.IOException;

/** An app's backup agent. iPhone backs the data folder up itself, so these are never called. */
public abstract class BackupAgent extends android.content.ContextWrapper {
    public static final int TYPE_FILE = 1, TYPE_DIRECTORY = 2, FLAG_CLIENT_SIDE_ENCRYPTION_ENABLED = 1, FLAG_DEVICE_TO_DEVICE_TRANSFER = 2;
    public BackupAgent() { super(null); }
    public void onCreate() {}
    public void onDestroy() {}
    public abstract void onBackup(ParcelFileDescriptor old, BackupDataOutput data, ParcelFileDescriptor state) throws IOException;
    public abstract void onRestore(BackupDataInput data, int version, ParcelFileDescriptor state) throws IOException;
    public void onRestore(BackupDataInput data, long version, ParcelFileDescriptor state) throws IOException { onRestore(data, (int) version, state); }
    public void onFullBackup(FullBackupDataOutput data) throws IOException {}
    public void onQuotaExceeded(long size, long quota) {}
    public void onRestoreFinished() {}
    public final void fullBackupFile(java.io.File f, FullBackupDataOutput out) {}
}
