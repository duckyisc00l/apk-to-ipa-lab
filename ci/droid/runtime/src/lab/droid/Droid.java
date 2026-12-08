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
    public static Res res;
    public static Application app;
    public static final List<Activity> stack = new ArrayList<Activity>();
    /** the whole screen: the top activity's window, then overlays (dialogs, toasts) */
    public static FrameLayout screen;
    static boolean layoutPending;
    private static final Set<String> loggedOnce = new HashSet<String>();

    public static void log(String s) { if (be != null) be.log(s); else System.err.println(s); }
    /** log a missing feature once per name (the lab collects these lines: "droid-missing: ...") */
    public static void missing(String what) { if (loggedOnce.add(what)) log("droid-missing: " + what); }

    @SuppressWarnings("unchecked")
    public static void start(Backend b) {
        be = b;
        res = Res.load(new File(b.bundleDir(), "res.json"));
        res.density = b.density();
        log("droid: start " + res.pkg + " density " + res.density + " screen " + b.screenWidth() + "x" + b.screenHeight());
        guard("application", new Runnable() { public void run() {
            String an = Res.str(res.manifest.get("application"));
            Application a = null;
            if (an != null) try { a = (Application) Class.forName(an).newInstance(); } catch (Throwable t) { log("droid: application class " + an + " failed: " + t); }
            app = a != null ? a : new Application();
        }});
        if (app == null) app = new Application();
        Extensions.startAll((java.util.List<Object>) res.xml.get("extensions"));
        screen = new FrameLayout(app);
        screen.setBackgroundColor(0xFFFFFFFF);
        be.setRoot(screen.nv());
        be.setOnBack(new Runnable() { public void run() { back(); } });
        guard("Application.onCreate", new Runnable() { public void run() { app.onCreate(); } });
        Intent i = new Intent();
        i.setComponent(new ComponentName(res.pkg, Res.str(res.manifest.get("launcher"))));
        i.setAction(Intent.ACTION_MAIN);
        launch(i, -1, null);
    }

    public static Activity top() { return stack.isEmpty() ? null : stack.get(stack.size() - 1); }

    public static void back() {
        final Activity a = top(); if (a == null) return;
        guard("onBackPressed", new Runnable() { public void run() { a.onBackPressed(); } });
    }

    /** start the activity an Intent names (or open its URL outside the app) */
    public static void launch(final Intent intent, final int requestCode, final Activity from) {
        String cls = intent.getComponent() == null ? null : intent.getComponent().getClassName();
        if (cls == null) {
            String act = intent.getAction();
            if (Intent.ACTION_VIEW.equals(act) && intent.getData() != null) { be.openUrl(intent.getData().toString()); return; }
            if (Intent.ACTION_SEND.equals(act)) { CharSequence t = intent.getCharSequenceExtra(Intent.EXTRA_TEXT); be.share(t == null ? "" : t.toString()); return; }
            if (Intent.ACTION_CHOOSER.equals(act)) { Intent inner = (Intent) intent.getParcelableExtra(Intent.EXTRA_INTENT); if (inner != null) launch(inner, requestCode, from); return; }
            if (Intent.ACTION_DIAL.equals(act) || Intent.ACTION_SENDTO.equals(act)) { if (intent.getData() != null) be.openUrl(intent.getData().toString()); return; }
            missing("intent " + act + " " + intent.getData());
            return;
        }
        if (cls.startsWith(".")) cls = res.pkg + cls;
        final String name = cls;
        guard("start " + name, new Runnable() { public void run() {
            Activity a;
            try { a = (Activity) Class.forName(name).newInstance(); }
            catch (Throwable t) { throw new RuntimeException("can't create activity " + name, t); }
            Activity prev = top();
            if (prev != null && (intent.getFlags() & Intent.FLAG_ACTIVITY_CLEAR_TOP) == 0) prev.performPause();
            if ((intent.getFlags() & (Intent.FLAG_ACTIVITY_CLEAR_TASK)) != 0) {
                for (Activity old : new ArrayList<Activity>(stack)) old.performDestroy();
                stack.clear();
            }
            a.attach(app, intent, from, requestCode);
            stack.add(a);
            show(a);
            a.performCreate();
        }});
    }

    /** remove a finished activity and go back to the one under it */
    public static void finished(final Activity a) {
        int idx = stack.indexOf(a); if (idx < 0) return;
        boolean wasTop = idx == stack.size() - 1;
        stack.remove(idx);
        guard("destroy", new Runnable() { public void run() { a.performDestroy(); } });
        if (!wasTop) return;
        final Activity under = top();
        if (under == null) {   // iPhone apps don't quit: start again from the launcher
            Intent i = new Intent(); i.setComponent(new ComponentName(res.pkg, Res.str(res.manifest.get("launcher"))));
            launch(i, -1, null); return;
        }
        show(under);
        if (a.requestCode() >= 0 && a.caller() == under)
            guard("onActivityResult", new Runnable() { public void run() { under.deliverResult(a.requestCode(), a.resultCode(), a.resultData()); } });
        guard("resume", new Runnable() { public void run() { under.performResume(); } });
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

    private static final Runnable LAYOUT = new Runnable() { public void run() { layoutPending = false; lastLayout = System.nanoTime(); layoutNow(); } };
    private static long lastLayout;
    /** layout at most once per 16 ms frame, like Android's vsync (apps that request layout from layout callbacks can't spin) */
    public static void requestLayout() {
        if (layoutPending || be == null) return;
        layoutPending = true;
        long since = (System.nanoTime() - lastLayout) / 1000000;
        be.post(LAYOUT, since >= 16 ? 0 : 16 - since);
    }
    public static void layoutNow() {
        if (screen == null) return;
        int w = be.screenWidth(), h = be.screenHeight();
        try {
            screen.measure(View.MeasureSpec.makeMeasureSpec(w, View.MeasureSpec.EXACTLY), View.MeasureSpec.makeMeasureSpec(h, View.MeasureSpec.EXACTLY));
            screen.layout(0, 0, w, h);
            android.view.ViewTreeObserver.lab$afterLayout();
        } catch (Throwable t) { report("layout", t); }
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

    public static void report(String what, Throwable t) {
        StringWriter sw = new StringWriter(); t.printStackTrace(new PrintWriter(sw));
        log("droid-crash: " + what + ": " + sw);
        try {
            if (screen == null) return;
            TextView tv = new TextView(app);
            String s = sw.toString(); if (s.length() > 1800) s = s.substring(0, 1800) + "...";
            tv.setText("The app hit an error (" + what + "):\n\n" + s + "\n\nTap to dismiss.");
            tv.setTextSize(11); tv.setTextColor(0xFFFFFFFF); tv.setBackgroundColor(0xE0300000);
            int p = (int) (16 * res.density); tv.setPadding(p, p * 3, p, p);
            final TextView ref = tv;
            tv.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { removeOverlay(ref); } });
            addOverlay(tv);
        } catch (Throwable ignored) {}
    }
}
