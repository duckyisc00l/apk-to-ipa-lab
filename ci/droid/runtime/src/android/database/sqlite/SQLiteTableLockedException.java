package android.database.sqlite;
public class SQLiteTableLockedException extends SQLiteException {
    public SQLiteTableLockedException() {}
    public SQLiteTableLockedException(String m) { super(m); }
    public SQLiteTableLockedException(String m, Throwable c) { super(m, c); }
}
