package android.database;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;

public class DatabaseUtils {
    public static final int STATEMENT_SELECT = 1, STATEMENT_UPDATE = 2, STATEMENT_ATTACH = 3, STATEMENT_BEGIN = 4, STATEMENT_COMMIT = 5,
        STATEMENT_ABORT = 6, STATEMENT_PRAGMA = 7, STATEMENT_DDL = 8, STATEMENT_UNPREPARED = 9, STATEMENT_OTHER = 99;

    public static void appendEscapedSQLString(StringBuilder sb, String s) {
        sb.append('\'');
        if (s.indexOf('\'') != -1) { for (int i = 0; i < s.length(); i++) { char c = s.charAt(i); if (c == '\'') sb.append('\''); sb.append(c); } }
        else sb.append(s);
        sb.append('\'');
    }
    public static String sqlEscapeString(String v) { StringBuilder sb = new StringBuilder(); appendEscapedSQLString(sb, v); return sb.toString(); }
    public static void appendValueToSql(StringBuilder sql, Object v) {
        if (v == null) sql.append("NULL");
        else if (v instanceof Boolean) sql.append((Boolean) v ? '1' : '0');
        else appendEscapedSQLString(sql, v.toString());
    }
    public static String concatenateWhere(String a, String b) {
        if (a == null || a.isEmpty()) return b;
        if (b == null || b.isEmpty()) return a;
        return "(" + a + ") AND (" + b + ")";
    }
    public static String[] appendSelectionArgs(String[] original, String[] newArgs) {
        if (original == null || original.length == 0) return newArgs;
        String[] r = new String[original.length + newArgs.length];
        System.arraycopy(original, 0, r, 0, original.length); System.arraycopy(newArgs, 0, r, original.length, newArgs.length);
        return r;
    }
    public static long queryNumEntries(SQLiteDatabase db, String table) { return queryNumEntries(db, table, null, null); }
    public static long queryNumEntries(SQLiteDatabase db, String table, String selection) { return queryNumEntries(db, table, selection, null); }
    public static long queryNumEntries(SQLiteDatabase db, String table, String selection, String[] args) {
        return longForQuery(db, "select count(*) from " + table + (selection == null || selection.isEmpty() ? "" : " where " + selection), args);
    }
    public static boolean queryIsEmpty(SQLiteDatabase db, String table) { return longForQuery(db, "select exists(select 1 from " + table + ")", null) == 0; }
    public static long longForQuery(SQLiteDatabase db, String query, String[] args) { SQLiteStatement s = db.compileStatement(query); try { return longForQuery(s, args); } finally { s.close(); } }
    public static long longForQuery(SQLiteStatement s, String[] args) { s.bindAllArgsAsStrings(args); return s.simpleQueryForLong(); }
    public static String stringForQuery(SQLiteDatabase db, String query, String[] args) { SQLiteStatement s = db.compileStatement(query); try { return stringForQuery(s, args); } finally { s.close(); } }
    public static String stringForQuery(SQLiteStatement s, String[] args) { s.bindAllArgsAsStrings(args); return s.simpleQueryForString(); }
    public static int getSqlStatementType(String sql) {
        sql = sql.trim(); if (sql.length() < 3) return STATEMENT_OTHER;
        String p = sql.substring(0, 3).toUpperCase(java.util.Locale.ROOT);
        if (p.equals("SEL")) return STATEMENT_SELECT;
        if (p.equals("INS") || p.equals("UPD") || p.equals("REP") || p.equals("DEL")) return STATEMENT_UPDATE;
        if (p.equals("ATT")) return STATEMENT_ATTACH;
        if (p.equals("COM") || p.equals("END")) return STATEMENT_COMMIT;
        if (p.equals("ROL")) return STATEMENT_ABORT;
        if (p.equals("BEG")) return STATEMENT_BEGIN;
        if (p.equals("PRA")) return STATEMENT_PRAGMA;
        if (p.equals("CRE") || p.equals("DRO") || p.equals("ALT")) return STATEMENT_DDL;
        if (p.equals("ANA") || p.equals("DET")) return STATEMENT_UNPREPARED;
        return STATEMENT_OTHER;
    }
    public static void cursorRowToContentValues(Cursor c, ContentValues values) {
        String[] cols = c.getColumnNames();
        for (int i = 0; i < cols.length; i++) { if (c.getType(i) == Cursor.FIELD_TYPE_BLOB) values.put(cols[i], c.getBlob(i)); else values.put(cols[i], c.getString(i)); }
    }
    public static void cursorStringToContentValues(Cursor c, String field, ContentValues values) { values.put(field, c.getString(c.getColumnIndexOrThrow(field))); }
    public static void cursorLongToContentValues(Cursor c, String field, ContentValues values) { int i = c.getColumnIndexOrThrow(field); values.put(field, c.isNull(i) ? null : c.getLong(i)); }
    public static void cursorIntToContentValues(Cursor c, String field, ContentValues values) { int i = c.getColumnIndexOrThrow(field); values.put(field, c.isNull(i) ? null : c.getInt(i)); }
    public static void cursorDoubleToContentValues(Cursor c, String field, ContentValues values, String key) { int i = c.getColumnIndexOrThrow(field); values.put(key, c.isNull(i) ? null : c.getDouble(i)); }
    public static void dumpCursor(Cursor c) { System.out.println(dumpCursorToString(c)); }
    public static String dumpCursorToString(Cursor c) {
        StringBuilder sb = new StringBuilder(">>>>> Dumping cursor " + c + "\n");
        if (c != null) {
            int start = c.getPosition(); c.moveToPosition(-1);
            while (c.moveToNext()) { sb.append(c.getPosition()).append(" {\n"); for (int i = 0; i < c.getColumnCount(); i++) sb.append("   ").append(c.getColumnName(i)).append('=').append(c.isNull(i) ? "null" : c.getString(i)).append('\n'); sb.append("}\n"); }
            c.moveToPosition(start);
        }
        return sb.append("<<<<<\n").toString();
    }
    public static int findRowIdColumnIndex(String[] cols) { for (int i = 0; i < cols.length; i++) if (cols[i].equals("_id")) return i; return -1; }
}
