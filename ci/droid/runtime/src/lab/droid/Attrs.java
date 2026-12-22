package lab.droid;

import java.util.*;

/**
 * android.util.AttributeSet for one layout element: its own attributes over its style's items.
 * Keys are "android:text", "app:srcCompat", or bare ("style", "class").
 */
public final class Attrs implements android.util.AttributeSet {
    public static final String NS_ANDROID = "http://schemas.android.com/apk/res/android";
    public final LinkedHashMap<String, String> map = new LinkedHashMap<String, String>();
    public final String tag;

    public Attrs(String tag, Map<String, Object> own) {
        this.tag = tag;
        Res r = Droid.res;
        Object style = own == null ? null : own.get("style");
        if (style != null && r != null) {
            Map<String, Object> items = new LinkedHashMap<String, Object>();
            r.styleItems(r.styleName(style.toString()), items, 0);
            for (Map.Entry<String, Object> e : items.entrySet()) {
                String k = e.getKey(); if (!k.contains(":")) k = "app:" + k;
                map.put(k, String.valueOf(e.getValue()));
            }
        }
        // textAppearance gives text defaults under the element's own values
        Object ta = own == null ? null : own.get("android:textAppearance");
        if (ta != null && r != null) {
            Map<String, Object> items = new LinkedHashMap<String, Object>();
            r.styleItems(r.styleName(ta.toString()), items, 0);
            for (Map.Entry<String, Object> e : items.entrySet()) {
                String k = e.getKey(); if (!k.contains(":")) k = "app:" + k;
                if (!map.containsKey(k)) map.put(k, String.valueOf(e.getValue()));
            }
        }
        if (own != null) for (Map.Entry<String, Object> e : own.entrySet()) map.put(e.getKey(), String.valueOf(e.getValue()));
    }

    /** a widget's default style (its defStyleAttr from the theme, or defStyleRes) under the element's own values and style */
    public void addDefaults(String style) { addDefaults(style, null); }
    /** the widget's default style added for one view (owner): another view made later from the same attributes (as
     *  LatinIME's key preview layer is, from its keyboard view's) gets them without that view's default style, as on
     *  Android, where a widget's default style is never part of its layout element's attributes */
    public void addDefaults(String style, Object owner) {
        if (style == null || Droid.res == null) return;
        Map<String, Object> items = new LinkedHashMap<String, Object>();
        Droid.res.styleItems(style, items, 0);
        for (Map.Entry<String, Object> e : items.entrySet()) {
            String k = e.getKey(); if (!k.contains(":")) k = "app:" + k;
            if (!map.containsKey(k)) { map.put(k, String.valueOf(e.getValue())); if (owner != null) defaulted.add(k); }
        }
        if (owner != null) defaultsFor = owner;
    }
    private final Set<String> defaulted = new HashSet<String>();
    private Object defaultsFor;
    /** these attributes as a view other than the one whose default style was added sees them */
    public Attrs forView(Object view) {
        if (defaultsFor == null || defaultsFor == view || defaulted.isEmpty()) return this;
        Attrs c = new Attrs(tag, null);
        for (Map.Entry<String, String> e : map.entrySet()) if (!defaulted.contains(e.getKey())) c.map.put(e.getKey(), e.getValue());
        return c;
    }
    public static Attrs ofStyle(String style) { Attrs a = new Attrs("", null); a.addDefaults(style); return a; }
    /** the style a widget's constructor asks for: defStyleRes, or the theme's value for defStyleAttr */
    public static String defStyle(android.content.Context c, int defStyleAttr, int defStyleRes) {
        if (Droid.res == null) return null;
        if (defStyleAttr != 0) {
            String an = Droid.res.androidAttrs.get(defStyleAttr); if (an == null && Droid.res.name(defStyleAttr) != null) an = Droid.res.name(defStyleAttr)[1];
            Object v = an == null ? null : (c != null ? c.getTheme().lab$attr(an) : Droid.res.themeAttr(an));
            for (int hop = 0; hop < 8 && v != null && v.toString().startsWith("?"); hop++) {   // ?floatingActionButtonStyle -> ?floatingActionButtonPrimaryStyle -> @style/...
                String a = v.toString(); a = a.substring(a.indexOf('/') + 1).replace("?", "");
                v = c != null ? c.getTheme().lab$attr(a) : Droid.res.themeAttr(a);
            }
            if (v != null) { String s = Droid.res.styleName(v.toString()); if (s != null && Droid.res.styles.containsKey(s)) return s; }
        }
        if (defStyleRes != 0) { String[] n = Droid.res.name(defStyleRes); if (n != null && Droid.res.styles.containsKey(n[1])) return n[1]; }
        return null;
    }

