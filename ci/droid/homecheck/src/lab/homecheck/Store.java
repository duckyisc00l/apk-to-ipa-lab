package lab.homecheck;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;

/** The count and the last shared text, kept where the app, its widget and its share target all see them. */
final class Store {
    static SharedPreferences prefs(Context c) { return c.getSharedPreferences("home", Context.MODE_PRIVATE); }
    static int count(Context c) { return prefs(c).getInt("count", 0); }
    static void add(Context c) { prefs(c).edit().putInt("count", count(c) + 1).commit(); refresh(c); }
    static String shared(Context c) { return prefs(c).getString("shared", ""); }
    static void share(Context c, String s) { prefs(c).edit().putString("shared", s).commit(); refresh(c); }
    static void refresh(Context c) {
        AppWidgetManager m = AppWidgetManager.getInstance(c);
        int[] ids = m.getAppWidgetIds(new ComponentName(c, CountWidget.class));
        if (ids.length > 0) new CountWidget().onUpdate(c, m, ids);
    }
}
