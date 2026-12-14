package android.database.sqlite;
public final class SQLiteQuery extends SQLiteProgram {
    SQLiteQuery(SQLiteDatabase db, String sql, Object[] bindArgs) { super(db, sql, bindArgs); }
    @Override public String toString() { return "SQLiteQuery: " + mSql; }
}
