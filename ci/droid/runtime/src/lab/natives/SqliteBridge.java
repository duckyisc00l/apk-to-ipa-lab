package lab.natives;

import android.database.SQLException;
import java.util.concurrent.ConcurrentHashMap;
import lab.droid.Droid;
import lab.droid.Sql;

/** androidx.sqlite's bundled driver (Room 2.7+/3 with BundledSQLiteDriver) over the engine the backend provides:
 *  libsqlite3 on iPhone, SQLite JDBC on the Linux bench. Handles are the backend's own. */
final class SqliteBridge {
    private SqliteBridge() {}
    static Sql sql() { return Droid.be.sql(); }
    /** the connection each statement belongs to, and how deep each connection's transaction is
     *  (followed from the statements it runs: BEGIN, SAVEPOINT, RELEASE, COMMIT/END, ROLLBACK) */
    static final ConcurrentHashMap<Long, Long> stmtDb = new ConcurrentHashMap<Long, Long>();
    static final ConcurrentHashMap<Long, String> stmtSql = new ConcurrentHashMap<Long, String>();
    static final ConcurrentHashMap<Long, int[]> txDepth = new ConcurrentHashMap<Long, int[]>();
    static SQLException err(Sql.SqlError e) { return new SQLException("Error code: " + e.code + ", message: " + e.getMessage()); }
    static void ran(long stmt) {
        String s = stmtSql.get(stmt); Long db = stmtDb.get(stmt); if (s == null || db == null) return;
        int[] d = txDepth.get(db); if (d == null) return;
        if (startsWith(s, "BEGIN")) d[0] = 1;
        else if (startsWith(s, "SAVEPOINT")) d[0]++;
        else if (startsWith(s, "RELEASE")) d[0] = Math.max(0, d[0] - 1);
        else if (startsWith(s, "COMMIT") || startsWith(s, "END")) d[0] = 0;
        else if (startsWith(s, "ROLLBACK")) { if (s.toUpperCase(java.util.Locale.ROOT).contains(" TO ")) { /* stays in the transaction */ } else d[0] = 0; }
    }
    private static boolean startsWith(String s, String w) { return s.regionMatches(true, 0, w, 0, w.length()); }
}
