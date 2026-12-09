package android.text;

public interface InputFilter {
    CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend);
    class AllCaps implements InputFilter {
        public AllCaps() {}
        public AllCaps(java.util.Locale l) {}
        public CharSequence filter(CharSequence s, int st, int en, Spanned d, int ds, int de) { String x = s.subSequence(st, en).toString(), u = x.toUpperCase(); return x.equals(u) ? null : u; }
    }
    class LengthFilter implements InputFilter {
        private final int mMax;
        public LengthFilter(int max) { mMax = max; }
        public int getMax() { return mMax; }
        public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
            int keep = mMax - (dest.length() - (dend - dstart));
            if (keep <= 0) return "";
            if (keep >= end - start) return null;
            return source.subSequence(start, start + keep);
        }
    }
}
