package android.app;

import android.content.*;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.*;

public class Application extends ContextWrapper implements ComponentCallbacks2 {
    public interface ActivityLifecycleCallbacks {
        default void onActivityPreCreated(Activity a, Bundle b) {}
        void onActivityCreated(Activity a, Bundle b);
        default void onActivityPostCreated(Activity a, Bundle b) {}
        default void onActivityPreStarted(Activity a) {}
        void onActivityStarted(Activity a);
        default void onActivityPostStarted(Activity a) {}
        default void onActivityPreResumed(Activity a) {}
        void onActivityResumed(Activity a);
        default void onActivityPostResumed(Activity a) {}
        default void onActivityPrePaused(Activity a) {}
        void onActivityPaused(Activity a);
        default void onActivityPostPaused(Activity a) {}
        default void onActivityPreStopped(Activity a) {}
        void onActivityStopped(Activity a);
        default void onActivityPostStopped(Activity a) {}
        default void onActivityPreSaveInstanceState(Activity a, Bundle b) {}
        void onActivitySaveInstanceState(Activity a, Bundle b);
        default void onActivityPostSaveInstanceState(Activity a, Bundle b) {}
        default void onActivityPreDestroyed(Activity a) {}
        void onActivityDestroyed(Activity a);
        default void onActivityPostDestroyed(Activity a) {}
    }
    public interface OnProvideAssistDataListener { void onProvideAssistData(Activity a, Bundle data); }
    private final List<ActivityLifecycleCallbacks> mCallbacks = new ArrayList<ActivityLifecycleCallbacks>();
    private final List<ComponentCallbacks> mComponentCallbacks = new ArrayList<ComponentCallbacks>();

    public Application() { super(null); }
    /** as Android's attach(): the app's attachBaseContext runs first (locale wrappers, crash reporters, DI set-up) */
    public final void lab$attach() { attachBaseContext(new Context() {}); }
    /** the context the app passed to attachBaseContext (Android: its ContextImpl or the app's wrapper of it); an app
     *  that answers getResources from getBaseContext() (Chromium) would loop if this were the app itself */
    @Override public Context getBaseContext() { Context b = super.getBaseContext(); return b != null ? b : this; }
    public void onCreate() {}
    public void onTerminate() {}
    public void onConfigurationChanged(Configuration c) { for (ComponentCallbacks cb : new ArrayList<ComponentCallbacks>(mComponentCallbacks)) cb.onConfigurationChanged(c); }
    public void onLowMemory() { for (ComponentCallbacks cb : new ArrayList<ComponentCallbacks>(mComponentCallbacks)) cb.onLowMemory(); }
    public void onTrimMemory(int level) { for (ComponentCallbacks cb : new ArrayList<ComponentCallbacks>(mComponentCallbacks)) if (cb instanceof ComponentCallbacks2) ((ComponentCallbacks2) cb).onTrimMemory(level); }
    public void registerComponentCallbacks(ComponentCallbacks cb) { mComponentCallbacks.add(cb); }
    public void unregisterComponentCallbacks(ComponentCallbacks cb) { mComponentCallbacks.remove(cb); }
    public void registerActivityLifecycleCallbacks(ActivityLifecycleCallbacks cb) { if (!(((Object) cb) instanceof Application.ActivityLifecycleCallbacks)) { lab.droid.Droid.missing("lifecycle callback that isn't one (R8 dropped its class): " + ((Object) cb).getClass().getName()); return; } mCallbacks.add(cb); }
    public void unregisterActivityLifecycleCallbacks(ActivityLifecycleCallbacks cb) { mCallbacks.remove(cb); }
    public void registerOnProvideAssistDataListener(OnProvideAssistDataListener l) {}
    public void unregisterOnProvideAssistDataListener(OnProvideAssistDataListener l) {}
    public List<ActivityLifecycleCallbacks> lab$callbacks() { return mCallbacks; }
    public static String getProcessName() { return lab.droid.Droid.res.pkg; }
}
