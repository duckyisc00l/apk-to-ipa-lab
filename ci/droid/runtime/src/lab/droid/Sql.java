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

    final class SqlError extends Exception {
        public final int code;
        public SqlError(int code, String msg) { super(msg); this.code = code; }
    }
}
