package android.database.sqlite;
public class SQLiteBlobTooBigException extends SQLiteException {
    public SQLiteBlobTooBigException() {}
    public SQLiteBlobTooBigException(String m) { super(m); }
    public SQLiteBlobTooBigException(String m, Throwable c) { super(m, c); }
}
