package android.appwidget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/** Home-screen widgets. iPhone widgets are a separate WidgetKit extension, so these broadcasts never arrive; the class is here so apps that ship one start. */
public class AppWidgetProvider extends BroadcastReceiver {
    public AppWidgetProvider() {}
    public void onReceive(Context c, Intent i) {
        String a = i.getAction(); Bundle x = i.getExtras();
        if (AppWidgetManager.ACTION_APPWIDGET_UPDATE.equals(a)) { int[] ids = x == null ? null : x.getIntArray(AppWidgetManager.EXTRA_APPWIDGET_IDS); if (ids != null && ids.length > 0) onUpdate(c, AppWidgetManager.getInstance(c), ids); }
        else if (AppWidgetManager.ACTION_APPWIDGET_DELETED.equals(a)) { if (x != null && x.containsKey(AppWidgetManager.EXTRA_APPWIDGET_ID)) onDeleted(c, new int[] { x.getInt(AppWidgetManager.EXTRA_APPWIDGET_ID) }); }
        else if (AppWidgetManager.ACTION_APPWIDGET_OPTIONS_CHANGED.equals(a)) { if (x != null) onAppWidgetOptionsChanged(c, AppWidgetManager.getInstance(c), x.getInt(AppWidgetManager.EXTRA_APPWIDGET_ID), x.getBundle(AppWidgetManager.EXTRA_APPWIDGET_OPTIONS)); }
        else if (AppWidgetManager.ACTION_APPWIDGET_ENABLED.equals(a)) onEnabled(c);
        else if (AppWidgetManager.ACTION_APPWIDGET_DISABLED.equals(a)) onDisabled(c);
        else if (AppWidgetManager.ACTION_APPWIDGET_RESTORED.equals(a)) { if (x != null) { int[] o = x.getIntArray(AppWidgetManager.EXTRA_APPWIDGET_OLD_IDS), n = x.getIntArray(AppWidgetManager.EXTRA_APPWIDGET_IDS); if (o != null && n != null) { onRestored(c, o, n); onUpdate(c, AppWidgetManager.getInstance(c), n); } } }
    }
    public void onUpdate(Context c, AppWidgetManager m, int[] ids) {}
    public void onAppWidgetOptionsChanged(Context c, AppWidgetManager m, int id, Bundle opts) {}
    public void onDeleted(Context c, int[] ids) {}
    public void onEnabled(Context c) {}
    public void onDisabled(Context c) {}
    public void onRestored(Context c, int[] oldIds, int[] newIds) {}
}
