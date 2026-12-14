package android.content.res;

import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import java.util.*;
import lab.droid.*;

/** Attribute values for a widget or style: the element's own value, then the default style, then the theme. */
public class TypedArray implements AutoCloseable {
    private final Resources mRes;
    private final String[] mValues;
    private final int[] mAttrs;
    /** the theme these values were read against (a ContextThemeWrapper's overlay): its "?attr" answers first */
    private String mTheme;
    private String ov() { String t = mTheme; return t == null || t.equals(Droid.res.activityTheme) || Droid.res.overlay != null ? null : t; }

    TypedArray(Resources res, Attrs set, int[] attrs, String defStyle, String theme) {
        mTheme = theme;
        mRes = res; mAttrs = attrs == null ? new int[0] : attrs;
        if (mAttrs.length <= 8) { mValues = new String[mAttrs.length]; fill(mValues, set, mAttrs, defStyle, theme); return; }
        // big styleables (a widget's dozens of attributes, asked for every view inflated): the style and theme part
        // is the same each time for the same array, style and theme, so it is worked out once; the view's own
        // attributes, usually a handful, are laid over it by name
        mValues = defaults(mAttrs, defStyle, theme).clone();
        if (set != null && !set.map.isEmpty()) {
            Plan p = plan(mAttrs);
            for (Map.Entry<String, String> e : set.map.entrySet()) { Integer i = p.k3.get(e.getKey()); if (i != null && e.getValue() != null) mValues[i] = e.getValue(); }
            for (Map.Entry<String, String> e : set.map.entrySet()) { Integer i = p.k2.get(e.getKey()); if (i != null && e.getValue() != null) mValues[i] = e.getValue(); }
        }
    }
    private static void fill(String[] out, Attrs set, int[] attrs, String defStyle, String theme) {
        Map<String, Object> styleItems = defStyle != null ? Droid.res.styleItemsView(defStyle) : null;   // read only here
        for (int i = 0; i < attrs.length; i++) {
            String v = set == null ? null : set.byAttrId(attrs[i]);
            if (v != null) { out[i] = v; continue; }
            String[] an = Droid.res.attrKey(attrs[i]); String name = an == null ? null : an[1];
            if (styleItems != null && name != null) { Object o = styleItems.get(an[0]); if (o == null && an[0] != name) o = styleItems.get(name); if (o != null) v = o.toString(); }
            if (v == null && name != null) { Object o = theme != null ? Droid.res.styleItem(theme, name, 0) : null; if (o == null) o = Droid.res.themeAttr(name); if (o != null) v = o.toString(); }
            out[i] = v;
        }
    }
    /** Resources.obtainAttributes: only what the XML says, no style or theme (as on Android) */
    static TypedArray lab$plain(Resources res, Attrs set, int[] attrs) {
        int[] a = attrs == null ? new int[0] : attrs; String[] v = new String[a.length];
        for (int i = 0; i < a.length; i++) v[i] = set == null ? null : set.byAttrId(a[i]);
        TypedArray t = new TypedArray(res, v); System.arraycopy(a, 0, t.mAttrs, 0, a.length); return t;
    }
    private static final class DefKey {
        final int[] a; final String s, t, at; final int h;
        DefKey(int[] a, String s, String t, String at) { this.a = a; this.s = s; this.t = t; this.at = at; h = ((System.identityHashCode(a) * 31 + (s == null ? 0 : s.hashCode())) * 31 + (t == null ? 0 : t.hashCode())) * 31 + (at == null ? 0 : at.hashCode()); }
        @Override public int hashCode() { return h; }
        @Override public boolean equals(Object o) { if (!(o instanceof DefKey)) return false; DefKey k = (DefKey) o; return k.a == a && eq(k.s, s) && eq(k.t, t) && eq(k.at, at); }
        static boolean eq(String x, String y) { return x == null ? y == null : x.equals(y); }
    }
    private static final Map<DefKey, String[]> DEFAULTS = new HashMap<DefKey, String[]>();
    private static String[] defaults(int[] attrs, String defStyle, String theme) {
        DefKey k = new DefKey(attrs, defStyle, theme, Droid.res.activityTheme);
        synchronized (DEFAULTS) { String[] d = DEFAULTS.get(k); if (d != null) return d; }
        String[] d = new String[attrs.length];
        fill(d, null, attrs, defStyle, theme);
        synchronized (DEFAULTS) { if (DEFAULTS.size() >= 4096) DEFAULTS.clear(); DEFAULTS.put(k, d); }
        return d;
    }
    /** for one styleable array: the index of each attribute under the names a layout's attribute set uses */
    private static final class Plan { final Map<String, Integer> k2 = new HashMap<String, Integer>(), k3 = new HashMap<String, Integer>(); }
    private static final Map<int[], Plan> PLANS = new IdentityHashMap<int[], Plan>();
    private static Plan plan(int[] attrs) {
        synchronized (PLANS) { Plan p = PLANS.get(attrs); if (p != null) return p; }
        Plan p = new Plan();
        for (int i = attrs.length - 1; i >= 0; i--) {   // backwards, so the first index wins for a repeated attribute
            String[] an = Droid.res.attrKey(attrs[i]);
            if (an == null) continue;
            if (an[2] != null) p.k2.put(an[2], i);
            if (an[3] != null) p.k3.put(an[3], i);
        }
        synchronized (PLANS) { if (PLANS.size() >= 2048) PLANS.clear(); PLANS.put(attrs, p); }
        return p;
    }
    private TypedArray(Resources res, String[] values) { mRes = res; mValues = values; mAttrs = new int[values.length]; }
    static TypedArray lab$ofArray(Resources res, String[] items, int id) {
        // array resources hold raw items like "@drawable/x": keep the references
        String[] n = Droid.res.name(id); Object raw = null;
        for (String t : new String[]{"array", "string-array", "integer-array"}) if (Droid.res.values.containsKey(t) && Droid.res.values.get(t).get(n[1]) != null) raw = Droid.res.values.get(t).get(n[1]);
        if (raw instanceof List) { List<?> l = (List<?>) raw; String[] v = new String[l.size()]; for (int i = 0; i < v.length; i++) v[i] = String.valueOf(l.get(i)); return new TypedArray(res, v); }
        return new TypedArray(res, items);
    }

