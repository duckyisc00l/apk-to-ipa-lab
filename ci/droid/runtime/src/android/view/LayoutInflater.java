package android.view;

import android.content.Context;
import android.util.AttributeSet;
import java.lang.reflect.Constructor;
import java.util.*;
import lab.droid.*;

/** Builds views from the APK's layouts (converted to JSON trees by ci/droid/res.py). */
public class LayoutInflater {
    public interface Factory { View onCreateView(String name, Context context, AttributeSet attrs); }
    public interface Factory2 extends Factory { View onCreateView(View parent, String name, Context context, AttributeSet attrs); }
    public interface Filter { boolean onLoadClass(Class clazz); }

    private static final WeakHashMap<Context, LayoutInflater> sByContext = new WeakHashMap<Context, LayoutInflater>();
    private static final HashMap<String, Constructor<? extends View>> sConstructors = new HashMap<String, Constructor<? extends View>>();
    /** names already known not to be classes: each miss would otherwise throw (slow on iOS) on every inflate */
    private static final java.util.Set<String> sMissing = new java.util.HashSet<String>();
    private static final String[] PREFIXES = { "android.widget.", "android.view.", "android.webkit.", "android.app." };
    protected final Context mContext;
    private Factory mFactory;
    private Factory2 mFactory2, mPrivateFactory;
    private Filter mFilter;
    private boolean mFactorySet;

    protected LayoutInflater(Context context) { mContext = context; }
    protected LayoutInflater(LayoutInflater original, Context newContext) { mContext = newContext; mFactory = original.mFactory; mFactory2 = original.mFactory2; mFilter = original.mFilter; }
    // as Android: asks the context, so a theme wrapper (AppCompat's, Material's theme overlays) hands out a clone of its
    // base context's inflater, which keeps the factory AppCompat installed (a header layout's <Button> is a MaterialButton)
    public static LayoutInflater from(Context context) {
        if (context == null) throw new AssertionError("LayoutInflater not found.");
        Object o = context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        return o instanceof LayoutInflater ? (LayoutInflater) o : lab$of(context);
    }
    private static final ThreadLocal<int[]> sDepth = new ThreadLocal<int[]>() { protected int[] initialValue() { return new int[1]; } };
    /** the context's own inflater (the system service): a wrapper's is a clone of its base context's, as ContextImpl and ContextThemeWrapper do */
    public static LayoutInflater lab$of(Context context) {
        synchronized (sByContext) { LayoutInflater li = sByContext.get(context); if (li != null) return li; }
        LayoutInflater li = null;
        Context base = context instanceof android.content.ContextWrapper ? ((android.content.ContextWrapper) context).getBaseContext() : null;
        int[] depth = sDepth.get();
        if (base != null && base != context && depth[0] < 24) {
            depth[0]++;
            try { li = from(base).cloneInContext(context); } finally { depth[0]--; }
        }
        if (li == null) { li = new LayoutInflater(context); if (context instanceof Factory2) li.mPrivateFactory = (Factory2) context; }
        synchronized (sByContext) { LayoutInflater had = sByContext.get(context); if (had != null) return had; sByContext.put(context, li); }
        return li;
    }
    public LayoutInflater cloneInContext(Context newContext) { LayoutInflater li = new LayoutInflater(this, newContext); if (newContext instanceof Factory2) li.mPrivateFactory = (Factory2) newContext; return li; }
    public Context getContext() { return mContext; }
    public final Factory getFactory() { return mFactory; }
    public final Factory2 getFactory2() { return mFactory2; }
    // as Android: once per inflater; a clone inherits its parent's factory and chains its own in front of it
    public void setFactory(Factory f) {
        if (mFactorySet) throw new IllegalStateException("A factory has already been set on this LayoutInflater");
        if (f == null) throw new NullPointerException("Given factory can not be null");
        mFactorySet = true;
        mFactory = mFactory == null ? f : new Merger(f, null, mFactory, mFactory2);
    }
    public void setFactory2(Factory2 f) {
        if (mFactorySet) throw new IllegalStateException("A factory has already been set on this LayoutInflater");
        if (f == null) throw new NullPointerException("Given factory can not be null");
        mFactorySet = true;
        if (mFactory == null) mFactory = mFactory2 = f;
        else { Merger m = new Merger(f, f, mFactory, mFactory2); mFactory = mFactory2 = m; }
    }
    private static final class Merger implements Factory2 {
        private final Factory f1, f2; private final Factory2 f12, f22;
        Merger(Factory f1, Factory2 f12, Factory f2, Factory2 f22) { this.f1 = f1; this.f12 = f12; this.f2 = f2; this.f22 = f22; }
        public View onCreateView(String name, Context c, AttributeSet a) { View v = f1.onCreateView(name, c, a); return v != null ? v : f2.onCreateView(name, c, a); }
        public View onCreateView(View parent, String name, Context c, AttributeSet a) {
            View v = f12 != null ? f12.onCreateView(parent, name, c, a) : f1.onCreateView(name, c, a);
            if (v != null) return v;
            return f22 != null ? f22.onCreateView(parent, name, c, a) : f2.onCreateView(name, c, a);
        }
    }
    public void setPrivateFactory(Factory2 f) { mPrivateFactory = f; }
    public Filter getFilter() { return mFilter; }
    public void setFilter(Filter f) { mFilter = f; }

