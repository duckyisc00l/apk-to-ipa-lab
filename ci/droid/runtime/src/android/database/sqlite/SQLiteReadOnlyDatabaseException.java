package android.database.sqlite;
public class SQLiteReadOnlyDatabaseException extends SQLiteException {
    public SQLiteReadOnlyDatabaseException() {}
    public SQLiteReadOnlyDatabaseException(String m) { super(m); }
    public SQLiteReadOnlyDatabaseException(String m, Throwable c) { super(m, c); }
}
