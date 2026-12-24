package lab.droid;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.*;
import java.util.*;

/** The Android-lite runtime: starts the app, keeps the activity stack, runs layout passes. */
public final class Droid {
    private static int sAccent;
    /** the app theme's accent colour (colorAccent / colorSecondary / colorPrimary), as Android tints its controls */
    public static int accent() {
        if (sAccent == 0) {
            for (String a : new String[] { "colorAccent", "colorSecondary", "colorPrimary" }) {
                try { int c = res.colorOf(res.themeAttr(a)); if (c != 0) { sAccent = c; break; } } catch (Throwable t) { /* try the next */ }
            }
            if (sAccent == 0) sAccent = 0xFF009688;
        }
        return sAccent;
    }
    public static Backend be;
    /** set by an extension (the share sheet): what to do when its last activity closes, instead of starting the launcher */
    public static Runnable onLastClosed;
    public static Res res;
    public static Application app;
    public static final List<Activity> stack = new ArrayList<Activity>();
    /** the whole screen: the top activity's window, then overlays (dialogs, toasts) */
    public static FrameLayout screen;
    /** the one view that has focus, as Android's focused view in the top window */
    public static android.view.View focused;
    static boolean layoutPending;
    private static final Set<String> loggedOnce = new HashSet<String>();

    /** the app's System.exit (lab.Compat sends it here): an iPhone app can't quit itself, so it keeps running. A non-zero
     *  code is an app that gives up after an error (ACRA exits with 10 once it has caught one), so it counts as a crash. */
    public static void appExit(int code) {
        log((code != 0 ? "droid-crash: " : "droid: ") + "the app asked to quit (System.exit(" + code + ")); an iPhone app can't quit itself, so it keeps running");
        throw new AppQuit(code);   // as Android, nothing after exit runs (Kotlin's exitProcess would otherwise throw "returned normally")
    }
    /** The app's own APK as Android apps see it: droid/base.apk when the converter kept one (apps with native code read
     *  their assets from it as a zip), otherwise the bundle folder. */
    public static String apkPath() {
        java.io.File f = new java.io.File(be.bundleDir(), "base.apk");
        return f.isFile() ? f.getPath() : be.bundleDir().getPath();
    }
    public static void log(String s) { if (be != null) be.log(s); else System.err.println(s); }
    /** log a missing feature once per name (the lab collects these lines: "droid-missing: ...") */
    public static void missing(String what) { if (loggedOnce.add(what)) log("droid-missing: " + what); }

    @SuppressWarnings("unchecked")
    public static void start(Backend b) {
        boot(b);
        Intent i = new Intent();
        i.setComponent(new ComponentName(res.pkg, Res.str(res.manifest.get("launcher"))));
        i.setAction(Intent.ACTION_MAIN);
        launch(i, -1, null);
        Shortcuts.ready();
        Widgets.appStarted();
        dumpLater();
    }

    /** With LAB_THREADS set (the lab's Simulator runs), every Java thread's stack goes to the log 20 and 50 seconds in:
     *  a game that sits on a black screen shows which thread waits where (the system sampler is far too slow on an
     *  app this size). */
    static void dumpLater() {
        if (System.getenv("LAB_THREADS") == null && !new java.io.File(be.bundleDir(), "lab-threads.txt").isFile()) return;
        // what Unity's C# looks up in java.util.Locale by reflection (Capybara, Dec 22: toLanguageTag "not found")
        try {
            StringBuilder sb = new StringBuilder("droid-check: Locale methods:");
            for (java.lang.reflect.Method m : java.util.Locale.class.getDeclaredMethods()) {
                String n = m.getName(); if (n.contains("Tag") || n.equals("getScript")) sb.append(' ').append(n);
            }
            sb.append(" | of ").append(java.util.Locale.class.getDeclaredMethods().length).append(" | ");
            try { sb.append("toLanguageTag() = ").append(java.util.Locale.getDefault().toLanguageTag()); } catch (Throwable x) { sb.append("toLanguageTag() threw ").append(x); }
            log(sb.toString());
        } catch (Throwable x) { log("droid-check: Locale reflection threw " + x); }
        Thread t = new Thread(new Runnable() { public void run() {
            for (int s : new int[] { 20, 30 }) {
                try { Thread.sleep(s * 1000L); } catch (InterruptedException e) { return; }
                try {
                    for (java.util.Map.Entry<Thread, StackTraceElement[]> e : Thread.getAllStackTraces().entrySet()) {
                        StringBuilder sb = new StringBuilder("droid-thread: " + e.getKey().getName() + " " + e.getKey().getState());
                        StackTraceElement[] st = e.getValue();
                        for (int k = 0; k < st.length && k < 14; k++) sb.append("\n    at ").append(st[k]);
                        log(sb.toString());
                    }
                } catch (Throwable x) { log("droid-thread: no dump (" + x + ")"); }
            }
        } }, "lab-threads");
        t.setDaemon(true); t.start();
    }

