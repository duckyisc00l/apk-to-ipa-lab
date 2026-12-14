package android.database.sqlite;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.Map;
import java.util.regex.Pattern;

public class SQLiteQueryBuilder {
    private static final Pattern LIMIT = Pattern.compile("\\s*\\d+\\s*(,\\s*\\d+\\s*)?");
    private Map<String, String> mProjectionMap; private String mTables = ""; private StringBuilder mWhere; private boolean mDistinct, mStrict;
    private SQLiteDatabase.CursorFactory mFactory;

    public SQLiteQueryBuilder() {}
    public void setDistinct(boolean d) { mDistinct = d; }
    public boolean isDistinct() { return mDistinct; }
    public String getTables() { return mTables; }
    public void setTables(String t) { mTables = t; }
    public void appendWhere(CharSequence s) { if (mWhere == null) mWhere = new StringBuilder(s.length() + 16); mWhere.append(s); }
    public void appendWhereEscapeString(String s) { if (mWhere == null) mWhere = new StringBuilder(s.length() + 16); android.database.DatabaseUtils.appendEscapedSQLString(mWhere, s); }
    public void appendWhereStandalone(CharSequence s) { if (mWhere == null) mWhere = new StringBuilder(s.length() + 16); if (mWhere.length() > 0) mWhere.append(" AND "); mWhere.append('(').append(s).append(')'); }
    public void setProjectionMap(Map<String, String> m) { mProjectionMap = m; }
    public Map<String, String> getProjectionMap() { return mProjectionMap; }
    public void setCursorFactory(SQLiteDatabase.CursorFactory f) { mFactory = f; }
    public SQLiteDatabase.CursorFactory getCursorFactory() { return mFactory; }
    public void setStrict(boolean s) { mStrict = s; }
    public boolean isStrict() { return mStrict; }
    public void setStrictColumns(boolean s) {}
    public void setStrictGrammar(boolean s) {}

    public static String buildQueryString(boolean distinct, String tables, String[] columns, String where, String groupBy, String having, String orderBy, String limit) {
        if (isEmpty(groupBy) && !isEmpty(having)) throw new IllegalArgumentException("HAVING clauses are only permitted when using a groupBy clause");
        if (!isEmpty(limit) && !LIMIT.matcher(limit).matches()) throw new IllegalArgumentException("invalid LIMIT clauses:" + limit);
        StringBuilder q = new StringBuilder(120).append("SELECT ");
        if (distinct) q.append("DISTINCT ");
        if (columns != null && columns.length != 0) appendColumns(q, columns); else q.append("* ");
        q.append("FROM ").append(tables);
        clause(q, " WHERE ", where); clause(q, " GROUP BY ", groupBy); clause(q, " HAVING ", having); clause(q, " ORDER BY ", orderBy); clause(q, " LIMIT ", limit);
        return q.toString();
    }
    private static void clause(StringBuilder s, String name, String c) { if (!isEmpty(c)) s.append(name).append(c); }
    private static boolean isEmpty(String s) { return s == null || s.isEmpty(); }
    public static void appendColumns(StringBuilder s, String[] columns) {
        for (int i = 0; i < columns.length; i++) { if (columns[i] != null) { if (i > 0) s.append(", "); s.append(columns[i]); } }
        s.append(' ');
    }
    private String[] project(String[] cols) {
        if (cols == null || mProjectionMap == null) return cols;
        String[] out = new String[cols.length];
        for (int i = 0; i < cols.length; i++) { String m = mProjectionMap.get(cols[i]); out[i] = m != null ? m : cols[i]; }
        return out;
    }
    public String buildQuery(String[] projectionIn, String selection, String groupBy, String having, String sortOrder, String limit) {
        String where = mWhere != null && mWhere.length() > 0 ? (isEmpty(selection) ? mWhere.toString() : "(" + mWhere + ") AND (" + selection + ")") : selection;
        return buildQueryString(mDistinct, mTables, project(projectionIn), where, groupBy, having, sortOrder, limit);
    }
    @Deprecated public String buildQuery(String[] p, String sel, String[] args, String g, String h, String s, String l) { return buildQuery(p, sel, g, h, s, l); }
    public Cursor query(SQLiteDatabase db, String[] projection, String selection, String[] args, String groupBy, String having, String sortOrder) { return query(db, projection, selection, args, groupBy, having, sortOrder, null); }
    public Cursor query(SQLiteDatabase db, String[] projection, String selection, String[] args, String groupBy, String having, String sortOrder, String limit) {
        if (mTables == null) return null;
        return db.rawQueryWithFactory(mFactory, buildQuery(projection, selection, groupBy, having, sortOrder, limit), args, SQLiteDatabase.findEditTable(mTables));
    }
    public Cursor query(SQLiteDatabase db, String[] projection, String selection, String[] args, String groupBy, String having, String sortOrder, String limit, CancellationSignal c) { return query(db, projection, selection, args, groupBy, having, sortOrder, limit); }
    public String buildUnionQuery(String[] subQueries, String sortOrder, String limit) {
        StringBuilder q = new StringBuilder(128);
        for (int i = 0; i < subQueries.length; i++) { if (i > 0) q.append(mDistinct ? " UNION " : " UNION ALL "); q.append(subQueries[i]); }
        clause(q, " ORDER BY ", sortOrder); clause(q, " LIMIT ", limit);
        return q.toString();
    }
}
