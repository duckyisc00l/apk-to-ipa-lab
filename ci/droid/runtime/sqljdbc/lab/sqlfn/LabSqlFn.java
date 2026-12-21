package lab.sqlfn;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * The Linux test bench's SQL functions that Android's SQLite has and plain SQLite lacks (REGEXP), registered on each
 * connection by JdbcSql. Compiled by build.sh against sqlite-jdbc and loaded next to it, in the driver's class loader;
 * on iPhone, NativeSql registers the same function with the system's libsqlite3 (both use lab.droid.Sql.Fn's rule).
 */
public final class LabSqlFn extends org.sqlite.Function {
    private static final Map<String, Pattern> PATS = new LinkedHashMap<String, Pattern>(16, 0.75f, true) {
        @Override protected boolean removeEldestEntry(Map.Entry<String, Pattern> e) { return size() > 32; }
    };
    public static void install(Connection c) throws SQLException {
        org.sqlite.Function.create(c, "REGEXP", new LabSqlFn(), 2, org.sqlite.Function.FLAG_DETERMINISTIC);
    }
    @Override protected void xFunc() throws SQLException {
        String pat = value_text(0), val = value_text(1);
        if (pat == null || val == null) { result(); return; }
        Pattern p;
        synchronized (PATS) { p = PATS.get(pat); if (p == null) PATS.put(pat, p = Pattern.compile(pat)); }
        result(p.matcher(val).find() ? 1 : 0);
    }
}
