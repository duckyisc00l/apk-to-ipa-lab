package android.app.backup;
import android.content.Context;
import android.os.ParcelFileDescriptor;
public class FileBackupHelper implements BackupHelper {
    public FileBackupHelper(Context c, String... files) {}
    public void performBackup(ParcelFileDescriptor old, BackupDataOutput data, ParcelFileDescriptor state) {}
    public void restoreEntity(BackupDataInputStream data) {}
    public void writeNewStateDescription(ParcelFileDescriptor state) {}
}
