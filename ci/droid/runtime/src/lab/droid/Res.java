package lab.droid;

import java.io.*;
import java.util.*;

/**
 * The APK's resources, converted at build time by ci/droid/res.py into res.json:
 * { package, ids: {"2131...": ["layout","main"]}, values: {type: {name: value}}, layouts: {name: tree},
 *   drawables: {name: path | tree}, styles: {name: {parent, items}}, attrs: {"16842..": "textSize"}, manifest: {...} }
 * Values are strings as written in the XML ("16dp", "#FF0000", "@string/x", "?attr/colorPrimary").
 */
public final class Res {
    public final Map<Integer, String[]> ids = new HashMap<Integer, String[]>();
    public final Map<String, Integer> byName = new HashMap<String, Integer>();
    public final Map<String, Map<String, Object>> values = new HashMap<String, Map<String, Object>>();
    public final Map<String, Object> layouts, drawables, styles, manifest, xml;
    public final Map<Integer, String> androidAttrs = new HashMap<Integer, String>();
    /** android.R ids by "type/name" (framework resources the app refers to as @android:type/name) */
    public final Map<String, Integer> androidByName = new HashMap<String, Integer>();
    public final String pkg;
    float density = 3f;
    public float density() { return density; }
    private int nextId = 0x7e000000;

    @SuppressWarnings("unchecked")
    public Res(String json) {
        Map<String, Object> m = (Map<String, Object>) Json.parse(json);
        pkg = str(m.get("package"));
        Map<String, Object> idm = map(m.get("ids"));
        for (Map.Entry<String, Object> e : idm.entrySet()) {
            List<Object> tn = (List<Object>) e.getValue();
            int id = (int) Long.parseLong(e.getKey());
            String[] v = { str(tn.get(0)), str(tn.get(1)) };
            ids.put(id, v); byName.put(v[0] + "/" + v[1], id);
        }
        for (Map.Entry<String, Object> e : map(m.get("values")).entrySet()) values.put(e.getKey(), map(e.getValue()));
        layouts = map(m.get("layouts")); drawables = map(m.get("drawables")); styles = map(m.get("styles"));
        manifest = map(m.get("manifest")); xml = new HashMap<String, Object>(map(m.get("xml")));
        xml.put("android", map(m.get("android"))); xml.put("files", map(m.get("files"))); xml.put("extensions", m.get("extensions"));
        for (Map.Entry<String, Object> e : map(m.get("attrs")).entrySet()) androidAttrs.put((int) Long.parseLong(e.getKey()), str(e.getValue()));
        for (Map.Entry<String, Object> e : map(m.get("android")).entrySet()) androidByName.put(str(e.getValue()), (int) Long.parseLong(e.getKey()));
    }
    @SuppressWarnings("unchecked") public static Map<String, Object> map(Object o) { return o == null ? new HashMap<String, Object>() : (Map<String, Object>) o; }
    public static String str(Object o) { return o == null ? null : o.toString(); }

    public static Res load(File f) {
        try {
            InputStream in = new FileInputStream(f); ByteArrayOutputStream b = new ByteArrayOutputStream();
            byte[] buf = new byte[65536]; int n; while ((n = in.read(buf)) > 0) b.write(buf, 0, n); in.close();
            return new Res(new String(b.toByteArray(), "UTF-8"));
        } catch (IOException e) { throw new RuntimeException("can't read " + f, e); }
    }

    /** a vector drawable's own XML, which the build keeps in a file of its own beside its picture (read on first use) */
    private final HashMap<String, Object> vectorTrees = new HashMap<String, Object>();
    public synchronized Object vectorTree(Object entry) {
        if (!(entry instanceof Map)) return null;
        Object rel = ((Map<?, ?>) entry).get("tree");
        if (rel == null || Droid.be == null) return null;
        String k = rel.toString();
        if (vectorTrees.containsKey(k)) return vectorTrees.get(k);
        Object t = null;
        try {
            InputStream in = new FileInputStream(new File(Droid.be.bundleDir(), k)); ByteArrayOutputStream b = new ByteArrayOutputStream();
            byte[] buf = new byte[16384]; int n; while ((n = in.read(buf)) > 0) b.write(buf, 0, n); in.close();
            t = Json.parse(new String(b.toByteArray(), "UTF-8"));
        } catch (IOException e) { Droid.log("droid-missing: vector XML " + k + ": " + e); }
        vectorTrees.put(k, t);
        return t;
    }

