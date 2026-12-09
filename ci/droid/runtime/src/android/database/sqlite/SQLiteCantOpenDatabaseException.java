package android.database.sqlite;
public class SQLiteCantOpenDatabaseException extends SQLiteException {
    public SQLiteCantOpenDatabaseException() {}
    public SQLiteCantOpenDatabaseException(String m) { super(m); }
    public SQLiteCantOpenDatabaseException(String m, Throwable c) { super(m, c); }
}