    private Object res(int i) {
        if (!set(i)) return null;
        String o = ov(); if (o == null) return Droid.res.resolve(mValues[i]);
        Droid.res.overlay = o; try { return Droid.res.resolve(mValues[i]); } finally { Droid.res.overlay = null; }
    }
    /** as Android's attribute resolution: "@null" and "@empty" are kept (they stop the search at a style lower down) but
     *  read as no value; only hasValueOrEmpty sees "@empty". MaterialButton, for one, takes a background value here to
     *  mean the app replaced its background. */
    private boolean set(int i) { if (i < 0 || i >= mValues.length || mValues[i] == null) return false; String v = mValues[i]; return !v.equals("@null") && !v.equals("@empty"); }
    public int length() { return mValues.length; }
    public int getIndexCount() { int n = 0; for (int i = 0; i < mValues.length; i++) if (set(i)) n++; return n; }
    public int getIndex(int at) { int n = 0; for (int i = 0; i < mValues.length; i++) if (set(i)) { if (n == at) return i; n++; } return -1; }
    public Resources getResources() { return mRes; }
    /** Android resolves references first: app:tint="@color/x" where x is @null (EVMap's day colours) has no value */
    public boolean hasValue(int i) { return set(i) && !(mValues[i].startsWith("@color/") && res(i) == null); }
    public boolean hasValueOrEmpty(int i) { return set(i) || (i >= 0 && i < mValues.length && "@empty".equals(mValues[i])); }
    public CharSequence getText(int i) { Object v = res(i); if (v instanceof Map) { Object o = ((Map<?, ?>) v).get("other"); v = o == null ? null : Droid.res.resolve(o); } return v == null ? null : Res.unescape(v.toString()); }
    public String getString(int i) { CharSequence t = getText(i); return t == null ? null : t.toString(); }
    public String getNonResourceString(int i) { return hasValue(i) && !mValues[i].startsWith("@") ? mValues[i] : null; }
    public CharSequence[] getTextArray(int i) { int id = getResourceId(i, 0); return id == 0 ? null : mRes.getTextArray(id); }
    public boolean getBoolean(int i, boolean def) { Object v = res(i); return v == null ? def : "true".equals(v.toString()) || "1".equals(v.toString()); }
    public int getInt(int i, int def) {
        Object v = res(i); if (v == null) return def;
        String s = v.toString().trim();
        if (!s.isEmpty() && !Character.isDigit(s.charAt(0)) && s.charAt(0) != '-' && s.charAt(0) != '+' && s.charAt(0) != '.') {
            Integer sym = Droid.res.attrSymbol(i < mAttrs.length ? mAttrs[i] : 0, s);
            return sym != null ? sym : def;
        }
        try { return Res.parseInt(s); } catch (Exception e) { return def; }
    }
    public int getInteger(int i, int def) { return getInt(i, def); }
    public float getFloat(int i, float def) { Object v = res(i); try { return v == null ? def : Float.parseFloat(v.toString()); } catch (NumberFormatException e) { return def; } }
    public int getColor(int i, int def) {
        if (!hasValue(i)) return def;
        String o = ov(); if (o == null) return Droid.res.colorOf(mValues[i]);
        Droid.res.overlay = o; try { return Droid.res.colorOf(mValues[i]); } finally { Droid.res.overlay = null; }
    }
    public ColorStateList getColorStateList(int i) {
        if (!hasValue(i)) return null;
        String o = ov(); if (o == null) return ColorStateList.lab$fromValue(mValues[i]);
        Droid.res.overlay = o; try { return ColorStateList.lab$fromValue(mValues[i]); } finally { Droid.res.overlay = null; }
    }
    /** Android throws when a dimension is asked of an enum value ("wrap"); ConstraintLayout's max/min width relies on it */
    private void lab$notEnum(int i, Object v) {
        String s = v.toString();
        if (s.isEmpty() || !Character.isLetter(s.charAt(0))) return;
        if (Droid.res.attrSymbol(i < mAttrs.length ? mAttrs[i] : 0, s.trim()) != null)
            throw new UnsupportedOperationException("Can't convert value at index " + i + " to dimension: type=0x10");
    }
    public float getDimension(int i, float def) { Object v = hasValue(i) ? res(i) : null; if (v == null) return def; lab$notEnum(i, v); return Droid.res.dimen(mValues[i]); }
    public int getDimensionPixelOffset(int i, int def) { Object v = hasValue(i) ? res(i) : null; if (v == null) return def; lab$notEnum(i, v); return (int) Droid.res.dimen(mValues[i]); }
    public int getDimensionPixelSize(int i, int def) { Object v = hasValue(i) ? res(i) : null; if (v == null) return def; lab$notEnum(i, v); float f = Droid.res.dimen(mValues[i]); int r = Math.round(f); return r == 0 && f > 0 ? 1 : r; }
    public int getLayoutDimension(int i, String name) { int d = getLayoutDimension(i, Integer.MIN_VALUE); if (d == Integer.MIN_VALUE) throw new UnsupportedOperationException("Missing " + name); return d; }
    public int getLayoutDimension(int i, int def) {
        Object v = res(i); if (v == null) return def; String s = v.toString();
        if (s.equals("match_parent") || s.equals("fill_parent") || s.equals("-1")) return -1;
        if (s.equals("wrap_content") || s.equals("-2")) return -2;
        return Math.round(Droid.res.dimen(s));
    }
    public float getFraction(int i, int base, int pbase, float def) { Object v = res(i); if (v == null) return def; String s = v.toString(); boolean p = s.endsWith("%p"); try { return Float.parseFloat(s.replace("%p", "").replace("%", "")) / 100f * (p ? pbase : base); } catch (NumberFormatException e) { return def; } }
    public int getResourceId(int i, int def) { if (!hasValue(i)) return def; String s = mValues[i]; if (s.startsWith("?")) { Object r = Droid.res.themeAttr(s.substring(s.indexOf('/') + 1).replace("?", "")); s = r == null ? null : r.toString(); } int id = s == null ? 0 : Droid.res.refId(s); return id == 0 ? def : id; }
    public int getSourceResourceId(int i, int def) { return getResourceId(i, def); }
    public Drawable getDrawable(int i) { return hasValue(i) ? Drawables.from(mValues[i], mTheme) : null; }
    public Drawable getDrawableForDensity(int i, int d) { return getDrawable(i); }
    public android.graphics.Typeface getFont(int i) { if (!hasValue(i)) return null; return lab.droid.Fonts.typeface(mValues[i]); }
    public boolean getValue(int i, TypedValue out) {
        if (!hasValue(i)) return false;
        if (mValues[i].startsWith("@null")) { out.type = TypedValue.TYPE_NULL; out.data = 0; out.string = null; out.resourceId = 0; return false; }   // as Android: @null reads as no value
        Object v = res(i); out.string = v == null ? mValues[i] : v.toString(); out.resourceId = Droid.res.refId(mValues[i]);
        String s = out.string.toString();
        if (s.startsWith("#")) { out.type = TypedValue.TYPE_INT_COLOR_ARGB8; out.data = Res.parseColor(s); }
        else if (s.matches("-?[0-9.]+(dp|dip|sp|px|pt|in|mm)")) { out.type = TypedValue.TYPE_DIMENSION; out.lab$px = Droid.res.dimen(s); out.data = Math.round(out.lab$px); }
        else if (s.matches("-?[0-9]+")) { out.type = TypedValue.TYPE_INT_DEC; out.data = Integer.parseInt(s); }
        else if (s.matches("-?[0-9.]+%p?")) { out.type = TypedValue.TYPE_FRACTION; out.lab$parentFraction = s.endsWith("p"); out.lab$px = Float.parseFloat(s.replace("%p", "").replace("%", "")) / 100f; }   // Material's "50%" corners
        else if (s.matches("-?[0-9]*\\.[0-9]+")) { out.type = TypedValue.TYPE_FLOAT; out.data = Float.floatToIntBits(Float.parseFloat(s)); }
        else if (s.equals("true") || s.equals("false")) { out.type = TypedValue.TYPE_INT_BOOLEAN; out.data = s.equals("true") ? -1 : 0; }
        else out.type = out.resourceId != 0 ? TypedValue.TYPE_REFERENCE : TypedValue.TYPE_STRING;
        return true;
    }
    public TypedValue peekValue(int i) { TypedValue v = new TypedValue(); return getValue(i, v) ? v : null; }
    public int getType(int i) { TypedValue v = peekValue(i); return v == null ? TypedValue.TYPE_NULL : v.type; }
    public String getPositionDescription() { return "<lab>"; }
    public int getChangingConfigurations() { return 0; }
    public void recycle() {}
    public void close() {}
    public String toString() { return Arrays.toString(mValues); }
}
