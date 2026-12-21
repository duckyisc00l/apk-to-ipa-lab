package lab.droid;

/**
 * The real SQLite engine under android.database.sqlite, provided by the backend: libsqlite3 on iPhone, the SQLite
 * JDBC driver on the Linux test bench. Handles are opaque longs. Errors throw {@link SqlError} with SQLite's message.
 */
public interface Sql {
    int ROW = 100, DONE = 101;
    int INTEGER = 1, FLOAT = 2, TEXT = 3, BLOB = 4, NULL = 5;   // SQLite column types

    long open(String path, boolean readOnly, boolean create) throws SqlError;
    void close(long db);
    long prepare(long db, String sql) throws SqlError;
    /** idx from 1; value: null, Long, Double, String or byte[] */
    void bind(long stmt, int idx, Object value) throws SqlError;
    void clearBindings(long stmt);
    int bindCount(long stmt);
    /** ROW or DONE */
    int step(long stmt) throws SqlError;
    void reset(long stmt);
    void finish(long stmt);
    int columnCount(long stmt);
    String columnName(long stmt, int col);
    int columnType(long stmt, int col);
    long columnLong(long stmt, int col);
    double columnDouble(long stmt, int col);
    String columnText(long stmt, int col);
    byte[] columnBlob(long stmt, int col);
    int changes(long db);
    long lastInsertRowid(long db);
    /** true if the statement only reads (SELECT, most PRAGMAs) */
    boolean readOnly(long stmt);

    /** the SQL functions Android's SQLite has and plain SQLite lacks, for the engines to register */
    final class Fn {
        private Fn() {}
        private static final java.util.LinkedHashMap<String, java.util.regex.Pattern> PATS = new java.util.LinkedHashMap<String, java.util.regex.Pattern>(16, 0.75f, true) {
            @Override protected boolean removeEldestEntry(java.util.Map.Entry<String, java.util.regex.Pattern> e) { return size() > 32; }
        };
        /** REGEXP as Android's (ICU) has it: true when the pattern is found anywhere in the value */
        public static boolean regexp(String pattern, String value) {
            java.util.regex.Pattern p;
            synchronized (PATS) { p = PATS.get(pattern); if (p == null) PATS.put(pattern, p = java.util.regex.Pattern.compile(pattern)); }
            return p.matcher(value).find();
        }
    }

    final class SqlError extends Exception {
        public final int code;
        public SqlError(int code, String msg) { super(msg); this.code = code; }
    }
}
