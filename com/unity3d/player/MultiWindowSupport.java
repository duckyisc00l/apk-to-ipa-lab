package com.unity3d.player;

/* JADX INFO: loaded from: classes.dex */
public class MultiWindowSupport {
    private static final java.lang.String RESIZABLE_WINDOW = "unity.allow-resizable-window";
    private static boolean s_LastMultiWindowMode = false;

    public static boolean getAllowResizableWindow(android.app.Activity activity) {
        try {
            return isInMultiWindowMode(activity) && activity.getPackageManager().getApplicationInfo(activity.getPackageName(), 128).metaData.getBoolean(RESIZABLE_WINDOW);
        } catch (java.lang.Exception unused) {
        }
    }

    static boolean isInMultiWindowMode(android.app.Activity activity) {
        if (com.unity3d.player.PlatformSupport.NOUGAT_SUPPORT) {
            return activity.isInMultiWindowMode();
        }
        return false;
    }

    public static boolean isMultiWindowModeChangedToTrue(android.app.Activity activity) {
        return !s_LastMultiWindowMode && isInMultiWindowMode(activity);
    }

    public static void saveMultiWindowMode(android.app.Activity activity) {
        s_LastMultiWindowMode = isInMultiWindowMode(activity);
    }
}