    public View inflate(int resource, ViewGroup root) { return inflate(resource, root, root != null); }
    public View inflate(org.xmlpull.v1.XmlPullParser parser, ViewGroup root) { return inflate(parser, root, root != null); }
    public View inflate(org.xmlpull.v1.XmlPullParser parser, ViewGroup root, boolean attachToRoot) { throw new InflateException("inflate(XmlPullParser) is not supported on this runtime"); }
    public View inflate(int resource, ViewGroup root, boolean attachToRoot) {
        if (!Droid.perf || Droid.inflateDepth > 0) return inflate0(resource, root, attachToRoot);
        long t = System.nanoTime(); Droid.inflateDepth++;
        try { return inflate0(resource, root, attachToRoot); }
        finally { Droid.inflateDepth--; Droid.perfInflate += System.nanoTime() - t; Droid.perfInflates++; }
    }
    private View inflate0(int resource, ViewGroup root, boolean attachToRoot) {
        if (!sWarmStarted) lab$startWarm();
        Map<String, Object> tree = Droid.res.layout(resource);
        if (tree == null) {
            View fw = Framework.layout(resource, mContext);
            if (fw == null) throw new InflateException("Layout resource #0x" + Integer.toHexString(resource) + " not found");
            if (root != null) { ViewGroup.LayoutParams p = fw.getLayoutParams() != null ? fw.getLayoutParams() : root.generateLayoutParams(new Attrs("", new HashMap<String, Object>())); if (attachToRoot) { root.addView(fw, p); return root; } fw.setLayoutParams(root.generateLayoutParams(new Attrs("", lab$wh()))); }
            return fw;
        }
        return lab$inflate(tree, root, attachToRoot);
    }
    private static Map<String, Object> lab$wh() { Map<String, Object> m = new HashMap<String, Object>(); m.put("android:layout_width", "match_parent"); m.put("android:layout_height", "wrap_content"); return m; }

