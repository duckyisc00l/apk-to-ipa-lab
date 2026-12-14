package android.appwidget;

import android.content.ComponentName;

public class AppWidgetProviderInfo {
    public static final int RESIZE_NONE = 0, RESIZE_HORIZONTAL = 1, RESIZE_VERTICAL = 2, RESIZE_BOTH = 3;
    public static final int WIDGET_CATEGORY_HOME_SCREEN = 1, WIDGET_CATEGORY_KEYGUARD = 2, WIDGET_CATEGORY_SEARCHBOX = 4;
    public ComponentName provider, configure;
    public int minWidth, minHeight, minResizeWidth, minResizeHeight, maxResizeWidth, maxResizeHeight, targetCellWidth, targetCellHeight;
    public int updatePeriodMillis, initialLayout, initialKeyguardLayout, icon, previewImage, previewLayout, autoAdvanceViewId, resizeMode, widgetCategory, widgetFeatures;
    @Deprecated public String label;
    public AppWidgetProviderInfo() {}
    public String loadLabel(android.content.pm.PackageManager pm) { return label; }
}
