package android.database.sqlite;
public class SQLiteConstraintException extends SQLiteException {
    public SQLiteConstraintException() {}
    public SQLiteConstraintException(String m) { super(m); }
    public SQLiteConstraintException(String m, Throwable c) { super(m, c); }
}
