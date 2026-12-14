package android.text;

/** Text direction choices; text here is laid out left to right. */
public final class TextDirectionHeuristics {
    private TextDirectionHeuristics() {}
    private static TextDirectionHeuristic of(final boolean rtl) {
        return new TextDirectionHeuristic() {
            public boolean isRtl(char[] a, int s, int c) { return rtl; }
            public boolean isRtl(CharSequence cs, int s, int c) { return rtl; }
        };
    }
    public static final TextDirectionHeuristic LTR = of(false), RTL = of(true), FIRSTSTRONG_LTR = of(false), FIRSTSTRONG_RTL = of(true), ANYRTL_LTR = of(false), LOCALE = of(false);
}
