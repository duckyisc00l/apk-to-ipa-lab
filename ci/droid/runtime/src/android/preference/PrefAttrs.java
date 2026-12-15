package android.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import java.util.HashMap;
import java.util.Map;
import lab.droid.Droid;
import lab.droid.Framework;

/**
 * Reads a preference's android: attributes from its XML element (and its style), as Android's styleables do.
 * The ids are android.jar's public R.attr / R.id values, because app code compares against those literals
 * (findViewById(android.R.id.title)) and an app's own res table only lists the framework ids that the app itself uses.
 */
final class PrefAttrs {
    private PrefAttrs() {}
    private static final Map<String, Integer> ATTR = new HashMap<String, Integer>(), ID = new HashMap<String, Integer>();
    private static void put(Map<String, Integer> m, Object... kv) { for (int i = 0; i < kv.length; i += 2) m.put((String) kv[i], (Integer) kv[i + 1]); }
    static {
        put(ATTR, "icon", 0x1010002, "key", 0x10101e8, "title", 0x10101e1, "summary", 0x10101e9, "order", 0x10101ea, "fragment", 0x10102e3,
            "layout", 0x10100f2, "widgetLayout", 0x10101eb, "enabled", 0x101000e, "selectable", 0x10101e6, "persistent", 0x101000d,
            "dependency", 0x10101ec, "defaultValue", 0x10101ed, "shouldDisableView", 0x10101ee, "singleLineTitle", 0x101055c,
            "iconSpaceReserved", 0x1010561, "orderingFromXml", 0x10101e7, "summaryOn", 0x10101ef, "summaryOff", 0x10101f0,
            "disableDependentsState", 0x10101f1, "switchTextOn", 0x101036b, "switchTextOff", 0x101036c, "dialogTitle", 0x10101f2,
            "dialogMessage", 0x10101f3, "dialogIcon", 0x10101f4, "positiveButtonText", 0x10101f5, "negativeButtonText", 0x10101f6,
            "dialogLayout", 0x10101f7, "entries", 0x10100b2, "entryValues", 0x10101f8, "textColorSecondary", 0x1010038,
            "colorBackground", 0x1010031, "preferenceScreenStyle", 0x101008b, "preferenceCategoryStyle", 0x101008c,
            "checkBoxPreferenceStyle", 0x101008f, "switchPreferenceStyle", 0x101036d, "dialogPreferenceStyle", 0x1010091,
            "editTextPreferenceStyle", 0x1010092);
        put(ID, "title", 0x1020016, "summary", 0x1020010, "icon", 0x1020006, "widget_frame", 0x1020018, "icon_frame", 0x102003e,
            "checkbox", 0x1020001, "switch_widget", 0x1020040, "message", 0x102000b, "edit", 0x1020003, "home", 0x102002c, "list", 0x102000a);
    }
    private static final Map<String, int[]> SETS = new HashMap<String, int[]>();
    /** the attribute ids for these names, in this order, made once */
    static int[] ids(String... names) {
        String k = java.util.Arrays.toString(names);
        synchronized (SETS) {
            int[] a = SETS.get(k);
            if (a == null) { a = new int[names.length]; for (int i = 0; i < names.length; i++) a[i] = attr(names[i]); SETS.put(k, a); }
            return a;
        }
    }
    static TypedArray read(Context c, AttributeSet set, int defStyleAttr, int defStyleRes, String... names) {
        return c.obtainStyledAttributes(set, ids(names), defStyleAttr, defStyleRes);
    }
    /** android.R.attr.<name>, made known to the res table so styled attributes find it by name */
    static int attr(String name) {
        synchronized (ATTR) {
            Integer v = ATTR.get(name);
            if (v == null) { Integer t = Droid.res == null ? null : Droid.res.androidAttrId(name); v = t != null ? t : Framework.id("attr", name); ATTR.put(name, v); }
            if (v != 0 && Droid.res != null && !Droid.res.androidAttrs.containsKey(v)) Droid.res.androidAttrs.put(v, name);
            return v;
        }
    }
    /** android.R.id.<name> (made up for internal ones such as edittext_container) */
    static int id(String name) {
        synchronized (ID) { Integer v = ID.get(name); if (v == null) { v = Framework.id("id", name); ID.put(name, v); } return v; }
    }
    /** a platform string (android:string/ok) in the device language, or the English fallback */
    static String str(String name, String fallback) {
        try { String v = Framework.value(Framework.id("string", name)); if (v != null && !v.isEmpty()) return lab.droid.Res.unescape(v); } catch (Throwable t) {}
        return fallback;
    }
}