    public String[] name(int id) { return ids.get(id); }
    private final Map<Integer, String> typeByRange = new HashMap<Integer, String>();
    /** the resource type an app id's type number stands for, from any other id of that type in the table (null if none):
     *  a download that left out a split (an APKPure "XAPK" holding only the base APK) still names its type */
    public synchronized String typeOfRange(int id) {
        int k = id >>> 16;
        if (typeByRange.containsKey(k)) return typeByRange.get(k);
        String t = null;
        for (Map.Entry<Integer, String[]> e : ids.entrySet()) if ((e.getKey() >>> 16) == k) { t = e.getValue()[0]; break; }
        typeByRange.put(k, t); return t;
    }
    private HashMap<String, Integer> androidAttrIds;   // name -> id, built on first use
    public Integer androidAttrId(String name) {
        HashMap<String, Integer> m = androidAttrIds;
        if (m == null) {
            m = new HashMap<String, Integer>(androidAttrs.size() * 2);
            for (Map.Entry<Integer, String> e : androidAttrs.entrySet()) if (!m.containsKey(e.getValue())) m.put(e.getValue(), e.getKey());
            androidAttrIds = m;
        }
        return m.get(name);
    }
    public int id(String type, String name) {
        Integer i = byName.get(type + "/" + name);
        if (i != null) return i;
        if (type.equals("id")) { int n = nextId++; ids.put(n, new String[]{type, name}); byName.put(type + "/" + name, n); return n; }
        return 0;
    }
    /** "@type/name", "@+id/name", "@android:type/name" -> id (0 if unknown) */
    public int refId(String ref) {
        if (ref == null || !ref.startsWith("@") || ref.equals("@null")) return 0;
        if (ref.startsWith("@android:")) { Integer a = androidByName.get(ref.substring(9)); return a == null ? 0 : a; }
        String r = ref.substring(ref.startsWith("@+") ? 2 : 1);
        int p = r.indexOf(':'); if (p >= 0) r = r.substring(p + 1);
        int s = r.indexOf('/'); if (s < 0) return 0;
        return id(r.substring(0, s), r.substring(s + 1));
    }

