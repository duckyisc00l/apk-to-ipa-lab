package lab.droid.headless;

import java.sql.*;
import java.util.HashMap;
import java.util.Map;
import lab.droid.Sql;

/** SQLite for the Linux test bench through the SQLite JDBC driver (org.xerial:sqlite-jdbc on the classpath). */
final class JdbcSql implements Sql {
    private static final class Db { Connection c; int changes; long lastId; }
    private static final class St { Db db; PreparedStatement ps; String sql; ResultSet rs; boolean ran; Object[] row; ResultSetMetaData meta; String[] cols; }
    private final Map<Long, Db> dbs = new HashMap<Long, Db>(); private final Map<Long, St> sts = new HashMap<Long, St>();
    private long next = 1;

    private static SqlError err(SQLException e) {
        int code = e.getErrorCode(); String m = e.getMessage();
        if (code == 0 && m != null && m.contains("SQLITE_CONSTRAINT")) code = 19;
        return new SqlError(code == 0 ? 1 : code, m);
    }
    private Db db(long h) { return dbs.get(h); }
    private St st(long h) { return sts.get(h); }

    private static java.sql.Driver sDriver;
    /**
     * sqlite-jdbc (and the slf4j it logs through) in a class loader of their own, given by -Dlab.sqljdbc: an app that
     * ships its own, minified copy of slf4j then keeps it, and the driver keeps the real one.
     */
    private static java.sql.Driver driver() throws ClassNotFoundException {
        if (sDriver != null) return sDriver;
        String cp = System.getProperty("lab.sqljdbc");
        if (cp == null || cp.isEmpty()) { Class.forName("org.sqlite.JDBC"); return null; }
        try {
            String[] parts = cp.split(java.io.File.pathSeparator); java.net.URL[] urls = new java.net.URL[parts.length];
            for (int i = 0; i < parts.length; i++) urls[i] = new java.io.File(parts[i]).toURI().toURL();
            ClassLoader l = new java.net.URLClassLoader(urls, ClassLoader.getSystemClassLoader().getParent());
            return sDriver = (java.sql.Driver) l.loadClass("org.sqlite.JDBC").getDeclaredConstructor().newInstance();
        } catch (ClassNotFoundException e) { throw e; }
        catch (Exception e) { throw new ClassNotFoundException("org.sqlite.JDBC", e); }
    }
    private static java.lang.reflect.Method sInstall; private static boolean sNoFns;
    /** REGEXP, as Android's SQLite has it (lab.sqlfn.LabSqlFn, built by build.sh next to the driver); none if it isn't there */
    private static void functions(Connection c, java.sql.Driver drv) {
        if (sNoFns) return;
        try {
            if (sInstall == null) {
                ClassLoader l = drv != null ? drv.getClass().getClassLoader() : JdbcSql.class.getClassLoader();
                sInstall = Class.forName("lab.sqlfn.LabSqlFn", true, l).getMethod("install", Connection.class);
            }
            sInstall.invoke(null, c);
        } catch (ClassNotFoundException e) { sNoFns = true; }
        catch (Throwable t) { lab.droid.Droid.log("droid: database: no REGEXP (" + t + ")"); }
    }
    public synchronized long open(String path, boolean readOnly, boolean create) throws SqlError {
        try {
            java.sql.Driver drv = driver();
            if (!create && !path.equals(":memory:") && !new java.io.File(path).exists()) throw new SqlError(14, "unable to open database file");
            Db d = new Db(); d.c = drv != null ? drv.connect("jdbc:sqlite:" + path, new java.util.Properties()) : DriverManager.getConnection("jdbc:sqlite:" + path);
            functions(d.c, drv);
            if (readOnly) d.c.setReadOnly(true);
            long h = next++; dbs.put(h, d); return h;
        } catch (ClassNotFoundException e) { throw new SqlError(1, "sqlite-jdbc is not on the classpath"); }
        catch (SQLException e) { throw err(e); }
    }
    public synchronized void close(long h) { Db d = dbs.remove(h); if (d != null) try { d.c.close(); } catch (SQLException e) { /* closing */ } }
    public synchronized long prepare(long h, String sql) throws SqlError {
        try { St s = new St(); s.db = db(h); s.sql = sql.trim(); s.ps = s.db.c.prepareStatement(s.sql); cols(s); long k = next++; sts.put(k, s); return k; }
        catch (SQLException e) { throw err(e); }
    }
    public synchronized void bind(long h, int idx, Object v) throws SqlError {
        try {
            PreparedStatement p = st(h).ps;
            if (v == null) p.setNull(idx, Types.NULL);
            else if (v instanceof Long) p.setLong(idx, (Long) v);
            else if (v instanceof Double) p.setDouble(idx, (Double) v);
            else if (v instanceof byte[]) p.setBytes(idx, (byte[]) v);
            else p.setString(idx, v.toString());
        } catch (SQLException e) { throw err(e); }
    }
    public synchronized void clearBindings(long h) { try { st(h).ps.clearParameters(); } catch (SQLException e) { /* ignore */ } }
    public synchronized int bindCount(long h) { try { return st(h).ps.getParameterMetaData().getParameterCount(); } catch (SQLException e) { return 0; } }
    public synchronized int step(long h) throws SqlError {
        St s = st(h);
        try {
            if (!s.ran) {
                s.ran = true;
                boolean rows = s.ps.execute();
                if (rows) { s.rs = s.ps.getResultSet(); s.meta = s.rs.getMetaData(); }
                else {
                    int n = s.ps.getUpdateCount(); s.db.changes = Math.max(0, n);
                    if (n > 0 && (s.sql.regionMatches(true, 0, "INSERT", 0, 6) || s.sql.regionMatches(true, 0, "REPLACE", 0, 7))) {
                        try (Statement q = s.db.c.createStatement(); ResultSet r = q.executeQuery("select last_insert_rowid()")) { if (r.next()) s.db.lastId = r.getLong(1); }
                    }
                }
            }
            if (s.rs == null) return DONE;
            if (!s.rs.next()) { s.row = null; return DONE; }
            int n = s.meta.getColumnCount(); s.row = new Object[n];
            for (int i = 0; i < n; i++) s.row[i] = s.rs.getObject(i + 1);
            return ROW;
        } catch (SQLException e) { throw err(e); }
    }
    public synchronized void reset(long h) { St s = st(h); s.ran = false; s.row = null; if (s.rs != null) try { s.rs.close(); } catch (SQLException e) { /* ignore */ } s.rs = null; }
    public synchronized void finish(long h) { St s = sts.remove(h); if (s != null) try { if (s.rs != null) s.rs.close(); s.ps.close(); } catch (SQLException e) { /* ignore */ } }
    // a statement's column names, read once: SQLite knows them from prepare, but sqlite-jdbc's metadata goes stale once a
    // result set is closed, and Room asks for the names again on a reused statement before stepping it
    private String[] cols(St s) {
        if (s.cols != null) return s.cols;
        try {
            ResultSetMetaData m = s.rs != null ? s.meta : s.ps.getMetaData();
            int n = m == null ? 0 : m.getColumnCount(); String[] c = new String[n];
            for (int i = 0; i < n; i++) c[i] = m.getColumnLabel(i + 1);
            return s.cols = c;
        } catch (SQLException e) { return new String[0]; }
    }
    public synchronized int columnCount(long h) { return cols(st(h)).length; }
    public synchronized String columnName(long h, int c) { String[] n = cols(st(h)); return c >= 0 && c < n.length ? n[c] : "?"; }
    public synchronized int columnType(long h, int c) {
        Object v = st(h).row[c];
        return v == null ? NULL : v instanceof Integer || v instanceof Long || v instanceof Short || v instanceof Byte || v instanceof Boolean ? INTEGER
            : v instanceof Number ? FLOAT : v instanceof byte[] ? BLOB : TEXT;
    }
    public synchronized long columnLong(long h, int c) { Object v = st(h).row[c]; return v instanceof Number ? ((Number) v).longValue() : v == null ? 0 : (long) Double.parseDouble(v.toString()); }
    public synchronized double columnDouble(long h, int c) { Object v = st(h).row[c]; return v instanceof Number ? ((Number) v).doubleValue() : v == null ? 0 : Double.parseDouble(v.toString()); }
    public synchronized String columnText(long h, int c) { Object v = st(h).row[c]; return v == null ? null : v instanceof byte[] ? new String((byte[]) v) : v.toString(); }
    public synchronized byte[] columnBlob(long h, int c) { Object v = st(h).row[c]; return v == null ? null : v instanceof byte[] ? (byte[]) v : v.toString().getBytes(); }
    public synchronized int changes(long h) { return db(h).changes; }
    public synchronized long lastInsertRowid(long h) { return db(h).lastId; }
    public synchronized boolean readOnly(long h) {
        String s = st(h).sql.toUpperCase(java.util.Locale.ROOT);
        return s.startsWith("SELECT") || s.startsWith("WITH") || s.startsWith("EXPLAIN") || s.startsWith("PRAGMA") && !s.contains("=");
    }
}