    /** the runtime's attributes behind any AttributeSet: itself, or the current tag of a resource parser */
    public static Attrs of(android.util.AttributeSet set) {
        if (set instanceof Attrs) return (Attrs) set;
        if (set instanceof TreeParser) return ((TreeParser) set).lab$attrs();
        return null;
    }

    /** value by bare name: android:, then app:, then bare */
    public String get(String n) {
        if (map.isEmpty()) return null;
        String[] k = keys(n);
        String v = map.get(k[0]); if (v != null) return v;
        v = map.get(k[1]); if (v != null) return v;
        return map.get(n);
    }
    // the prefixed keys for a bare name, made once: views ask for the same few dozen names for every view inflated,
    // and a fresh "android:" + name string has to be built and hashed each time
    private static final java.util.concurrent.ConcurrentHashMap<String, String[]> KEYS = new java.util.concurrent.ConcurrentHashMap<String, String[]>();
    private static String[] keys(String n) {
        String[] k = KEYS.get(n);
        if (k == null) { k = new String[]{"android:" + n, "app:" + n}; if (KEYS.size() < 8192) KEYS.put(n, k); }
        return k;
    }
    public boolean has(String n) { return get(n) != null; }
    public Object resolved(String n) { String v = get(n); return v == null ? null : Droid.res.resolve(v); }
    public String text(String n) {
        String v = get(n); if (v == null) return null;
        Object r = Droid.res.resolve(v);
        if (r instanceof Map) { Object o = ((Map<?, ?>) r).get("other"); r = o == null ? null : Droid.res.resolve(o); }
        return r == null ? null : Res.unescape(r.toString());
    }
    public float dimen(String n, float def) { String v = get(n); if (v == null) return def; return Droid.res.dimen(v); }
    /** match_parent / wrap_content aware: -1, -2, or pixels */
    public int size(String n, int def) {
        String v = get(n); if (v == null) return def;
        Object r = Droid.res.resolve(v); if (r == null) return def; String s = r.toString();
        if (s.equals("match_parent") || s.equals("fill_parent") || s.equals("-1")) return -1;
        if (s.equals("wrap_content") || s.equals("-2")) return -2;
        if (s.equals("0") || s.equals("0dp") || s.equals("0dip") || s.equals("0px")) return 0;
        return Math.round(Droid.res.dimen(s));
    }
    public int color(String n, int def) { String v = get(n); if (v == null) return def; return Droid.res.colorOf(v); }
    public int integer(String n, int def) { Object r = resolved(n); return r == null ? def : Res.parseInt(r.toString()); }
    public float number(String n, float def) { Object r = resolved(n); try { return r == null ? def : Float.parseFloat(r.toString()); } catch (NumberFormatException e) { return def; } }
    public boolean bool(String n, boolean def) { Object r = resolved(n); return r == null ? def : "true".equals(r.toString()); }

