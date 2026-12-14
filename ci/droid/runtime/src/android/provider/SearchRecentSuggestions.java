package android.provider;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;

/** Saves and clears recent searches in the app's SearchRecentSuggestionsProvider. */
public class SearchRecentSuggestions {
    public static final String[] QUERIES_PROJECTION_1LINE = {"_id", "date", "query", "display1"}, QUERIES_PROJECTION_2LINE = {"_id", "date", "query", "display1", "display2"};
    public static final int QUERIES_PROJECTION_DATE_INDEX = 1, QUERIES_PROJECTION_QUERY_INDEX = 2, QUERIES_PROJECTION_DISPLAY1_INDEX = 3, QUERIES_PROJECTION_DISPLAY2_INDEX = 4;
    private static final int MAX_HISTORY_COUNT = 250;
    private final Context mContext; private final Uri mUri; private final boolean mTwoLines;
    public SearchRecentSuggestions(Context c, String authority, int mode) {
        if (authority == null || (mode & android.content.SearchRecentSuggestionsProvider.DATABASE_MODE_QUERIES) == 0) throw new IllegalArgumentException();
        mContext = c; mTwoLines = (mode & android.content.SearchRecentSuggestionsProvider.DATABASE_MODE_2LINES) != 0;
        mUri = Uri.parse("content://" + authority + "/suggestions");
    }
    public void saveRecentQuery(final String query, final String line2) {
        if (query == null || query.trim().isEmpty()) return;
        if (!mTwoLines && line2 != null && !line2.isEmpty()) throw new IllegalArgumentException();
        new Thread("SearchSuggestions") { public void run() {
            try {
                ContentValues v = new ContentValues();
                v.put("display1", query); if (mTwoLines) v.put("display2", line2);
                v.put("query", query); v.put("date", System.currentTimeMillis());
                mContext.getContentResolver().insert(mUri, v);
                truncateHistory(mContext.getContentResolver(), MAX_HISTORY_COUNT);
            } catch (RuntimeException e) { android.util.Log.e("SearchSuggestions", "saveRecentQuery", e); }
        }}.start();
    }
    public void clearHistory() { truncateHistory(mContext.getContentResolver(), 0); }
    protected void truncateHistory(android.content.ContentResolver cr, int maxEntries) {
        String sel = maxEntries > 0 ? "_id IN (SELECT _id FROM suggestions ORDER BY date DESC LIMIT -1 OFFSET " + maxEntries + ")" : null;
        cr.delete(mUri, sel, null);
    }
}