    @SuppressWarnings("unchecked")
    View lab$inflate(Map<String, Object> node, ViewGroup root, boolean attach) {
        String tag = (String) node.get("tag");
        Map<String, Object> a = Res.map(node.get("attrs"));
        if ("merge".equals(tag)) {
            if (root == null || !attach) throw new InflateException("<merge /> can be used only with a valid ViewGroup root and attachToRoot=true");
            lab$children(node, root);
            return root;
        }
        Attrs attrs = new Attrs(tag, a);
        View v = createViewFromTag(root, tag, mContext, attrs);
        ViewGroup.LayoutParams params = null;
        if (root != null) { params = root.generateLayoutParams(attrs); if (!attach) v.setLayoutParams(params); }
        if (v instanceof ViewGroup) lab$children(node, (ViewGroup) v);
        else lab$tags(node, v);
        v.lab$finishInflate();
        if (root != null && attach) { root.addView(v, params); return root; }
        return v;
    }
    @SuppressWarnings("unchecked")
    void lab$children(Map<String, Object> node, ViewGroup parent) {
        List<Object> kids = (List<Object>) node.get("children");
        if (kids == null) return;
        for (Object k : kids) {
            Map<String, Object> child = (Map<String, Object>) k;
            String tag = (String) child.get("tag");
            Map<String, Object> a = Res.map(child.get("attrs"));
            if ("requestFocus".equals(tag) || "blink".equals(tag)) continue;
            if ("tag".equals(tag)) { int id = Droid.res.refId(String.valueOf(a.get("android:id"))); Object val = Droid.res.resolve(a.get("android:value")); if (id != 0) parent.setTag(id, val); continue; }
            if ("include".equals(tag)) { lab$include(child, parent); continue; }
            Attrs attrs = new Attrs(tag, a);
            if (Droid.perf) { lab$childTimed(child, parent, tag, attrs); continue; }
            View v = createViewFromTag(parent, tag, mContext, attrs);
            ViewGroup.LayoutParams params = parent.generateLayoutParams(attrs);
            if (v instanceof ViewGroup) lab$children(child, (ViewGroup) v);
            else lab$tags(child, v);
            v.lab$finishInflate();
            parent.addView(v, params);
        }
    }
    /** lab$children's step for one child, timed per class (lab runs only) */
    private void lab$childTimed(Map<String, Object> child, ViewGroup parent, String tag, Attrs attrs) {
        long outer = Droid.perfEnter(), t0 = System.nanoTime();
        View v = createViewFromTag(parent, tag, mContext, attrs);
        Droid.perfExit(v.getClass(), 2, t0, outer);
        if (v instanceof ViewGroup) lab$children(child, (ViewGroup) v);
        else lab$tags(child, v);
        outer = Droid.perfEnter(); t0 = System.nanoTime();
        ViewGroup.LayoutParams params = parent.generateLayoutParams(attrs);
        v.lab$finishInflate();
        parent.addView(v, params);
        Droid.perfExit(v.getClass(), 3, t0, outer);
    }
    @SuppressWarnings("unchecked")
    void lab$tags(Map<String, Object> node, View v) {
        List<Object> kids = (List<Object>) node.get("children"); if (kids == null) return;
        for (Object k : kids) { Map<String, Object> c = (Map<String, Object>) k; if ("tag".equals(c.get("tag"))) { Map<String, Object> a = Res.map(c.get("attrs")); int id = Droid.res.refId(String.valueOf(a.get("android:id"))); if (id != 0) v.setTag(id, Droid.res.resolve(a.get("android:value"))); } }
    }
    void lab$include(Map<String, Object> node, ViewGroup parent) {
        Map<String, Object> a = Res.map(node.get("attrs"));
        Object layout = a.get("layout"); if (layout == null) layout = a.get("app:layout");
        int id = Droid.res.refId(String.valueOf(layout));
        if (id == 0) { Object th = Droid.res.resolve(layout); id = th == null ? 0 : Droid.res.refId(th.toString()); }
        Map<String, Object> tree = Droid.res.layout(id);
        if (tree == null) { Droid.missing("include of " + layout); return; }
        if ("merge".equals(tree.get("tag"))) { lab$children(tree, parent); return; }
        // the include's own id, visibility and layout_* attributes win over the included root's
        Map<String, Object> merged = new LinkedHashMap<String, Object>(Res.map(tree.get("attrs")));
        boolean hasSize = a.containsKey("android:layout_width") && a.containsKey("android:layout_height");
        for (Map.Entry<String, Object> e : a.entrySet()) {
            String k = e.getKey();
            if (k.equals("android:id") || k.equals("android:visibility") || (hasSize && k.startsWith("android:layout_"))) merged.put(k, e.getValue());
        }
        Map<String, Object> t2 = new LinkedHashMap<String, Object>(tree); t2.put("attrs", merged);
        lab$children(Collections.<String, Object>singletonMap("children", Collections.<Object>singletonList(t2)), parent);
    }

    // ---- warming: the first opening of a screen pays for loading each view class and looking up its constructor.
    // A little after launch a low-priority thread does that for every element name in the app's layouts, so later
    // screens open at their second-time speed. Classes are loaded and linked, not initialised (no static code runs
    // off the main thread), and nothing is inflated.
    private static volatile boolean sWarmStarted;
    private static synchronized void lab$startWarm() {
        if (sWarmStarted) return;
        sWarmStarted = true;
        Thread t = new Thread(new Runnable() { public void run() {
            try { Thread.sleep(1500); } catch (InterruptedException e) { return; }
            long t0 = System.nanoTime(); int n = 0;
            java.util.Set<String> names = new java.util.TreeSet<String>();
            try { for (Object tree : Droid.res.layouts.values()) lab$tags(tree, names); } catch (Throwable e) { return; }
            ClassLoader cl = LayoutInflater.class.getClassLoader();
            for (String name : names) {
                if (name.indexOf('.') >= 0) { if (lab$warmClass(cl, name)) n++; continue; }
                for (String p : PREFIXES) if (lab$warmClass(cl, p + name)) { n++; break; }
                lab$warmClass(cl, "androidx.appcompat.widget.AppCompat" + name);   // what AppCompat's factory swaps in
            }
            if (Droid.perf) Droid.log("perf: warmed " + n + " view classes in " + (System.nanoTime() - t0) / 1000000 + " ms (background)");
        } }, "lab-view-warm");
        t.setDaemon(true); t.setPriority(Thread.MIN_PRIORITY); t.start();
    }
    @SuppressWarnings("unchecked")
    private static void lab$tags(Object node, java.util.Set<String> out) {
        if (!(node instanceof Map)) return;
        Map<String, Object> m = (Map<String, Object>) node;
        Object tag = m.get("tag");
        if (tag instanceof String) { String s = (String) tag; if ("view".equals(s)) { Object a = m.get("attrs"); if (a instanceof Map && ((Map<?, ?>) a).get("class") instanceof String) out.add((String) ((Map<?, ?>) a).get("class")); } else if (!s.equals("merge") && !s.equals("include") && !s.equals("fragment") && !s.equals("requestFocus") && !s.equals("tag")) out.add(s); }
        Object kids = m.get("children");
        if (kids instanceof List) for (Object k : (List<Object>) kids) lab$tags(k, out);
    }
    @SuppressWarnings("unchecked")
    private static boolean lab$warmClass(ClassLoader cl, String full) {
        synchronized (sConstructors) { if (sConstructors.containsKey(full)) return true; if (sMissing.contains(full)) return false; }
        try {
            Class<?> cls = Class.forName(full, false, cl);
            if (!View.class.isAssignableFrom(cls)) return false;
            Constructor<? extends View> c = ((Class<? extends View>) cls).getConstructor(Context.class, AttributeSet.class);
            c.setAccessible(true);
            synchronized (sConstructors) { sConstructors.put(full, c); }
            return true;
        } catch (ClassNotFoundException | NoClassDefFoundError e) { synchronized (sConstructors) { sMissing.add(full); } return false; }
        catch (Throwable e) { return false; }
    }

