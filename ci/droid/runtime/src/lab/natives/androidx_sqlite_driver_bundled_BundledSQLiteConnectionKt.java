package lab.natives;

import lab.droid.Sql;

/** androidx.sqlite.driver.bundled.BundledSQLiteConnectionKt's natives */
public final class androidx_sqlite_driver_bundled_BundledSQLiteConnectionKt {
    private androidx_sqlite_driver_bundled_BundledSQLiteConnectionKt() {}
    public static long nativePrepare(long db, String sql) {
        try {
            long st = SqliteBridge.sql().prepare(db, android.database.sqlite.SQLiteDatabase.lab$collations(sql));
            SqliteBridge.stmtDb.put(st, db); SqliteBridge.stmtSql.put(st, sql.trim());
            return st;
        } catch (Sql.SqlError e) { throw SqliteBridge.err(e); }
    }
    public static boolean nativeInTransaction(long db) { int[] d = SqliteBridge.txDepth.get(db); return d != null && d[0] > 0; }
    public static void nativeClose(long db) { SqliteBridge.txDepth.remove(db); SqliteBridge.sql().close(db); }
    public static void nativeLoadExtension(long db, String file, String entry) {
        throw new android.database.SQLException("Error code: 1, message: SQLite extensions can't be loaded on iPhone (" + file + ")");
    }
}
