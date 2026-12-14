package android.database;

import java.util.ArrayList;

/** A cursor over rows built in memory (also what SQLiteCursor fills). */
public class MatrixCursor extends AbstractCursor {
    private final String[] mColumns; final ArrayList<Object[]> mRows = new ArrayList<Object[]>();
    public MatrixCursor(String[] columnNames, int initialCapacity) { mColumns = columnNames; }
    public MatrixCursor(String[] columnNames) { this(columnNames, 16); }
    public RowBuilder newRow() { Object[] r = new Object[mColumns.length]; mRows.add(r); return new RowBuilder(r); }
    public void addRow(Object[] values) { if (values.length != mColumns.length) throw new IllegalArgumentException("columnNames.length = " + mColumns.length + ", columnValues.length = " + values.length); mRows.add(norm(values.clone())); }
    public void addRow(Iterable<?> values) { ArrayList<Object> l = new ArrayList<Object>(); for (Object o : values) l.add(o); addRow(l.toArray()); }
    static Object[] norm(Object[] r) { for (int i = 0; i < r.length; i++) r[i] = n(r[i]); return r; }
    static Object n(Object v) {
        if (v instanceof Integer || v instanceof Short || v instanceof Byte) return ((Number) v).longValue();
        if (v instanceof Float) return ((Float) v).doubleValue();
        if (v instanceof Boolean) return (Boolean) v ? 1L : 0L;
        return v;
    }
    @Override public int getCount() { return mRows.size(); }
    @Override public String[] getColumnNames() { return mColumns; }
    @Override protected Object lab$value(int c) { return mRows.get(mPos)[c]; }
    public class RowBuilder {
        private final Object[] row; private int i;
        RowBuilder(Object[] row) { this.row = row; }
        public RowBuilder add(Object v) { row[i++] = n(v); return this; }
        public RowBuilder add(String column, Object v) { for (int k = 0; k < mColumns.length; k++) if (mColumns[k].equals(column)) row[k] = n(v); return this; }
    }
}
