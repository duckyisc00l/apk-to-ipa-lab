package lab.droid;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import java.io.*;
import java.util.*;

/**
 * The app's home screen widgets as iPhone widgets. Each Android widget provider stands for one iPhone widget, offered
 * small, medium and large; each of those sizes is one Android widget id. When the app draws a widget (updateAppWidget),
 * its views are made off screen at that size, and the picture and the places to tap go into the folder the app shares
 * with its iPhone widget extension (droid-widgets/, beside droid-data/), which shows them. A tap on the iPhone widget
 * opens the app with a link that names the widget and the place, and the app sends that place's PendingIntent.
 */
public final class Widgets {
    /** the iPhone sizes, in points (also the Android dp the app is told): small, medium, large */
    public static final String[] FAMILIES = { "small", "medium", "large" };
    private static final float[][] SIZES = { { 170, 170 }, { 364, 170 }, { 364, 382 } };

    /** draws a view tree into a PNG file (the iPhone and the test bench each have one) */
    public interface Renderer { boolean render(View root, int wPx, int hPx, File png); }
    public static Renderer renderer;
    /** asks iOS to show the widgets afresh (WidgetKit's timeline reload) */
    public static Runnable reload;

    static final class Provider {
        String cls, key, label; AppWidgetProviderInfo info; int index; long period;
    }
    private static List<Provider> providers;
    private static final Map<Integer, RemoteViews> views = new HashMap<Integer, RemoteViews>();
    private static final Map<Integer, List<Object[]>> clicks = new HashMap<Integer, List<Object[]>>();
    private static final Set<Integer> dirty = new LinkedHashSet<Integer>();
    private static final List<int[]> pendingClicks = new ArrayList<int[]>();
    private static boolean posted, started;

    public static synchronized List<Provider> providers() {
        if (providers != null) return providers;
        if (Droid.res == null || Droid.app == null) return new ArrayList<Provider>();   // not started yet: asked again later
        providers = new ArrayList<Provider>();
        int i = 0;
        for (Map.Entry<String, Object> e : Res.map(Droid.res.manifest.get("components")).entrySet()) {
            Map<String, Object> c = Res.map(e.getValue());
            Object acts = c.get("actions");
            if (!"receiver".equals(Res.str(c.get("kind"))) || !(acts instanceof List) || !((List<?>) acts).contains(AppWidgetManager.ACTION_APPWIDGET_UPDATE)) continue;
            Object md = Res.map(c.get("metaData")).get("android.appwidget.provider");
            if (!(md instanceof Map)) continue;
            Provider p = new Provider(); p.cls = e.getKey(); p.index = i++;
            p.key = keyOf(p.cls);
            p.info = info(p, Res.str(((Map<?, ?>) md).get("r")), Res.str(c.get("label")));
            providers.add(p);
        }
        return providers;
    }
    /** the provider's name as the iPhone widget extension knows it (appex.py makes the same) */
    public static String keyOf(String cls) { return cls.replaceAll("[^A-Za-z0-9]", "_"); }

