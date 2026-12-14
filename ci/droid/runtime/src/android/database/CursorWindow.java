package android.database;
/** Android's shared-memory row buffer; here only a placeholder type (cursors keep rows in memory). */
public class CursorWindow implements java.io.Closeable {
    public static final android.os.Parcelable.Creator<CursorWindow> CREATOR = new android.os.Parcel.lab$Ref<CursorWindow>(CursorWindow.class);
    /** Android's window size; apps enlarge it by reflection (LibreTorrent, other big-row databases). Nothing here limits rows by it */
    private static int sCursorWindowSize = 2 * 1024 * 1024;
    public CursorWindow(String name) {}
    public CursorWindow(String name, long windowSizeBytes) {}
    @Deprecated public CursorWindow(boolean localWindow) {}
    public int getNumRows() { return 0; }
    public int getStartPosition() { return 0; }
    public void setStartPosition(int pos) {}
    public void clear() {}
    public void close() {}
}
