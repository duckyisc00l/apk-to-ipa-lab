package android.app.usage;

import java.io.IOException;
import java.util.UUID;

/** Disk totals from the iPhone's file system. */
public class StorageStatsManager {
    static java.io.File data() { return android.os.Environment.getDataDirectory(); }
    public long getTotalBytes(UUID uuid) throws IOException { return data().getTotalSpace(); }
    public long getFreeBytes(UUID uuid) throws IOException { return data().getUsableSpace(); }
    public boolean isQuotaSupported(UUID uuid) { return false; }
    public boolean isReservedSupported(UUID uuid) { return false; }
}
