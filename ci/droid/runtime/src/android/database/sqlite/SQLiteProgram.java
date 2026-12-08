package android.database.sqlite;

import lab.droid.Droid;
import lab.droid.Sql;

/** A compiled statement and its bound values (bindings are kept here and applied on each run). */
public abstract class SQLiteProgram extends SQLiteClosable {
    final SQLiteDatabase mDatabase; final String mSql; final Object[] mBindArgs; final boolean mReadOnly; final String[] mColumnNames;
    SQLiteProgram(SQLiteDatabase db, String sql, Object[] bindArgs) {
        mDatabase = db; mSql = sql.trim();
        synchronized (db.lock) {
            long st = db.prepare(mSql);
            try {
                Sql s = Droid.be.sql();
                int n = s.bindCount(st); mReadOnly = s.readOnly(st);
                int cc = s.columnCount(st); mColumnNames = new String[cc];
                for (int i = 0; i < cc; i++) mColumnNames[i] = s.columnName(st, i);
                if (bindArgs != null && bindArgs.length > n) throw new IllegalArgumentException("Too many bind arguments.  " + bindArgs.length + " arguments were provided but the statement needs " + n + " arguments.");
                mBindArgs = n == 0 ? new Object[0] : new Object[n];
                if (bindArgs != null) for (int i = 0; i < bindArgs.length; i++) mBindArgs[i] = SQLiteDatabase.sqlValue(bindArgs[i]);
            } finally { Droid.be.sql().finish(st); }
        }
    }
    public final SQLiteDatabase getDatabase() { return mDatabase; }
    final String getSql() { return mSql; }
    final Object[] getBindArgs() { return mBindArgs; }
    final String[] getColumnNames() { return mColumnNames; }
    @Deprecated public final int getUniqueId() { return -1; }
    private void bind(int index, Object v) {
        if (index < 1 || index > mBindArgs.length) throw new IllegalArgumentException("Cannot bind argument at index " + index + " because the index is out of range.  The statement has " + mBindArgs.length + " parameters.");
        mBindArgs[index - 1] = v;
    }
    public void bindNull(int index) { bind(index, null); }
    public void bindLong(int index, long v) { bind(index, v); }
    public void bindDouble(int index, double v) { bind(index, v); }
    public void bindString(int index, String v) { if (v == null) throw new IllegalArgumentException("the bind value at index " + index + " is null"); bind(index, v); }
    public void bindBlob(int index, byte[] v) { if (v == null) throw new IllegalArgumentException("the bind value at index " + index + " is null"); bind(index, v); }
    public void clearBindings() { java.util.Arrays.fill(mBindArgs, null); }
    public void bindAllArgsAsStrings(String[] args) { if (args != null) for (int i = args.length; i != 0; i--) bindString(i, args[i - 1]); }
    @Override protected void onAllReferencesReleased() { clearBindings(); }
}
