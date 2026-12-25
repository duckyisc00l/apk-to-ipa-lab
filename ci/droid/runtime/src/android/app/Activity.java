package android.app;

import android.content.*;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.*;
import android.view.*;
import android.widget.*;
import java.util.*;
import lab.droid.*;

/** An Android screen. Its window is a native view tree; the runtime drives the lifecycle (create, start, resume, pause, stop, destroy). */
public class Activity extends ContextThemeWrapper implements LayoutInflater.Factory2, Window.Callback, KeyEvent.Callback, View.OnCreateContextMenuListener, ComponentCallbacks2 {
    public static final int RESULT_OK = -1, RESULT_CANCELED = 0, RESULT_FIRST_USER = 1;
    public static final int DEFAULT_KEYS_DISABLE = 0;
    protected static final int[] FOCUSED_STATE_SET = { 16842908 };

    private Application mApplication;
    private Intent mIntent;
    private Activity mCaller;
    private int mRequestCode = -1, mResultCode = RESULT_CANCELED, mOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED;
    private Intent mResultData;
    private Window mWindow;
    private ActionBar mActionBar;
    private CharSequence mTitle;
    private boolean mFinished, mDestroyed, mResumed, mStarted, mCreated;
    final boolean lab$resumed() { return mResumed; }
    private final List<Application.ActivityLifecycleCallbacks> mCallbacks = new ArrayList<Application.ActivityLifecycleCallbacks>();
    private LabMenu mMenu;
    private final Map<Integer, Dialog> mManagedDialogs = new HashMap<Integer, Dialog>();
    FragmentManager mFragments;

    public Activity() { super(); }

    // ---- runtime entry points ----
    public final void attach(Application app, Intent intent, Activity caller, int requestCode) {
        attachBaseContext(app);
        mApplication = app; mIntent = intent; mCaller = caller; mRequestCode = requestCode;
        Map<String, Object> info = lab$info();
        String theme = Res.str(info.get("theme")); if (theme == null) theme = Res.str(Droid.res.manifest.get("theme"));
        if (theme != null) { int id = Droid.res.refId(theme); if (id != 0) setTheme(id); }
        String label = Res.str(info.get("label")); if (label == null) label = Res.str(Droid.res.manifest.get("label"));
        mTitle = label == null ? "" : Droid.res.resolve(label) == null ? label : Res.unescape(String.valueOf(Droid.res.resolve(label)));
        String o = Res.str(info.get("orientation")); if (o != null) setRequestedOrientation(Res.parseInt(o));
        mWindow = new Window(this);
        mWindow.setCallback(this);
        mWindow.lab$setActionBarVisible(lab$wantsActionBar(theme));
    }
    /** a theme set in code before the content view (as apps switching from a splash theme do) decides the title bar too */
    @Override public void setTheme(int resid) {
        super.setTheme(resid);
        { String[] tn = Droid.res.name(resid); if (tn != null) Droid.res.activityTheme = tn[1]; }
        String[] n = Droid.res.name(resid);
        if (mWindow != null && n != null && !lab$contentSet) { mWindow.lab$setActionBarVisible(lab$wantsActionBar("@style/" + n[1])); mWindow.lab$themeChanged(); }
    }
    Map<String, Object> lab$info() { return Res.map(Res.map(Droid.res.manifest.get("activities")).get(getClass().getName())); }
    boolean lab$wantsActionBar(String theme) {
        String chain = String.valueOf(theme) + " " + Droid.res.manifest.get("themeParents") + " " + Res.map(lab$info()).get("themeParents")
            + " " + (theme == null ? "" : Droid.res.styleChain(theme.replace("@style/", "")));
        if (chain.contains("NoActionBar") || chain.contains("NoTitleBar") || chain.contains("Fullscreen") || chain.contains("AppCompat") || chain.contains("MaterialComponents") || chain.contains("Material3") || chain.contains("Theme.Design") || chain.contains("Translucent") || chain.contains("Wallpaper") || chain.contains("Dialog")) return false;
        Object noTitle = theme == null ? null : Droid.res.styleItem(theme.replace("@style/", ""), "windowNoTitle", 0);
        if ("true".equals(String.valueOf(noTitle))) return false;
        Object ab = theme == null ? null : Droid.res.styleItem(theme.replace("@style/", ""), "windowActionBar", 0);
        return !"false".equals(String.valueOf(ab));
    }
    public final View windowView() { return mWindow.getDecorView(); }
    public final int requestCode() { return mRequestCode; }
    public final Activity caller() { return mCaller; }
    public final int resultCode() { return mResultCode; }
    public final Intent resultData() { return mResultData; }
    public final void deliverResult(int request, int result, Intent data) { onActivityResult(request, result, data); }