    /** ?attr/x chains followed to the reference or value they end at (Theme.resolveAttribute reports that one's id) */
    public String throughAttrs(String s) {
        for (int g = 0; g < 12 && s != null && s.startsWith("?"); g++) {
            Object v = themeAttr(s.substring(s.indexOf('/') + 1).replace("?", "").replace("android:", "").replace("attr/", ""));
            s = v == null ? null : v.toString();
        }
        return s;
    }
    private final Map<String, Integer> literalIds = new HashMap<String, Integer>();
    /** an id for a colour a theme gives as a literal (#AARRGGBB): Android apps read such colours by resource id */
    public int literalColorId(String literal) { return literalId("color", literal); }
    /** the same for a literal size (16dp): on Android the framework's themes name @dimen resources, which apps read by id */
    public synchronized int literalId(String type, String literal) {
        Integer i = literalIds.get(type + ":" + literal);
        if (i != null) return i;
        int n = nextId++; String name = "lab_literal_" + Integer.toHexString(n);
        ids.put(n, new String[]{type, name}); byName.put(type + "/" + name, n);
        Map<String, Object> c = values.get(type); if (c == null) values.put(type, c = new HashMap<String, Object>());
        c.put(name, literal); literalIds.put(type + ":" + literal, n);
        return n;
    }
    /** Follow @type/name and ?attr/name references until a plain value (or null). */
    public Object resolve(Object v) {
        for (int guard = 0; guard < 12 && v instanceof String; guard++) {
            String s = (String) v;
            if (s.startsWith("?")) { v = themeAttr(s.substring(s.indexOf('/') + 1).replace("?", "").replace("android:", "").replace("attr/", "")); continue; }
            if (!s.startsWith("@") || s.startsWith("@null")) return s.startsWith("@null") ? null : s;
            if (s.startsWith("@android:")) return android(s.substring(9));
            String r = s.substring(s.startsWith("@+") ? 2 : 1); int q = r.indexOf(':'); if (q >= 0) r = r.substring(q + 1);
            int sl = r.indexOf('/'); if (sl < 0) return s;
            String type = r.substring(0, sl), name = r.substring(sl + 1);
            if (type.equals("drawable") || type.equals("mipmap")) {
                // <item type="drawable" name="a">?attr/b</item> (or @drawable/c, #colour): an alias kept in values, followed
                Map<String, Object> al = drawables.containsKey(name) ? null : values.get(type);
                Object a = al == null ? null : al.get(name);
                if (a != null && !a.toString().isEmpty() && !a.equals(s)) { v = a; continue; }
                return s;
            }
            if (type.equals("layout") || type.equals("id") || type.equals("style")) return s;
            Map<String, Object> t = values.get(type);
            Object nv = t == null ? null : t.get(name);
            if (nv == null && type.equals("color")) { Object d = drawables.get(name); if (d != null) return s; }
            if (nv == null) return null;
            v = nv;
        }
        return v;
    }
    static Object android(String tn) {
        if (tn.equals("color/white")) return "#FFFFFFFF";
        if (tn.equals("color/black")) return "#FF000000";
        if (tn.equals("color/transparent")) return "#00000000";
        if (tn.startsWith("color/holo_blue")) return "#FF33B5E5";
        if (tn.startsWith("color/holo_red")) return "#FFFF4444";
        if (tn.startsWith("color/holo_green")) return "#FF99CC00";
        if (tn.startsWith("color/holo_orange")) return "#FFFFBB33";
        if (tn.equals("color/darker_gray")) return "#FFAAAAAA";
        // Material light/dark text and background colours (the defaults of the framework's selectors)
        if (tn.startsWith("color/primary_text_light")) return "#DE000000";
        if (tn.startsWith("color/secondary_text_light")) return "#8A000000";
        if (tn.startsWith("color/tertiary_text_light")) return "#61000000";
        if (tn.startsWith("color/primary_text_dark")) return "#FFFFFFFF";
        if (tn.startsWith("color/secondary_text_dark")) return "#B3FFFFFF";
        if (tn.startsWith("color/tertiary_text_dark")) return "#80FFFFFF";
        if (tn.equals("color/background_light")) return "#FFFFFFFF";
        if (tn.equals("color/background_dark")) return "#FF000000";
        if (tn.equals("color/holo_purple")) return "#FFAA66CC";
        if (tn.startsWith("color/system_")) return SystemColors.get(tn.substring(6));
        if (tn.equals("string/ok")) return "OK";
        if (tn.equals("string/cancel")) return "Cancel";
        if (tn.equals("string/yes")) return "Yes";
        if (tn.equals("string/no")) return "No";
        String fv = Framework.VALUES.get(tn); if (fv != null) return fv;   // @android:integer/config_mediumAnimTime in an animation
        return SystemColors.color(tn);
    }

