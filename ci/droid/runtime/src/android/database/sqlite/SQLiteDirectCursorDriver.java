package android.database.sqlite;
import android.database.Cursor;
public final class SQLiteDirectCursorDriver implements SQLiteCursorDriver {
    private final SQLiteDatabase mDatabase; private final String mEditTable, mSql; private SQLiteQuery mQuery;
    public SQLiteDirectCursorDriver(SQLiteDatabase db, String sql, String editTable, android.os.CancellationSignal cancel) { mDatabase = db; mEditTable = editTable; mSql = sql; }
    public Cursor query(SQLiteDatabase.CursorFactory factory, String[] args) {
        SQLiteQuery q = new SQLiteQuery(mDatabase, mSql, null);
        Cursor c;
        try {
            q.bindAllArgsAsStrings(args);
            c = factory == null ? new SQLiteCursor(this, mEditTable, q) : factory.newCursor(mDatabase, this, mEditTable, q);
        } catch (RuntimeException e) { q.close(); throw e; }
        mQuery = q; return c;
    }
    public void cursorClosed() {}
    public void setBindArguments(String[] args) { mQuery.bindAllArgsAsStrings(args); }
    public void cursorDeactivated() {}
    public void cursorRequeried(Cursor c) {}
    @Override public String toString() { return "SQLiteDirectCursorDriver: " + mSql; }
}
