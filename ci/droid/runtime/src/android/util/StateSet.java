package android.util;

public class StateSet {
    public static final int[] WILD_CARD = new int[0], NOTHING = new int[] { 0 };
    public static boolean isWildCard(int[] s) { return s.length == 0 || s[0] == 0; }
    public static boolean stateSetMatches(int[] spec, int[] state) { return android.content.res.ColorStateList.lab$matches(spec, state); }
    public static boolean stateSetMatches(int[] spec, int state) { return stateSetMatches(spec, new int[] { state }); }
    public static int[] trimStateSet(int[] s, int n) { return java.util.Arrays.copyOf(s, n); }
}
