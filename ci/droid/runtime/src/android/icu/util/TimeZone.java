package android.icu.util;

/** ICU's time zone, backed by java.util.TimeZone. */
public class TimeZone implements java.io.Serializable, Cloneable {
    public static final int SHORT = 0, LONG = 1, SHORT_GENERIC = 2, LONG_GENERIC = 3, SHORT_GMT = 4, LONG_GMT = 5, SHORT_COMMONLY_USED = 6, GENERIC_LOCATION = 7;
    public static final TimeZone UNKNOWN_ZONE = new TimeZone(java.util.TimeZone.getTimeZone("Etc/Unknown")), GMT_ZONE = new TimeZone(java.util.TimeZone.getTimeZone("GMT"));
    public final java.util.TimeZone j;
    public TimeZone(java.util.TimeZone j) { this.j = j; }
    public static TimeZone getDefault() { return new TimeZone(java.util.TimeZone.getDefault()); }
    public static TimeZone getTimeZone(String id) { return new TimeZone(java.util.TimeZone.getTimeZone(id)); }
    public static String[] getAvailableIDs() { return java.util.TimeZone.getAvailableIDs(); }
    public static String getCanonicalID(String id) { return id; }
    public String getID() { return j.getID(); }
    public String getDisplayName() { return j.getDisplayName(); }
    public String getDisplayName(java.util.Locale l) { return j.getDisplayName(l); }
    public String getDisplayName(boolean daylight, int style, java.util.Locale l) { return j.getDisplayName(daylight, style == SHORT || style == SHORT_GENERIC || style == SHORT_GMT || style == SHORT_COMMONLY_USED ? java.util.TimeZone.SHORT : java.util.TimeZone.LONG, l); }
    public int getRawOffset() { return j.getRawOffset(); }
    public int getOffset(long date) { return j.getOffset(date); }
    public int getDSTSavings() { return j.getDSTSavings(); }
    public boolean inDaylightTime(java.util.Date d) { return j.inDaylightTime(d); }
    public boolean useDaylightTime() { return j.useDaylightTime(); }
    public boolean observesDaylightTime() { return j.useDaylightTime(); }
    @Override public Object clone() { return new TimeZone((java.util.TimeZone) j.clone()); }
    @Override public boolean equals(Object o) { return o instanceof TimeZone && ((TimeZone) o).j.equals(j); }
    @Override public int hashCode() { return j.hashCode(); }
}
