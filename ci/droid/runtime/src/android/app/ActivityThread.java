package android.app;

import android.content.Context;

/** Android's hidden main-thread object. Many libraries (AndroidUtilCode, Glide helpers, crash reporters, Shizuku) find
 *  the Application through it by reflection before anyone hands them a Context. The runtime has one app in one process,
 *  so this one answers from that. */
public final class ActivityThread {
    private static final ActivityThread sCurrentActivityThread = new ActivityThread();
    Application mInitialApplication;
    final java.util.ArrayList<Application> mAllApplications = new java.util.ArrayList<Application>();
    /** keyed by token on Android; left empty here (no activity records outside the runtime's own stack) */
    final android.util.ArrayMap<Object, Object> mActivities = new android.util.ArrayMap<Object, Object>();
    final Object mH = null;
    private ActivityThread() {}
    public static ActivityThread currentActivityThread() { return sCurrentActivityThread; }
    public static ActivityThread systemMain() { return sCurrentActivityThread; }
    public static Application currentApplication() { return lab.droid.Droid.app; }
    public static String currentPackageName() { return lab.droid.Droid.res == null ? null : lab.droid.Droid.res.pkg; }
    public static String currentOpPackageName() { return currentPackageName(); }
    public static String currentProcessName() { return currentPackageName(); }
    public static boolean isSystem() { return false; }
    public Application getApplication() { return lab.droid.Droid.app; }
    public String getProcessName() { return currentProcessName(); }
    public Context getSystemContext() { return lab.droid.Droid.app; }
    public Context getSystemUiContext() { return lab.droid.Droid.app; }
    public android.os.Looper getLooper() { return android.os.Looper.getMainLooper(); }
    /** called by the runtime once the Application exists, so the fields read by reflection hold it too */
    public static void lab$app(Application a) {
        sCurrentActivityThread.mInitialApplication = a;
        sCurrentActivityThread.mAllApplications.clear(); if (a != null) sCurrentActivityThread.mAllApplications.add(a);
    }
}
