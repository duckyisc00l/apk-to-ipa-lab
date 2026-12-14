package android.database;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.Bundle;

/** Cursor position logic and type conversions; subclasses supply rows through {@link #lab$value}. */
public abstract class AbstractCursor implements CrossProcessCursor {
    protected int mPos = -1;
    protected boolean mClosed;
    protected ContentResolver mContentResolver;
    private Uri mNotifyUri;
    private Bundle mExtras = Bundle.EMPTY;
    private final DataSetObservable mDataSetObservable = new DataSetObservable();
    private final ContentObservable mContentObservable = new ContentObservable();

    public abstract int getCount();
    public abstract String[] getColumnNames();
    /** the raw value at the current row: null, Long, Double, String or byte[] */
    protected Object lab$value(int column) { throw new UnsupportedOperationException(); }

    public String getString(int c) { Object v = val(c); return v == null ? null : v instanceof byte[] ? new String((byte[]) v) : v instanceof Double ? fmt((Double) v) : v.toString(); }
    public short getShort(int c) { return (short) getLong(c); }
    public int getInt(int c) { return (int) getLong(c); }
    public long getLong(int c) {
        Object v = val(c);
        if (v == null) return 0; if (v instanceof Number) return ((Number) v).longValue();
        return (long) parse(v.toString());
    }
    public float getFloat(int c) { return (float) getDouble(c); }
    public double getDouble(int c) { Object v = val(c); if (v == null) return 0; if (v instanceof Number) return ((Number) v).doubleValue(); return parse(v.toString()); }
    public byte[] getBlob(int c) { Object v = val(c); return v == null ? null : v instanceof byte[] ? (byte[]) v : v.toString().getBytes(); }
    public int getType(int c) {
        Object v = val(c);
        return v == null ? FIELD_TYPE_NULL : v instanceof Long || v instanceof Integer || v instanceof Short || v instanceof Byte ? FIELD_TYPE_INTEGER
            : v instanceof Number ? FIELD_TYPE_FLOAT : v instanceof byte[] ? FIELD_TYPE_BLOB : FIELD_TYPE_STRING;
    }
    public boolean isNull(int c) { return val(c) == null; }
    private Object val(int c) {
        checkPosition();
        if (c < 0 || c >= getColumnCount()) throw new CursorIndexOutOfBoundsException("column " + c + " of " + getColumnCount());
        return lab$value(c);
    }
    /** like sqlite3's text-to-number: the leading number, 0 if none */
    static double parse(String s) {
        s = s.trim(); int i = 0; if (i < s.length() && (s.charAt(i) == '-' || s.charAt(i) == '+')) i++;
        while (i < s.length() && (Character.isDigit(s.charAt(i)) || s.charAt(i) == '.' || s.charAt(i) == 'e' || s.charAt(i) == 'E')) i++;
        try { return i == 0 ? 0 : Double.parseDouble(s.substring(0, i)); } catch (NumberFormatException e) { return 0; }
    }
    static String fmt(double d) { return d == Math.rint(d) && Math.abs(d) < 1e15 ? String.valueOf(d) : String.valueOf(d); }

    public void copyStringToBuffer(int c, CharArrayBuffer b) { String s = getString(c); if (s == null) { b.sizeCopied = 0; return; } char[] a = s.toCharArray(); b.data = a; b.sizeCopied = a.length; }
    public int getColumnCount() { return getColumnNames().length; }
    public int getColumnIndex(String name) {
        int dot = name.lastIndexOf('.'); if (dot >= 0 && name.indexOf('(') < 0) name = name.substring(dot + 1);
        String[] cols = getColumnNames();
        for (int i = 0; i < cols.length; i++) if (cols[i].equalsIgnoreCase(name)) return i;
        return -1;
    }
    public int getColumnIndexOrThrow(String name) { int i = getColumnIndex(name); if (i < 0) throw new IllegalArgumentException("column '" + name + "' does not exist. Available columns: " + java.util.Arrays.toString(getColumnNames())); return i; }
    public String getColumnName(int c) { return getColumnNames()[c]; }

    public final int getPosition() { return mPos; }
    public final boolean moveToPosition(int position) {
        int count = getCount();
        if (position >= count) { mPos = count; return false; }
        if (position < 0) { mPos = -1; return false; }
        if (position == mPos) return true;
        boolean ok = onMove(mPos, position);
        if (!ok) mPos = -1; else mPos = position;
        return ok;
    }
    public boolean onMove(int oldPosition, int newPosition) { return true; }
    public final boolean move(int offset) { return moveToPosition(mPos + offset); }
    public final boolean moveToFirst() { return moveToPosition(0); }
    public final boolean moveToLast() { return moveToPosition(getCount() - 1); }
    public final boolean moveToNext() { return moveToPosition(mPos + 1); }
    public final boolean moveToPrevious() { return moveToPosition(mPos - 1); }
    public final boolean isFirst() { return mPos == 0 && getCount() != 0; }
    public final boolean isLast() { int c = getCount(); return mPos == c - 1 && c != 0; }
    public final boolean isBeforeFirst() { return getCount() == 0 || mPos == -1; }
    public final boolean isAfterLast() { return getCount() == 0 || mPos == getCount(); }
    protected void checkPosition() {
        if (mPos < 0 || mPos >= getCount()) throw new CursorIndexOutOfBoundsException(mPos, getCount());
    }

    @Deprecated public void deactivate() { mDataSetObservable.notifyInvalidated(); }
    @Deprecated public boolean requery() { mDataSetObservable.notifyChanged(); return true; }
    public void close() { mClosed = true; mContentObservable.unregisterAll(); mDataSetObservable.notifyInvalidated(); }
    public boolean isClosed() { return mClosed; }
    public void registerContentObserver(ContentObserver o) { mContentObservable.registerObserver(o); }
    public void unregisterContentObserver(ContentObserver o) { if (!mClosed) mContentObservable.unregisterObserver(o); }
    public void registerDataSetObserver(DataSetObserver o) { mDataSetObservable.registerObserver(o); }
    public void unregisterDataSetObserver(DataSetObserver o) { mDataSetObservable.unregisterObserver(o); }
    protected void onChange(boolean selfChange) { mContentObservable.dispatchChange(selfChange, null); }
    public void setNotificationUri(ContentResolver cr, Uri uri) { mContentResolver = cr; mNotifyUri = uri; }
    public Uri getNotificationUri() { return mNotifyUri; }
    public boolean getWantsAllOnMoveCalls() { return false; }
    public void setExtras(Bundle extras) { mExtras = extras == null ? Bundle.EMPTY : extras; }
    public Bundle getExtras() { return mExtras; }
    public Bundle respond(Bundle extras) { return Bundle.EMPTY; }
    public CursorWindow getWindow() { return null; }
    public void fillWindow(int position, CursorWindow window) {}
    @Override protected void finalize() throws Throwable { super.finalize(); }
}