    /** Theme attribute values: the app's theme items first, then sensible defaults. */
    /** the theme the current activity set (setTheme or its manifest theme); app theme otherwise */
    public String activityTheme;
    private String appTheme;   // the manifest's, read once
    // answers for the current activity's theme (cleared when the theme changes); a screen asks the same few names many times
    private final HashMap<String, Object> themeCache = new HashMap<String, Object>(); private String themeCacheFor;
    /** a theme overlay (a ContextThemeWrapper's style, such as Material's materialThemeOverlay) that answers first while
     *  a resource is inflated against that theme: Resources.getColorStateList(id, theme), getDrawable(id, theme) */
    public String overlay;
    public Object themeAttr(String name) {
        if (name == null) return null;
        String ov = overlay;
        if (ov != null) { Object v = styleItem(ov, name, 0); if (v != null) return v; }
        synchronized (themeCache) {
            String at = activityTheme;
            if (at != themeCacheFor) { themeCache.clear(); themeCacheFor = at; }
            Object c = themeCache.get(name);
            if (c != null) return c == NONE ? null : c;
            Object v = themeAttr0(name);
            themeCache.put(name, v == null ? NONE : v);
            return v;
        }
    }
    /** the theme a screen's own Theme stands for until a style is applied to it: the activity's, else the app's */
    public String baseThemeName() {
        if (activityTheme != null) return activityTheme;
        if (appTheme == null) { String t = str(manifest.get("theme")); appTheme = t == null ? "" : t.replace("@style/", ""); }
        return appTheme.isEmpty() ? null : appTheme;
    }
    private Object themeAttr0(String name) {
        Object v = activityTheme == null ? null : styleItem(activityTheme, name, 0);
        if (v != null) return v;
        if (appTheme == null) { String t = str(manifest.get("theme")); appTheme = t == null ? "" : t.replace("@style/", ""); }
        v = appTheme.isEmpty() ? null : styleItem(appTheme, name, 0);
        if (v != null) return v;
        if (name.equals("colorPrimary")) return "#FF6200EE";
        if (name.equals("colorPrimaryDark") || name.equals("colorPrimaryVariant")) return "#FF3700B3";
        if (name.equals("colorAccent") || name.equals("colorSecondary")) return "#FF03DAC5";
        // as the framework's light theme: references (apps ask for their resource ids, e.g. Material's navigation bar)
        if (name.equals("actionBarSize")) return "56dp";
        if (name.equals("textAppearance")) return "@android:style/TextAppearance";
        if (name.equals("textColorPrimary")) return "@android:color/primary_text_light";
        if (name.equals("textColorSecondary")) return "@android:color/secondary_text_light";
        if (name.equals("textColorTertiary")) return "@android:color/tertiary_text_light";
        if (name.equals("windowBackground") || name.equals("colorBackground")) return "#FFFAFAFA";
        // more of the framework's light theme that apps ask for by android.R.attr (sizes as Material's, drawables
        // the platform's own, which stand in as clear ones)
        if (name.equals("listPreferredItemHeight")) return "64dp";
        if (name.equals("listPreferredItemHeightSmall")) return "48dp";
        if (name.equals("listPreferredItemHeightLarge")) return "80dp";
        if (name.startsWith("listPreferredItemPadding")) return "16dp";
        if (name.equals("dialogPreferredPadding")) return "24dp";
        if (name.equals("scrollbarSize")) return "4dp";
        if (name.equals("listDivider") || name.equals("dividerHorizontal") || name.equals("dividerVertical")) return "@android:drawable/divider_horizontal_bright";
        if (name.equals("selectableItemBackground") || name.equals("selectableItemBackgroundBorderless") || name.equals("actionBarItemBackground") || name.equals("listChoiceBackgroundIndicator") || name.equals("listSelector")) return "@android:drawable/list_selector_background";
        if (name.equals("colorControlNormal")) return "?android:attr/textColorSecondary";
        if (name.equals("textColorHint")) return "#61000000";
        if (name.equals("colorControlHighlight")) return "#1F000000";
        if (name.equals("colorControlActivated")) return "?android:attr/colorAccent";
        if (name.equals("colorForeground")) return "#FF000000";
        if (name.equals("textColorPrimaryInverse")) return "@android:color/primary_text_dark";
        if (name.equals("textAppearanceLarge")) return "@android:style/TextAppearance.Large";
        if (name.equals("textAppearanceMedium")) return "@android:style/TextAppearance.Medium";
        if (name.equals("textAppearanceSmall")) return "@android:style/TextAppearance.Small";
        return null;
    }
    @SuppressWarnings("unchecked")
    public String styleChain(String style) {
        if (style != null && style.indexOf('+') >= 0) { StringBuilder b = new StringBuilder(); for (String part : style.split("\\+")) b.append(styleChain(part)); return b.toString(); }
        StringBuilder b = new StringBuilder();
        for (int i = 0; style != null && !style.isEmpty() && i < 48; i++) {
            b.append(style).append(' ');
            Map<String, Object> st = (Map<String, Object>) styles.get(style);
            String parent = st == null ? null : str(st.get("parent"));
            if (parent == null || parent.isEmpty()) { int dot = style.lastIndexOf('.'); parent = dot > 0 ? style.substring(0, dot) : null; }
            else parent = parent.replace("@style/", "").replace("@android:style/", "android:");
            style = parent;
        }
        return b.toString();
    }
    @SuppressWarnings("unchecked")
    static boolean selfRef(Object v, String attr) { String s = String.valueOf(v); return s.equals("?android:" + attr) || s.equals("?android:attr/" + attr) || s.equals("?" + attr) || s.equals("?attr/" + attr); }
    // a theme attribute walks a style chain 20 or more deep (Material's themes); the styles never change after loading,
    // so each (style, attribute) answer is kept: inflating a screen asks the same few hundred many times over
    private final java.util.concurrent.ConcurrentHashMap<String, java.util.concurrent.ConcurrentHashMap<String, Object>> itemCache = new java.util.concurrent.ConcurrentHashMap<String, java.util.concurrent.ConcurrentHashMap<String, Object>>();
    private static final Object NONE = new Object();
    public Object styleItem(String style, String attr, int depth) {
        if (style == null || attr == null || depth > 48) return null;
        if (depth == 0) {   // lock-free reads; a race only computes the same answer twice
            java.util.concurrent.ConcurrentHashMap<String, Object> per = itemCache.get(style);
            if (per == null) { per = new java.util.concurrent.ConcurrentHashMap<String, Object>(); java.util.concurrent.ConcurrentHashMap<String, Object> had = itemCache.putIfAbsent(style, per); if (had != null) per = had; }
            Object c = per.get(attr);
            if (c != null) return c == NONE ? null : c;
            Object v = styleItem0(style, attr, 0);
            per.put(attr, v == null ? NONE : v);
            return v;
        }
        return styleItem0(style, attr, depth);
    }
    private Object styleItem0(String style, String attr, int depth) {
        if (style.indexOf('+') >= 0) {   // a theme with styles applied over it ("top+below"): the first that sets it wins
            for (String part : style.split("\\+")) { Object v = styleItem0(part, attr, depth + 1); if (v != null) return v; }
            return null;
        }
        Map<String, Object> st = (Map<String, Object>) styles.get(style);
        if (st == null) {
            int dot = style.lastIndexOf('.');
            return dot > 0 ? styleItem0(style.substring(0, dot), attr, depth + 1) : null;
        }
        Map<String, Object> items = map(st.get("items"));
        // the framework's attribute and the app's of the same name are two attributes; one pointing at the other
        // (AppCompat overlays' "android:colorPrimary: ?colorPrimary") is no answer for either
        Object v = items.get("android:" + attr); if (v == null || selfRef(v, attr)) v = items.get(attr);
        // AppCompat's newer base themes point their own attribute at the framework's one of the same name
        // ("?android:homeAsUpIndicator"); the framework's theme isn't here, so the older base theme further up
        // the chain, which names AppCompat's own resource, stands in for it
        if (v != null && !selfRef(v, attr)) return v;
        String parent = str(st.get("parent"));
        if (parent == null || parent.isEmpty()) { int dot = style.lastIndexOf('.'); parent = dot > 0 ? style.substring(0, dot) : null; }
        else parent = parent.replace("@style/", "").replace("@android:style/", "");
        return parent == null ? null : styleItem0(parent, attr, depth + 1);
    }
    // attribute id -> {key as a style holds it ("android:x" or "x"), bare name, then the two layout keys in the order to try};
    // ids never change once loaded
    // indexed by the id's package+type (high 16 bits), then its entry (low 16): no boxing, no lock (a race only computes
    // the same answer twice)
    private volatile String[][][] attrNames = new String[0][][];
    private final int[] attrHigh = new int[64];
    private static final String[] NO_NAME = new String[0];
    public String[] attrKey(int id) {
        int hi = id >>> 16, lo = id & 0xFFFF;
        String[][][] all = attrNames; int slot = -1;
        for (int i = 0; i < all.length; i++) if (attrHigh[i] == hi) { slot = i; break; }
        String[] r = slot >= 0 && lo < all[slot].length ? all[slot][lo] : null;
        if (r == null) {
            String n = androidAttrs.get(id);
            if (n != null) r = new String[]{"android:" + n, n, "android:" + n, "app:" + n};
            // an app attribute also answers to "android:" + its name, unless Android has an attribute of that name: then
            // android:X is Android's own (AnkiDroid: its lists set android:fastScrollEnabled, the ListView one, and
            // RecyclerView took it for its own fastScrollEnabled, wanted thumb pictures and failed to inflate)
            else { String[] tn = name(id); r = tn != null ? new String[]{tn[1], tn[1], "app:" + tn[1], androidAttrId(tn[1]) != null ? null : "android:" + tn[1]} : NO_NAME; }
            synchronized (attrHigh) {
                all = attrNames;
                if (slot < 0 || slot >= all.length) {
                    slot = -1; for (int i = 0; i < all.length; i++) if (attrHigh[i] == hi) { slot = i; break; }
                    if (slot < 0 && all.length < attrHigh.length) { all = Arrays.copyOf(all, all.length + 1); slot = all.length - 1; all[slot] = new String[0][]; attrHigh[slot] = hi; }
                }
                if (slot >= 0) {
                    String[][] row = all[slot];
                    if (lo >= row.length) { row = Arrays.copyOf(row, Math.max(lo + 1, row.length * 2)); all[slot] = row; }
                    row[lo] = r;
                    attrNames = all;
                }
            }
        }
        return r == NO_NAME ? null : r;
    }
    /** All items of a style, parents first (so children win). */
    @SuppressWarnings("unchecked")
    /** a style reference as written in a layout: "@style/X", or "?attr/x" / "?x" naming a theme attribute that holds one */
    public String styleName(String ref) {
        String s = ref;
        for (int i = 0; s != null && s.startsWith("?") && i < 5; i++) {
            String an = s.substring(1); if (an.startsWith("attr/")) an = an.substring(5); int c = an.indexOf(':'); if (c >= 0) an = an.substring(c + 1); if (an.startsWith("attr/")) an = an.substring(5);
            Object v = themeAttr(an); s = v == null ? null : v.toString();
        }
        return s == null ? null : s.replace("@style/", "").replace("@android:style/", "");
    }
    private final HashMap<String, LinkedHashMap<String, Object>> itemsCache = new HashMap<String, LinkedHashMap<String, Object>>();
    public void styleItems(String style, Map<String, Object> out, int depth) {
        if (style == null || depth > 48) return;
        if (depth == 0 && out.isEmpty()) {   // the usual call: all of one style's items, kept as Res keeps single items
            out.putAll(styleItemsView(style));
            return;
        }
        styleItems0(style, out, depth);
    }
    /** A style's items, parents first, shared and read-only: for lookups that only read them. */
    public Map<String, Object> styleItemsView(String style) {
        if (style == null) return java.util.Collections.emptyMap();
        synchronized (itemsCache) {
            LinkedHashMap<String, Object> c = itemsCache.get(style);
            if (c == null) { c = new LinkedHashMap<String, Object>(); styleItems0(style, c, 0); itemsCache.put(style, c); }
            return c;
        }
    }
    private void styleItems0(String style, Map<String, Object> out, int depth) {
        if (style == null || depth > 48) return;
        if (style.indexOf('+') >= 0) { String[] parts = style.split("\\+"); for (int i = parts.length - 1; i >= 0; i--) styleItems0(parts[i], out, depth + 1); return; }
        Map<String, Object> st = (Map<String, Object>) styles.get(style);
        if (st == null) return;
        String parent = str(st.get("parent"));
        if (parent == null || parent.isEmpty()) { int dot = style.lastIndexOf('.'); parent = dot > 0 ? style.substring(0, dot) : null; }
        else parent = parent.replace("@style/", "");
        styleItems0(parent, out, depth + 1);
        for (Map.Entry<String, Object> e : map(st.get("items")).entrySet()) if (!(selfRef(e.getValue(), e.getKey()) && out.containsKey(e.getKey()))) out.put(e.getKey(), e.getValue());
    }

