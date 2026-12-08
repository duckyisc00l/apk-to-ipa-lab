package android.preference;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.*;
import lab.droid.*;

/** The framework's preferences helper: the default SharedPreferences file and the defaults from res/xml screens. */
public class PreferenceManager {
    public static final String KEY_HAS_SET_DEFAULT_VALUES = "_has_set_default_values";
    public static final String METADATA_KEY_PREFERENCES = "android.preference";

    public static SharedPreferences getDefaultSharedPreferences(Context context) {
        return context.getSharedPreferences(getDefaultSharedPreferencesName(context), getDefaultSharedPreferencesMode());
    }
    public static String getDefaultSharedPreferencesName(Context context) { return context.getPackageName() + "_preferences"; }
    public static int getDefaultSharedPreferencesMode() { return Context.MODE_PRIVATE; }

    public static void setDefaultValues(Context context, int resId, boolean readAgain) {
        setDefaultValues(context, getDefaultSharedPreferencesName(context), getDefaultSharedPreferencesMode(), resId, readAgain);
    }
    /** like Android: put each preference's android:defaultValue that isn't set yet (once, unless readAgain) */
    @SuppressWarnings("unchecked")
    public static void setDefaultValues(Context context, String name, int mode, int resId, boolean readAgain) {
        SharedPreferences done = context.getSharedPreferences(KEY_HAS_SET_DEFAULT_VALUES, Context.MODE_PRIVATE);
        if (!readAgain && done.getBoolean(KEY_HAS_SET_DEFAULT_VALUES, false)) return;
        String[] n = Droid.res.name(resId);
        Object tree = n == null ? null : Droid.res.xml.get(n[0] + "/" + n[1]);
        if (!(tree instanceof Map)) { Droid.missing("preference screen " + (n == null ? resId : n[1])); return; }
        SharedPreferences p = context.getSharedPreferences(name, mode);
        SharedPreferences.Editor e = p.edit();
        walk((Map<String, Object>) tree, p, e);
        e.apply();
        done.edit().putBoolean(KEY_HAS_SET_DEFAULT_VALUES, true).apply();
    }
    @SuppressWarnings("unchecked")
    private static void walk(Map<String, Object> t, SharedPreferences p, SharedPreferences.Editor e) {
        Map<String, Object> a = Res.map(t.get("attrs"));
        Object key = a.get("android:key"), dv = a.containsKey("android:defaultValue") ? a.get("android:defaultValue") : a.get("app:defaultValue");
        if (key != null && dv != null) {
            String k = String.valueOf(Droid.res.resolve(key));
            if (!p.contains(k)) {
                String tag = String.valueOf(t.get("tag")); tag = tag.substring(tag.lastIndexOf('.') + 1);
                Object v = Droid.res.resolve(dv);
                String s = v == null ? "" : Res.unescape(v.toString());
                if (tag.contains("CheckBox") || tag.contains("Switch") || tag.contains("TwoState")) e.putBoolean(k, "true".equals(s));
                else if (tag.contains("SeekBar")) e.putInt(k, Res.parseInt(s));
                else if (tag.contains("MultiSelect")) {
                    String[] arr = Droid.res.stringArray(Droid.res.refId(String.valueOf(dv)));
                    e.putStringSet(k, arr == null ? new HashSet<String>() : new HashSet<String>(Arrays.asList(arr)));
                } else e.putString(k, s);
            }
        }
        Object kids = t.get("children");
        if (kids instanceof List) for (Object o : (List<Object>) kids) if (o instanceof Map) walk((Map<String, Object>) o, p, e);
    }
}
