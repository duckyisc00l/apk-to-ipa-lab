package android.appwidget;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.RemoteViews;

/** The frame a launcher puts another app's widget in; empty here (see AppWidgetHost). */
public class AppWidgetHostView extends FrameLayout {
    private int mId;
    private AppWidgetProviderInfo mInfo;
    public AppWidgetHostView(Context context) { super(context); }
    public AppWidgetHostView(Context context, int animationIn, int animationOut) { super(context); }
    public void setAppWidget(int appWidgetId, AppWidgetProviderInfo info) {
        mId = appWidgetId; mInfo = info;
        if (info != null && info.provider != null) {
            Rect p = getDefaultPaddingForWidget(getContext(), info.provider, null);
            setPadding(p.left, p.top, p.right, p.bottom);
        }
    }
    /** Android's default widget padding (8dp sides, 8dp top and bottom for apps targeting 14+, which is every app now) */
    public static Rect getDefaultPaddingForWidget(Context context, ComponentName component, Rect padding) {
        if (padding == null) padding = new Rect();
        float d = context == null ? 1f : context.getResources().getDisplayMetrics().density;
        int h = Math.round(8 * d), v = Math.round(8 * d);
        padding.set(h, v, h, v);
        return padding;
    }
    public int getAppWidgetId() { return mId; }
    public AppWidgetProviderInfo getAppWidgetInfo() { return mInfo; }
    public void updateAppWidgetSize(Bundle newOptions, int minWidth, int minHeight, int maxWidth, int maxHeight) {}
    public void updateAppWidgetSize(Bundle newOptions, java.util.List<android.util.SizeF> sizes) {}
    public void updateAppWidgetOptions(Bundle options) {}
    public void setExecutor(java.util.concurrent.Executor e) {}
    public void setOnLightBackground(boolean b) {}
    public void updateAppWidget(RemoteViews views) {}
    public void setColorResources(android.util.SparseIntArray colors) {}
    public void resetColorResources() {}
    protected void prepareView(android.view.View view) {}
    protected android.view.View getDefaultView() { return null; }
    protected android.view.View getErrorView() { return null; }
}
