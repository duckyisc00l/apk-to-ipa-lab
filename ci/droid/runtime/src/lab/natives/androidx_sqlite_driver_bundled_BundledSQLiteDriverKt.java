package lab.natives;

import lab.droid.Sql;

/** androidx.sqlite.driver.bundled.BundledSQLiteDriverKt's natives */
public final class androidx_sqlite_driver_bundled_BundledSQLiteDriverKt {
    private androidx_sqlite_driver_bundled_BundledSQLiteDriverKt() {}
    private static final int OPEN_READONLY = 1, OPEN_CREATE = 4;
    public static long nativeOpen(String name, int flags) {
        try {
            long db = SqliteBridge.sql().open(name, (flags & OPEN_READONLY) != 0, (flags & OPEN_CREATE) != 0);
            SqliteBridge.txDepth.put(db, new int[1]);
            return db;
        } catch (Sql.SqlError e) { throw SqliteBridge.err(e); }
    }
    /** 2: multi-thread. Each connection is used by one thread at a time, so Room keeps a pool of connections. */
    public static int nativeThreadSafeMode() { return 2; }
}
