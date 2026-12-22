package android.icu.util;

import java.util.Date;
import java.util.Locale;

/** ICU's calendar, backed by java.util.Calendar (Gregorian; the field numbers are the same). */
public class Calendar implements java.io.Serializable, Cloneable, Comparable<Calendar> {
    public static final int ERA = 0, YEAR = 1, MONTH = 2, WEEK_OF_YEAR = 3, WEEK_OF_MONTH = 4, DATE = 5, DAY_OF_MONTH = 5, DAY_OF_YEAR = 6, DAY_OF_WEEK = 7,
        DAY_OF_WEEK_IN_MONTH = 8, AM_PM = 9, HOUR = 10, HOUR_OF_DAY = 11, MINUTE = 12, SECOND = 13, MILLISECOND = 14, ZONE_OFFSET = 15, DST_OFFSET = 16;
    public static final int SUNDAY = 1, MONDAY = 2, TUESDAY = 3, WEDNESDAY = 4, THURSDAY = 5, FRIDAY = 6, SATURDAY = 7;
    public static final int JANUARY = 0, FEBRUARY = 1, MARCH = 2, APRIL = 3, MAY = 4, JUNE = 5, JULY = 6, AUGUST = 7, SEPTEMBER = 8, OCTOBER = 9, NOVEMBER = 10, DECEMBER = 11, AM = 0, PM = 1;
    final java.util.Calendar j;
    Calendar(java.util.Calendar j) { this.j = j; }
    public static Calendar getInstance() { return new Calendar(java.util.Calendar.getInstance()); }
    public static Calendar getInstance(Locale l) { return new Calendar(java.util.Calendar.getInstance(l)); }
    public static Calendar getInstance(TimeZone z) { return new Calendar(java.util.Calendar.getInstance(z.j)); }
    public static Calendar getInstance(TimeZone z, Locale l) { return new Calendar(java.util.Calendar.getInstance(z.j, l)); }
    public static Calendar getInstance(ULocale l) { return getInstance(l.toLocale()); }
    public static Calendar getInstance(TimeZone z, ULocale l) { return getInstance(z, l.toLocale()); }   // Simple Time Tracker, Dec 22
    /** the java.util.Calendar behind it (for android.icu.text.DateFormat.setCalendar) */
    public java.util.Calendar lab$java() { return j; }
    public final Date getTime() { return j.getTime(); }
    public final void setTime(Date d) { j.setTime(d); }
    public long getTimeInMillis() { return j.getTimeInMillis(); }
    public void setTimeInMillis(long t) { j.setTimeInMillis(t); }
    public final int get(int f) { return j.get(f); }
    public final void set(int f, int v) { j.set(f, v); }
    public final void set(int y, int m, int d) { j.set(y, m, d); }
    public final void set(int y, int m, int d, int h, int mi) { j.set(y, m, d, h, mi); }
    public final void set(int y, int m, int d, int h, int mi, int s) { j.set(y, m, d, h, mi, s); }
    public void add(int f, int v) { j.add(f, v); }
    public void roll(int f, int v) { j.roll(f, v); }
    public final void clear() { j.clear(); }
    public int getActualMaximum(int f) { return j.getActualMaximum(f); }
    public int getActualMinimum(int f) { return j.getActualMinimum(f); }
    public int getFirstDayOfWeek() { return j.getFirstDayOfWeek(); }
    public void setFirstDayOfWeek(int d) { j.setFirstDayOfWeek(d); }
    public int getMinimalDaysInFirstWeek() { return j.getMinimalDaysInFirstWeek(); }
    public TimeZone getTimeZone() { return new TimeZone(j.getTimeZone()); }
    public void setTimeZone(TimeZone z) { j.setTimeZone(z.j); }
    public String getType() { return "gregorian"; }
    public boolean before(Object o) { return o instanceof Calendar && j.before(((Calendar) o).j); }
    public boolean after(Object o) { return o instanceof Calendar && j.after(((Calendar) o).j); }
    public int compareTo(Calendar o) { return j.compareTo(o.j); }
    @Override public Object clone() { return new Calendar((java.util.Calendar) j.clone()); }
    @Override public boolean equals(Object o) { return o instanceof Calendar && ((Calendar) o).j.equals(j); }
    @Override public int hashCode() { return j.hashCode(); }
}
