package android.widget;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;

public abstract class CursorAdapter extends BaseAdapter implements Filterable {
    public static final int FLAG_AUTO_REQUERY = 1, FLAG_REGISTER_CONTENT_OBSERVER = 2;
    protected boolean mDataValid, mAutoRequery;
    protected Cursor mCursor; protected Context mContext; protected int mRowIDColumn;
    protected ContentObserver mChangeObserver; protected DataSetObserver mDataSetObserver;
    protected FilterQueryProvider mFilterQueryProvider;

    @Deprecated public CursorAdapter(Context c, Cursor cursor) { init(c, cursor, FLAG_AUTO_REQUERY); }
    public CursorAdapter(Context c, Cursor cursor, boolean autoRequery) { init(c, cursor, autoRequery ? FLAG_AUTO_REQUERY : FLAG_REGISTER_CONTENT_OBSERVER); }
    public CursorAdapter(Context c, Cursor cursor, int flags) { init(c, cursor, flags); }
    @Deprecated protected void init(Context c, Cursor cursor, boolean autoRequery) { init(c, cursor, autoRequery ? FLAG_AUTO_REQUERY : FLAG_REGISTER_CONTENT_OBSERVER); }
    void init(Context c, Cursor cursor, int flags) {
        mAutoRequery = (flags & FLAG_AUTO_REQUERY) != 0; mContext = c;
        mDataSetObserver = new DataSetObserver() {
            @Override public void onChanged() { mDataValid = true; notifyDataSetChanged(); }
            @Override public void onInvalidated() { mDataValid = false; notifyDataSetInvalidated(); }
        };
        mCursor = cursor; mDataValid = cursor != null; mRowIDColumn = mDataValid ? cursor.getColumnIndex("_id") : -1;
        if (cursor != null) cursor.registerDataSetObserver(mDataSetObserver);
    }
    public Cursor getCursor() { return mCursor; }
    public int getCount() { return mDataValid && mCursor != null ? mCursor.getCount() : 0; }
    public Object getItem(int position) { if (mDataValid && mCursor != null) { mCursor.moveToPosition(position); return mCursor; } return null; }
    public long getItemId(int position) { if (mDataValid && mCursor != null && mCursor.moveToPosition(position)) return mRowIDColumn >= 0 ? mCursor.getLong(mRowIDColumn) : position; return 0; }
    @Override public boolean hasStableIds() { return true; }
    public View getView(int position, View convertView, ViewGroup parent) {
        if (!mDataValid) throw new IllegalStateException("this should only be called when the cursor is valid");
        if (!mCursor.moveToPosition(position)) throw new IllegalStateException("couldn't move cursor to position " + position);
        View v = convertView == null ? newView(mContext, mCursor, parent) : convertView;
        bindView(v, mContext, mCursor);
        return v;
    }
    @Override public View getDropDownView(int position, View convertView, ViewGroup parent) {
        if (!mDataValid || !mCursor.moveToPosition(position)) return null;
        View v = convertView == null ? newDropDownView(mContext, mCursor, parent) : convertView;
        bindView(v, mContext, mCursor);
        return v;
    }
    public abstract View newView(Context c, Cursor cursor, ViewGroup parent);
    public View newDropDownView(Context c, Cursor cursor, ViewGroup parent) { return newView(c, cursor, parent); }
    public abstract void bindView(View view, Context c, Cursor cursor);
    public void changeCursor(Cursor cursor) { Cursor old = swapCursor(cursor); if (old != null) old.close(); }
    public Cursor swapCursor(Cursor newCursor) {
        if (newCursor == mCursor) return null;
        Cursor old = mCursor;
        if (old != null && mDataSetObserver != null) old.unregisterDataSetObserver(mDataSetObserver);
        mCursor = newCursor;
        if (newCursor != null) { newCursor.registerDataSetObserver(mDataSetObserver); mRowIDColumn = newCursor.getColumnIndex("_id"); mDataValid = true; notifyDataSetChanged(); }
        else { mRowIDColumn = -1; mDataValid = false; notifyDataSetInvalidated(); }
        return old;
    }
    public CharSequence convertToString(Cursor cursor) { return cursor == null ? "" : cursor.toString(); }
    public Cursor runQueryOnBackgroundThread(CharSequence constraint) { return mFilterQueryProvider != null ? mFilterQueryProvider.runQuery(constraint) : mCursor; }
    public Filter getFilter() {
        return new Filter() {
            @Override protected FilterResults performFiltering(CharSequence c) { FilterResults r = new FilterResults(); Cursor cur = runQueryOnBackgroundThread(c); r.values = cur; r.count = cur == null ? 0 : cur.getCount(); return r; }
            @Override protected void publishResults(CharSequence c, FilterResults r) { if (r.values != null && r.values != mCursor) changeCursor((Cursor) r.values); }
            @Override public CharSequence convertResultToString(Object v) { return convertToString((Cursor) v); }
        };
    }
    public FilterQueryProvider getFilterQueryProvider() { return mFilterQueryProvider; }
    public void setFilterQueryProvider(FilterQueryProvider p) { mFilterQueryProvider = p; }
    protected void onContentChanged() { if (mAutoRequery && mCursor != null && !mCursor.isClosed()) mDataValid = mCursor.requery(); }
}
