package android.database.sqlite;
public class SQLiteFullException extends SQLiteException {
    public SQLiteFullException() {}
    public SQLiteFullException(String m) { super(m); }
    public SQLiteFullException(String m, Throwable c) { super(m, c); }
}
