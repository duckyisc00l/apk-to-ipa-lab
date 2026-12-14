package android.app.backup;
import android.os.ParcelFileDescriptor;
public interface BackupHelper {
    void performBackup(ParcelFileDescriptor old, BackupDataOutput data, ParcelFileDescriptor state);
    void restoreEntity(BackupDataInputStream data);
    void writeNewStateDescription(ParcelFileDescriptor state);
}
