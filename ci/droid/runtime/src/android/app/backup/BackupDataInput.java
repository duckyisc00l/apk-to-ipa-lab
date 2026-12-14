package android.app.backup;
public class BackupDataInput {
    BackupDataInput() {}
    public boolean readNextHeader() throws java.io.IOException { return false; }
    public String getKey() { return null; }
    public int getDataSize() { return 0; }
    public int readEntityData(byte[] b, int off, int size) throws java.io.IOException { return 0; }
    public void skipEntityData() throws java.io.IOException {}
}