    /** the app without a screen of its own yet: its Application, providers and extensions, and the empty screen. The
     *  iPhone app then starts the launcher activity; a keyboard or share extension starts its own component (lab.droid.Ime). */
    public static void boot(Backend b) {
        System.setProperty("lab.fonts", new java.io.File(b.bundleDir(), "fonts").getPath());   // /system/fonts for Java code (ci/droid/rtadd/libcore/io)
        be = b;
        if (b.isMainThread()) android.os.Looper.lab$main(Thread.currentThread());
        // as on Android, a thread's context class loader is the app's PathClassLoader (threads made later inherit it):
        // native code saves it in JNI_OnLoad and casts it to BaseDexClassLoader (Unity's library lookup)
        try { Thread.currentThread().setContextClassLoader(dalvik.system.PathClassLoader.app()); } catch (Throwable t) { }
        res = Res.load(new File(b.bundleDir(), "res.json"));
        res.density = b.density();
        // the few /proc and /sys files Java code reads about its own process (same place as the fonts: LabBlockGuardOs)
        System.setProperty("lab.pid", String.valueOf(android.os.Process.myPid())); System.setProperty("lab.package", String.valueOf(res.pkg));
        System.setProperty("lab.proc", new File(System.getProperty("java.io.tmpdir", "/tmp"), "labproc").getPath());
        KeyStoreProvider.install();   // "AndroidKeyStore" for apps that keep their keys there
        Offline.install();   // the converter's offline setting: no network, as in airplane mode
        log("droid: start " + res.pkg + " density " + res.density + " screen " + b.screenWidth() + "x" + b.screenHeight());
        guard("application", new Runnable() { public void run() {
            String an = Res.str(res.manifest.get("application"));
            Application a = null;
            if (an != null) try { a = (Application) Class.forName(an).newInstance(); } catch (Throwable t) { report("Application " + an, t); }
            app = a != null ? a : new Application();
        }});
        if (app == null) app = new Application();
        try { android.content.Context.lab$linkObbs(res.pkg); } catch (Throwable t) { log("droid: OBB links: " + t); }
        android.app.ActivityThread.lab$app(app);
        guard("Application.attachBaseContext", new Runnable() { public void run() { app.lab$attach(); } });
        // Android always has a default handler (it logs and ends the process); apps wrap it and fail on null
        if (Thread.getDefaultUncaughtExceptionHandler() == null) Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
            public void uncaughtException(Thread t, Throwable e) { report("uncaught on " + t.getName(), e); }
        });
        startProviders();
        Extensions.startAll((java.util.List<Object>) res.xml.get("extensions"));
        screen = new FrameLayout(app);
        screen.setBackgroundColor(0xFFFFFFFF);
        be.setRoot(screen.nv());
        screen.lab$attachRoot(true);   // the display: a window is attached when it is added (an activity after onResume, a dialog at show) and detached when taken off
        be.setOnBack(new Runnable() { public void run() { back(); } });
        guard("Application.onCreate", new Runnable() { public void run() { app.onCreate(); } });
    }

    /** the manifest's content providers, created and attached before Application.onCreate as Android does (AndroidX App Startup runs from one) */
    static void startProviders() {
        List<Map.Entry<String, Object>> ps = new ArrayList<Map.Entry<String, Object>>();
        for (Map.Entry<String, Object> e : Res.map(res.manifest.get("components")).entrySet())
            if ("provider".equals(Res.str(Res.map(e.getValue()).get("kind"))) && !"false".equals(Res.str(Res.map(e.getValue()).get("enabled")))) ps.add(e);
        Collections.sort(ps, new Comparator<Map.Entry<String, Object>>() { public int compare(Map.Entry<String, Object> a, Map.Entry<String, Object> b) {
            return Res.parseInt(String.valueOf(Res.map(b.getValue()).get("initOrder") == null ? "0" : Res.map(b.getValue()).get("initOrder")))
                 - Res.parseInt(String.valueOf(Res.map(a.getValue()).get("initOrder") == null ? "0" : Res.map(a.getValue()).get("initOrder"))); } });
        for (final Map.Entry<String, Object> e : ps) {
            guard("provider " + e.getKey(), new Runnable() { public void run() {
                android.content.ContentProvider p;
                try { p = (android.content.ContentProvider) Class.forName(e.getKey()).newInstance(); }
                catch (Throwable t) { log("droid: provider " + e.getKey() + " not created: " + t); return; }
                android.content.pm.ProviderInfo info;
                try { info = app.getPackageManager().getProviderInfo(new ComponentName(res.pkg, e.getKey()), android.content.pm.PackageManager.GET_META_DATA); }
                catch (Throwable t) { info = new android.content.pm.ProviderInfo(); info.name = e.getKey(); info.packageName = res.pkg; }
                android.content.ContentResolver.lab$register(info.authority, p);
                p.attachInfo(app, info);
            }});
        }
    }

    public static Activity top() { return stack.isEmpty() ? null : stack.get(stack.size() - 1); }

    public static void back() {
        final Activity a = top(); if (a == null) return;
        guard("onBackPressed", new Runnable() { public void run() { a.lab$back(); } });
    }

    /** an activity of this app whose intent-filter takes the intent's action; links (VIEW) stay outside the app unless the intent names this app */
    static String ownActivity(Intent intent) {
        String act = intent.getAction(); if (act == null) return null;
        String pkg = intent.getPackage();
        if (pkg != null && !pkg.equals(res.pkg)) return null;
        if ((Intent.ACTION_VIEW.equals(act) || Intent.ACTION_SEND.equals(act) || Intent.ACTION_SENDTO.equals(act) || Intent.ACTION_DIAL.equals(act) || Intent.ACTION_CHOOSER.equals(act)) && pkg == null) return null;
        for (Map.Entry<String, Object> e : Res.map(res.manifest.get("components")).entrySet()) {
            Map<String, Object> c = Res.map(e.getValue());
            if (!"activity".equals(Res.str(c.get("kind")))) continue;
            Object acts = c.get("actions");
            if (acts instanceof java.util.List && ((java.util.List<?>) acts).contains(act)) return e.getKey();
        }
        return null;
    }
    /** start the activity an Intent names (or open its URL outside the app) */
    public static void launch(final Intent intent, final int requestCode, final Activity from) {
        String cls = intent.getComponent() == null ? null : intent.getComponent().getClassName();
        if (cls == null) {
            if (Extensions.intent(intent, requestCode, from)) return;   // links to other apps, pickers, camera (lab.droid.links)
            String act = intent.getAction();
            // the app's own activity whose intent-filter names this action (apps often start their screens this way)
            String own = ownActivity(intent);
            if (own != null) { intent.setComponent(new ComponentName(res.pkg, own)); launch(intent, requestCode, from); return; }
            if (Intent.ACTION_VIEW.equals(act) && intent.getData() != null) { be.openUrl(intent.getData().toString()); return; }
            if (Intent.ACTION_SEND.equals(act)) { CharSequence t = intent.getCharSequenceExtra(Intent.EXTRA_TEXT); be.share(t == null ? "" : t.toString()); return; }
            if (Intent.ACTION_CHOOSER.equals(act)) { Intent inner = (Intent) intent.getParcelableExtra(Intent.EXTRA_INTENT); if (inner != null) launch(inner, requestCode, from); return; }
            if (Intent.ACTION_DIAL.equals(act) || Intent.ACTION_SENDTO.equals(act)) { if (intent.getData() != null) be.openUrl(intent.getData().toString()); return; }
            missing("intent " + act + " " + intent.getData());
            return;
        }
        if (cls.startsWith(".")) cls = res.pkg + cls;
        final String name = cls;
        // as Android, startActivity only queues the start: the caller's onCreate/onResume finish first, so a splash
        // screen that starts the next screen and finishes is fully created before it is taken down
        pendingLaunches++;
        be.post(new Runnable() { public void run() { pendingLaunches--; create(name, intent, requestCode, from); } }, 0);
    }
    static RuntimeException rethrow(Throwable t) { if (t instanceof Error) throw (Error) t; return t instanceof RuntimeException ? (RuntimeException) t : new RuntimeException(t); }
    static int pendingLaunches;
    private static long[] relaunchTimes = new long[8]; private static int relaunchCount; private static boolean gaveUp;
    static void create(final String name, final Intent intent, final int requestCode, final Activity from) {
        guard("start " + name, new Runnable() { public void run() {
            Activity a;
            try { a = (Activity) Class.forName(name).newInstance(); }
            catch (Throwable t) { throw new RuntimeException("can't create activity " + name, t); }
            Activity prev = top();
            if (prev != null && (intent.getFlags() & Intent.FLAG_ACTIVITY_CLEAR_TOP) == 0) prev.performPause();
            if ((intent.getFlags() & (Intent.FLAG_ACTIVITY_CLEAR_TASK)) != 0) {
                for (final Activity old : new ArrayList<Activity>(stack)) guard("destroy " + old.getClass().getName(), new Runnable() { public void run() { old.performDestroy(); } });
                stack.clear();
            }
            a.attach(app, intent, from, requestCode);
            stack.add(a);
            // as Android, the window goes on screen after onResume (handleResumeActivity adds it), so the views it holds
            // are attached then, not while onCreate is still filling them in. A screen whose onCreate failed is still
            // shown, with the error over it.
            Throwable failed = null;
            try { a.performCreate(); } catch (Throwable t) { failed = t; }
            // the report names onCreate's own error, not one that showing the half-made screen then ran into
            try { if (!a.isFinishing() && top() == a && a.windowView().getParent() != screen) show(a); }
            catch (Throwable t) { if (failed == null) throw rethrow(t); failed.addSuppressed(t); }
            if (failed != null) throw rethrow(failed);
        }});
        // Android lays a new screen out in its first traversal, straight after onResume and before the work the screen
        // posted while starting (a barrier on the main queue holds that work back). Compose apps rely on it: an effect
        // started from setContent (Wallflow handing its intent to NavController) finds the NavHost's graph already set.
        if (pendingLaunches == 0 && layoutPending()) { Activity n = top(); if (n != null && n.windowView().getParent() == screen) Frames.frame(); }
        // if the new screen failed to start, the one under it stays usable
        final Activity t = top();
        if (pendingLaunches == 0 && t != null && t.windowView().getParent() != screen) { show(t); guard("resume", new Runnable() { public void run() { t.performResume(); } }); }
    }

    /** remove a finished activity and go back to the one under it */
    public static void finished(final Activity a) {
        int idx = stack.indexOf(a); if (idx < 0) return;
        boolean wasTop = idx == stack.size() - 1;
        stack.remove(idx);
        guard("destroy", new Runnable() { public void run() { a.performDestroy(); } });
        if (!wasTop) return;
        final Activity under = top();
        if (under == null && onLastClosed != null) { onLastClosed.run(); return; }   // a share sheet: its activity closing ends the share
        if (under == null) {   // iPhone apps don't quit: start again from the launcher
            if (pendingLaunches > 0 || gaveUp) return;   // the next screen is already on its way
            long now = System.currentTimeMillis();
            relaunchTimes[relaunchCount++ % relaunchTimes.length] = now;
            if (relaunchCount >= relaunchTimes.length && now - relaunchTimes[relaunchCount % relaunchTimes.length] < 10000) {
                gaveUp = true; log("droid-crash: the app closed its first screen " + relaunchTimes.length + " times in a row at launch; not restarting it again"); return;
            }
            Intent i = new Intent(); i.setComponent(new ComponentName(res.pkg, Res.str(res.manifest.get("launcher"))));
            launch(i, -1, null); return;
        }
        if (pendingLaunches == 0) show(under);
        if (a.requestCode() >= 0 && a.caller() == under)
            guard("onActivityResult", new Runnable() { public void run() { under.deliverResult(a.requestCode(), a.resultCode(), a.resultData()); } });
        if (pendingLaunches == 0) guard("resume", new Runnable() { public void run() { under.performResume(); } });
    }

    static void show(Activity a) {
        View w = a.windowView();
        for (int i = screen.getChildCount() - 1; i >= 0; i--) { View c = screen.getChildAt(i); if (!(c.getTag() instanceof String && "overlay".equals(c.getTag()))) screen.removeViewAt(i); }
        if (w.getParent() != null) ((ViewGroup) w.getParent()).removeView(w);
        screen.addView(w, 0, new FrameLayout.LayoutParams(-1, -1));
        be.hideKeyboard();
        requestLayout();
    }

    public static void addOverlay(View v) { addOverlay(v, new FrameLayout.LayoutParams(-1, -1)); }
    public static void addOverlay(View v, FrameLayout.LayoutParams lp) { v.setTag("overlay"); screen.addView(v, lp); requestLayout(); }
    public static void removeOverlay(View v) { if (v.getParent() == screen) screen.removeView(v); requestLayout(); }

    /** smoothness counters (read by the headless bench): layout passes, their time, and views measured */
    public static int layoutPasses, measures; public static long layoutNs, layoutNsMax;
    /** set by the headless bench only: counts where layout requests come from (null in apps, so it costs nothing) */
    public static java.util.Map<String, Integer> layoutTrace;
    /** layout at most once per frame, at the display's refresh like Android's traversal (apps that request layout from
     *  layout callbacks can't spin) */
    public static void requestLayout() {
        if (layoutPending || be == null) return;
        layoutPending = true;
        if (layoutTrace != null) traceLayout();
        Frames.layout();
    }
    private static void traceLayout() {
        StringBuilder k = new StringBuilder(); int n = 0;
        for (StackTraceElement e : new Throwable().getStackTrace()) {
            String c = e.getClassName();
            if (c.equals("lab.droid.Droid") || (e.getMethodName().equals("requestLayout") && n == 0)) continue;
            if (k.length() > 0) k.append(" < "); k.append(c.substring(c.lastIndexOf('.') + 1)).append('.').append(e.getMethodName());
            if (++n == 5) break;
        }
        String key = k.toString(); Integer v = layoutTrace.get(key); layoutTrace.put(key, v == null ? 1 : v + 1);
    }
    public static boolean layoutPending() { return layoutPending; }
    /** inside layoutNow (views being measured in it absorb their own layout requests, as on Android) */
    public static int inLayoutPass;
    /** views measured for the first time in this layout pass */
    public static int freshMeasures;
    /** this pass measures twice (a new window): new views mark their path to be measured again */
    public static boolean measureTwice;
    /** layout passes so far */
    public static int layouts;
    /** time spent per phase, for the iPhone perf probe (only counted while perf is on; off costs a boolean check) */
    public static boolean perf;
    /** lab runs only: time inside each view class's own onMeasure (0), onLayout (1), construction when inflated (2) and
     *  layout params, finish-inflate and adding to its parent (3), nested views' time excluded */
    public static long perfChild;
    private static final java.util.HashMap<Class<?>, long[]> PERF_SELF = new java.util.HashMap<Class<?>, long[]>();
    public static void perfSelf(Class<?> c, int kind, long ns) { long[] a = PERF_SELF.get(c); if (a == null) PERF_SELF.put(c, a = new long[8]); a[kind] += ns; a[kind + 4]++; }
    /** time a piece of work as one class's own time, nested pieces excluded */
    public static long perfEnter() { long outer = perfChild; perfChild = 0; return outer; }
    public static void perfExit(Class<?> c, int kind, long t0, long outer) { long dt = System.nanoTime() - t0; perfSelf(c, kind, dt - perfChild); perfChild = outer + dt; }
    /** the classes that took longest since the last call, then forget them */
    public static String perfSelfTop(int n) {
        java.util.List<java.util.Map.Entry<Class<?>, long[]>> l = new java.util.ArrayList<java.util.Map.Entry<Class<?>, long[]>>(PERF_SELF.entrySet());
        java.util.Collections.sort(l, new java.util.Comparator<java.util.Map.Entry<Class<?>, long[]>>() { public int compare(java.util.Map.Entry<Class<?>, long[]> a, java.util.Map.Entry<Class<?>, long[]> b) { return Long.compare(sum(b.getValue()), sum(a.getValue())); } });
        StringBuilder sb = new StringBuilder();
        String[] k = { "measure", "layout", "create", "attach" };
        for (int i = 0; i < Math.min(n, l.size()); i++) {
            long[] a = l.get(i).getValue(); if (sum(a) < 1000000L) break;
            sb.append(i == 0 ? "" : "; ").append(l.get(i).getKey().getSimpleName()).append(' ').append(sum(a) / 1000000).append(" ms (");
            boolean first = true;
            for (int j = 0; j < 4; j++) if (a[j + 4] > 0) { sb.append(first ? "" : ", ").append(k[j]).append(' ').append(a[j] / 100000 / 10.0).append(" x").append(a[j + 4]); first = false; }
            sb.append(')');
        }
        PERF_SELF.clear();
        return sb.toString();
    }
    private static long sum(long[] a) { return a[0] + a[1] + a[2] + a[3]; }
    public static long perfPosted, perfInflate, perfLayout, perfDraw; public static int perfDraws, perfInflates, inflateDepth;
    public static void layoutNow() {
        if (perf) { long t = System.nanoTime(); layoutNow0(); perfLayout += System.nanoTime() - t; }
        else layoutNow0();
    }
    private static void layoutNow0() {
        layoutPending = false; layouts++;
        if (screen == null) return;
        int w = be.screenWidth(), h = be.screenHeight();
        if (Ime.active()) h = Ime.measure(w, h);   // a keyboard is as tall as its views (the screen's height stays the phone's, for its sums)
        long t0 = System.nanoTime();
        inLayoutPass++;
        try {
            freshMeasures = 0;
            boolean newWindow = false;   // an activity's or dialog's root, shown for the first time
            for (int i = 0, n = screen.getChildCount(); i < n; i++) if (!screen.getChildAt(i).lab$wasMeasured()) { newWindow = true; break; }
            measureTwice = newWindow;
            screen.measure(View.MeasureSpec.makeMeasureSpec(w, View.MeasureSpec.EXACTLY), View.MeasureSpec.makeMeasureSpec(h, View.MeasureSpec.EXACTLY));
            measureTwice = false;
            // a new window's first pass measures twice, as Android's first traversal does: custom views that size
            // themselves from their parent's measured size (from the pass before) then see real numbers. Views added
            // to a window already shown (a fragment, a tab) are measured once, as on Android: a second round there
            // re-measured every new screen's whole tree.
            if (newWindow && freshMeasures > 0) { screen.measure(View.MeasureSpec.makeMeasureSpec(w, View.MeasureSpec.EXACTLY), View.MeasureSpec.makeMeasureSpec(h, View.MeasureSpec.EXACTLY)); }
            screen.layout(0, 0, w, h);
            android.view.ViewTreeObserver.lab$afterLayout();
        } catch (Throwable t) { report("layout", t); }
        finally { inLayoutPass--; }
        long dt = System.nanoTime() - t0; layoutPasses++; layoutNs += dt; if (dt > layoutNsMax) layoutNsMax = dt;
    }

    public static void runOnMain(Runnable r) { if (be.isMainThread()) r.run(); else be.post(r, 0); }

    /** run app code; an exception is logged and shown on screen instead of killing the app */
    public static void guard(String what, Runnable r) {
        try { r.run(); } catch (Throwable t) { report(what, t); }
    }
    public static void report(Throwable t) { report("uncaught", t); }

    /** the iPhone app's own lifecycle: "stop" (went to the background), "resume"/"start" (came back), "lowmemory" */
    public static void lifecycle(final String what) {
        if (be == null) return;
        final Activity a = top();
        if (what.equals("start")) guard("settings saved by the app's extensions", new Runnable() { public void run() { Prefs.reloadChanged(); } });
        if (what.equals("stop") && a != null) guard("onPause/onStop", new Runnable() { public void run() { a.performPause(); } });
        else if ((what.equals("resume") || what.equals("start")) && a != null) guard("onResume", new Runnable() { public void run() { a.performResume(); } });
        else if (what.equals("lowmemory") && app != null) guard("onLowMemory", new Runnable() { public void run() { app.onLowMemory(); if (a != null) a.onLowMemory(); } });
    }

    /** the screen size changed (rotation, keyboard, split view): lay out again and tell the app, like a handled config change */
    public static void screenChanged() {
        if (screen == null) return;
        final android.content.res.Configuration c = app.getResources().getConfiguration();
        layoutNow();
        guard("onConfigurationChanged", new Runnable() { public void run() { app.onConfigurationChanged(c); Activity a = top(); if (a != null) a.onConfigurationChanged(c); } });
    }

    /** colour Android would give the status bar: android:statusBarColor, else colorPrimaryDark, else black */
    public static int statusBarColor() {
        for (String a : new String[] { "statusBarColor", "colorPrimaryDark", "colorPrimaryVariant" }) {
            try { int c = res.colorOf(res.themeAttr(a)); if (c != 0) return c | 0xFF000000; } catch (Throwable t) { /* next */ }
        }
        return 0xFF000000;
    }
    /** the theme's window background colour (fills behind the home bar) */
    public static int windowBackground() {
        try { int c = res.colorOf(res.themeAttr("windowBackground")); if (c != 0) return c | 0xFF000000; } catch (Throwable t) { /* default */ }
        return 0xFFFAFAFA;
    }

    private static final Map<String, Integer> reported = new HashMap<String, Integer>();
    private static int overlays;
    public static void report(String what, Throwable t) {
        for (Throwable c = t; c != null; c = c.getCause()) if (c instanceof AppQuit) return;   // already logged when it asked to quit
        // the same error again (a layout that keeps failing): log it a few times, show it once, never loop
        String keyOf = what + ": " + t;
        Integer seen = reported.get(keyOf); reported.put(keyOf, seen == null ? 1 : seen + 1);
        if (seen != null) { if (seen < 3 || seen % 1000 == 0) log("droid-crash: " + what + " (again, x" + (seen + 1) + "): " + t); return; }
        StringWriter sw = new StringWriter(); t.printStackTrace(new PrintWriter(sw));
        log("droid-crash: " + what + ": " + sw);
        // the error box is a view: build it on the main thread (an error on a game's GL or worker thread would
        // otherwise make UIKit stop the app for touching views off the main thread)
        final String trace = sw.toString(), whatF = what;
        try { runOnMain(new Runnable() { public void run() { showError(whatF, trace); } }); } catch (Throwable ignored) {}
    }
    private static void showError(String what, String s) {
        try {
            if (screen == null || overlays >= 2) return;
            overlays++;
            TextView tv = new TextView(app);
            if (s.length() > 1800) s = s.substring(0, 1800) + "...";
            tv.setText("The app hit an error (" + what + "):\n\n" + s + "\n\nTap to dismiss.");
            tv.setTextSize(11); tv.setTextColor(0xFFFFFFFF); tv.setBackgroundColor(0xE0300000);
            int p = (int) (16 * res.density); tv.setPadding(p, p * 3, p, p);
            final TextView ref = tv;
            tv.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { overlays--; removeOverlay(ref); } });
            addOverlay(tv);
        } catch (Throwable ignored) {}
    }
}
