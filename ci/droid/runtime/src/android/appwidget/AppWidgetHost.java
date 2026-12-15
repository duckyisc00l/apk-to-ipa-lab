package android.appwidget;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/**
 * A launcher's host for other apps' home-screen widgets. iOS gives an app no way to show another app's widgets, so
 * a host here has no widgets to offer (AppWidgetManager lists no providers): ids can be allocated and freed, and a
 * view created for one is an empty frame, so a launcher's home screen opens and its widget area stays empty.
 */
public class AppWidgetHost {
    private static int sNextId = 1;
    private final Context mContext;
    private final int mHostId;
    private final List<Integer> mIds = new ArrayList<Integer>();
    public AppWidgetHost(Context context, int hostId) { mContext = context; mHostId = hostId; }
    public void startListening() {}
    public void stopListening() {}
    public int allocateAppWidgetId() { synchronized (AppWidgetHost.class) { int id = sNextId++; mIds.add(id); return id; } }
    public final void startAppWidgetConfigureActivityForResult(android.app.Activity activity, int appWidgetId, int intentFlags, int requestCode, android.os.Bundle options) {
        throw new android.content.ActivityNotFoundException("no widget configuration screen: other apps' widgets aren't available on iPhone");
    }
    public int[] getAppWidgetIds() { int[] a = new int[mIds.size()]; for (int i = 0; i < a.length; i++) a[i] = mIds.get(i); return a; }
    public void deleteAppWidgetId(int id) { mIds.remove((Integer) id); }
    public void deleteHost() { mIds.clear(); }
    public static void deleteAllHosts() {}
    public final AppWidgetHostView createView(Context context, int appWidgetId, AppWidgetProviderInfo appWidget) {
        AppWidgetHostView v = onCreateView(context, appWidgetId, appWidget);
        v.setAppWidget(appWidgetId, appWidget);
        return v;
    }
    protected AppWidgetHostView onCreateView(Context context, int appWidgetId, AppWidgetProviderInfo appWidget) { return new AppWidgetHostView(context); }
    protected void onProviderChanged(int appWidgetId, AppWidgetProviderInfo appWidget) {}
    protected void onProvidersChanged() {}
    public void onAppWidgetRemoved(int appWidgetId) {}
    protected void clearViews() {}
}
