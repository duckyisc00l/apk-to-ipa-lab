package android.database.sqlite;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseErrorHandler;
import android.database.DefaultDatabaseErrorHandler;
import android.os.CancellationSignal;
import android.util.Pair;
import java.io.File;
import java.util.*;
import lab.droid.Droid;
import lab.droid.Sql;

/** Android's SQLiteDatabase on the real SQLite engine (see {@link Sql}): one connection, calls serialised. */
public final class SQLiteDatabase extends SQLiteClosable {
    public static final int CONFLICT_NONE = 0, CONFLICT_ROLLBACK = 1, CONFLICT_ABORT = 2, CONFLICT_FAIL = 3, CONFLICT_IGNORE = 4, CONFLICT_REPLACE = 5;
    private static final String[] CONFLICT = { "", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE " };
    public static final int OPEN_READWRITE = 0, OPEN_READONLY = 1, NO_LOCALIZED_COLLATORS = 0x10, CREATE_IF_NECESSARY = 0x10000000,
        ENABLE_WRITE_AHEAD_LOGGING = 0x20000000, OPEN_NO_CREATE = 0;
    public static final int MAX_SQL_CACHE_SIZE = 100, SQLITE_MAX_LIKE_PATTERN_LENGTH = 50000;
    public static final String MEMORY_DB_PATH = ":memory:";
    public static final String JOURNAL_MODE_WAL = "WAL", JOURNAL_MODE_DELETE = "DELETE", SYNC_MODE_NORMAL = "NORMAL", SYNC_MODE_FULL = "FULL";

    public interface CursorFactory { Cursor newCursor(SQLiteDatabase db, SQLiteCursorDriver driver, String editTable, SQLiteQuery query); }

    final Object lock = new Object();
    private long mDb; private final String mPath; private final int mFlags; private final CursorFactory mFactory; private final DatabaseErrorHandler mErrorHandler;
    private boolean mWal;
    // transactions: Android nests them; the outermost commits only if every level was marked successful
    private int mTxDepth; private boolean mTxAllOk, mTxMarked;
    /** the thread whose transaction is open: as on Android, a transaction belongs to one thread and the others wait for it */
    private Thread mTxOwner;
    /** call holding lock: waits while another thread's transaction is open (at most 10 s, then goes on rather than freeze the app) */
    private void awaitTx() {
        Thread me = Thread.currentThread();
        if (mTxDepth == 0 || mTxOwner == me) return;
        long end = System.currentTimeMillis() + 10000;
        while (mTxDepth > 0 && mTxOwner != me) {
            long left = end - System.currentTimeMillis();
            if (left <= 0) { lab.droid.Droid.log("droid: database: waited 10 s for another thread's transaction; going on"); return; }
            try { lock.wait(left); } catch (InterruptedException e) { Thread.currentThread().interrupt(); return; }
        }
    }
    private final ArrayDeque<SQLiteTransactionListener> mTxListeners = new ArrayDeque<SQLiteTransactionListener>();
    boolean lastHadRow;

    private SQLiteDatabase(String path, int flags, CursorFactory f, DatabaseErrorHandler h) { mPath = path; mFlags = flags; mFactory = f; mErrorHandler = h != null ? h : new DefaultDatabaseErrorHandler(); }

    static Sql sql() { return Droid.be.sql(); }

    private void open() {
        boolean ro = (mFlags & OPEN_READONLY) != 0, create = (mFlags & CREATE_IF_NECESSARY) != 0;
        if (!MEMORY_DB_PATH.equals(mPath) && create) { File p = new File(mPath).getParentFile(); if (p != null) p.mkdirs(); }
        try { mDb = sql().open(mPath, ro, create); }
        catch (Sql.SqlError e) { throw new SQLiteCantOpenDatabaseException("Cannot open database '" + mPath + "': " + e.getMessage()); }
        if ((mFlags & ENABLE_WRITE_AHEAD_LOGGING) != 0) enableWriteAheadLogging();
    }

    public static SQLiteDatabase openDatabase(String path, CursorFactory factory, int flags) { return openDatabase(path, factory, flags, null); }
    public static SQLiteDatabase openDatabase(String path, CursorFactory factory, int flags, DatabaseErrorHandler h) { SQLiteDatabase d = new SQLiteDatabase(path, flags, factory, h); d.open(); return d; }
    public static SQLiteDatabase openDatabase(File path, OpenParams p) { return openDatabase(path.getPath(), p.mFactory, p.mFlags, p.mErrorHandler); }
    public static SQLiteDatabase openOrCreateDatabase(File file, CursorFactory factory) { return openOrCreateDatabase(file.getPath(), factory); }
    public static SQLiteDatabase openOrCreateDatabase(String path, CursorFactory factory) { return openDatabase(path, factory, CREATE_IF_NECESSARY, null); }
    public static SQLiteDatabase openOrCreateDatabase(String path, CursorFactory factory, DatabaseErrorHandler h) { return openDatabase(path, factory, CREATE_IF_NECESSARY, h); }
    public static SQLiteDatabase create(CursorFactory factory) { return openDatabase(MEMORY_DB_PATH, factory, CREATE_IF_NECESSARY); }
    public static SQLiteDatabase createInMemory(OpenParams p) { return openDatabase(MEMORY_DB_PATH, p.mFactory, CREATE_IF_NECESSARY, p.mErrorHandler); }
    public static boolean deleteDatabase(File file) {
        boolean d = file.delete();
        for (String s : new String[] { "-journal", "-shm", "-wal" }) d |= new File(file.getPath() + s).delete();
        return d;
    }
    public static int releaseMemory() { return 0; }

    // ---- the engine, serialised ----
    private static final java.util.regex.Pattern ANDROID_COLLATIONS = java.util.regex.Pattern.compile("(?i)\\bCOLLATE\\s+[\"'`\\[]?(UNICODE|LOCALIZED|PHONEBOOK)[\"'`\\]]?(?![A-Za-z0-9_])");
    /** Android's SQLite has the collations UNICODE and LOCALIZED (language-aware, case-blind); plain SQLite has neither,
     *  so they become SQLite's own case-blind NOCASE, which sorts the same way for everyday text */
    public static String lab$collations(String s) {
        if (s == null || s.length() < 8) return s;
        String u = s.toUpperCase(java.util.Locale.ROOT);
        if (u.indexOf("COLLATE") < 0) return s;
        return ANDROID_COLLATIONS.matcher(s).replaceAll("COLLATE NOCASE");
    }
    long prepare(String s) {
        synchronized (lock) {
            checkOpen();
            s = lab$collations(s);
            try { return sql().prepare(mDb, s); }
            catch (Sql.SqlError e) { throw error(e, s); }
        }
    }
    private void bindAll(long st, Object[] args) throws Sql.SqlError {
        Sql q = sql(); int n = q.bindCount(st);
        if (args != null) for (int i = 0; i < Math.min(n, args.length); i++) q.bind(st, i + 1, args[i]);
    }
    /** run a statement to the end. mode 0: nothing, 1: rows changed, 2: last insert id (-1 if nothing inserted) */
    long run(String s, Object[] args, int mode) {
        synchronized (lock) {
            awaitTx();
            long st = prepare(s); Sql q = sql();
            try {
                bindAll(st, args);
                int before = q.changes(mDb);
                while (q.step(st) == Sql.ROW) { /* PRAGMAs can return rows */ }
                if (mode == 1) return q.changes(mDb);
                if (mode == 2) return q.changes(mDb) > 0 ? q.lastInsertRowid(mDb) : -1;
                return 0;
            } catch (Sql.SqlError e) { throw error(e, s); }
            finally { q.finish(st); }
        }
    }
    ArrayList<Object[]> rows(String s, Object[] args, int columns) {
        synchronized (lock) {
            awaitTx();
            long st = prepare(s); Sql q = sql(); ArrayList<Object[]> out = new ArrayList<Object[]>();
            try {
                bindAll(st, args);
                int n = Math.max(columns, q.columnCount(st));
                while (q.step(st) == Sql.ROW) {
                    Object[] r = new Object[n];
                    for (int i = 0; i < n; i++) r[i] = value(q, st, i);
                    out.add(r);
                }
                return out;
            } catch (Sql.SqlError e) { throw error(e, s); }
            finally { q.finish(st); }
        }
    }
    Object first(String s, Object[] args) {
        synchronized (lock) {
            awaitTx();
            long st = prepare(s); Sql q = sql();
            try { bindAll(st, args); lastHadRow = q.step(st) == Sql.ROW; return lastHadRow ? value(q, st, 0) : null; }
            catch (Sql.SqlError e) { throw error(e, s); }
            finally { q.finish(st); }
        }
    }
    static Object value(Sql q, long st, int i) {
        switch (q.columnType(st, i)) {
            case Sql.INTEGER: return q.columnLong(st, i);
            case Sql.FLOAT: return q.columnDouble(st, i);
            case Sql.TEXT: return q.columnText(st, i);
            case Sql.BLOB: return q.columnBlob(st, i);
            default: return null;
        }
    }
    /** a Java value as SQLite takes it */
    static Object sqlValue(Object v) {
        if (v == null || v instanceof String || v instanceof byte[] || v instanceof Long || v instanceof Double) return v;
        if (v instanceof Boolean) return (Boolean) v ? 1L : 0L;
        if (v instanceof Float) return ((Float) v).doubleValue();
        if (v instanceof Number) return ((Number) v).longValue();
        return v.toString();
    }
    private RuntimeException error(Sql.SqlError e, String s) {
        String m = e.getMessage() + " (code " + e.code + "): , while compiling: " + s;
        switch (e.code & 0xff) {
            case 19: return new SQLiteConstraintException(m);
            case 11: case 26: mErrorHandler.onCorruption(this); return new SQLiteDatabaseCorruptException(m);
            case 13: return new SQLiteFullException(m);
            case 10: return new SQLiteDiskIOException(m);
            case 8: return new SQLiteReadOnlyDatabaseException(m);
            case 5: return new SQLiteDatabaseLockedException(m);
            case 6: return new SQLiteTableLockedException(m);
            case 14: return new SQLiteCantOpenDatabaseException(m);
            case 20: return new SQLiteDatatypeMismatchException(m);
            case 21: return new SQLiteMisuseException(m);
            case 4: return new SQLiteAbortException(m);
            case 18: return new SQLiteBlobTooBigException(m);
            case 25: return new SQLiteBindOrColumnIndexOutOfRangeException(m);
            default: return new SQLiteException(m);
        }
    }
    private void checkOpen() { if (mDb == 0) throw new IllegalStateException("attempt to re-open an already-closed object: SQLiteDatabase: " + mPath); }

    // ---- public API ----
    public String getPath() { return mPath; }
    public boolean isOpen() { return mDb != 0; }
    public boolean isReadOnly() { return (mFlags & OPEN_READONLY) != 0; }
    public boolean isInMemoryDatabase() { return MEMORY_DB_PATH.equals(mPath); }
    @Override protected void onAllReferencesReleased() { synchronized (lock) { if (mDb != 0) { sql().close(mDb); mDb = 0; } } }

    public void execSQL(String s) { if (!special(s)) run(s, null, 0); }
    /** like Android's SQLiteSession: BEGIN / COMMIT / END / ROLLBACK run as SQL become the nested transaction calls */
    private boolean special(String s) {
        String t = s == null ? "" : s.trim(); if (t.length() < 3) return false;
        String p = t.substring(0, 3).toUpperCase(java.util.Locale.ROOT);
        if (p.equals("BEG")) { beginTransaction(); return true; }
        if (p.equals("COM") || p.equals("END")) { setTransactionSuccessful(); endTransaction(); return true; }
        if (p.equals("ROL") && !t.toUpperCase(java.util.Locale.ROOT).contains(" TO ")) { endTransaction(); return true; }
        return false;
    }
    public void execSQL(String s, Object[] bindArgs) { if (bindArgs == null) throw new IllegalArgumentException("Empty bindArgs"); if (special(s)) return; Object[] a = new Object[bindArgs.length]; for (int i = 0; i < a.length; i++) a[i] = sqlValue(bindArgs[i]); run(s, a, 0); }
    public void execPerConnectionSQL(String s, Object[] bindArgs) { if (bindArgs == null) execSQL(s); else execSQL(s, bindArgs); }
    public void validateSql(String s, CancellationSignal c) { synchronized (lock) { sql().finish(prepare(s)); } }
    public SQLiteStatement compileStatement(String s) { return new SQLiteStatement(this, s, null); }

    public Cursor rawQuery(String s, String[] args) { return rawQueryWithFactory(null, s, args, null); }
    public Cursor rawQuery(String s, String[] args, CancellationSignal c) { return rawQueryWithFactory(null, s, args, null, c); }
    public Cursor rawQueryWithFactory(CursorFactory f, String s, String[] args, String editTable) { return rawQueryWithFactory(f, s, args, editTable, null); }
    public Cursor rawQueryWithFactory(CursorFactory f, String s, String[] args, String editTable, CancellationSignal c) {
        checkOpen();
        return new SQLiteDirectCursorDriver(this, s, editTable, c).query(f != null ? f : mFactory, args);
    }
    public Cursor query(boolean distinct, String table, String[] columns, String selection, String[] args, String groupBy, String having, String orderBy, String limit) {
        return rawQuery(SQLiteQueryBuilder.buildQueryString(distinct, table, columns, selection, groupBy, having, orderBy, limit), args);
    }
    public Cursor query(boolean distinct, String table, String[] columns, String selection, String[] args, String groupBy, String having, String orderBy, String limit, CancellationSignal c) { return query(distinct, table, columns, selection, args, groupBy, having, orderBy, limit); }
    public Cursor queryWithFactory(CursorFactory f, boolean distinct, String table, String[] columns, String selection, String[] args, String groupBy, String having, String orderBy, String limit) {
        return rawQueryWithFactory(f, SQLiteQueryBuilder.buildQueryString(distinct, table, columns, selection, groupBy, having, orderBy, limit), args, table);
    }
    public Cursor query(String table, String[] columns, String selection, String[] args, String groupBy, String having, String orderBy) { return query(false, table, columns, selection, args, groupBy, having, orderBy, null); }
    public Cursor query(String table, String[] columns, String selection, String[] args, String groupBy, String having, String orderBy, String limit) { return query(false, table, columns, selection, args, groupBy, having, orderBy, limit); }

    public long insert(String table, String nullColumnHack, ContentValues v) { try { return insertWithOnConflict(table, nullColumnHack, v, CONFLICT_NONE); } catch (android.database.SQLException e) { Droid.log("droid: SQLiteDatabase.insert " + table + ": " + e.getMessage()); return -1; } }
    public long insertOrThrow(String table, String nullColumnHack, ContentValues v) { return insertWithOnConflict(table, nullColumnHack, v, CONFLICT_NONE); }
    public long replace(String table, String nullColumnHack, ContentValues v) { try { return insertWithOnConflict(table, nullColumnHack, v, CONFLICT_REPLACE); } catch (android.database.SQLException e) { Droid.log("droid: SQLiteDatabase.replace " + table + ": " + e.getMessage()); return -1; } }
    public long replaceOrThrow(String table, String nullColumnHack, ContentValues v) { return insertWithOnConflict(table, nullColumnHack, v, CONFLICT_REPLACE); }
    public long insertWithOnConflict(String table, String nullColumnHack, ContentValues v, int conflict) {
        StringBuilder s = new StringBuilder("INSERT").append(CONFLICT[conflict]).append(" INTO ").append(table).append('(');
        int n = v == null ? 0 : v.size(); Object[] args = new Object[n];
        if (n > 0) {
            int i = 0;
            for (String k : v.keySet()) { s.append(i > 0 ? "," : "").append(k); args[i++] = sqlValue(v.get(k)); }
            s.append(") VALUES ("); for (i = 0; i < n; i++) s.append(i > 0 ? ",?" : "?");
        } else s.append(nullColumnHack).append(") VALUES (NULL");
        s.append(')');
        return run(s.toString(), args, 2);
    }
    public int update(String table, ContentValues v, String where, String[] whereArgs) { return updateWithOnConflict(table, v, where, whereArgs, CONFLICT_NONE); }
    public int updateWithOnConflict(String table, ContentValues v, String where, String[] whereArgs, int conflict) {
        if (v == null || v.size() == 0) throw new IllegalArgumentException("Empty values");
        StringBuilder s = new StringBuilder("UPDATE").append(CONFLICT[conflict]).append(' ').append(table).append(" SET ");
        int n = v.size(), w = whereArgs == null ? 0 : whereArgs.length; Object[] args = new Object[n + w]; int i = 0;
        for (String k : v.keySet()) { s.append(i > 0 ? "," : "").append(k).append("=?"); args[i++] = sqlValue(v.get(k)); }
        for (int j = 0; j < w; j++) args[n + j] = whereArgs[j];
        if (where != null && !where.isEmpty()) s.append(" WHERE ").append(where);
        return (int) run(s.toString(), args, 1);
    }
    public int delete(String table, String where, String[] whereArgs) {
        return (int) run("DELETE FROM " + table + (where != null && !where.isEmpty() ? " WHERE " + where : ""), whereArgs, 1);
    }

    // ---- transactions ----
    public void beginTransaction() { beginTransactionWithListener(null); }
    public void beginTransactionNonExclusive() { begin(null, "BEGIN IMMEDIATE"); }
    public void beginTransactionWithListener(SQLiteTransactionListener l) { begin(l, "BEGIN EXCLUSIVE"); }
    public void beginTransactionWithListenerNonExclusive(SQLiteTransactionListener l) { begin(l, "BEGIN IMMEDIATE"); }
    public void beginTransactionReadOnly() { begin(null, "BEGIN DEFERRED"); }
    private void begin(SQLiteTransactionListener l, String how) {
        synchronized (lock) {
            awaitTx();
            if (mTxDepth == 0) { run(how, null, 0); mTxAllOk = true; mTxOwner = Thread.currentThread(); }
            else if (mTxMarked) throw new IllegalStateException("Cannot perform this operation because the transaction has already been marked successful.");
            mTxDepth++; mTxMarked = false; mTxListeners.push(l == null ? NO_LISTENER : l);
            if (l != null) try { l.onBegin(); } catch (RuntimeException e) { endTransaction(); throw e; }
        }
    }
    private static final SQLiteTransactionListener NO_LISTENER = new SQLiteTransactionListener() { public void onBegin() {} public void onCommit() {} public void onRollback() {} };
    public void setTransactionSuccessful() {
        synchronized (lock) {
            if (mTxDepth == 0 || mTxOwner != Thread.currentThread()) throw new IllegalStateException("Cannot perform this operation because there is no current transaction.");
            if (mTxMarked) throw new IllegalStateException("Cannot perform this operation because the transaction has already been marked successful.");
            mTxMarked = true;
        }
    }
    public void endTransaction() {
        synchronized (lock) {
            if (mTxDepth == 0 || mTxOwner != Thread.currentThread()) throw new IllegalStateException("Cannot perform this operation because there is no current transaction.");
            boolean ok = mTxMarked; mTxDepth--; mTxMarked = false;
            SQLiteTransactionListener l = mTxListeners.pop();
            if (!ok) mTxAllOk = false;
            try { if (ok) l.onCommit(); else l.onRollback(); } catch (RuntimeException e) { mTxAllOk = false; }
            if (mTxDepth == 0) { try { run(mTxAllOk ? "COMMIT" : "ROLLBACK", null, 0); } finally { mTxOwner = null; lock.notifyAll(); } }
            else mTxMarked = false;
        }
    }
    public boolean inTransaction() { synchronized (lock) { return mTxDepth > 0 && mTxOwner == Thread.currentThread(); } }
    @Deprecated public boolean isDbLockedByOtherThreads() { synchronized (lock) { return mTxDepth > 0 && mTxOwner != Thread.currentThread(); } }
    public boolean isDbLockedByCurrentThread() { return inTransaction(); }
    @Deprecated public boolean yieldIfContended() { return false; }
    public boolean yieldIfContendedSafely() { return false; }
    public boolean yieldIfContendedSafely(long sleepAfterYieldDelay) { return false; }

    // ---- settings ----
    public int getVersion() { Object v = first("PRAGMA user_version", null); return v == null ? 0 : ((Number) v).intValue(); }
    public void setVersion(int v) { execSQL("PRAGMA user_version = " + v); }
    public long getMaximumSize() { Object c = first("PRAGMA max_page_count", null); return (c == null ? 0 : ((Number) c).longValue()) * getPageSize(); }
    public long setMaximumSize(long n) { long ps = getPageSize(); long pages = n / ps; if (n % ps != 0) pages++; Object r = first("PRAGMA max_page_count = " + pages, null); return (r == null ? 0 : ((Number) r).longValue()) * ps; }
    public long getPageSize() { Object v = first("PRAGMA page_size", null); return v == null ? 4096 : ((Number) v).longValue(); }
    public void setPageSize(long n) { execSQL("PRAGMA page_size = " + n); }
    public void setLocale(Locale l) {}
    public void setMaxSqlCacheSize(int n) {}
    public void setForeignKeyConstraintsEnabled(boolean e) { execSQL("PRAGMA foreign_keys = " + (e ? 1 : 0)); }
    public boolean enableWriteAheadLogging() { if (isInMemoryDatabase() || isReadOnly()) return false; Object m = first("PRAGMA journal_mode = WAL", null); mWal = "wal".equalsIgnoreCase(String.valueOf(m)); return mWal; }
    public void disableWriteAheadLogging() { first("PRAGMA journal_mode = DELETE", null); mWal = false; }
    public boolean isWriteAheadLoggingEnabled() { return mWal; }
    public boolean needUpgrade(int newVersion) { return newVersion > getVersion(); }
    @Deprecated public void markTableSyncable(String table, String deletedTable) {}
    @Deprecated public void markTableSyncable(String table, String foreignKey, String updateTable) {}
    @Deprecated public void setLockingEnabled(boolean e) {}
    public static String findEditTable(String tables) {
        if (tables == null || tables.isEmpty()) throw new IllegalStateException("Invalid tables");
        int sp = tables.indexOf(' '), c = tables.indexOf(',');
        if (sp > 0 && (sp < c || c < 0)) return tables.substring(0, sp);
        if (c > 0 && (c < sp || sp < 0)) return tables.substring(0, c);
        return tables;
    }
    public List<Pair<String, String>> getAttachedDbs() {
        List<Pair<String, String>> l = new ArrayList<Pair<String, String>>();
        for (Object[] r : rows("PRAGMA database_list", null, 3)) l.add(new Pair<String, String>(String.valueOf(r[1]), String.valueOf(r[2])));
        return l;
    }
    public boolean isDatabaseIntegrityOk() { Object v = first("PRAGMA integrity_check", null); return "ok".equalsIgnoreCase(String.valueOf(v)); }
    public Map<String, String> getSyncedTables() { return new HashMap<String, String>(); }
    @Override public String toString() { return "SQLiteDatabase: " + mPath; }

    /** API 27 open parameters */
    public static final class OpenParams {
        final int mFlags; final CursorFactory mFactory; final DatabaseErrorHandler mErrorHandler;
        OpenParams(int flags, CursorFactory f, DatabaseErrorHandler h) { mFlags = flags; mFactory = f; mErrorHandler = h; }
        public int getOpenFlags() { return mFlags; }
        public CursorFactory getCursorFactory() { return mFactory; }
        public DatabaseErrorHandler getErrorHandler() { return mErrorHandler; }
        public static final class Builder {
            int flags = CREATE_IF_NECESSARY; CursorFactory f; DatabaseErrorHandler h;
            public Builder() {}
            public Builder(OpenParams p) { flags = p.mFlags; f = p.mFactory; h = p.mErrorHandler; }
            public Builder setOpenFlags(int fl) { flags = fl; return this; }
            public Builder addOpenFlags(int fl) { flags |= fl; return this; }
            public Builder removeOpenFlags(int fl) { flags &= ~fl; return this; }
            public Builder setCursorFactory(CursorFactory cf) { f = cf; return this; }
            public Builder setErrorHandler(DatabaseErrorHandler eh) { h = eh; return this; }
            public Builder setLookasideConfig(int a, int b) { return this; }
            public Builder setIdleConnectionTimeout(long t) { return this; }
            public Builder setJournalMode(String m) { return this; }
            public Builder setSynchronousMode(String m) { return this; }
            public OpenParams build() { return new OpenParams(flags, f, h); }
        }
    }
}