    // ---- typed getters ----
    /** android.R.* ids (from android.jar at build time) -> "type/name" */
    public String[] androidName(int id) { Object n = map(xml.get("android")).get(String.valueOf(id)); if (n == null) return null; String s = n.toString(); int i = s.indexOf('/'); return new String[]{ s.substring(0, i), s.substring(i + 1) }; }
    public String string(int id) {
        String[] n = ids.get(id);
        if (n == null) { String[] a = androidName(id); if (a == null) return null; Object v = android(a[0] + "/" + a[1]); return v == null ? a[1] : v.toString(); }
        Object v = resolve(values.containsKey(n[0]) ? values.get(n[0]).get(n[1]) : null);
        if (v instanceof Map) { Object o = ((Map<?, ?>) v).get("other"); if (o == null) o = ((Map<?, ?>) v).values().iterator().next(); v = resolve(o); }
        return v == null ? null : unescape(v.toString());
    }
    public static String unescape(String s) {
        if (s.length() >= 2 && s.startsWith("\"") && s.endsWith("\"")) s = s.substring(1, s.length() - 1);
        return s.replace("\\'", "'").replace("\\\"", "\"").replace("\\n", "\n").replace("\\t", "\t").replace("\\@", "@").replace("\\?", "?");
    }
    public String plural(int id, int qty) {
        String[] n = ids.get(id); if (n == null) return null;
        Object v = values.containsKey("plurals") ? values.get("plurals").get(n[1]) : null;
        if (!(v instanceof Map)) return string(id);
        Map<?, ?> m = (Map<?, ?>) v;
        Object o = m.get(qty == 0 ? "zero" : qty == 1 ? "one" : qty == 2 ? "two" : "other");
        if (o == null) o = m.get(qty == 1 ? "one" : "other"); if (o == null) o = m.get("other");
        o = resolve(o); return o == null ? null : unescape(o.toString());
    }
    @SuppressWarnings("unchecked")
    public String[] stringArray(int id) {
        String[] n = ids.get(id); if (n == null) return new String[0];
        Object v = null;
        for (String t : new String[]{"array", "string-array", "integer-array"}) if (values.containsKey(t) && values.get(t).get(n[1]) != null) v = values.get(t).get(n[1]);
        if (!(v instanceof List)) return new String[0];
        List<Object> l = (List<Object>) v; String[] out = new String[l.size()];
        for (int i = 0; i < out.length; i++) { Object r = resolve(l.get(i)); out[i] = r == null ? "" : unescape(r.toString()); }
        return out;
    }
    public int color(int id) { String[] n = ids.get(id); if (n == null) { String[] a = androidName(id); return a == null ? 0 : parseColor(String.valueOf(android(a[0] + "/" + a[1]))); } return colorOf("@" + n[0] + "/" + n[1]); }
    /** a colour value or reference (also a colour selector: its default item) */
    @SuppressWarnings("unchecked")
    public int colorOf(Object v) {
        Object r = resolve(v);
        if (r instanceof String && ((String) r).startsWith("@color/")) {
            Object sel = drawables.get(((String) r).substring(7));
            if (sel instanceof Map) return selectorColor((Map<String, Object>) sel);
        }
        if (r instanceof String && ((String) r).startsWith("@drawable/")) {
            Object sel = drawables.get(((String) r).substring(10));
            if (sel instanceof Map) return selectorColor((Map<String, Object>) sel);
        }
        if (r instanceof Map) return selectorColor((Map<String, Object>) r);
        return parseColor(r == null ? null : r.toString());
    }
    @SuppressWarnings("unchecked")
    int selectorColor(Map<String, Object> tree) {
        List<Object> kids = (List<Object>) tree.get("children");
        if (kids == null) return 0;
        Object pick = null;
        for (Object k : kids) {
            Map<String, Object> a = map(((Map<String, Object>) k).get("attrs"));
            boolean stateful = false; for (String key : a.keySet()) if (key.contains("state_")) stateful = true;
            if (!stateful) { pick = k; break; }
            if (pick == null && !"false".equals(a.get("android:state_enabled"))) pick = null;
        }
        if (pick == null && !kids.isEmpty()) pick = kids.get(kids.size() - 1);
        Map<String, Object> a = map(((Map<String, Object>) pick).get("attrs"));
        int c = colorOf(a.get("android:color"));
        Object alpha = resolve(a.get("android:alpha")); if (alpha == null) alpha = resolve(a.get("alpha"));
        if (alpha != null) try { c = (c & 0xFFFFFF) | (Math.round(((c >>> 24) & 0xFF) * Float.parseFloat(alpha.toString())) << 24); } catch (NumberFormatException e) {}
        return c;
    }
    public static int parseColor(String s) {
        if (s == null || !s.startsWith("#")) return 0;
        String h = s.substring(1);
        try {
            if (h.length() == 3) h = "F" + h;
            if (h.length() == 4) { StringBuilder b = new StringBuilder(); for (char c : h.toCharArray()) b.append(c).append(c); h = b.toString(); }
            if (h.length() == 6) h = "FF" + h;
            return (int) Long.parseLong(h, 16);
        } catch (NumberFormatException e) { return 0; }
    }
    /** a dimension value or reference -> pixels */
    public float dimen(Object v) {
        Object r = resolve(v); if (r == null) return 0;
        String s = r.toString().trim();
        float f;
        try {
            if (s.endsWith("dip")) return Float.parseFloat(s.substring(0, s.length() - 3)) * density;
            if (s.endsWith("dp") || s.endsWith("sp")) return Float.parseFloat(s.substring(0, s.length() - 2)) * density;
            if (s.endsWith("px")) return Float.parseFloat(s.substring(0, s.length() - 2));
            if (s.endsWith("pt")) return Float.parseFloat(s.substring(0, s.length() - 2)) * density * 160f / 72f;
            if (s.endsWith("in")) return Float.parseFloat(s.substring(0, s.length() - 2)) * density * 160f;
            if (s.endsWith("mm")) return Float.parseFloat(s.substring(0, s.length() - 2)) * density * 160f / 25.4f;
            f = Float.parseFloat(s);
        } catch (NumberFormatException e) { return 0; }
        return f;
    }
    public float dimen(int id) { String[] n = ids.get(id); if (n == null) { String f = Framework.value(id); return f == null ? 0 : dimen(f); } return dimen("@" + n[0] + "/" + n[1]); }
    public int integer(int id) { String[] n = ids.get(id); if (n == null) { String f = Framework.value(id); return f == null ? 0 : parseInt(f); } Object v = resolve("@" + n[0] + "/" + n[1]); return v == null ? 0 : parseInt(v.toString()); }
    public boolean bool(int id) { String[] n = ids.get(id); if (n == null) return "true".equals(Framework.value(id)); Object v = resolve("@" + n[0] + "/" + n[1]); return v != null && "true".equals(v.toString()); }
    /** an enum or flag attribute's value by name ("disjoint", "start|top"); null if the attr has no such names */
    @SuppressWarnings("unchecked")
    public Integer attrSymbol(int attrId, String s) {
        String attr = androidAttrs.get(attrId);
        if (attr == null) { String[] n = name(attrId); if (n == null) return null; attr = n[1]; }
        Object m = map(values.get("attrsym")).get(attr);
        // framework gravity attributes (android:layout_gravity, android:gravity) carry no symbol table in the app's
        // resources; DrawerLayout and others read them with getInt, so name them here
        if (!(m instanceof Map) && attr.endsWith("ravity")) { int g = android.view.Gravity.lab$parse(s, -1); return g == -1 || g == 0 ? null : g; }
        if (!(m instanceof Map)) return FrameworkSymbols.get(attr, s);
        int r = 0; boolean any = false;
        for (String part : s.split("\\|")) { Object v = ((Map<String, Object>) m).get(part.trim()); if (v instanceof Number) { r |= ((Number) v).intValue(); any = true; } }
        return any ? r : null;
    }
    public static int parseInt(String s) {
        try { s = s.trim(); if (s.startsWith("0x") || s.startsWith("0X")) return (int) Long.parseLong(s.substring(2), 16); return (int) Double.parseDouble(s); }
        catch (NumberFormatException e) { return 0; }
    }
    /** drawable name -> image path (relative to bundle), XML tree (Map), or a colour value */
    public Object drawable(String name) { return drawables.get(name); }
    /** a drawable by its type too: a mipmap that shares a drawable's name is kept as "mipmap/<name>" */
    public Object drawable(String type, String name) { if ("mipmap".equals(type)) { Object m = drawables.get("mipmap/" + name); if (m != null) return m; } return drawables.get(name); }

    @SuppressWarnings("unchecked")
    public Map<String, Object> layout(int id) {
        String[] n = ids.get(id);
        if (n == null) return null;
        Object t = layouts.get(n[1]);
        // <item type="layout" name="a">@layout/b</item>: an alias, followed a few steps
        for (int i = 0; t == null && i < 4; i++) {
            Object al = values.containsKey("layout") ? values.get("layout").get(n[1]) : null;
            if (al == null) break;
            int to = refId(al.toString()); n = to == 0 ? null : ids.get(to);
            if (n == null) break;
            t = layouts.get(n[1]);
        }
        return (Map<String, Object>) t;
    }
}
