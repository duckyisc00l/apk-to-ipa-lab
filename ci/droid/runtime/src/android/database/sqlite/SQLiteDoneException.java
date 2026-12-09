package android.database.sqlite;
public class SQLiteDoneException extends SQLiteException {
    public SQLiteDoneException() {}
    public SQLiteDoneException(String m) { super(m); }
    public SQLiteDoneException(String m, Throwable c) { super(m, c); }
}
