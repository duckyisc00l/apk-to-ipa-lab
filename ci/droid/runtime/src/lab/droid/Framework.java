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
    /** the id of android.R.layout.<name> (made up when the APK's android.jar table lacks it) */
    public static int layoutId(String name) {
        for (java.util.Map.Entry<String, Object> e : Res.map(Droid.res.xml.get("android")).entrySet()) if (("layout/" + name).equals(e.getValue())) return Integer.parseInt(e.getKey());
        int id = 0x7d000000 + (name.hashCode() & 0xffff);
        LOCAL.put(id, "layout/" + name);
        return id;
    }

    /** the id of android.R.<type>.<name> (from the android.jar table, else made up so lookups by name still agree) */
    public static int id(String type, String name) {
        String want = type + "/" + name;
        for (java.util.Map.Entry<String, Object> e : Res.map(Droid.res.xml.get("android")).entrySet()) if (want.equals(e.getValue())) return Integer.parseInt(e.getKey());
        for (java.util.Map.Entry<Integer, String> e : LOCAL.entrySet()) if (want.equals(e.getValue())) return e.getKey();
        if (!type.equals("id")) return 0;   // like Android: an unknown name has no id (ids are made up so views can carry them)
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
