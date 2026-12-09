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

    TypedArray(Resources res, Attrs set, int[] attrs, String defStyle, String theme) {
        mRes = res; mAttrs = attrs == null ? new int[0] : attrs; mValues = new String[mAttrs.length];
        Map<String, Object> styleItems = defStyle != null ? Droid.res.styleItemsView(defStyle) : null;   // read only here
        for (int i = 0; i < mAttrs.length; i++) {
            String v = set == null ? null : set.byAttrId(mAttrs[i]);
            if (v != null) { mValues[i] = v; continue; }
            String[] an = Droid.res.attrKey(mAttrs[i]); String name = an == null ? null : an[1];
            if (styleItems != null && name != null) { Object o = styleItems.get(an[0]); if (o == null && an[0] != name) o = styleItems.get(name); if (o != null) v = o.toString(); }
            if (v == null && name != null) { Object o = theme != null ? Droid.res.styleItem(theme, name, 0) : null; if (o == null) o = Droid.res.themeAttr(name); if (o != null) v = o.toString(); }
            mValues[i] = v;
        }
    }
    private TypedArray(Resources res, String[] values) { mRes = res; mValues = values; mAttrs = new int[values.length]; }
    static TypedArray lab$ofArray(Resources res, String[] items, int id) {
        // array resources hold raw items like "@drawable/x": keep the references
        String[] n = Droid.res.name(id); Object raw = null;
        for (String t : new String[]{"array", "string-array", "integer-array"}) if (Droid.res.values.containsKey(t) && Droid.res.values.get(t).get(n[1]) != null) raw = Droid.res.values.get(t).get(n[1]);
        if (raw instanceof List) { List<?> l = (List<?>) raw; String[] v = new String[l.size()]; for (int i = 0; i < v.length; i++) v[i] = String.valueOf(l.get(i)); return new TypedArray(res, v); }
        return new TypedArray(res, items);
    }

    private Object res(int i) { return i < 0 || i >= mValues.length || mValues[i] == null ? null : Droid.res.resolve(mValues[i]); }
    public int length() { return mValues.length; }
    public int getIndexCount() { int n = 0; for (String v : mValues) if (v != null) n++; return n; }
    public int getIndex(int at) { int n = 0; for (int i = 0; i < mValues.length; i++) if (mValues[i] != null) { if (n == at) return i; n++; } return -1; }
    public Resources getResources() { return mRes; }
    public boolean hasValue(int i) { return i >= 0 && i < mValues.length && mValues[i] != null; }
    public boolean hasValueOrEmpty(int i) { return hasValue(i); }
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
    public int getColor(int i, int def) { return hasValue(i) ? Droid.res.colorOf(mValues[i]) : def; }
    public ColorStateList getColorStateList(int i) { return hasValue(i) ? ColorStateList.lab$fromValue(mValues[i]) : null; }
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
    public Drawable getDrawable(int i) { return hasValue(i) ? Drawables.from(mValues[i]) : null; }
    public Drawable getDrawableForDensity(int i, int d) { return getDrawable(i); }
    public android.graphics.Typeface getFont(int i) { return android.graphics.Typeface.DEFAULT; }
    public boolean getValue(int i, TypedValue out) {
        if (!hasValue(i)) return false;
        Object v = res(i); out.string = v == null ? mValues[i] : v.toString(); out.resourceId = Droid.res.refId(mValues[i]);
        String s = out.string.toString();
        if (s.startsWith("#")) { out.type = TypedValue.TYPE_INT_COLOR_ARGB8; out.data = Res.parseColor(s); }
        else if (s.matches("-?[0-9.]+(dp|dip|sp|px|pt|in|mm)")) { out.type = TypedValue.TYPE_DIMENSION; out.lab$px = Droid.res.dimen(s); out.data = Math.round(out.lab$px); }
        else if (s.matches("-?[0-9]+")) { out.type = TypedValue.TYPE_INT_DEC; out.data = Integer.parseInt(s); }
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
