package android.app.backup;
public class BackupDataOutput {
    BackupDataOutput() {}
    public long getQuota() { return 0; }
    public int getTransportFlags() { return 0; }
    public int writeEntityHeader(String key, int size) throws java.io.IOException { return 0; }
    public int writeEntityData(byte[] data, int size) throws java.io.IOException { return 0; }
}
