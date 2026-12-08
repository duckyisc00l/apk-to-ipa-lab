package android.database;
/** Android's shared-memory row buffer; here only a placeholder type (cursors keep rows in memory). */
public class CursorWindow implements java.io.Closeable {
    public CursorWindow(String name) {}
    public CursorWindow(String name, long windowSizeBytes) {}
    @Deprecated public CursorWindow(boolean localWindow) {}
    public int getNumRows() { return 0; }
    public int getStartPosition() { return 0; }
    public void setStartPosition(int pos) {}
    public void clear() {}
    public void close() {}
}
