package lab.droid.ios;

import java.nio.charset.Charset;
import lab.droid.Sql;
import org.robovm.rt.bro.Bro;
import org.robovm.rt.bro.Struct;
import org.robovm.rt.bro.annotation.Bridge;
import org.robovm.rt.bro.annotation.Library;
import org.robovm.rt.bro.annotation.Pointer;
import org.robovm.rt.bro.ptr.BytePtr;
import org.robovm.rt.bro.ptr.LongPtr;

/** SQLite on iPhone: the system's libsqlite3, called directly. */
@Library("sqlite3")
final class NativeSql implements Sql {
    static { Bro.bind(NativeSql.class); }
    private static final Charset UTF8 = Charset.forName("UTF-8");
    private static final long TRANSIENT = -1;   // SQLITE_TRANSIENT: SQLite copies the value

    @Bridge private static native int sqlite3_open_v2(BytePtr filename, LongPtr db, int flags, BytePtr vfs);
    @Bridge private static native int sqlite3_close_v2(@Pointer long db);
    @Bridge private static native BytePtr sqlite3_errmsg(@Pointer long db);
    @Bridge private static native int sqlite3_extended_errcode(@Pointer long db);
    @Bridge private static native int sqlite3_busy_timeout(@Pointer long db, int ms);
    @Bridge private static native int sqlite3_prepare_v2(@Pointer long db, BytePtr sql, int nByte, LongPtr stmt, LongPtr tail);
    @Bridge private static native @Pointer long sqlite3_db_handle(@Pointer long stmt);
    @Bridge private static native int sqlite3_bind_null(@Pointer long st, int i);
    @Bridge private static native int sqlite3_bind_int64(@Pointer long st, int i, long v);
    @Bridge private static native int sqlite3_bind_double(@Pointer long st, int i, double v);
    @Bridge private static native int sqlite3_bind_text(@Pointer long st, int i, BytePtr v, int n, @Pointer long destructor);
    @Bridge private static native int sqlite3_bind_blob(@Pointer long st, int i, BytePtr v, int n, @Pointer long destructor);
    @Bridge private static native int sqlite3_bind_parameter_count(@Pointer long st);
    @Bridge private static native int sqlite3_clear_bindings(@Pointer long st);
    @Bridge private static native int sqlite3_step(@Pointer long st);
    @Bridge private static native int sqlite3_reset(@Pointer long st);
    @Bridge private static native int sqlite3_finalize(@Pointer long st);
    @Bridge private static native int sqlite3_column_count(@Pointer long st);
    @Bridge private static native BytePtr sqlite3_column_name(@Pointer long st, int c);
    @Bridge private static native int sqlite3_column_type(@Pointer long st, int c);
    @Bridge private static native long sqlite3_column_int64(@Pointer long st, int c);
    @Bridge private static native double sqlite3_column_double(@Pointer long st, int c);
    @Bridge private static native BytePtr sqlite3_column_text(@Pointer long st, int c);
    @Bridge private static native BytePtr sqlite3_column_blob(@Pointer long st, int c);
    @Bridge private static native int sqlite3_column_bytes(@Pointer long st, int c);
    @Bridge private static native int sqlite3_changes(@Pointer long db);
    @Bridge private static native long sqlite3_last_insert_rowid(@Pointer long db);
    @Bridge private static native int sqlite3_stmt_readonly(@Pointer long st);

    private static final int OPEN_READONLY = 1, OPEN_READWRITE = 2, OPEN_CREATE = 4, OPEN_FULLMUTEX = 0x10000;

    private static BytePtr z(String s) { return BytePtr.toBytePtrZ(s, UTF8); }
    private static SqlError err(long db, int rc) {
        String m = db == 0 ? "SQLite error " + rc : sqlite3_errmsg(db).toStringZ(UTF8);
        return new SqlError(db == 0 ? rc : sqlite3_extended_errcode(db), m);
    }
    private static void check(long st, int rc) throws SqlError { if (rc != 0) throw err(sqlite3_db_handle(st), rc); }

    public long open(String path, boolean readOnly, boolean create) throws SqlError {
        LongPtr out = new LongPtr();
        int flags = (readOnly ? OPEN_READONLY : OPEN_READWRITE | (create ? OPEN_CREATE : 0)) | OPEN_FULLMUTEX;
        int rc = sqlite3_open_v2(z(path), out, flags, null);
        long db = out.get();
        if (rc != 0) { SqlError e = err(db, rc); if (db != 0) sqlite3_close_v2(db); throw e; }
        sqlite3_busy_timeout(db, 5000);
        return db;
    }
    public void close(long db) { sqlite3_close_v2(db); }
    public long prepare(long db, String sql) throws SqlError {
        LongPtr st = new LongPtr();
        int rc = sqlite3_prepare_v2(db, z(sql), -1, st, null);
        if (rc != 0) throw err(db, rc);
        if (st.get() == 0) throw new SqlError(21, "empty statement: " + sql);   // only whitespace or a comment
        return st.get();
    }
    public void bind(long st, int i, Object v) throws SqlError {
        if (v == null) check(st, sqlite3_bind_null(st, i));
        else if (v instanceof Long) check(st, sqlite3_bind_int64(st, i, (Long) v));
        else if (v instanceof Double) check(st, sqlite3_bind_double(st, i, (Double) v));
        else if (v instanceof byte[]) {
            byte[] b = (byte[]) v; BytePtr p = Struct.allocate(BytePtr.class, Math.max(1, b.length)); if (b.length > 0) p.set(b);
            check(st, sqlite3_bind_blob(st, i, p, b.length, TRANSIENT));
        } else {
            byte[] b = v.toString().getBytes(UTF8); BytePtr p = Struct.allocate(BytePtr.class, b.length + 1); if (b.length > 0) p.set(b);
            check(st, sqlite3_bind_text(st, i, p, b.length, TRANSIENT));
        }
    }
    public void clearBindings(long st) { sqlite3_clear_bindings(st); }
    public int bindCount(long st) { return sqlite3_bind_parameter_count(st); }
    public int step(long st) throws SqlError {
        int rc = sqlite3_step(st);
        if (rc == ROW || rc == DONE) return rc;
        throw err(sqlite3_db_handle(st), rc);
    }
    public void reset(long st) { sqlite3_reset(st); }
    public void finish(long st) { sqlite3_finalize(st); }
    public int columnCount(long st) { return sqlite3_column_count(st); }
    public String columnName(long st, int c) { BytePtr p = sqlite3_column_name(st, c); return p == null ? "" : p.toStringZ(UTF8); }
    public int columnType(long st, int c) { return sqlite3_column_type(st, c); }
    public long columnLong(long st, int c) { return sqlite3_column_int64(st, c); }
    public double columnDouble(long st, int c) { return sqlite3_column_double(st, c); }
    public String columnText(long st, int c) {
        BytePtr p = sqlite3_column_text(st, c); if (p == null) return null;
        int n = sqlite3_column_bytes(st, c);
        return new String(p.toByteArray(n), UTF8);
    }
    public byte[] columnBlob(long st, int c) {
        BytePtr p = sqlite3_column_blob(st, c); int n = sqlite3_column_bytes(st, c);
        return p == null || n == 0 ? new byte[0] : p.toByteArray(n);
    }
    public int changes(long db) { return sqlite3_changes(db); }
    public long lastInsertRowid(long db) { return sqlite3_last_insert_rowid(db); }
    public boolean readOnly(long st) { return sqlite3_stmt_readonly(st) != 0; }
}
