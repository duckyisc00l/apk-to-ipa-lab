package android.database.sqlite;
public class SQLiteOutOfMemoryException extends SQLiteException {
    public SQLiteOutOfMemoryException() {}
    public SQLiteOutOfMemoryException(String m) { super(m); }
    public SQLiteOutOfMemoryException(String m, Throwable c) { super(m, c); }
}
