package android.database.sqlite;
public class SQLiteMisuseException extends SQLiteException {
    public SQLiteMisuseException() {}
    public SQLiteMisuseException(String m) { super(m); }
    public SQLiteMisuseException(String m, Throwable c) { super(m, c); }
}
