package android.content;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;

/** Recent searches kept in the app's own SQLite file, as Android's provider does (same table and columns). */
public class SearchRecentSuggestionsProvider extends ContentProvider {
    public static final int DATABASE_MODE_QUERIES = 1, DATABASE_MODE_2LINES = 2;
    private String mAuthority; private int mMode; private boolean mTwoLines;
    private SQLiteOpenHelper mHelper; private Uri mSuggestionsUri;

    protected void setupSuggestions(String authority, int mode) {
        if (authority == null || (mode & DATABASE_MODE_QUERIES) == 0) throw new IllegalArgumentException();
        mAuthority = authority; mMode = mode; mTwoLines = (mode & DATABASE_MODE_2LINES) != 0;
        mSuggestionsUri = Uri.parse("content://" + authority + "/suggestions");
    }
    @Override public boolean onCreate() {
        if (mAuthority == null) throw new IllegalArgumentException("Provider not configured");
        mHelper = new SQLiteOpenHelper(getContext(), "suggestions.db", null, 512 + mMode) {
            public void onCreate(SQLiteDatabase db) {
                db.execSQL("CREATE TABLE suggestions (_id INTEGER PRIMARY KEY,display1 TEXT UNIQUE ON CONFLICT REPLACE," + (mTwoLines ? "display2 TEXT," : "") + "query TEXT,date LONG);");
            }
            public void onUpgrade(SQLiteDatabase db, int o, int n) { db.execSQL("DROP TABLE IF EXISTS suggestions"); onCreate(db); }
        };
        return true;
    }
    @Override public Cursor query(Uri uri, String[] projection, String selection, String[] args, String sort) {
        SQLiteDatabase db = mHelper.getReadableDatabase();
        java.util.List<String> seg = uri.getPathSegments();
        if (seg.size() >= 1 && seg.get(0).equals("suggestions")) {
            Cursor c = db.query("suggestions", projection, selection, args, null, null, sort, null);
            c.setNotificationUri(getContext().getContentResolver(), uri);
            return c;
        }
        // the search framework's suggestion query: the newest searches first, filtered by what's typed
        String like = args == null || args.length == 0 || args[0] == null || args[0].isEmpty() ? null : "%" + args[0] + "%";
        String[] cols = mTwoLines
                ? new String[]{"0 AS suggest_format", "'android.resource://system/17301578' AS suggest_icon_1", "display1 AS suggest_text_1", "display2 AS suggest_text_2", "query AS suggest_intent_query", "_id"}
                : new String[]{"0 AS suggest_format", "'android.resource://system/17301578' AS suggest_icon_1", "display1 AS suggest_text_1", "query AS suggest_intent_query", "_id"};
        String where = like == null ? null : mTwoLines ? "display1 LIKE ? OR display2 LIKE ?" : "display1 LIKE ?";
        String[] wa = like == null ? null : mTwoLines ? new String[]{like, like} : new String[]{like};
        Cursor c = db.query("suggestions", cols, where, wa, null, null, "date DESC", null);
        c.setNotificationUri(getContext().getContentResolver(), uri);
        return c;
    }
    @Override public String getType(Uri uri) { return "vnd.android.cursor.dir/suggestion"; }
    @Override public Uri insert(Uri uri, ContentValues values) {
        long id = mHelper.getWritableDatabase().insert("suggestions", "query", values);
        Uri r = id > 0 ? Uri.withAppendedPath(mSuggestionsUri, String.valueOf(id)) : null;
        getContext().getContentResolver().notifyChange(uri, null);
        return r;
    }
    @Override public int delete(Uri uri, String selection, String[] args) {
        int n = mHelper.getWritableDatabase().delete("suggestions", selection, args);
        getContext().getContentResolver().notifyChange(uri, null);
        return n;
    }
    @Override public int update(Uri uri, ContentValues values, String selection, String[] args) { throw new UnsupportedOperationException("Not implemented"); }
}