    /** a view for an element name: the factories first, then android.widget/view classes, then a full class name */
    public View createViewFromTag(View parent, String name, Context context, AttributeSet attrs) {
        if ("view".equals(name)) name = ((Attrs) attrs).map.get("class");
        View v = null;
        try {
            if (mFactory2 != null) v = mFactory2.onCreateView(parent, name, context, attrs);
            else if (mFactory != null) v = mFactory.onCreateView(name, context, attrs);
            if (v == null && mPrivateFactory != null) v = mPrivateFactory.onCreateView(parent, name, context, attrs);
            if (v == null) v = name.indexOf('.') < 0 ? onCreateView(parent, name, attrs) : createView(name, null, attrs);
        } catch (InflateException e) { throw e; }
        catch (ClassNotFoundException e) { v = lab$placeholder(name, context, attrs, e); }
        catch (Throwable t) { throw new InflateException("Error inflating class " + name + ": " + t, t); }
        return v;
    }
    View lab$placeholder(String name, Context c, AttributeSet attrs, Throwable why) {
        Droid.missing("view class " + name);
        View v = name.contains("Layout") || name.contains("Group") || name.contains("Container") || name.contains("Pager") || name.contains("Scroll") ? new android.widget.FrameLayout(c, attrs) : new View(c, attrs);
        return v;
    }
    protected View onCreateView(View parent, String name, AttributeSet attrs) throws ClassNotFoundException { return onCreateView(name, attrs); }
    protected View onCreateView(String name, AttributeSet attrs) throws ClassNotFoundException {
        for (String p : PREFIXES) {
            synchronized (sConstructors) { if (sMissing.contains(p == null ? name : p + name)) continue; }   // no exception for a known miss
            try { return createView(name, p, attrs); } catch (ClassNotFoundException e) { /* next prefix */ }
        }
        throw new ClassNotFoundException(name);
    }
    public View onCreateView(Context viewContext, View parent, String name, AttributeSet attrs) throws ClassNotFoundException { return onCreateView(parent, name, attrs); }
    @SuppressWarnings("unchecked")
    public final View createView(String name, String prefix, AttributeSet attrs) throws ClassNotFoundException, InflateException {
        String full = prefix == null ? name : prefix + name;
        Constructor<? extends View> c;
        synchronized (sConstructors) { c = sConstructors.get(full); }
        try {
            if (c == null) {
                synchronized (sConstructors) { if (sMissing.contains(full)) throw new ClassNotFoundException(full); }
                Class<?> cls;
                try { cls = Class.forName(full); }
                catch (ClassNotFoundException | NoClassDefFoundError e) { synchronized (sConstructors) { sMissing.add(full); } throw e; }
                if (!View.class.isAssignableFrom(cls)) throw new InflateException(full + " is not a View");
                if (mFilter != null && !mFilter.onLoadClass(cls)) throw new InflateException("Class not allowed to be inflated " + full);
                c = ((Class<? extends View>) cls).getConstructor(Context.class, AttributeSet.class);
                c.setAccessible(true);
                synchronized (sConstructors) { sConstructors.put(full, c); }
            }
            return c.newInstance(mContext, attrs);
        } catch (ClassNotFoundException e) { throw e; }
        catch (NoClassDefFoundError e) { throw new ClassNotFoundException(full, e); }
        catch (NoSuchMethodException e) { throw new InflateException(full + " has no (Context, AttributeSet) constructor", e); }
        catch (java.lang.reflect.InvocationTargetException e) { throw new InflateException("Error inflating class " + full + ": " + e.getCause(), e.getCause()); }
        catch (InflateException e) { throw e; }
        catch (Exception e) { throw new InflateException("Error inflating class " + full, e); }
    }
}
