package android.app;

/** The search framework: an app's own search activity gets ACTION_SEARCH from the runtime; system-wide search doesn't exist on iPhone. */
public class SearchManager implements android.content.DialogInterface.OnDismissListener, android.content.DialogInterface.OnCancelListener {
    public static final String QUERY = "query", USER_QUERY = "user_query", APP_DATA = "app_data", EXTRA_DATA_KEY = "intent_extra_data_key",
            ACTION_KEY = "action_key", ACTION_MSG = "action_msg", EXTRA_SELECT_QUERY = "select_query", EXTRA_NEW_SEARCH = "new_search",
            SUGGEST_URI_PATH_QUERY = "search_suggest_query", SUGGEST_MIME_TYPE = "vnd.android.cursor.dir/vnd.android.search.suggest",
            SUGGEST_URI_PATH_SHORTCUT = "search_suggest_shortcut", SHORTCUT_MIME_TYPE = "vnd.android.cursor.item/vnd.android.search.suggest",
            SUGGEST_COLUMN_FORMAT = "suggest_format", SUGGEST_COLUMN_TEXT_1 = "suggest_text_1", SUGGEST_COLUMN_TEXT_2 = "suggest_text_2",
            SUGGEST_COLUMN_TEXT_2_URL = "suggest_text_2_url", SUGGEST_COLUMN_ICON_1 = "suggest_icon_1", SUGGEST_COLUMN_ICON_2 = "suggest_icon_2",
            SUGGEST_COLUMN_INTENT_ACTION = "suggest_intent_action", SUGGEST_COLUMN_INTENT_DATA = "suggest_intent_data",
            SUGGEST_COLUMN_INTENT_EXTRA_DATA = "suggest_intent_extra_data", SUGGEST_COLUMN_INTENT_DATA_ID = "suggest_intent_data_id",
            SUGGEST_COLUMN_QUERY = "suggest_intent_query", SUGGEST_COLUMN_SHORTCUT_ID = "suggest_shortcut_id",
            SUGGEST_COLUMN_SPINNER_WHILE_REFRESHING = "suggest_spinner_while_refreshing", SUGGEST_NEVER_MAKE_SHORTCUT = "_-1",
            SUGGEST_PARAMETER_LIMIT = "limit", INTENT_ACTION_GLOBAL_SEARCH = "android.search.action.GLOBAL_SEARCH",
            INTENT_ACTION_SEARCH_SETTINGS = "android.search.action.SEARCH_SETTINGS", INTENT_ACTION_WEB_SEARCH_SETTINGS = "android.search.action.WEB_SEARCH_SETTINGS",
            INTENT_ACTION_SEARCHABLES_CHANGED = "android.search.action.SEARCHABLES_CHANGED", INTENT_ACTION_SEARCH_SETTINGS_CHANGED = "android.search.action.SETTINGS_CHANGED",
            INTENT_GLOBAL_SEARCH_ACTIVITY_CHANGED = "android.search.action.GLOBAL_SEARCH_ACTIVITY_CHANGED";
    public static final char MENU_KEY = 's'; public static final int MENU_KEYCODE = android.view.KeyEvent.KEYCODE_S, FLAG_QUERY_REFINEMENT = 1;
    public interface OnDismissListener { void onDismiss(); }
    public interface OnCancelListener { void onCancel(); }
    private OnDismissListener mDismiss; private OnCancelListener mCancel;
    public android.app.SearchableInfo getSearchableInfo(android.content.ComponentName c) { return null; }
    public java.util.List<android.app.SearchableInfo> getSearchablesInGlobalSearch() { return new java.util.ArrayList<android.app.SearchableInfo>(); }
    public android.content.ComponentName getGlobalSearchActivity() { return null; }
    public android.content.ComponentName getWebSearchActivity() { return null; }
    public void startSearch(String initialQuery, boolean selectInitialQuery, android.content.ComponentName launch, android.os.Bundle appSearchData, boolean globalSearch) {}
    public void triggerSearch(String query, android.content.ComponentName launch, android.os.Bundle appSearchData) {}
    public void stopSearch() {}
    public void setOnDismissListener(OnDismissListener l) { mDismiss = l; }
    public void setOnCancelListener(OnCancelListener l) { mCancel = l; }
    public void onDismiss(android.content.DialogInterface d) { if (mDismiss != null) mDismiss.onDismiss(); }
    public void onCancel(android.content.DialogInterface d) { if (mCancel != null) mCancel.onCancel(); }
}
