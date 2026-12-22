package lab.droid;

import android.content.Context;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

/** Android's own layouts and ids that apps use by number (android.R.layout.simple_list_item_1 ...). */
public final class Framework {
    public static final int ID_TEXT1 = 0x01020014, ID_TEXT2 = 0x01020015, ID_CONTENT = 0x01020002, ID_HOME = 0x0102002c, ID_LIST = 0x0102000a, ID_EMPTY = 0x01020004;

    /** android resource id -> "type/name" (from android.jar on the build machine, in res.json "android") */
    public static String name(int id) { String n = LOCAL.get(id); return n != null ? n : Res.str(Res.map(Droid.res.xml.get("android")).get(String.valueOf(id))); }
    private static final java.util.Map<Integer, String> LOCAL = new java.util.HashMap<Integer, String>();
    /** Android's own interpolator files (android.R.anim.*_interpolator, android.R.interpolator.*), as the XML tree
     *  an app's code parses (Compose's animated vectors read @android:anim/accelerate_interpolator: Kvaesitso, Dec 22);
     *  null for anything else */
    public static java.util.Map<String, Object> interpolator(String typeName) {
        if (typeName == null) return null;
        String n = typeName.startsWith("anim/") && typeName.endsWith("_interpolator") ? typeName.substring(5, typeName.length() - 13)
                 : typeName.startsWith("interpolator/") ? typeName.substring(13) : null;
        if (n == null) return null;
        String tag; String[] a = {};
        switch (n) {
            case "accelerate": case "accelerate_quad": tag = "accelerateInterpolator"; break;
            case "decelerate": case "decelerate_quad": tag = "decelerateInterpolator"; break;
            case "accelerate_cubic": tag = "accelerateInterpolator"; a = new String[] { "android:factor", "1.5" }; break;
            case "decelerate_cubic": tag = "decelerateInterpolator"; a = new String[] { "android:factor", "1.5" }; break;
            case "accelerate_quint": tag = "accelerateInterpolator"; a = new String[] { "android:factor", "2.5" }; break;
            case "decelerate_quint": tag = "decelerateInterpolator"; a = new String[] { "android:factor", "2.5" }; break;
            case "accelerate_decelerate": tag = "accelerateDecelerateInterpolator"; break;
            case "anticipate": tag = "anticipateInterpolator"; break;
            case "overshoot": tag = "overshootInterpolator"; break;
            case "anticipate_overshoot": tag = "anticipateOvershootInterpolator"; break;
            case "bounce": tag = "bounceInterpolator"; break;
            case "linear": tag = "linearInterpolator"; break;
            case "cycle": tag = "cycleInterpolator"; a = new String[] { "android:cycles", "1" }; break;
            case "fast_out_slow_in": tag = "pathInterpolator"; a = new String[] { "android:controlX1", "0.4", "android:controlY1", "0", "android:controlX2", "0.2", "android:controlY2", "1" }; break;
            case "linear_out_slow_in": tag = "pathInterpolator"; a = new String[] { "android:controlX1", "0", "android:controlY1", "0", "android:controlX2", "0.2", "android:controlY2", "1" }; break;
            case "fast_out_linear_in": tag = "pathInterpolator"; a = new String[] { "android:controlX1", "0.4", "android:controlY1", "0", "android:controlX2", "1", "android:controlY2", "1" }; break;
            default: return null;
        }
        java.util.Map<String, Object> t = new java.util.HashMap<String, Object>(), attrs = new java.util.HashMap<String, Object>();
        for (int i = 0; i < a.length; i += 2) attrs.put(a[i], a[i + 1]);
        t.put("tag", tag); t.put("attrs", attrs);
        return t;
    }
    /** the id of android.R.layout.<name> (made up when the APK's android.jar table lacks it) */
    public static int layoutId(String name) {
        for (java.util.Map.Entry<String, Object> e : Res.map(Droid.res.xml.get("android")).entrySet()) if (("layout/" + name).equals(e.getValue())) return Integer.parseInt(e.getKey());
        int id = 0x7d000000 + (name.hashCode() & 0xffff);
        LOCAL.put(id, "layout/" + name);
        return id;
    }

    /** the id of android.R.<type>.<name> (from the android.jar table, else made up so lookups by name still agree) */
    /** values of the platform's own resources that apps read by id or by name (getIdentifier(..., "android")): the
     *  ones Android's framework-res gives every app, at a phone's usual values */
    static final java.util.Map<String, String> VALUES = new java.util.HashMap<String, String>();
    static {
        String[] v = {
            "integer/config_shortAnimTime", "200", "integer/config_mediumAnimTime", "400", "integer/config_longAnimTime", "500",
            "integer/config_lowBatteryWarningLevel", "15", "integer/config_criticalBatteryWarningLevel", "5", "integer/config_lowBatteryCloseWarningBump", "5",
            "integer/config_activityShortDur", "150", "integer/config_activityDefaultDur", "220",
            "bool/config_showNavigationBar", "false", "bool/config_automatic_brightness_available", "true", "bool/config_enableMultiUserUI", "false",
            "bool/config_voice_capable", "false", "bool/config_sms_capable", "false",
            // the app's window here already sits between the status bar and the home indicator, so nothing needs padding for them
            "dimen/status_bar_height", "0dp", "dimen/navigation_bar_height", "0dp", "dimen/navigation_bar_width", "0dp", "dimen/navigation_bar_height_landscape", "0dp",
            "dimen/app_icon_size", "48dp", "dimen/thumbnail_width", "192dp", "dimen/thumbnail_height", "192dp",
            "dimen/notification_large_icon_width", "64dp", "dimen/notification_large_icon_height", "64dp",
            "dimen/dialog_min_width_major", "65%", "dimen/dialog_min_width_minor", "95%",
        };
        for (int i = 0; i < v.length; i += 2) VALUES.put(v[i], v[i + 1]);
    }
    /** the value of a platform resource by id, or null */
    public static String value(int id) { String n = name(id); return n == null ? null : VALUES.get(n); }

