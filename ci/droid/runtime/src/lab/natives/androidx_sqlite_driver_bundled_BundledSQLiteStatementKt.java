package lab.natives;

import lab.droid.Sql;

/** androidx.sqlite.driver.bundled.BundledSQLiteStatementKt's natives. Bind indexes count from 1, columns from 0, as in SQLite's C API. */
public final class androidx_sqlite_driver_bundled_BundledSQLiteStatementKt {
    private androidx_sqlite_driver_bundled_BundledSQLiteStatementKt() {}
    private static Sql q() { return SqliteBridge.sql(); }
    private static void bind(long st, int i, Object v) { try { q().bind(st, i, v); } catch (Sql.SqlError e) { throw SqliteBridge.err(e); } }
    public static void nativeBindBlob(long st, int i, byte[] v) { bind(st, i, v); }
    public static void nativeBindDouble(long st, int i, double v) { bind(st, i, v); }
    public static void nativeBindLong(long st, int i, long v) { bind(st, i, v); }
    public static void nativeBindNull(long st, int i) { bind(st, i, null); }
    public static void nativeBindText(long st, int i, String v) { bind(st, i, v); }
    public static void nativeClearBindings(long st) { q().clearBindings(st); }
    public static boolean nativeStep(long st) {
        try { int r = q().step(st); if (r == Sql.DONE) SqliteBridge.ran(st); return r == Sql.ROW; }
        catch (Sql.SqlError e) { throw SqliteBridge.err(e); }
    }
    public static void nativeReset(long st) { q().reset(st); }
    public static void nativeClose(long st) { SqliteBridge.stmtDb.remove(st); SqliteBridge.stmtSql.remove(st); q().finish(st); }
    public static int nativeGetColumnCount(long st) { return q().columnCount(st); }
    public static String nativeGetColumnName(long st, int c) { return q().columnName(st, c); }
    public static int nativeGetColumnType(long st, int c) { return q().columnType(st, c); }
    public static long nativeGetLong(long st, int c) { return q().columnLong(st, c); }
    public static double nativeGetDouble(long st, int c) { return q().columnDouble(st, c); }
    public static String nativeGetText(long st, int c) { return q().columnText(st, c); }
    public static byte[] nativeGetBlob(long st, int c) { return q().columnBlob(st, c); }
}
