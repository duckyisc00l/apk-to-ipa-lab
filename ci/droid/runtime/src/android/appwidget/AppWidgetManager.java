package android.appwidget;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.widget.RemoteViews;
import java.util.*;
import lab.droid.Widgets;

/**
 * Home screen widgets, as iPhone widgets (lab.droid.Widgets): each of the app's widget providers has one widget per
 * iPhone size (small, medium, large), and what the app draws into them shows in the app's iPhone widget.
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

    public int[] getAppWidgetIds(ComponentName provider) { return provider == null ? new int[0] : Widgets.placedIds(provider.getClassName()); }
    public List<AppWidgetProviderInfo> getInstalledProviders() { return Widgets.infos(); }
    public List<AppWidgetProviderInfo> getInstalledProviders(int category) { return Widgets.infos(); }
    public List<AppWidgetProviderInfo> getInstalledProvidersForProfile(android.os.UserHandle user) { return Widgets.infos(); }
    public List<AppWidgetProviderInfo> getInstalledProvidersForPackage(String pkg, android.os.UserHandle user) { return Widgets.infos(); }
    public AppWidgetProviderInfo getAppWidgetInfo(int id) { return Widgets.info(id); }
    public Bundle getAppWidgetOptions(int id) { return Widgets.options(id); }
    public void updateAppWidgetOptions(int id, Bundle options) {}
    public void updateAppWidget(int id, RemoteViews views) { Widgets.update(id, views, false); }
    public void updateAppWidget(int[] ids, RemoteViews views) { if (ids != null) for (int id : ids) updateAppWidget(id, views); }
    public void updateAppWidget(ComponentName provider, RemoteViews views) { updateAppWidget(getAppWidgetIds(provider), views); }
    public void partiallyUpdateAppWidget(int id, RemoteViews views) { Widgets.update(id, views, true); }
    public void partiallyUpdateAppWidget(int[] ids, RemoteViews views) { if (ids != null) for (int id : ids) partiallyUpdateAppWidget(id, views); }
    public void notifyAppWidgetViewDataChanged(int id, int viewId) { Widgets.changed(id); }
    public void notifyAppWidgetViewDataChanged(int[] ids, int viewId) { if (ids != null) for (int id : ids) Widgets.changed(id); }
    public void updateAppWidgetProviderInfo(ComponentName provider, String metaDataKey) {}
    public boolean bindAppWidgetIdIfAllowed(int id, ComponentName provider) { return false; }
    /** an iPhone widget is added from the home screen, not by the app */
    public boolean isRequestPinAppWidgetSupported() { return false; }
    public boolean requestPinAppWidget(ComponentName provider, Bundle extras, android.app.PendingIntent success) { return false; }
}
