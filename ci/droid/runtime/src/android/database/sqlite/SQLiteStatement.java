package android.database.sqlite;

public final class SQLiteStatement extends SQLiteProgram {
    SQLiteStatement(SQLiteDatabase db, String sql, Object[] bindArgs) { super(db, sql, bindArgs); }
    public void execute() { mDatabase.run(mSql, mBindArgs, 0); }
    public int executeUpdateDelete() { return (int) mDatabase.run(mSql, mBindArgs, 1); }
    public long executeInsert() { return mDatabase.run(mSql, mBindArgs, 2); }
    public long simpleQueryForLong() { Object v = mDatabase.first(mSql, mBindArgs); if (v == null && !mDatabase.lastHadRow) throw new SQLiteDoneException(); return v == null ? 0 : v instanceof Number ? ((Number) v).longValue() : (long) Double.parseDouble(v.toString()); }
    public String simpleQueryForString() { Object v = mDatabase.first(mSql, mBindArgs); if (v == null && !mDatabase.lastHadRow) throw new SQLiteDoneException(); return v == null ? null : v instanceof byte[] ? new String((byte[]) v) : v.toString(); }
    public android.os.ParcelFileDescriptor simpleQueryForBlobFileDescriptor() { lab.droid.Droid.missing("SQLiteStatement.simpleQueryForBlobFileDescriptor"); return null; }
    @Override public String toString() { return "SQLiteProgram: " + mSql; }
}
