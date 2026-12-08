package android.database.sqlite;
public class SQLiteAbortException extends SQLiteException {
    public SQLiteAbortException() {}
    public SQLiteAbortException(String m) { super(m); }
    public SQLiteAbortException(String m, Throwable c) { super(m, c); }
}
