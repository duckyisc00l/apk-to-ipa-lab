package android.database.sqlite;
public class SQLiteDatabaseCorruptException extends SQLiteException {
    public SQLiteDatabaseCorruptException() {}
    public SQLiteDatabaseCorruptException(String m) { super(m); }
    public SQLiteDatabaseCorruptException(String m, Throwable c) { super(m, c); }
}