    private static AppWidgetProviderInfo info(Provider p, String xmlRef, String label) {
        AppWidgetProviderInfo in = new AppWidgetProviderInfo();
        in.provider = new ComponentName(Droid.res.pkg, p.cls);
        Map<String, Object> attrs = new HashMap<String, Object>();
        if (xmlRef != null && xmlRef.startsWith("@xml/")) {
            Object t = Droid.res.xml.get("xml/" + xmlRef.substring(5));
            if (t instanceof Map) attrs = Res.map(((Map<?, ?>) t).get("attrs"));
        }
        android.content.res.Resources r = Droid.app.getResources();
        in.minWidth = dim(attrs.get("android:minWidth")); in.minHeight = dim(attrs.get("android:minHeight"));
        in.minResizeWidth = dim(attrs.get("android:minResizeWidth")); in.minResizeHeight = dim(attrs.get("android:minResizeHeight"));
        in.maxResizeWidth = dim(attrs.get("android:maxResizeWidth")); in.maxResizeHeight = dim(attrs.get("android:maxResizeHeight"));
        in.targetCellWidth = Res.parseInt(String.valueOf(attrs.get("android:targetCellWidth") == null ? "0" : attrs.get("android:targetCellWidth")));
        in.targetCellHeight = Res.parseInt(String.valueOf(attrs.get("android:targetCellHeight") == null ? "0" : attrs.get("android:targetCellHeight")));
        in.updatePeriodMillis = Res.parseInt(String.valueOf(attrs.get("android:updatePeriodMillis") == null ? "0" : attrs.get("android:updatePeriodMillis")));
        in.initialLayout = ref(r, attrs.get("android:initialLayout"), "layout");
        in.previewLayout = ref(r, attrs.get("android:previewLayout"), "layout");
        in.previewImage = ref(r, attrs.get("android:previewImage"), "drawable");
        in.configure = attrs.get("android:configure") == null ? null : new ComponentName(Droid.res.pkg, full(Res.str(attrs.get("android:configure"))));
        in.resizeMode = AppWidgetProviderInfo.RESIZE_BOTH;
        in.widgetCategory = AppWidgetProviderInfo.WIDGET_CATEGORY_HOME_SCREEN;
        String lab = label;
        try { if (lab != null && lab.startsWith("@string/")) lab = r.getString(r.getIdentifier(lab.substring(8), "string", Droid.res.pkg)); } catch (Throwable t) { lab = null; }
        if (lab == null) try { lab = String.valueOf(Droid.app.getPackageManager().getApplicationLabel(Droid.app.getApplicationInfo())); } catch (Throwable t) { lab = Droid.res.pkg; }
        in.label = lab; p.label = lab;
        p.period = in.updatePeriodMillis <= 0 ? 0 : Math.max(30 * 60000L, in.updatePeriodMillis);
        return in;
    }
    private static String full(String n) { return n.startsWith(".") ? Droid.res.pkg + n : n; }
    private static int dim(Object v) { if (v == null) return 0; try { return Math.round(Droid.res.dimen(v)); } catch (Throwable t) { return 0; } }
    private static int ref(android.content.res.Resources r, Object v, String type) {
        String s = Res.str(v); if (s == null || !s.startsWith("@")) return 0;
        int slash = s.indexOf('/'); if (slash < 0) return 0;
        try { return r.getIdentifier(s.substring(slash + 1), s.substring(1, slash), Droid.res.pkg); } catch (Throwable t) { return 0; }
    }

