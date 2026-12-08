package android.appwidget;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.widget.RemoteViews;
import java.util.*;

/**
 * Home-screen widgets. An iPhone app has no Android widget host, so there are never any placed widgets: apps that
 * refresh theirs on start see none and carry on.
 */
public class AppWidgetManager {
    public static final String ACTION_APPWIDGET_UPDATE = "android.appwidget.action.APPWIDGET_UPDATE", ACTION_APPWIDGET_DELETED = "android.appwidget.action.APPWIDGET_DELETED",
        ACTION_APPWIDGET_ENABLED = "android.appwidget.action.APPWIDGET_ENABLED", ACTION_APPWIDGET_DISABLED = "android.appwidget.action.APPWIDGET_DISABLED",
        ACTION_APPWIDGET_OPTIONS_CHANGED = "android.appwidget.action.APPWIDGET_UPDATE_OPTIONS", ACTION_APPWIDGET_CONFIGURE = "android.appwidget.action.APPWIDGET_CONFIGURE",
        ACTION_APPWIDGET_PICK = "android.appwidget.action.APPWIDGET_PICK", ACTION_APPWIDGET_BIND = "android.appwidget.action.APPWIDGET_BIND",
        ACTION_APPWIDGET_RESTORED = "android.appwidget.action.APPWIDGET_RESTORED", ACTION_APPWIDGET_HOST_RESTORED = "android.appwidget.action.APPWIDGET_HOST_RESTORED";
    public static final String EXTRA_APPWIDGET_OLD_IDS = "appWidgetOldIds";
    public static final String EXTRA_APPWIDGET_ID = "appWidgetId", EXTRA_APPWIDGET_IDS = "appWidgetIds", EXTRA_APPWIDGET_OPTIONS = "appWidgetOptions", EXTRA_APPWIDGET_PROVIDER = "appWidgetProvider";
    public static final String OPTION_APPWIDGET_MIN_WIDTH = "appWidgetMinWidth", OPTION_APPWIDGET_MIN_HEIGHT = "appWidgetMinHeight", OPTION_APPWIDGET_MAX_WIDTH = "appWidgetMaxWidth",
        OPTION_APPWIDGET_MAX_HEIGHT = "appWidgetMaxHeight", OPTION_APPWIDGET_HOST_CATEGORY = "appWidgetCategory", OPTION_APPWIDGET_SIZES = "appWidgetSizes";
    public static final int INVALID_APPWIDGET_ID = 0;
    private static AppWidgetManager sInstance;
    AppWidgetManager() {}
    public static synchronized AppWidgetManager getInstance(Context c) { if (sInstance == null) sInstance = new AppWidgetManager(); return sInstance; }

    public int[] getAppWidgetIds(ComponentName provider) { return new int[0]; }
    public List<AppWidgetProviderInfo> getInstalledProviders() { return new ArrayList<AppWidgetProviderInfo>(); }
    public List<AppWidgetProviderInfo> getInstalledProvidersForPackage(String pkg, android.os.UserHandle user) { return new ArrayList<AppWidgetProviderInfo>(); }
    public AppWidgetProviderInfo getAppWidgetInfo(int id) { return null; }
    public Bundle getAppWidgetOptions(int id) { return new Bundle(); }
    public void updateAppWidgetOptions(int id, Bundle options) {}
    public void updateAppWidget(int id, RemoteViews views) {}
    public void updateAppWidget(int[] ids, RemoteViews views) {}
    public void updateAppWidget(ComponentName provider, RemoteViews views) {}
    public void partiallyUpdateAppWidget(int id, RemoteViews views) {}
    public void partiallyUpdateAppWidget(int[] ids, RemoteViews views) {}
    public void notifyAppWidgetViewDataChanged(int id, int viewId) {}
    public void notifyAppWidgetViewDataChanged(int[] ids, int viewId) {}
    public boolean isRequestPinAppWidgetSupported() { return false; }
    public boolean requestPinAppWidget(ComponentName provider, Bundle extras, android.app.PendingIntent success) { return false; }
}
