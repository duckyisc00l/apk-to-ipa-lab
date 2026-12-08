package android.content.res;

import android.os.Parcelable;
import java.util.*;
import lab.droid.*;

public class ColorStateList implements Parcelable {
    private final int[][] mStates;
    private final int[] mColors;
    private final int mDefault;

    public ColorStateList(int[][] states, int[] colors) {
        mStates = states; mColors = colors;
        int d = colors.length > 0 ? colors[0] : 0;
        for (int i = 0; i < states.length; i++) if (states[i].length == 0) { d = colors[i]; break; }
        mDefault = d;
    }
    public static ColorStateList valueOf(int color) { return new ColorStateList(new int[][]{ new int[0] }, new int[]{ color }); }
    static ColorStateList lab$of(int id) {
        String[] n = Droid.res.name(id); if (n != null) return lab$fromValue("@" + n[0] + "/" + n[1]);
        String[] a = Droid.res.androidName(id); return a == null ? valueOf(0) : lab$fromValue("@android:" + a[0] + "/" + a[1]);
    }
    /** a colour value, or a colour selector: states as Android state ids */
    @SuppressWarnings("unchecked")
    public static ColorStateList lab$fromValue(String v) {
        Object r = Droid.res.resolve(v);
        Object tree = null;
        if (r instanceof String && (((String) r).startsWith("@color/") || ((String) r).startsWith("@drawable/"))) tree = Droid.res.drawable(((String) r).substring(((String) r).indexOf('/') + 1));
        if (tree instanceof Map && ((Map<String, Object>) tree).get("children") != null) {
            List<Object> kids = (List<Object>) ((Map<String, Object>) tree).get("children");
            int[][] states = new int[kids.size()][]; int[] colors = new int[kids.size()];
            for (int i = 0; i < kids.size(); i++) {
                Map<String, Object> a = Res.map(((Map<String, Object>) kids.get(i)).get("attrs"));
                List<Integer> st = new ArrayList<Integer>();
                for (Map.Entry<String, Object> e : a.entrySet()) {
                    String k = e.getKey().replace("android:", "").replace("app:", "");
                    int sid = STATE_IDS.containsKey(k) ? STATE_IDS.get(k) : 0;
                    if (sid != 0) st.add("true".equals(String.valueOf(e.getValue())) ? sid : -sid);
                }
                states[i] = new int[st.size()]; for (int j = 0; j < st.size(); j++) states[i][j] = st.get(j);
                int c = Droid.res.colorOf(a.get("android:color"));
                Object alpha = a.get("android:alpha"); if (alpha == null) alpha = a.get("app:alpha");
                if (alpha != null) { Object al = Droid.res.resolve(alpha); try { c = (c & 0xFFFFFF) | (Math.round(((c >>> 24) & 0xFF) * Float.parseFloat(String.valueOf(al))) << 24); } catch (Exception ex) {} }
                colors[i] = c;
            }
            return new ColorStateList(states, colors);
        }
        return valueOf(Droid.res.colorOf(v));
    }
    static final Map<String, Integer> STATE_IDS = new HashMap<String, Integer>();
    static {
        STATE_IDS.put("state_pressed", 16842919); STATE_IDS.put("state_focused", 16842908); STATE_IDS.put("state_selected", 16842913);
        STATE_IDS.put("state_checked", 16842912); STATE_IDS.put("state_enabled", 16842910); STATE_IDS.put("state_activated", 16843518);
        STATE_IDS.put("state_checkable", 16842911); STATE_IDS.put("state_window_focused", 16842909); STATE_IDS.put("state_hovered", 16843623);
    }
    public int getColorForState(int[] stateSet, int defaultColor) {
        for (int i = 0; i < mStates.length; i++) if (matches(mStates[i], stateSet)) return mColors[i];
        return defaultColor;
    }
    public static boolean lab$matches(int[] spec, int[] state) { return matches(spec, state); }
    static boolean matches(int[] spec, int[] state) {
        if (state == null) state = new int[0];
        for (int s : spec) {
            boolean want = s > 0; int id = Math.abs(s), found = 0;
            for (int x : state) if (x == id) { found = 1; break; }
            if (want != (found == 1)) return false;
        }
        return true;
    }
    public int getDefaultColor() { return mDefault; }
    public boolean isStateful() { return mStates.length > 1; }
    public boolean isOpaque() { return (mDefault >>> 24) == 0xFF; }
    public ColorStateList withAlpha(int alpha) { int[] c = mColors.clone(); for (int i = 0; i < c.length; i++) c[i] = (c[i] & 0xFFFFFF) | (alpha << 24); return new ColorStateList(mStates, c); }
    public int getChangingConfigurations() { return 0; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); }
    public String toString() { return "ColorStateList{default=" + Integer.toHexString(mDefault) + "}"; }
}
