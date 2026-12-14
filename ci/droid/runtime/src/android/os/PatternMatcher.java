package android.os;

/** Android's simple path patterns for intent filters: literal, prefix, suffix, and globs with "*" and ".*". */
public class PatternMatcher implements Parcelable {
    public static final int PATTERN_LITERAL = 0, PATTERN_PREFIX = 1, PATTERN_SIMPLE_GLOB = 2, PATTERN_ADVANCED_GLOB = 3, PATTERN_SUFFIX = 4;
    private final String mPattern;
    private final int mType;
    public PatternMatcher(String pattern, int type) { mPattern = pattern; mType = type; }
    public final String getPath() { return mPattern; }
    public final int getType() { return mType; }
    public boolean match(String str) {
        if (str == null) return false;
        switch (mType) {
            case PATTERN_LITERAL: return mPattern.equals(str);
            case PATTERN_PREFIX: return str.startsWith(mPattern);
            case PATTERN_SUFFIX: return str.endsWith(mPattern);
            case PATTERN_SIMPLE_GLOB: return glob(mPattern, 0, str, 0);
            case PATTERN_ADVANCED_GLOB: try { return str.matches(mPattern); } catch (RuntimeException e) { return false; }
            default: return false;
        }
    }
    /** "*" after a character repeats it, ".*" is anything, "." is any one character, "\\" escapes */
    private static boolean glob(String p, int pi, String s, int si) {
        while (pi < p.length()) {
            char c = p.charAt(pi);
            boolean esc = c == '\\' && pi + 1 < p.length();
            if (esc) c = p.charAt(pi + 1);
            int next = pi + (esc ? 2 : 1);
            boolean star = next < p.length() && p.charAt(next) == '*';
            if (star) {
                int after = next + 1;
                for (int k = si; ; k++) {
                    if (glob(p, after, s, k)) return true;
                    if (k >= s.length() || !(c == '.' && !esc || s.charAt(k) == c)) return false;
                }
            }
            if (si >= s.length() || !(c == '.' && !esc || s.charAt(si) == c)) return false;
            pi = next; si++;
        }
        return si == s.length();
    }
    public String toString() { return "PatternMatcher{" + mPattern + ", " + mType + "}"; }
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel dest, int flags) { dest.writeString(mPattern); dest.writeInt(mType); }
    public static final Parcelable.Creator<PatternMatcher> CREATOR = new Parcelable.Creator<PatternMatcher>() {
        public PatternMatcher createFromParcel(Parcel in) { return new PatternMatcher(in.readString(), in.readInt()); }
        public PatternMatcher[] newArray(int n) { return new PatternMatcher[n]; }
    };
}