    public static int id(String type, String name) {
        String want = type + "/" + name;
        for (java.util.Map.Entry<String, Object> e : Res.map(Droid.res.xml.get("android")).entrySet()) if (want.equals(e.getValue())) return Integer.parseInt(e.getKey());
        for (java.util.Map.Entry<Integer, String> e : LOCAL.entrySet()) if (want.equals(e.getValue())) return e.getKey();
        if (!type.equals("id") && !VALUES.containsKey(want)) return 0;   // like Android: an unknown name has no id (ids are made up so views can carry them)
        int id = 0x7d010000 + (want.hashCode() & 0xffff);
        LOCAL.put(id, want);
        return id;
    }

    public static View layout(int id, Context c) {
        String n = name(id);
        if (n == null) return null;
        float d = Droid.res.density();
        int p16 = Math.round(16 * d), p8 = Math.round(8 * d);
        if (n.equals("layout/simple_list_item_1") || n.equals("layout/simple_selectable_list_item") || n.equals("layout/simple_list_item_activated_1")
                || n.equals("layout/simple_expandable_list_item_1") || n.equals("layout/select_dialog_item") || n.equals("layout/test_list_item")) {
            TextView t = new TextView(c); t.setId(ID_TEXT1); t.setTextSize(16); t.setGravity(Gravity.CENTER_VERTICAL); t.setPadding(p16, 0, p16, 0); t.setMinimumHeight(Math.round(48 * d));
            return t;
        }
        if (n.equals("layout/simple_list_item_2") || n.equals("layout/two_line_list_item") || n.equals("layout/simple_list_item_activated_2") || n.equals("layout/simple_expandable_list_item_2")) {
            LinearLayout l = new LinearLayout(c); l.setOrientation(LinearLayout.VERTICAL); l.setPadding(p16, p8, p16, p8); l.setMinimumHeight(Math.round(64 * d)); l.setGravity(Gravity.CENTER_VERTICAL);
            TextView t1 = new TextView(c); t1.setId(ID_TEXT1); t1.setTextSize(16);
            TextView t2 = new TextView(c); t2.setId(ID_TEXT2); t2.setTextSize(14); t2.setTextColor(0x8A000000);
            l.addView(t1, new LinearLayout.LayoutParams(-1, -2)); l.addView(t2, new LinearLayout.LayoutParams(-1, -2));
            return l;
        }
        if (n.equals("layout/simple_spinner_item")) {
            TextView t = new TextView(c); t.setId(ID_TEXT1); t.setTextSize(16); t.setMaxLines(1); t.setPadding(p8, p8, p8, p8);
            return t;
        }
        if (n.equals("layout/simple_spinner_dropdown_item") || n.equals("layout/simple_dropdown_item_1line")) {
            TextView t = new TextView(c); t.setId(ID_TEXT1); t.setTextSize(16); t.setMaxLines(1); t.setGravity(Gravity.CENTER_VERTICAL); t.setPadding(p16, 0, p16, 0); t.setMinimumHeight(Math.round(48 * d));
            return t;
        }
        if (n.equals("layout/simple_list_item_checked") || n.equals("layout/simple_list_item_single_choice") || n.equals("layout/simple_list_item_multiple_choice")
                || n.equals("layout/select_dialog_singlechoice") || n.equals("layout/select_dialog_multichoice")) {
            CheckedTextView t = new CheckedTextView(c); t.setId(ID_TEXT1); t.setTextSize(16); t.setGravity(Gravity.CENTER_VERTICAL); t.setPadding(p16, 0, p16, 0); t.setMinimumHeight(Math.round(48 * d));
            return t;
        }
        if (n.equals("layout/activity_list_item")) {
            LinearLayout l = new LinearLayout(c); l.setPadding(p8, p8, p8, p8);
            ImageView i = new ImageView(c); i.setId(0x01020006);
            TextView t = new TextView(c); t.setId(ID_TEXT1); t.setTextSize(16); t.setPadding(p8, 0, 0, 0);
            l.addView(i, new LinearLayout.LayoutParams(-2, -2)); l.addView(t, new LinearLayout.LayoutParams(-2, -2));
            return l;
        }
        if (n.equals("layout/simple_gallery_item")) { TextView t = new TextView(c); t.setId(ID_TEXT1); t.setTextSize(16); t.setPadding(p8, p8, p8, p8); return t; }
        Droid.missing("android layout " + n);
        TextView t = new TextView(c); t.setId(ID_TEXT1); t.setPadding(p16, p8, p16, p8);
        return t;
    }
}
