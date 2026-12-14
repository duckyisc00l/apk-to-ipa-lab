package android.database.sqlite;

import android.database.AbstractCursor;
import java.util.ArrayList;

/** The rows of a query, read in full on first use (Android pages them through a CursorWindow; same results). */
public class SQLiteCursor extends AbstractCursor {
    private final SQLiteCursorDriver mDriver; private final String mEditTable; private final SQLiteQuery mQuery; private final String[] mColumns;
    private ArrayList<Object[]> mRows;
    public SQLiteCursor(SQLiteCursorDriver driver, String editTable, SQLiteQuery query) {
        if (query == null) throw new IllegalArgumentException("query object cannot be null");
        mDriver = driver; mEditTable = editTable; mQuery = query; mColumns = query.getColumnNames();
    }
    @Deprecated public SQLiteCursor(SQLiteDatabase db, SQLiteCursorDriver driver, String editTable, SQLiteQuery query) { this(driver, editTable, query); }
    private ArrayList<Object[]> rows() { if (mRows == null) mRows = mQuery.mDatabase.rows(mQuery.getSql(), mQuery.getBindArgs(), mColumns.length); return mRows; }
    public SQLiteDatabase getDatabase() { return mQuery.getDatabase(); }
    @Override public int getCount() { return rows().size(); }
    @Override public String[] getColumnNames() { return mColumns; }
    @Override protected Object lab$value(int c) { return rows().get(mPos)[c]; }
    @Override public boolean onMove(int o, int n) { return true; }
    @Override public void close() { super.close(); mQuery.close(); mDriver.cursorClosed(); }
    @Override @Deprecated public boolean requery() { if (isClosed()) return false; mRows = null; mPos = -1; return super.requery(); }
    public void setSelectionArguments(String[] args) { mDriver.setBindArguments(args); }
    public void setWindow(android.database.CursorWindow w) {}
    public void setFillWindowForwardOnly(boolean b) {}
}
