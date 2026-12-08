package android.text;

/** Text direction guesses. Lines here are laid out left to right; RTL is reported only where forced. */
public class TextDirectionHeuristics {
    private static TextDirectionHeuristic fixed(final boolean rtl) {
        return new TextDirectionHeuristic() {
            public boolean isRtl(char[] a, int s, int c) { return rtl; }
            public boolean isRtl(CharSequence cs, int s, int c) { return rtl; }
        };
    }
    private static TextDirectionHeuristic firstStrong(final boolean dflt) {
        return new TextDirectionHeuristic() {
            public boolean isRtl(char[] a, int s, int c) { return isRtl(new String(a, s, c), 0, c); }
            public boolean isRtl(CharSequence cs, int s, int c) {
                for (int i = s; i < s + c && i < cs.length(); i++) {
                    byte d = Character.getDirectionality(cs.charAt(i));
                    if (d == Character.DIRECTIONALITY_LEFT_TO_RIGHT) return false;
                    if (d == Character.DIRECTIONALITY_RIGHT_TO_LEFT || d == Character.DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC) return true;
                }
                return dflt;
            }
        };
    }
    public static final TextDirectionHeuristic LTR = fixed(false), RTL = fixed(true), FIRSTSTRONG_LTR = firstStrong(false), FIRSTSTRONG_RTL = firstStrong(true),
        ANYRTL_LTR = firstStrong(false), LOCALE = fixed(false);
}
