package android.app.backup;
import android.content.Context;
import android.os.ParcelFileDescriptor;
public class SharedPreferencesBackupHelper implements BackupHelper {
    public SharedPreferencesBackupHelper(Context c, String... prefGroups) {}
    public void performBackup(ParcelFileDescriptor old, BackupDataOutput data, ParcelFileDescriptor state) {}
    public void restoreEntity(BackupDataInputStream data) {}
    public void writeNewStateDescription(ParcelFileDescriptor state) {}
}