    private String key(String ns, String name) {
        if (NS_ANDROID.equals(ns)) return "android:" + name;
        if (ns == null) { if (map.containsKey(name)) return name; if (map.containsKey("app:" + name)) return "app:" + name; return "android:" + name; }
        return "app:" + name;
    }
    // keys by index (apps walk an AttributeSet by index): the map only ever gains keys, so a same-size copy is current
    private String[] keys;
    private List<String> keys() {
        if (keys == null || keys.length != map.size()) keys = map.keySet().toArray(new String[0]);
        return Arrays.asList(keys);
    }

    // ---- AttributeSet ----
    public int getAttributeCount() { return map.size(); }
    public String getAttributeName(int i) { String k = keys().get(i); int p = k.indexOf(':'); return p < 0 ? k : k.substring(p + 1); }
    public String getAttributeNamespace(int i) { String k = keys().get(i); return k.startsWith("android:") ? NS_ANDROID : k.startsWith("app:") ? "http://schemas.android.com/apk/res-auto" : null; }
    public String getAttributeValue(int i) { Object r = Droid.res.resolve(map.get(keys().get(i))); return r == null ? map.get(keys().get(i)) : r.toString(); }
    public String getAttributeValue(String ns, String name) {
        String v = map.get(key(ns, name)); if (v == null) return null;
        Object r = Droid.res.resolve(v); return r == null ? v : r.toString();
    }
    public String getPositionDescription() { return "<" + tag + ">"; }
    public int getAttributeNameResource(int i) {
        String k = keys().get(i); String n = getAttributeName(i);
        if (k.startsWith("android:")) { Integer id = Droid.res.androidAttrId(n); if (id != null) return id; }
        return Droid.res.id("attr", n);
    }
    public int getAttributeListValue(String ns, String name, String[] options, int def) {
        String v = getAttributeValue(ns, name); if (v == null) return def;
        for (int i = 0; i < options.length; i++) if (options[i].equals(v)) return i; return def;
    }
    public boolean getAttributeBooleanValue(String ns, String name, boolean def) { String v = getAttributeValue(ns, name); return v == null ? def : "true".equals(v); }
    public int getAttributeResourceValue(String ns, String name, int def) { String v = map.get(key(ns, name)); int id = Droid.res.refId(v); return id == 0 ? def : id; }
    public int getAttributeIntValue(String ns, String name, int def) { String v = getAttributeValue(ns, name); return v == null ? def : Res.parseInt(v); }
    public int getAttributeUnsignedIntValue(String ns, String name, int def) { return getAttributeIntValue(ns, name, def); }
    public float getAttributeFloatValue(String ns, String name, float def) { String v = getAttributeValue(ns, name); try { return v == null ? def : Float.parseFloat(v); } catch (NumberFormatException e) { return def; } }
    public int getAttributeListValue(int i, String[] options, int def) { return def; }
    public boolean getAttributeBooleanValue(int i, boolean def) { String v = getAttributeValue(i); return v == null ? def : "true".equals(v); }
    public int getAttributeResourceValue(int i, int def) { int id = Droid.res.refId(map.get(keys().get(i))); return id == 0 ? def : id; }
    public int getAttributeIntValue(int i, int def) { String v = getAttributeValue(i); return v == null ? def : Res.parseInt(v); }
    public int getAttributeUnsignedIntValue(int i, int def) { return getAttributeIntValue(i, def); }
    public float getAttributeFloatValue(int i, float def) { try { return Float.parseFloat(getAttributeValue(i)); } catch (Exception e) { return def; } }
    public String getIdAttribute() { return map.get("android:id"); }
    public String getClassAttribute() { return map.get("class"); }
    public int getIdAttributeResourceValue(int def) { int id = Droid.res.refId(map.get("android:id")); return id == 0 ? def : id; }
    public int getStyleAttribute() { return Droid.res.refId(map.get("style")); }

    /** the value for an attribute resource id (android or app), for TypedArray */
    public String byAttrId(int attrId) {
        String[] k = Droid.res.attrKey(attrId);
        if (k == null) return null;
        String v = map.get(k[2]); return v != null ? v : map.get(k[3]);
    }
}
