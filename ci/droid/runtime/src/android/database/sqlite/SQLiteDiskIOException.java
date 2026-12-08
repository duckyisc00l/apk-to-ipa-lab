package android.database.sqlite;
public class SQLiteDiskIOException extends SQLiteException {
    public SQLiteDiskIOException() {}
    public SQLiteDiskIOException(String m) { super(m); }
    public SQLiteDiskIOException(String m, Throwable c) { super(m, c); }
}
