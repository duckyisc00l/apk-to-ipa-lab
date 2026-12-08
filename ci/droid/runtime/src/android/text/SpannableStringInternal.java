package android.text;

import java.lang.reflect.Array;
import java.util.*;

/** Text plus spans (kept so apps that read their own spans back still work; styling is not drawn yet). */
abstract class SpannableStringInternal implements Spanned, GetChars {
    StringBuilder mText;
    final ArrayList<Object[]> mSpans = new ArrayList<Object[]>();   // {span, start, end, flags}
    SpannableStringInternal(CharSequence s) {
        mText = new StringBuilder(s == null ? "" : s);
        if (s instanceof Spanned) { Spanned sp = (Spanned) s; for (Object o : sp.getSpans(0, s.length(), Object.class)) mSpans.add(new Object[]{o, sp.getSpanStart(o), sp.getSpanEnd(o), sp.getSpanFlags(o)}); }
    }
    public int length() { return mText.length(); }
    public char charAt(int i) { return mText.charAt(i); }
    public CharSequence subSequence(int s, int e) { return mText.substring(s, e); }
    public String toString() { return mText.toString(); }
    public void getChars(int s, int e, char[] dest, int off) { mText.getChars(s, e, dest, off); }
    public void setSpan(Object what, int start, int end, int flags) { removeSpan(what); mSpans.add(new Object[]{what, start, end, flags}); }
    public void removeSpan(Object what) { for (Iterator<Object[]> it = mSpans.iterator(); it.hasNext();) if (it.next()[0] == what) it.remove(); }
    @SuppressWarnings("unchecked")
    public <T> T[] getSpans(int start, int end, Class<T> type) {
        List<T> out = new ArrayList<T>();
        for (Object[] s : mSpans) if ((type == null || type.isInstance(s[0])) && (Integer) s[1] <= end && (Integer) s[2] >= start) out.add((T) s[0]);
        return out.toArray((T[]) Array.newInstance(type == null ? Object.class : type, out.size()));
    }
    private Object[] find(Object tag) { for (Object[] s : mSpans) if (s[0] == tag) return s; return null; }
    public int getSpanStart(Object tag) { Object[] s = find(tag); return s == null ? -1 : (Integer) s[1]; }
    public int getSpanEnd(Object tag) { Object[] s = find(tag); return s == null ? -1 : (Integer) s[2]; }
    public int getSpanFlags(Object tag) { Object[] s = find(tag); return s == null ? 0 : (Integer) s[3]; }
    public int nextSpanTransition(int start, int limit, Class type) {
        for (Object[] s : mSpans) { if (type != null && !type.isInstance(s[0])) continue; int a = (Integer) s[1], b = (Integer) s[2]; if (a > start && a < limit) limit = a; if (b > start && b < limit) limit = b; }
        return limit;
    }
    public boolean equals(Object o) { return o instanceof Spanned && o.toString().equals(toString()); }
    public int hashCode() { return toString().hashCode(); }
}
