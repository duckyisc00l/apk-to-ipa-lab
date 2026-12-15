package android.text;

import java.util.*;

public class TextUtils {
    /** writes and reads text in a Parcel (AppCompat and Material keep a TextView's text across a rotation with it) */
    public static final android.os.Parcelable.Creator<CharSequence> CHAR_SEQUENCE_CREATOR = new android.os.Parcelable.Creator<CharSequence>() {
        public CharSequence createFromParcel(android.os.Parcel p) { return p.readCharSequence(); }
        public CharSequence[] newArray(int n) { return new CharSequence[n]; }
    };
    public static void writeToParcel(CharSequence cs, android.os.Parcel p, int flags) { p.writeCharSequence(cs); }
    public interface EllipsizeCallback { void ellipsized(int start, int end); }
    public enum TruncateAt { START, MIDDLE, END, MARQUEE, END_SMALL }
    public interface StringSplitter extends Iterable<String> { void setString(String s); }
    public static class SimpleStringSplitter implements StringSplitter {
        private final char mD; private String mS = ""; private int mPos;
        public SimpleStringSplitter(char d) { mD = d; }
        public void setString(String s) { mS = s; mPos = 0; }
        public Iterator<String> iterator() { final List<String> l = new ArrayList<String>(Arrays.asList(mS.split(java.util.regex.Pattern.quote(String.valueOf(mD)), -1))); if (mS.isEmpty()) l.clear(); return l.iterator(); }
    }
    public static final int CAP_MODE_CHARACTERS = 0x1000, CAP_MODE_WORDS = 0x2000, CAP_MODE_SENTENCES = 0x4000;
    public static boolean isEmpty(CharSequence s) { return s == null || s.length() == 0; }
    public static boolean isDigitsOnly(CharSequence s) { for (int i = 0; i < s.length(); i++) if (!Character.isDigit(s.charAt(i))) return false; return true; }
    public static boolean isGraphic(CharSequence s) { for (int i = 0; i < s.length(); i++) if (!Character.isWhitespace(s.charAt(i))) return true; return false; }
    public static boolean equals(CharSequence a, CharSequence b) { if (a == b) return true; if (a == null || b == null || a.length() != b.length()) return false; return a.toString().equals(b.toString()); }
    public static String join(CharSequence delimiter, Object[] tokens) { StringBuilder b = new StringBuilder(); for (int i = 0; i < tokens.length; i++) { if (i > 0) b.append(delimiter); b.append(tokens[i]); } return b.toString(); }
    public static String join(CharSequence delimiter, Iterable tokens) { StringBuilder b = new StringBuilder(); boolean first = true; for (Object t : tokens) { if (!first) b.append(delimiter); b.append(t); first = false; } return b.toString(); }
    public static String[] split(String text, String expression) { return text.length() == 0 ? new String[0] : text.split(expression, -1); }
    public static String[] split(String text, java.util.regex.Pattern p) { return text.length() == 0 ? new String[0] : p.split(text, -1); }
    /** as Android: styled text stays styled (a SpannedString when any part has spans), otherwise a plain String */
    public static CharSequence concat(CharSequence... text) {
        if (text.length == 0) return "";
        if (text.length == 1) return text[0];
        boolean spanned = false;
        for (CharSequence t : text) if (t instanceof Spanned) { spanned = true; break; }
        if (!spanned) { StringBuilder b = new StringBuilder(); for (CharSequence t : text) b.append(t); return b.toString(); }
        SpannableStringBuilder b = new SpannableStringBuilder();
        for (CharSequence t : text) b.append(t == null ? "null" : t);
        return new SpannedString(b);
    }
    public static String htmlEncode(String s) { return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("'", "&#39;").replace("\"", "&quot;"); }
    public static int getTrimmedLength(CharSequence s) { return s.toString().trim().length(); }
    public static CharSequence ellipsize(CharSequence text, TextPaint p, float avail, TruncateAt where) { return ellipsize(text, p, avail, where, false, null); }
    /** Cuts text to fit avail pixels, putting an ellipsis at the end, start or middle. */
    public static CharSequence ellipsize(CharSequence text, TextPaint p, float avail, TruncateAt where, boolean preserveLength, Object callback) {
        if (text == null || p == null || where == null || where == TruncateAt.MARQUEE || p.measureText(text, 0, text.length()) <= avail) return text;
        String s = text.toString(), dots = "\u2026"; int n = s.length();
        float room = avail - p.measureText(dots);
        if (room <= 0) return "";
        int lo = 0, hi = n;
        while (lo < hi) {   // the most characters kept that still fit
            int mid = (lo + hi + 1) >>> 1;
            String t = where == TruncateAt.START ? s.substring(n - mid) : where == TruncateAt.MIDDLE ? s.substring(0, (mid + 1) / 2) + s.substring(n - mid / 2) : s.substring(0, mid);
            if (p.measureText(t) <= room) lo = mid; else hi = mid - 1;
        }
        String r = where == TruncateAt.START ? dots + s.substring(n - lo) : where == TruncateAt.MIDDLE ? s.substring(0, (lo + 1) / 2) + dots + s.substring(n - lo / 2) : s.substring(0, lo) + dots;
        if (preserveLength) { StringBuilder b = new StringBuilder(r); while (b.length() < n) b.append('\uFEFF'); return b.toString(); }
        return r;
    }
    public static CharSequence commaEllipsize(CharSequence text, TextPaint p, float avail, String oneMore, String more) { return text; }
    public static int indexOf(CharSequence s, char ch) { return s.toString().indexOf(ch); }
    public static int indexOf(CharSequence s, char ch, int start) { return s.toString().indexOf(ch, start); }
    public static int indexOf(CharSequence s, char ch, int start, int end) { int i = s.toString().indexOf(ch, start); return i >= end ? -1 : i; }
    public static int lastIndexOf(CharSequence s, char ch, int start, int end) { for (int i = Math.min(end, s.length()) - 1; i >= start; i--) if (s.charAt(i) == ch) return i; return -1; }
    public static int indexOf(CharSequence s, CharSequence needle) { return s.toString().indexOf(needle.toString()); }
    public static int indexOf(CharSequence s, CharSequence needle, int start) { return s.toString().indexOf(needle.toString(), start); }
    public static int lastIndexOf(CharSequence s, char ch) { return s.toString().lastIndexOf(ch); }
    public static boolean regionMatches(CharSequence one, int toffset, CharSequence two, int ooffset, int len) { return one.toString().regionMatches(toffset, two.toString(), ooffset, len); }
    public static String substring(CharSequence s, int start, int end) { return s.toString().substring(start, end); }
    public static void getChars(CharSequence s, int start, int end, char[] dest, int destoff) { s.toString().getChars(start, end, dest, destoff); }
    public static CharSequence stringOrSpannedString(CharSequence s) { return s instanceof Spanned ? new SpannedString(s) : s == null ? null : s.toString(); }
    public static CharSequence replace(CharSequence template, String[] sources, CharSequence[] dest) { String t = template.toString(); for (int i = 0; i < sources.length; i++) t = t.replace(sources[i], dest[i]); return t; }
    public static CharSequence expandTemplate(CharSequence template, CharSequence... values) { String t = template.toString(); for (int i = 0; i < values.length; i++) t = t.replace("^" + (i + 1), values[i]); return t; }
    /** as Android: which capitals a keyboard should offer at off (all letters, a word's first, a sentence's first) */
    public static int getCapsMode(CharSequence cs, int off, int reqModes) {
        if (off < 0) return 0;
        int mode = 0;
        if ((reqModes & CAP_MODE_CHARACTERS) != 0) mode |= CAP_MODE_CHARACTERS;
        if ((reqModes & (CAP_MODE_WORDS | CAP_MODE_SENTENCES)) == 0) return mode;
        int i; char c;
        for (i = off; i > 0; i--) { c = cs.charAt(i - 1); if (c != '"' && c != '\'' && Character.getType(c) != Character.START_PUNCTUATION) break; }
        int j = i;
        while (j > 0 && ((c = cs.charAt(j - 1)) == ' ' || c == '\t')) j--;
        if (j == 0 || cs.charAt(j - 1) == '\n') return mode | (reqModes & (CAP_MODE_WORDS | CAP_MODE_SENTENCES));
        if ((reqModes & CAP_MODE_SENTENCES) == 0) { if (i != j) mode |= CAP_MODE_WORDS; return mode; }
        if (i == j) return mode;
        for (; j > 0; j--) { c = cs.charAt(j - 1); if (c != '"' && c != '\'' && Character.getType(c) != Character.END_PUNCTUATION) break; }
        if (j > 0) { c = cs.charAt(j - 1); if (c == '.' || c == '?' || c == '!') {
            if (c == '.') for (int k = j - 2; k >= 0; k--) { c = cs.charAt(k); if (c == '.') return mode; if (!Character.isLetter(c)) break; }
            return mode | CAP_MODE_SENTENCES;
        } }
        return mode;
    }
    public static int getLayoutDirectionFromLocale(Locale l) { return 0; }
    public static String listEllipsize(android.content.Context c, List<CharSequence> elements, String sep, TextPaint p, float avail, int more) { return join(sep, elements); }
    public static CharSequence makeSafeForPresentation(String s, int maxChars, float ellipsizeDip, int flags) { return s; }
    public static boolean nullIfEmpty(String s) { return isEmpty(s); }
    public static void dumpSpans(CharSequence cs, android.util.Printer p, String prefix) {}
    public static void copySpansFrom(Spanned source, int start, int end, Class kind, Spannable dest, int destoff) {
        for (Object o : source.getSpans(start, end, kind == null ? Object.class : kind)) dest.setSpan(o, Math.max(0, source.getSpanStart(o) - start) + destoff, Math.min(end, source.getSpanEnd(o)) - start + destoff, source.getSpanFlags(o));
    }
}