    // ---- ids: provider (index + 1) * 10 + size ----
    public static int[] ids(String cls) {
        for (Provider p : providers()) if (p.cls.equals(cls)) return new int[] { (p.index + 1) * 10, (p.index + 1) * 10 + 1, (p.index + 1) * 10 + 2 };
        return new int[0];
    }
    /** the ids the app sees from AppWidgetManager: the sizes the phone has shown this app's widgets at (sizes.json,
     *  written by the widget extension), as Android lists only placed widgets. Before any is shown, the drawing pass
     *  and the app's background work (Glance draws from a worker) see all three sizes, so a widget shows the app's
     *  picture the moment it is placed; the app's screens see none, as on a phone with no widget placed (Catima
     *  divides by its card count for each placed widget when its list opens, and has no cards yet: Dec 22). */
    static volatile boolean drawing;
    public static int[] placedIds(String cls) {
        int[] all = ids(cls);
        if (all.length == 0) return all;
        try {
            File f = new File(folder(), "sizes.json");
            if (!f.isFile()) return drawing || (Droid.be != null && !Droid.be.isMainThread()) ? all : new int[0];
            Map<String, Object> m = Res.map(Json.parse(new String(readAll(f), "UTF-8")));
            int n = 0; int[] out = new int[all.length];
            for (int id : all) if (m.containsKey(FAMILIES[id % 10])) out[n++] = id;
            return java.util.Arrays.copyOf(out, n);
        } catch (Throwable t) { return all; }
    }
    /** set on the drawing pass's APPWIDGET_UPDATE while no widget has been placed: an error there is logged, not shown */
    public static final String lab$PREVIEW = "lab.widgets.preview";
    static Provider provider(int id) { int i = id / 10 - 1; List<Provider> l = providers(); return i >= 0 && i < l.size() && id % 10 < 3 ? l.get(i) : null; }
    public static AppWidgetProviderInfo info(int id) { Provider p = provider(id); return p == null ? null : p.info; }
    public static List<AppWidgetProviderInfo> infos() { List<AppWidgetProviderInfo> l = new ArrayList<AppWidgetProviderInfo>(); for (Provider p : providers()) l.add(p.info); return l; }
    /** the widget's size in points (dp), as the iPhone widget extension last saw it */
    public static float[] size(int id) {
        float[] s = SIZES[Math.max(0, Math.min(2, id % 10))].clone();
        try {
            File f = new File(folder(), "sizes.json");
            if (f.isFile()) {
                Object j = Json.parse(new String(readAll(f), "UTF-8"));
                Object v = Res.map(j).get(FAMILIES[id % 10]);
                if (v instanceof List && ((List<?>) v).size() == 2) { s[0] = ((Number) ((List<?>) v).get(0)).floatValue(); s[1] = ((Number) ((List<?>) v).get(1)).floatValue(); }
            }
        } catch (Throwable t) { /* the usual sizes */ }
        return s;
    }
    public static android.os.Bundle options(int id) {
        float[] s = size(id); android.os.Bundle b = new android.os.Bundle();
        b.putInt(AppWidgetManager.OPTION_APPWIDGET_MIN_WIDTH, Math.round(s[0])); b.putInt(AppWidgetManager.OPTION_APPWIDGET_MAX_WIDTH, Math.round(s[0]));
        b.putInt(AppWidgetManager.OPTION_APPWIDGET_MIN_HEIGHT, Math.round(s[1])); b.putInt(AppWidgetManager.OPTION_APPWIDGET_MAX_HEIGHT, Math.round(s[1]));
        b.putInt(AppWidgetManager.OPTION_APPWIDGET_HOST_CATEGORY, AppWidgetProviderInfo.WIDGET_CATEGORY_HOME_SCREEN);
        ArrayList<android.util.SizeF> sizes = new ArrayList<android.util.SizeF>(); sizes.add(new android.util.SizeF(s[0], s[1]));
        putList(b, AppWidgetManager.OPTION_APPWIDGET_SIZES, sizes);
        return b;
    }
    @SuppressWarnings({ "rawtypes", "unchecked" }) private static void putList(android.os.Bundle b, String k, ArrayList l) { b.putParcelableArrayList(k, l); }
    /** where the pictures go: beside the app's data, in the folder the app shares with its widget extension */
    public static File folder() { File d = new File(Droid.be.dataDir().getParentFile(), "droid-widgets"); d.mkdirs(); return d; }

