package android.icu.text;

import java.util.Date;
import java.util.Locale;

/** ICU's date formatting, backed by java.text. Skeletons ("yMMMd", "jm") are turned into patterns for the locale. */
public class DateFormat extends java.text.Format {
    public static final int FULL = 0, LONG = 1, MEDIUM = 2, SHORT = 3, DEFAULT = MEDIUM, NONE = -1, RELATIVE = 128;
    public static final String YEAR = "y", MONTH = "MMMM", ABBR_MONTH = "MMM", NUM_MONTH = "M", DAY = "d", WEEKDAY = "EEEE", ABBR_WEEKDAY = "E",
        HOUR = "j", HOUR24 = "H", MINUTE = "m", SECOND = "s", HOUR_MINUTE = "jm", HOUR24_MINUTE = "Hm", HOUR_MINUTE_SECOND = "jms",
        YEAR_MONTH = "yMMMM", YEAR_ABBR_MONTH = "yMMM", YEAR_NUM_MONTH = "yM", YEAR_MONTH_DAY = "yMMMMd", YEAR_ABBR_MONTH_DAY = "yMMMd",
        YEAR_NUM_MONTH_DAY = "yMd", MONTH_DAY = "MMMMd", ABBR_MONTH_DAY = "MMMd", NUM_MONTH_DAY = "Md", MONTH_WEEKDAY_DAY = "MMMMEEEEd",
        ABBR_MONTH_WEEKDAY_DAY = "MMMEd", YEAR_MONTH_WEEKDAY_DAY = "yMMMMEEEEd", YEAR_ABBR_MONTH_WEEKDAY_DAY = "yMMMEd", NUM_MONTH_WEEKDAY_DAY = "MEd";
    protected java.text.DateFormat j;
    protected DateFormat() { this(java.text.DateFormat.getDateTimeInstance()); }
    DateFormat(java.text.DateFormat j) { this.j = j; }
    public static DateFormat getDateInstance() { return getDateInstance(DEFAULT, Locale.getDefault()); }
    public static DateFormat getDateInstance(int style) { return getDateInstance(style, Locale.getDefault()); }
    public static DateFormat getDateInstance(int style, Locale l) { return new DateFormat(java.text.DateFormat.getDateInstance(s(style), l)); }
    public static DateFormat getTimeInstance() { return getTimeInstance(DEFAULT, Locale.getDefault()); }
    public static DateFormat getTimeInstance(int style) { return getTimeInstance(style, Locale.getDefault()); }
    public static DateFormat getTimeInstance(int style, Locale l) { return new DateFormat(java.text.DateFormat.getTimeInstance(s(style), l)); }
    public static DateFormat getDateTimeInstance() { return getDateTimeInstance(DEFAULT, DEFAULT, Locale.getDefault()); }
    public static DateFormat getDateTimeInstance(int ds, int ts) { return getDateTimeInstance(ds, ts, Locale.getDefault()); }
    public static DateFormat getDateTimeInstance(int ds, int ts, Locale l) {
        if (ds == NONE) return getTimeInstance(ts, l); if (ts == NONE) return getDateInstance(ds, l);
        return new DateFormat(java.text.DateFormat.getDateTimeInstance(s(ds), s(ts), l));
    }
    public static DateFormat getInstanceForSkeleton(String skeleton) { return getInstanceForSkeleton(skeleton, Locale.getDefault()); }
    public static DateFormat getInstanceForSkeleton(String skeleton, Locale l) { return new SimpleDateFormat(pattern(skeleton, l), l); }
    public static DateFormat getPatternInstance(String skeleton) { return getInstanceForSkeleton(skeleton); }
    // the ULocale and Calendar forms (Kvaesitso's clock, Dec 22)
    public static DateFormat getInstanceForSkeleton(String skeleton, android.icu.util.ULocale l) { return getInstanceForSkeleton(skeleton, l.toLocale()); }
    public static DateFormat getInstanceForSkeleton(android.icu.util.Calendar c, String skeleton, Locale l) { DateFormat f = getInstanceForSkeleton(skeleton, l); if (c != null) f.setCalendar(c); return f; }
    public static DateFormat getInstanceForSkeleton(android.icu.util.Calendar c, String skeleton, android.icu.util.ULocale l) { return getInstanceForSkeleton(c, skeleton, l.toLocale()); }
    public static DateFormat getDateInstance(int style, android.icu.util.ULocale l) { return getDateInstance(style, l.toLocale()); }
    public static DateFormat getTimeInstance(int style, android.icu.util.ULocale l) { return getTimeInstance(style, l.toLocale()); }
    public static DateFormat getDateTimeInstance(int ds, int ts, android.icu.util.ULocale l) { return getDateTimeInstance(ds, ts, l.toLocale()); }
    public static DateFormat getPatternInstance(String skeleton, Locale l) { return getInstanceForSkeleton(skeleton, l); }
    private static int s(int style) { return Math.max(0, Math.min(3, style & ~RELATIVE)); }
    /** a skeleton's fields in the locale's usual order: day before month where the locale's short date puts it first */
    static String pattern(String sk, Locale l) {
        boolean h12 = true;
        String sh = ((java.text.SimpleDateFormat) java.text.DateFormat.getTimeInstance(java.text.DateFormat.SHORT, l)).toPattern();
        if (sh.indexOf('H') >= 0 || sh.indexOf('k') >= 0) h12 = false;
        String sd = ((java.text.SimpleDateFormat) java.text.DateFormat.getDateInstance(java.text.DateFormat.SHORT, l)).toPattern();
        boolean dayFirst = sd.indexOf('d') >= 0 && sd.indexOf('M') >= 0 && sd.indexOf('d') < sd.indexOf('M');
        StringBuilder date = new StringBuilder(), time = new StringBuilder();
        String y = count(sk, 'y') > 0 ? (count(sk, 'y') == 2 ? "yy" : "y") : null;
        int mc = Math.max(count(sk, 'M'), count(sk, 'L'));
        String m = mc == 0 ? null : mc >= 4 ? "MMMM" : mc == 3 ? "MMM" : "M";
        String d = count(sk, 'd') > 0 ? (count(sk, 'd') >= 2 ? "dd" : "d") : null;
        int ec = Math.max(count(sk, 'E'), Math.max(count(sk, 'c'), count(sk, 'e')));
        String e = ec == 0 ? null : ec >= 4 ? "EEEE" : "EEE";
        boolean text = m != null && m.length() >= 3;
        if (e != null) date.append(e).append(m != null || d != null ? ", " : "");
        if (text) {
            if (dayFirst && d != null) date.append(d).append(' ').append(m); else { date.append(m); if (d != null) date.append(' ').append(d); }
            if (y != null) date.append(dayFirst || d == null ? " " : ", ").append(y);
        } else if (m != null || d != null) {
            String sep = sd.contains(".") ? "." : sd.contains("-") ? "-" : "/";
            if (dayFirst) { if (d != null) date.append(d); if (m != null) date.append(d != null ? sep : "").append(m); }
            else { if (m != null) date.append(m); if (d != null) date.append(m != null ? sep : "").append(d); }
            if (y != null) date.append(sep).append(y);
        } else if (y != null) date.append(y);
        boolean any12 = sk.indexOf('h') >= 0 || (sk.indexOf('j') >= 0 && h12), any24 = sk.indexOf('H') >= 0 || (sk.indexOf('j') >= 0 && !h12);
        if (any12) time.append("h"); else if (any24) time.append("HH");
        if (sk.indexOf('m') >= 0) time.append(time.length() > 0 ? ":" : "").append("mm");
        if (sk.indexOf('s') >= 0) time.append(time.length() > 0 ? ":" : "").append("ss");
        if (any12) time.append(" a");
        if (date.length() > 0 && time.length() > 0) return date + " " + time;
        return date.length() > 0 ? date.toString() : time.toString();
    }
    private static int count(String s, char c) { int n = 0; for (int i = 0; i < s.length(); i++) if (s.charAt(i) == c) n++; return n; }
    public final String format(Date d) { return j.format(d); }
    @Override public StringBuffer format(Object o, StringBuffer b, java.text.FieldPosition p) { return j.format(o, b, p); }
    public StringBuffer format(android.icu.util.Calendar c, StringBuffer b, java.text.FieldPosition p) { return j.format(c.getTime(), b, p); }
    public Date parse(String s) throws java.text.ParseException { return j.parse(s); }
    @Override public Object parseObject(String s, java.text.ParsePosition p) { return j.parseObject(s, p); }
    public void setTimeZone(android.icu.util.TimeZone z) { j.setTimeZone(z.j); }
    public android.icu.util.TimeZone getTimeZone() { return new android.icu.util.TimeZone(j.getTimeZone()); }
    public void setLenient(boolean b) { j.setLenient(b); }
    public void setCalendar(android.icu.util.Calendar c) { j.setCalendar((java.util.Calendar) c.lab$java().clone()); }
    public android.icu.util.Calendar getCalendar() { android.icu.util.Calendar c = android.icu.util.Calendar.getInstance(); c.lab$java().setTimeZone(j.getTimeZone()); c.lab$java().setTime(j.getCalendar().getTime()); return c; }
    public boolean isLenient() { return j.isLenient(); }
    public void setContext(DisplayContext c) {}
    public DisplayContext getContext(DisplayContext.Type t) { return t == DisplayContext.Type.CAPITALIZATION ? DisplayContext.CAPITALIZATION_NONE : DisplayContext.STANDARD_NAMES; }
}