    private final android.window.OnBackInvokedDispatcher.Lab mBackDispatcher = new android.window.OnBackInvokedDispatcher.Lab();
    public android.window.OnBackInvokedDispatcher getOnBackInvokedDispatcher() { return mBackDispatcher; }
    /** Back from the system (left-edge swipe): Android 13+ callbacks first, else onBackPressed */
    public final void lab$back() { Dialog d = Dialog.lab$top(this); if (d != null) { d.lab$back(); return; } if (mWindow != null && mWindow.lab$collapseActionView(mMenu)) return; if (!mBackDispatcher.lab$dispatch()) onBackPressed(); }
    // threads alive before onCreate: the focus below waits for those onCreate starts to get going (see lab$settling)
    private java.util.Set<Thread> mThreadsBefore;
    private static java.util.Set<Thread> lab$threads() {
        Thread[] a = new Thread[Thread.activeCount() + 16]; int n = Thread.enumerate(a);
        java.util.Set<Thread> s = new java.util.HashSet<Thread>(); for (int i = 0; i < n; i++) s.add(a[i]); return s;
    }
    /** a thread started in onCreate that is still running: it may not have made its handler yet (Unity's game thread
     *  in a 32-bit game, which starts slower and lost the focus message with its looper not yet prepared, Dec 25) */
    private boolean lab$settling() {
        if (mThreadsBefore == null) return false;
        for (Thread t : lab$threads()) {
            if (mThreadsBefore.contains(t) || !t.isAlive() || t == Thread.currentThread()) continue;
            Thread.State st = t.getState();
            if (st == Thread.State.NEW || st == Thread.State.RUNNABLE) return true;
        }
        return false;
    }
    /** a thread started in onCreate that hasn't yet run any of its own code (no stack yet, or only a frame or two) */
    private boolean lab$starting() {
        if (mThreadsBefore == null) return false;
        for (Thread t : lab$threads()) {
            if (mThreadsBefore.contains(t) || !t.isAlive() || t == Thread.currentThread()) continue;
            Thread.State st = t.getState();
            if (st == Thread.State.NEW) return true;
            if (st == Thread.State.RUNNABLE && t.getStackTrace().length <= 2) return true;
        }
        return false;
    }
    public final void performCreate() {
        try { mThreadsBefore = lab$threads(); } catch (Throwable t) { mThreadsBefore = null; }
        Bundle saved = sRecreateState.remove(mIntent);
        for (Application.ActivityLifecycleCallbacks c : allCallbacks()) c.onActivityPreCreated(this, saved);
        onCreate(saved);
        // a thread onCreate started that has only just begun (or is making its looper) gets up to 1 s to finish that
        // before any surface, resume or focus message goes to it: Unity's game thread drops what is sent before its
        // handler exists, and a 32-bit game's starts slowly (Flappy Bird lost its surface message, Dec 25). A thread
        // that is already busy in its own code isn't waited for
        try {
            long t0 = System.currentTimeMillis();
            while (System.currentTimeMillis() - t0 < 1000 && (android.os.Looper.lab$preparing.get() > 0 || lab$starting())) Thread.sleep(2);
            long w = System.currentTimeMillis() - t0;
            if (w > 20 && lifeLog()) lab.droid.Droid.log("droid: waited " + w + " ms after onCreate for its new threads to start");
        } catch (Throwable t) { }
        mCreated = true;
        lab$dispatchCreated();
        for (Application.ActivityLifecycleCallbacks c : allCallbacks()) c.onActivityPostCreated(this, saved);
        if (mFinished) return;
        if (saved != null) { lab$start(); if (mFinished) return; onRestoreInstanceState(saved); }
        onPostCreate(saved);
        performResume();
        lab$buildMenu();
    }
    private void lab$start() {
        if (mFinished || mStarted) return;
        if (mCreated && mWasStopped) onRestart();
        for (Application.ActivityLifecycleCallbacks c : allCallbacks()) c.onActivityPreStarted(this);
        onStart(); mStarted = true;
        for (Application.ActivityLifecycleCallbacks c : allCallbacks()) c.onActivityStarted(this);
        for (Application.ActivityLifecycleCallbacks c : allCallbacks()) c.onActivityPostStarted(this);
    }
    public final void performResume() {
        if (mFinished || mResumed) return;
        lab$start();
        if (mFinished) return;
        for (Application.ActivityLifecycleCallbacks c : allCallbacks()) c.onActivityPreResumed(this);
        if (lifeLog()) lab.droid.Droid.log("droid: resume " + getClass().getName());
        onResume(); mResumed = true;
        for (Application.ActivityLifecycleCallbacks c : allCallbacks()) c.onActivityResumed(this);
        for (Application.ActivityLifecycleCallbacks c : allCallbacks()) c.onActivityPostResumed(this);
        onPostResume();
        // as Android, the window gets focus a little after onResume, once it is on screen: Unity starts its game thread
        // in onCreate and drops the focus message if that thread has no handler yet (black screen, Dec 22)
        final long t0 = System.currentTimeMillis();
        lab.droid.Frames.post(new Runnable() { public void run() {
            if (!mResumed || mFinished || mFocused) return;
            // and once threads the activity started have their loopers running (up to 2 s): Unity's game thread is
            // started in onCreate and loses focus and resume sent before its handler exists (iPhone SE Simulator, Dec 22)
            long waited = System.currentTimeMillis() - t0;
            if (waited < 2000 && (waited < 150 || android.os.Looper.lab$preparing.get() > 0 || lab$settling())) { lab.droid.Frames.post(this); return; }
            mFocused = true; mThreadsBefore = null;
            if (lifeLog()) lab.droid.Droid.log("droid: window focus -> " + getClass().getName() + (waited > 200 ? " (held " + waited + " ms for its threads)" : ""));
            lab.droid.Droid.guard("onWindowFocusChanged", new Runnable() { public void run() { onWindowFocusChanged(true); } });
        }});
    }
    private boolean mFocused;
    /** lifecycle lines in the log for the lab's Simulator runs (LAB_THREADS), where a game's black screen often comes
     *  down to one missing resume or focus step */
    static boolean lifeLog() { return System.getenv("LAB_THREADS") != null; }
    private boolean mWasStopped;
    public final void performPause() {
        if (mResumed) {
            if (lifeLog()) lab.droid.Droid.log("droid: pause " + getClass().getName() + (mFocused ? " (focus off)" : ""));
            if (mFocused) { mFocused = false; onWindowFocusChanged(false); }
            for (Application.ActivityLifecycleCallbacks c : allCallbacks()) c.onActivityPrePaused(this);
            onPause(); mResumed = false;
            for (Application.ActivityLifecycleCallbacks c : allCallbacks()) c.onActivityPaused(this);
            for (Application.ActivityLifecycleCallbacks c : allCallbacks()) c.onActivityPostPaused(this);
        }
        if (mStarted) {
            Bundle state = new Bundle(); onSaveInstanceState(state);
            for (Application.ActivityLifecycleCallbacks c : allCallbacks()) c.onActivityPreStopped(this);
            onStop(); mStarted = false; mWasStopped = true;
            for (Application.ActivityLifecycleCallbacks c : allCallbacks()) c.onActivityStopped(this);
            for (Application.ActivityLifecycleCallbacks c : allCallbacks()) c.onActivityPostStopped(this);
        }
    }
    public final void performDestroy() {
        performPause();
        if (mDestroyed) return;
        if (!mCreated) {
            // onCreate threw (on Android the app would have closed): its lifecycle never reached CREATED, so there is
            // nothing to destroy, and onDestroy would only trip over the half-made state (androidx: "no event down from INITIALIZED")
            mDestroyed = true;
            for (Dialog d : mManagedDialogs.values()) d.dismiss();
            ((ViewGroup) mWindow.getDecorView()).lab$attachRoot(false);
            return;
        }
        for (Application.ActivityLifecycleCallbacks c : allCallbacks()) c.onActivityPreDestroyed(this);
        onDestroy(); mDestroyed = true;
        for (Application.ActivityLifecycleCallbacks c : allCallbacks()) c.onActivityDestroyed(this);
        for (Application.ActivityLifecycleCallbacks c : allCallbacks()) c.onActivityPostDestroyed(this);
        for (Dialog d : mManagedDialogs.values()) d.dismiss();
        ((ViewGroup) mWindow.getDecorView()).lab$attachRoot(false);
    }
    /** when the app goes to the background / comes back (iPhone app lifecycle) */
    public final void lab$background(boolean bg) { if (bg) performPause(); else performResume(); }
    private List<Application.ActivityLifecycleCallbacks> allCallbacks() {
        List<Application.ActivityLifecycleCallbacks> l = new ArrayList<Application.ActivityLifecycleCallbacks>(mCallbacks);
        if (mApplication != null) l.addAll(mApplication.lab$callbacks());
        return l;
    }
    public void registerActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks c) { if (!(((Object) c) instanceof Application.ActivityLifecycleCallbacks)) { lab.droid.Droid.missing("lifecycle callback that isn't one (R8 dropped its class): " + ((Object) c).getClass().getName()); return; } mCallbacks.add(c); }
    public void unregisterActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks c) { mCallbacks.remove(c); }

    // ---- lifecycle methods apps override ----
    /** Android tells the Application's callbacks from inside Activity.onCreate, so when an app's onCreate calls super
     *  the callbacks have run (Nextcloud injects the activity's fields there, then uses them in the rest of onCreate) */
    protected void onCreate(Bundle savedInstanceState) { lab$dispatchCreated(); }
    private boolean mCreatedDispatched;
    private void lab$dispatchCreated() {
        if (mCreatedDispatched) return; mCreatedDispatched = true;
        for (Application.ActivityLifecycleCallbacks c : allCallbacks()) c.onActivityCreated(this, null);
    }
    public void onCreate(Bundle savedInstanceState, PersistableBundle persistentState) { onCreate(savedInstanceState); }
    protected void onPostCreate(Bundle savedInstanceState) { }
    protected void onStart() { }
    protected void onRestart() { }
    protected void onResume() { }
    protected void onPostResume() { }
    protected void onPause() { }
    protected void onStop() { }
    protected void onDestroy() { }
    protected void onSaveInstanceState(Bundle outState) { }
    protected void onRestoreInstanceState(Bundle savedInstanceState) { }
    protected void onNewIntent(Intent intent) { }
    /** (lab) deliver a new intent to this running activity, as a singleTop launch does */
    public final void lab$newIntent(final Intent intent) { lab.droid.Droid.guard("onNewIntent", new Runnable() { public void run() { onNewIntent(intent); } }); }
    protected void onActivityResult(int requestCode, int resultCode, Intent data) { }
    public void onActivityReenter(int resultCode, Intent data) { }
    public void onConfigurationChanged(Configuration c) { }
    public void onLowMemory() { }
    public void onTrimMemory(int level) { }
    public void onUserInteraction() { }
    protected void onUserLeaveHint() { }
    public void onWindowFocusChanged(boolean hasFocus) { }
    public void onAttachedToWindow() { }
    public void onDetachedFromWindow() { }
    public void onContentChanged() { }
    protected void onTitleChanged(CharSequence title, int color) { }
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) { }
    public void onMultiWindowModeChanged(boolean m) { }
    public void onPictureInPictureModeChanged(boolean m) { }
    public void onTopResumedActivityChanged(boolean top) { }

    // ---- content ----
    private boolean lab$contentSet;
    public void setContentView(int layoutResID) { lab$contentSet = true; mWindow.setContentView(layoutResID); onContentChanged(); }
    public void setContentView(View view) { lab$contentSet = true; mWindow.setContentView(view); onContentChanged(); }
    public void setContentView(View view, ViewGroup.LayoutParams params) { lab$contentSet = true; mWindow.setContentView(view, params); onContentChanged(); }
    public void addContentView(View view, ViewGroup.LayoutParams params) { mWindow.addContentView(view, params); onContentChanged(); }
    public <T extends View> T findViewById(int id) { return mWindow.findViewById(id); }
    public final <T extends View> T requireViewById(int id) { T v = findViewById(id); if (v == null) throw new IllegalArgumentException("ID does not reference a View inside this Activity"); return v; }
    public Window getWindow() { return mWindow; }
    public WindowManager getWindowManager() { return (WindowManager) getSystemService(WINDOW_SERVICE); }
    public LayoutInflater getLayoutInflater() { return mWindow.getLayoutInflater(); }
    public MenuInflater getMenuInflater() { return new MenuInflater(this); }
    public View getCurrentFocus() { return lab.droid.Droid.focused; }
    public final boolean requestWindowFeature(int featureId) { return mWindow.requestFeature(featureId); }
    public ActionBar getActionBar() { if (mActionBar == null && mWindow.lab$actionBarVisible()) mActionBar = new ActionBar(this, mWindow); return mActionBar; }
    public void setActionBar(Toolbar toolbar) { Droid.missing("Activity.setActionBar(Toolbar)"); }
    public void setTitle(CharSequence title) { mTitle = title; mWindow.setTitle(title); onTitleChanged(title, 0); }
    public void setTitle(int titleId) { setTitle(getText(titleId)); }
    public final CharSequence getTitle() { return mTitle; }
    public void setTitleColor(int c) { }
    public final int getTitleColor() { return 0xFF000000; }
    public final Application getApplication() { return mApplication; }
    public Intent getIntent() { return mIntent; }
    public void setIntent(Intent i) { mIntent = i; }
    public ComponentName getComponentName() { return new ComponentName(this, getClass()); }
    /** as Android: the activity's own preferences file, named after the activity */
    public android.content.SharedPreferences getPreferences(int mode) { return getSharedPreferences(getLocalClassName(), mode); }
    public String getLocalClassName() { String c = getClass().getName(), p = getPackageName(); return c.startsWith(p + ".") ? c.substring(p.length() + 1) : c; }
    /** who started this screen: on iPhone nothing outside the app does, so there is no referrer */
    public android.net.Uri getReferrer() { return null; }
    public String getCallingPackage() { return mCaller == null ? null : getPackageName(); }
    public ComponentName getCallingActivity() { return mCaller == null ? null : mCaller.getComponentName(); }
    public boolean isTaskRoot() { return Droid.stack.indexOf(this) == 0; }
    public int getTaskId() { return 1; }
    public final boolean isChild() { return false; }
    public final Activity getParent() { return null; }
    public boolean isChangingConfigurations() { return false; }
    public boolean isInMultiWindowMode() { return false; }
    public boolean isInPictureInPictureMode() { return false; }
    public boolean isVoiceInteraction() { return false; }
    public boolean isLocalVoiceInteractionSupported() { return false; }
    public boolean hasWindowFocus() { return mResumed; }
    public void setVolumeControlStream(int s) { }
    public void setDefaultKeyMode(int m) { }
    public void setFinishOnTouchOutside(boolean f) { }
    public void setShowWhenLocked(boolean s) { }
    public void setRecentsScreenshotEnabled(boolean e) {}
    public void setTurnScreenOn(boolean t) { }
    public void setTaskDescription(ActivityManager.TaskDescription d) { }
    public void reportFullyDrawn() { }
    public void setImmersive(boolean i) { }
    public void setRequestedOrientation(int o) {
        mOrientation = o;
        String m = o == ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE || o == ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE || o == ActivityInfo.SCREEN_ORIENTATION_REVERSE_LANDSCAPE || o == ActivityInfo.SCREEN_ORIENTATION_USER_LANDSCAPE ? "landscape"
                : o == ActivityInfo.SCREEN_ORIENTATION_PORTRAIT || o == ActivityInfo.SCREEN_ORIENTATION_SENSOR_PORTRAIT || o == ActivityInfo.SCREEN_ORIENTATION_REVERSE_PORTRAIT || o == ActivityInfo.SCREEN_ORIENTATION_USER_PORTRAIT ? "portrait" : "any";
        if (Droid.be != null) Droid.be.setOrientation(m);
    }
    public int getRequestedOrientation() { return mOrientation; }
    public void overridePendingTransition(int enter, int exit) { }
    public void overrideActivityTransition(int type, int enter, int exit) { }
    public void postponeEnterTransition() { }
    public void startPostponedEnterTransition() { }
    // as Android, recreate() hands the new copy the old one's saved state, so apps that only set things up when
    // savedInstanceState is null (or that call recreate() after a theme change) don't loop; a screen that still
    // rebuilds itself over and over is stopped, since on a phone that would freeze it
    private static final java.util.Map<Intent, Bundle> sRecreateState = new java.util.IdentityHashMap<Intent, Bundle>();
    private static final long[] sRecreateTimes = new long[8]; private static int sRecreateCount;
    public void recreate() {
        if (mFinished) return;
        long now = System.currentTimeMillis();
        sRecreateTimes[sRecreateCount++ % sRecreateTimes.length] = now;
        if (sRecreateCount >= sRecreateTimes.length && now - sRecreateTimes[sRecreateCount % sRecreateTimes.length] < 10000) {
            // name who asked for the rebuild (the first callers outside this method), so the cause can be found from the log
            StringBuilder by = new StringBuilder();
            StackTraceElement[] st = new Throwable().getStackTrace();
            for (int k = 1, n = 0; k < st.length && n < 4; k++, n++) by.append(n == 0 ? "" : " < ").append(st[k].getClassName()).append('.').append(st[k].getMethodName());
            Droid.log("droid-crash: " + getClass().getName() + " rebuilt itself (recreate) " + sRecreateTimes.length + " times in 10 s; not rebuilding it again (asked by " + by + ")");
            sRecreateCount = 0; return;
        }
        Intent i = new Intent(mIntent);
        Bundle state = new Bundle();
        try { onSaveInstanceState(state); } catch (Throwable t) { Droid.log("droid-missing: saving state for recreate: " + t); state = new Bundle(); }
        sRecreateState.put(i, state);
        // the new copy is queued before this one finishes, so the stack never looks empty (which started the app's
        // first screen again, on top of the rebuilt one)
        Droid.launch(i, -1, null); finish();
    }

    // ---- starting and finishing ----
    // the same chain of calls as Android's Activity, so an app's override of any one of them sees what it would there
    @Override public void startActivity(Intent intent) { startActivity(intent, null); }
    @Override public void startActivity(Intent intent, Bundle options) { startActivityForResult(intent, -1, options); }
    public void startActivityForResult(Intent intent, int requestCode) { startActivityForResult(intent, requestCode, null); }
    public void startActivityForResult(Intent intent, int requestCode, Bundle options) { Droid.launch(intent, requestCode, this); }
    public boolean startActivityIfNeeded(Intent intent, int requestCode) { startActivityForResult(intent, requestCode); return true; }
    public void startActivityFromChild(Activity child, Intent intent, int requestCode) { startActivityForResult(intent, requestCode); }
    public void startIntentSenderForResult(IntentSender s, int requestCode, Intent fill, int mask, int values, int extra) {
        PendingIntent p = s == null ? null : s.lab$pending;
        if (p == null) { Droid.missing("startIntentSenderForResult (no target)"); return; }
        if (p.isActivity()) startActivityForResult(p.lab$filled(fill), requestCode);
        else try { p.send(this, 0, fill); } catch (PendingIntent.CanceledException e) {}
    }
    public void startIntentSenderForResult(IntentSender s, int requestCode, Intent fill, int mask, int values, int extra, Bundle options) { startIntentSenderForResult(s, requestCode, fill, mask, values, extra); }
    public final void setResult(int resultCode) { mResultCode = resultCode; mResultData = null; }
    public final void setResult(int resultCode, Intent data) { mResultCode = resultCode; mResultData = data; }
    // as Android, the destroy is queued: a finish() inside onCreate (splash screens) lands after create has completed,
    // so AndroidX's lifecycle has reached CREATED before it is taken down
    public void finish() { if (mFinished) return; mFinished = true; Droid.be.post(new Runnable() { public void run() { Droid.finished(Activity.this); } }, 0); }
    private android.window.SplashScreen mSplash;
    /** Android 12's splash screen: iOS shows its own launch screen, so a listener hears the exit once the first screen is up */
    public final android.window.SplashScreen getSplashScreen() {
        if (mSplash == null) mSplash = new android.window.SplashScreen() {
            android.window.SplashScreen.OnExitAnimationListener l;
            public void setOnExitAnimationListener(final android.window.SplashScreen.OnExitAnimationListener listener) {
                l = listener;
                Droid.be.post(new Runnable() { public void run() {
                    if (l != listener || mFinished) return;
                    final android.window.SplashScreenView v = new android.window.SplashScreenView(Activity.this);
                    Droid.guard("splash screen exit", new Runnable() { public void run() { listener.onSplashScreenExit(v); } });
                } }, 100);
            }
            public void clearOnExitAnimationListener() { l = null; }
            public void setSplashScreenTheme(int themeId) {}
        };
        return mSplash;
    }
    public void finishAffinity() { for (Activity a : new ArrayList<Activity>(Droid.stack)) a.finish(); }
    public void finishAndRemoveTask() { finishAffinity(); }
    public void finishAfterTransition() { finish(); }
    public void finishActivity(int requestCode) { }
    public boolean isFinishing() { return mFinished; }
    public boolean isDestroyed() { return mDestroyed; }
    public boolean moveTaskToBack(boolean nonRoot) { return false; }
    public void onBackPressed() { finish(); }
    public boolean navigateUpTo(Intent upIntent) { finish(); return true; }
    public boolean onNavigateUp() { finish(); return true; }
    public Intent getParentActivityIntent() { return null; }
    public boolean shouldUpRecreateTask(Intent i) { return false; }
    public final void runOnUiThread(Runnable action) { if (Droid.be.isMainThread()) action.run(); else Droid.be.post(action, 0); }

    // ---- permissions ----
    public final void requestPermissions(final String[] permissions, final int requestCode) {
        Permissions.request(permissions, new Permissions.Result() { public void done(final int[] res) {
            Droid.guard("onRequestPermissionsResult", new Runnable() { public void run() { onRequestPermissionsResult(requestCode, permissions, res); } });
        }});
    }
    public boolean shouldShowRequestPermissionRationale(String permission) { return false; }

    // ---- menus ----
    public boolean onCreateOptionsMenu(Menu menu) { return true; }
    public boolean onPrepareOptionsMenu(Menu menu) { return true; }
    public boolean onOptionsItemSelected(MenuItem item) { if (item.getItemId() == 16908332) { onNavigateUp(); return true; } return false; }
    public void onOptionsMenuClosed(Menu menu) { }
    public void invalidateOptionsMenu() { Droid.be.post(new Runnable() { public void run() { lab$buildMenu(); } }, 0); }
    public void openOptionsMenu() { if (mMenu != null) mWindow.lab$openOverflow(mMenu); }
    public void closeOptionsMenu() { }
    void lab$buildMenu() {
        if (!mWindow.lab$actionBarVisible() || mFinished) return;
        final LabMenu m = new LabMenu(this);
        Droid.guard("onCreateOptionsMenu", new Runnable() { public void run() { if (onCreateOptionsMenu(m) && onPrepareOptionsMenu(m)) mMenu = m; else mMenu = null; } });
        mWindow.lab$showMenu(mMenu);
    }
    public boolean lab$menuItemSelected(MenuItem item) {
        if (item instanceof LabMenu.Item && ((LabMenu.Item) item).lab$click()) return true;
        if (onOptionsItemSelected(item)) return true;
        Intent i = item.getIntent(); if (i != null) { startActivity(i); return true; }
        return false;
    }
    public boolean onMenuItemSelected(int featureId, MenuItem item) { return lab$menuItemSelected(item); }
    public boolean onCreatePanelMenu(int featureId, Menu menu) { return onCreateOptionsMenu(menu); }
    public boolean onPreparePanel(int featureId, View view, Menu menu) { return onPrepareOptionsMenu(menu); }
    public View onCreatePanelView(int featureId) { return null; }
    public boolean onMenuOpened(int featureId, Menu menu) { return true; }
    public void onPanelClosed(int featureId, Menu menu) { }
    public void registerForContextMenu(View view) { view.setOnCreateContextMenuListener(this); }
    public void unregisterForContextMenu(View view) { view.setOnCreateContextMenuListener(null); }
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo info) { }
    public boolean onContextItemSelected(MenuItem item) { return false; }
    public void openContextMenu(View view) { }
    public void closeContextMenu() { }
    public ActionMode startActionMode(ActionMode.Callback cb) { Droid.missing("Activity.startActionMode"); return null; }
    public ActionMode startActionMode(ActionMode.Callback cb, int type) { return startActionMode(cb); }
    public ActionMode onWindowStartingActionMode(ActionMode.Callback cb) { return null; }
    public ActionMode onWindowStartingActionMode(ActionMode.Callback cb, int type) { return null; }
    public void onActionModeStarted(ActionMode m) { }
    public void onActionModeFinished(ActionMode m) { }
    public boolean onSearchRequested() { return false; }
    public boolean onSearchRequested(android.view.SearchEvent e) { return false; }

    // ---- keys and touch ----
    public boolean onKeyDown(int keyCode, KeyEvent event) { if (keyCode == KeyEvent.KEYCODE_BACK) { onBackPressed(); return true; } return false; }
    public boolean onKeyUp(int keyCode, KeyEvent event) { return false; }
    public boolean onKeyLongPress(int keyCode, KeyEvent event) { return false; }
    public boolean onKeyMultiple(int keyCode, int count, KeyEvent event) { return false; }
    public boolean onKeyShortcut(int keyCode, KeyEvent event) { return false; }
    /** as Android: the window's focused view gets the key first, then the activity. Back stays with the activity
     *  (Android 13 and later send the back gesture past the views too) */
    public boolean dispatchKeyEvent(KeyEvent event) {
        onUserInteraction();
        if (event.getKeyCode() != KeyEvent.KEYCODE_BACK && getWindow() != null && getWindow().superDispatchKeyEvent(event)) return true;
        return event.dispatch(this, null, this);
    }
    public boolean dispatchKeyShortcutEvent(KeyEvent event) { return false; }
    public boolean dispatchTouchEvent(MotionEvent ev) { return onTouchEvent(ev); }
    public boolean dispatchTrackballEvent(MotionEvent ev) { return false; }
    public boolean dispatchGenericMotionEvent(MotionEvent ev) { return false; }
    public boolean dispatchPopulateAccessibilityEvent(android.view.accessibility.AccessibilityEvent e) { return false; }
    public boolean onTouchEvent(MotionEvent event) { return false; }
    public boolean onTrackballEvent(MotionEvent event) { return false; }
    public boolean onGenericMotionEvent(MotionEvent event) { return false; }
    public void onWindowAttributesChanged(WindowManager.LayoutParams p) { }

    // ---- LayoutInflater.Factory2 ----
    public View onCreateView(String name, Context context, android.util.AttributeSet attrs) { return null; }
    public View onCreateView(View parent, String name, Context context, android.util.AttributeSet attrs) { return null; }

    // ---- managed dialogs (old API) ----
    protected Dialog onCreateDialog(int id) { return null; }
    protected Dialog onCreateDialog(int id, Bundle args) { return onCreateDialog(id); }
    protected void onPrepareDialog(int id, Dialog d) { }
    protected void onPrepareDialog(int id, Dialog d, Bundle args) { onPrepareDialog(id, d); }
    public final void showDialog(int id) { showDialog(id, null); }
    public final boolean showDialog(int id, Bundle args) { Dialog d = mManagedDialogs.get(id); if (d == null) { d = onCreateDialog(id, args); if (d == null) return false; mManagedDialogs.put(id, d); } onPrepareDialog(id, d, args); d.show(); return true; }
    public final void dismissDialog(int id) { Dialog d = mManagedDialogs.get(id); if (d != null) d.dismiss(); }
    public final void removeDialog(int id) { Dialog d = mManagedDialogs.remove(id); if (d != null) d.dismiss(); }

    // ---- fragments (android.app, deprecated) ----
    public FragmentManager getFragmentManager() { if (mFragments == null) mFragments = new FragmentManager(this); return mFragments; }
    public void onAttachFragment(Fragment f) { }

    @Deprecated public final android.database.Cursor managedQuery(Uri uri, String[] p, String s, String[] a, String o) { return null; }
    public Object onRetainNonConfigurationInstance() { return null; }
    public Object getLastNonConfigurationInstance() { return null; }
    public void setVisible(boolean v) { mWindow.getDecorView().setVisibility(v ? View.VISIBLE : View.INVISIBLE); }
    public void setProgressBarIndeterminateVisibility(boolean v) { }
    public void setProgressBarVisibility(boolean v) { }
    public final void setSecondaryProgress(int p) { }
    public final void setProgress(int p) { }
    public void triggerSearch(String q, Bundle d) { }
    public void takeKeyEvents(boolean get) { }
    public void dump(String p, java.io.FileDescriptor fd, java.io.PrintWriter w, String[] a) { }
    public void enterPictureInPictureMode() { }
    public boolean enterPictureInPictureMode(PictureInPictureParams p) { return false; }
    public void setPictureInPictureParams(PictureInPictureParams p) { }
    public android.view.WindowInsetsController getInsetsController() { return null; }
}
