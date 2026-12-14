package android.app.backup;

import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.util.*;

public class BackupAgentHelper extends BackupAgent {
    final Map<String, BackupHelper> mHelpers = new LinkedHashMap<String, BackupHelper>();
    public void addHelper(String key, BackupHelper h) { mHelpers.put(key, h); }
    public void onBackup(ParcelFileDescriptor old, BackupDataOutput data, ParcelFileDescriptor state) throws IOException {}
    public void onRestore(BackupDataInput data, int version, ParcelFileDescriptor state) throws IOException {}
}