    /** the app started: its providers draw their widgets, as Android asks a new widget to (and again every updatePeriodMillis) */
    public static void start() {
        if (started || providers().isEmpty()) return;
        started = true;
        for (final Provider p : providers()) {
            final ComponentName cn = new ComponentName(Droid.res.pkg, p.cls);
            Intent en = new Intent(AppWidgetManager.ACTION_APPWIDGET_ENABLED); en.setComponent(cn);
            Broadcasts.send(Droid.app, en);
            final Runnable up = new Runnable() { public void run() {
                Intent u = new Intent(AppWidgetManager.ACTION_APPWIDGET_UPDATE); u.setComponent(cn);
                u.putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, ids(p.cls));
                if (placedIds(p.cls).length == 0) u.putExtra(lab$PREVIEW, true);
                Broadcasts.send(Droid.app, u);
                if (p.period > 0) Droid.be.post(this, p.period);
            } };
            Droid.be.post(up, 0);
        }
        Droid.log("droid: " + providers().size() + " widget provider(s) drawing their iPhone widgets");
    }
    /** Droid.start: the app is up; its widgets are drawn once its first screen has had its turn */
    public static void appStarted() {
        Droid.be.post(new Runnable() { public void run() {
            start();
            List<int[]> waiting; synchronized (Widgets.class) { waiting = new ArrayList<int[]>(pendingClicks); pendingClicks.clear(); }
            for (int[] c : waiting) click(c[0], c[1]);
        } }, 1500);
    }

    public static synchronized void update(int id, RemoteViews rv, boolean partial) {
        if (provider(id) == null || rv == null) return;
        if (partial && views.containsKey(id)) { RemoteViews old = views.get(id).clone(); old.mergeRemoteViews(rv); views.put(id, old); }
        else views.put(id, rv);
        changed(id);
    }
    public static synchronized void changed(int id) {
        if (provider(id) == null) return;
        dirty.add(id);
        if (posted) return; posted = true;
        // several updates in a row (one per size, or a burst while playing) make one drawing
        Droid.be.post(new Runnable() { public void run() { flush(); } }, 300);
    }
    private static int drawn;
    /** one widget size per turn of the main thread, so drawing three sizes never holds up the app's own frames */
    /** when the person last touched the app (the iPhone side sets it): widget pictures wait for a quiet moment */
    public static volatile long touchedAt;
    private static void flush() {
        if (touchedAt != 0 && System.nanoTime() - touchedAt < 600_000_000L) {   // a finger is on the app, or just lifted
            Droid.be.post(new Runnable() { public void run() { flush(); } }, 250); return; }
        int id;
        synchronized (Widgets.class) {
            Iterator<Integer> it = dirty.iterator();
            if (!it.hasNext()) { posted = false; return; }
            id = it.next(); it.remove();
        }
        if (draw(id)) drawn++;
        boolean more; synchronized (Widgets.class) { more = !dirty.isEmpty(); if (!more) posted = false; }
        if (more) { Droid.be.post(new Runnable() { public void run() { flush(); } }, 16); return; }
        if (drawn > 0 && reload != null) try { reload.run(); } catch (Throwable t) { Droid.log("droid: widget reload: " + t); }
        drawn = 0;
        List<int[]> waiting;
        synchronized (Widgets.class) { waiting = new ArrayList<int[]>(pendingClicks); pendingClicks.clear(); }
        for (int[] c : waiting) click(c[0], c[1]);
    }

    /** make the widget's views at its iPhone size and save its picture and its places to tap */
    static boolean draw(final int id) {
        final Provider p = provider(id); RemoteViews rv; synchronized (Widgets.class) { rv = views.get(id); }
        if (p == null || rv == null || renderer == null) return false;
        long t0 = System.nanoTime();
        float[] s = size(id); float d = Droid.res.density;
        int w = Math.round(s[0] * d), h = Math.round(s[1] * d);
        try {
            RemoteViews r = rv.lab$forSize(s[0], s[1]);
            FrameLayout frame = new FrameLayout(Droid.app);
            View v = r.apply(Droid.app, frame);
            frame.addView(v, new FrameLayout.LayoutParams(-1, -1));
            lists(v);
            frame.lab$attachRoot(true);
            frame.measure(View.MeasureSpec.makeMeasureSpec(w, View.MeasureSpec.EXACTLY), View.MeasureSpec.makeMeasureSpec(h, View.MeasureSpec.EXACTLY));
            frame.layout(0, 0, w, h);
            List<Object[]> places = new ArrayList<Object[]>();
            StringBuilder js = new StringBuilder("{\"id\":").append(id).append(",\"places\":[");
            collect(frame, frame, null, places);
            for (int i = 0; i < places.size(); i++) {
                int[] b = (int[]) places.get(i)[2];
                js.append(i == 0 ? "" : ",").append(String.format(Locale.ROOT, "{\"n\":%d,\"x\":%.4f,\"y\":%.4f,\"w\":%.4f,\"h\":%.4f}", i, b[0] / (float) w, b[1] / (float) h, b[2] / (float) w, b[3] / (float) h));
            }
            js.append("]}");
            String base = p.key + "-" + FAMILIES[id % 10];
            File dir = folder(), png = new File(dir, base + ".png"), tmp = new File(dir, base + ".tmp.png");
            if (!renderer.render(frame, w, h, tmp)) { Droid.log("droid: widget " + base + " not drawn"); return false; }
            tmp.renameTo(png);
            writeAll(new File(dir, base + ".json"), js.toString());
            frame.lab$attachRoot(false);
            synchronized (Widgets.class) { clicks.put(id, places); }
            Droid.log("droid: widget " + base + " drawn " + w + "x" + h + " px, " + places.size() + " place(s) to tap, in " + (System.nanoTime() - t0) / 1000000 + " ms");
            return true;
        } catch (Throwable t) { Droid.report("widget " + p.cls, t); return false; }
    }
    /** a list in the widget (ListView, GridView, StackView): its items from the app's RemoteViewsService or its own list */
    private static void lists(View v) {
        Object a = v.getTag(RemoteViews.lab$ADAPTER_TAG);
        if (a != null && v instanceof AdapterView) {
            final List<RemoteViews> items = new ArrayList<RemoteViews>();
            if (a instanceof RemoteViews.RemoteCollectionItems) { RemoteViews.RemoteCollectionItems c = (RemoteViews.RemoteCollectionItems) a; for (int i = 0; i < c.getItemCount(); i++) items.add(c.getItemView(i)); }
            else if (a instanceof Intent && ((Intent) a).getComponent() != null) {
                // Android asks a list widget's factory for its items on a binder thread, not the main one: apps read their
                // database there, and Room refuses to on the main thread (Fossify Calendar, Nextcloud Deck, Dec 22)
                final Intent in = (Intent) a; final Throwable[] err = new Throwable[1]; final List<RemoteViews> got = new ArrayList<RemoteViews>();
                Thread th = new Thread(new Runnable() { public void run() {
                    try {
                        RemoteViewsService s = (RemoteViewsService) Class.forName(in.getComponent().getClassName()).newInstance();
                        s.lab$attach(Droid.app); s.onCreate();
                        RemoteViewsService.RemoteViewsFactory f = s.onGetViewFactory(in);
                        f.onCreate(); f.onDataSetChanged();
                        for (int i = 0, n = Math.min(f.getCount(), 30); i < n; i++) { RemoteViews it = f.getViewAt(i); if (it != null) synchronized (got) { got.add(it); } }
                        f.onDestroy(); s.onDestroy();
                    } catch (Throwable t) { err[0] = t; }
                } }, "widget-list");
                th.setDaemon(true); th.start();
                try { th.join(10000); } catch (InterruptedException e) { }
                synchronized (got) { items.addAll(got); }
                if (th.isAlive()) Droid.log("droid: widget list " + in.getComponent().getClassName() + " still loading after 10 s; drawn with " + items.size() + " item(s)");
                else if (err[0] != null) Droid.log("droid: widget list " + in.getComponent().getClassName() + ": " + err[0]);
            }
            Object empty = v.getTag(RemoteViews.lab$EMPTY_TAG);
            if (items.isEmpty() && empty instanceof Integer) { View e = v.getRootView().findViewById((Integer) empty); if (e != null) { e.setVisibility(View.VISIBLE); v.setVisibility(View.GONE); } }
            setAdapter((AdapterView<?>) v, new BaseAdapter() {
                public int getCount() { return items.size(); }
                public Object getItem(int i) { return items.get(i); }
                public long getItemId(int i) { return i; }
                public View getView(int i, View convert, ViewGroup parent) { View x = items.get(i).apply(Droid.app, parent); lists(x); return x; }
            });
        }
        if (v instanceof ViewGroup) { ViewGroup g = (ViewGroup) v; for (int i = 0; i < g.getChildCount(); i++) lists(g.getChildAt(i)); }
    }
    @SuppressWarnings({ "rawtypes", "unchecked" }) private static void setAdapter(AdapterView v, Adapter a) { v.setAdapter(a); }
    /** the views that open something when tapped, with their place in the widget (pixels) */
    private static void collect(View root, View v, PendingIntent template, List<Object[]> out) {
        if (v.getVisibility() != View.VISIBLE) return;
        Object t = v.getTag(RemoteViews.lab$TEMPLATE_TAG); if (t instanceof PendingIntent) template = (PendingIntent) t;
        Object c = v.getTag(RemoteViews.lab$CLICK_TAG), f = v.getTag(RemoteViews.lab$FILL_TAG);
        if (c instanceof PendingIntent || (f instanceof Intent && template != null)) {
            int x = 0, y = 0; for (View u = v; u != null && u != root; u = u.getParent() instanceof View ? (View) u.getParent() : null) { x += u.getLeft() - u.getScrollX(); y += u.getTop() - u.getScrollY(); }
            if (v.getWidth() > 0 && v.getHeight() > 0)
                out.add(new Object[] { c instanceof PendingIntent ? c : template, c instanceof PendingIntent ? null : f, new int[] { x, y, v.getWidth(), v.getHeight() } });
        }
        if (v instanceof ViewGroup) { ViewGroup g = (ViewGroup) v; for (int i = 0; i < g.getChildCount(); i++) collect(root, g.getChildAt(i), template, out); }
    }

    /** the iPhone widget was tapped at place n (or anywhere, n = -1): send that place's intent, as the launcher would */
    public static void click(final int id, final int n) {
        if (Droid.app == null || Droid.be == null) { synchronized (Widgets.class) { pendingClicks.add(new int[] { id, n }); } return; }   // the tap started the app: after its start
        List<Object[]> places; synchronized (Widgets.class) { places = clicks.get(id); }
        if (places == null) {   // the app was started by the tap: its widget is drawn first, then the tap goes through
            synchronized (Widgets.class) { pendingClicks.add(new int[] { id, n }); }
            start(); changed(id); return;
        }
        Object[] p = n >= 0 && n < places.size() ? places.get(n) : null;
        if (p == null) {   // the whole widget (a small iPhone widget has one link): the biggest place, as a tap in its middle would hit
            long best = -1;
            for (Object[] q : places) { int[] b = (int[]) q[2]; long a = (long) b[2] * b[3]; if (a > best) { best = a; p = q; } }
        }
        if (p == null) return;
        final PendingIntent pi = (PendingIntent) p[0]; final Intent fill = (Intent) p[1];
        Droid.log("droid: widget tap " + id + " place " + n);
        Droid.guard("widget tap", new Runnable() { public void run() { try { pi.send(Droid.app, 0, fill); } catch (Throwable t) { throw new RuntimeException(t); } } });
        // on Android a widget button that sends a broadcast leaves the app shut; an iPhone widget tap opens it, and the
        // screen it opens on had its onResume before the broadcast ran: show it again once the broadcast is handled
        if (!pi.isActivity()) Droid.be.post(new Runnable() { public void run() {
            final android.app.Activity a = Droid.top(); if (a == null) return;
            Droid.guard("onPause/onResume after a widget tap", new Runnable() { public void run() { a.performPause(); a.performResume(); } });
        } }, 30);
    }
    /** a widget link: scheme://lab-widget?id=ID&n=N */
    public static boolean link(String url) {
        if (url == null || !url.contains("://lab-widget")) return false;
        int id = num(url, "id="), n = num(url, "n=");
        if (id > 0) click(id, n);
        return true;
    }
    private static int num(String url, String key) {
        int i = url.indexOf(key); if (i < 0) return -1; i += key.length();
        int e = i; while (e < url.length() && (Character.isDigit(url.charAt(e)) || url.charAt(e) == '-')) e++;
        try { return Integer.parseInt(url.substring(i, e)); } catch (Throwable t) { return -1; }
    }

    static byte[] readAll(File f) throws IOException { try (InputStream in = new FileInputStream(f)) { ByteArrayOutputStream o = new ByteArrayOutputStream(); byte[] b = new byte[8192]; int r; while ((r = in.read(b)) > 0) o.write(b, 0, r); return o.toByteArray(); } }
    static void writeAll(File f, String s) throws IOException { File t = new File(f.getPath() + ".tmp"); try (OutputStream o = new FileOutputStream(t)) { o.write(s.getBytes("UTF-8")); } t.renameTo(f); }
}
