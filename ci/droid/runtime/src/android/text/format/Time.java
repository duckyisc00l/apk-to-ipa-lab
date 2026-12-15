package android.text.format;

import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

/** Android's old Time class (deprecated, still used): a wall-clock time in a time zone, on java.util.Calendar. */
@Deprecated
public class Time {
    public static final String TIMEZONE_UTC = "UTC";
    public static final int EPOCH_JULIAN_DAY = 2440588, MONDAY_BEFORE_JULIAN_EPOCH = EPOCH_JULIAN_DAY - 3;
    public static final int SECOND = 1, MINUTE = 2, HOUR = 3, MONTH_DAY = 4, MONTH = 5, YEAR = 6, WEEK_DAY = 7, YEAR_DAY = 8, WEEK_NUM = 9;
    public static final int SUNDAY = 0, MONDAY = 1, TUESDAY = 2, WEDNESDAY = 3, THURSDAY = 4, FRIDAY = 5, SATURDAY = 6;
    public boolean allDay;
    public int second, minute, hour, monthDay, month, year, weekDay, yearDay, isDst;
    public long gmtoff;
    public String timezone;

    public Time() { this(TimeZone.getDefault().getID()); }
    public Time(String timezone) { if (timezone == null) throw new NullPointerException("timezone is null!"); this.timezone = timezone; year = 1970; monthDay = 1; isDst = -1; }
    public Time(Time other) { set(other); }

    public static String getCurrentTimezone() { return TimeZone.getDefault().getID(); }
    private Calendar cal() { Calendar c = new GregorianCalendar(TimeZone.getTimeZone(timezone), Locale.US); c.clear(); return c; }
    private void from(Calendar c) {
        second = c.get(Calendar.SECOND); minute = c.get(Calendar.MINUTE); hour = c.get(Calendar.HOUR_OF_DAY);
        monthDay = c.get(Calendar.DAY_OF_MONTH); month = c.get(Calendar.MONTH); year = c.get(Calendar.YEAR);
        weekDay = c.get(Calendar.DAY_OF_WEEK) - 1; yearDay = c.get(Calendar.DAY_OF_YEAR) - 1;
        isDst = c.get(Calendar.DST_OFFSET) != 0 ? 1 : 0; gmtoff = (c.get(Calendar.ZONE_OFFSET) + c.get(Calendar.DST_OFFSET)) / 1000;
    }
    private Calendar to() { Calendar c = cal(); c.setLenient(true); c.set(year, month, monthDay, allDay ? 0 : hour, allDay ? 0 : minute, allDay ? 0 : second); return c; }

    public void set(long millis) { allDay = false; Calendar c = cal(); c.setTimeInMillis(millis); from(c); }
    public void set(int second, int minute, int hour, int monthDay, int month, int year) {
        allDay = false; this.second = second; this.minute = minute; this.hour = hour; this.monthDay = monthDay; this.month = month; this.year = year; weekDay = 0; yearDay = 0; isDst = -1; gmtoff = 0;
    }
    public void set(int monthDay, int month, int year) { allDay = true; second = 0; minute = 0; hour = 0; this.monthDay = monthDay; this.month = month; this.year = year; weekDay = 0; yearDay = 0; isDst = -1; gmtoff = 0; }
    public void set(Time that) {
        timezone = that.timezone; allDay = that.allDay; second = that.second; minute = that.minute; hour = that.hour; monthDay = that.monthDay;
        month = that.month; year = that.year; weekDay = that.weekDay; yearDay = that.yearDay; isDst = that.isDst; gmtoff = that.gmtoff;
    }
    public void setToNow() { set(System.currentTimeMillis()); }
    public long toMillis(boolean ignoreDst) { return to().getTimeInMillis(); }
    public long normalize(boolean ignoreDst) { Calendar c = to(); long ms = c.getTimeInMillis(); boolean ad = allDay; from(c); allDay = ad; return ms; }
    public void switchTimezone(String tz) { long ms = toMillis(true); timezone = tz; set(ms); }
    public void clear(String tz) { if (tz == null) throw new NullPointerException("timezone is null!"); timezone = tz; allDay = false; second = minute = hour = 0; monthDay = 0; month = 0; year = 0; weekDay = 0; yearDay = 0; gmtoff = 0; isDst = -1; }
    public int getActualMaximum(int field) {
        switch (field) {
            case SECOND: return 59; case MINUTE: return 59; case HOUR: return 23;
            case MONTH_DAY: { Calendar c = cal(); c.set(year, month, 1); return c.getActualMaximum(Calendar.DAY_OF_MONTH); }
            case MONTH: return 11; case YEAR: return 2037; case WEEK_DAY: return 6;
            case YEAR_DAY: { Calendar c = cal(); c.set(year, 0, 1); return c.getActualMaximum(Calendar.DAY_OF_YEAR) - 1; }
            case WEEK_NUM: throw new RuntimeException("WEEK_NUM not implemented");
            default: throw new RuntimeException("bad field=" + field);
        }
    }
    public int getWeekNumber() { Calendar c = to(); c.setFirstDayOfWeek(Calendar.MONDAY); c.setMinimalDaysInFirstWeek(4); return c.get(Calendar.WEEK_OF_YEAR); }
    public static int compare(Time a, Time b) {
        if (a == null) throw new NullPointerException("a == null"); if (b == null) throw new NullPointerException("b == null");
        return Long.compare(a.toMillis(false), b.toMillis(false));
    }
    public boolean before(Time that) { return compare(this, that) < 0; }
    public boolean after(Time that) { return compare(this, that) > 0; }
    public static boolean isEpoch(Time t) { return getJulianDay(t.toMillis(true), 0) == EPOCH_JULIAN_DAY; }
    /** the Julian day of a moment, with gmtoff (seconds east of UTC) added first, as Android does */
    public static int getJulianDay(long millis, long gmtoff) {
        long v = millis + gmtoff * 1000, day = v / 86400000L; if (v % 86400000L < 0) day--;   // floor (RoboVM has no Math.floorDiv)
        return (int) day + EPOCH_JULIAN_DAY;
    }
    public long setJulianDay(int julianDay) {
        long millis = (julianDay - EPOCH_JULIAN_DAY) * 86400000L; set(millis);
        int approximateDay = getJulianDay(millis, gmtoff); monthDay += julianDay - approximateDay;
        hour = 0; minute = 0; second = 0; return normalize(true);
    }
    public static int getWeeksSinceEpochFromJulianDay(int julianDay, int firstDayOfWeek) {
        int diff = THURSDAY - firstDayOfWeek; if (diff < 0) diff += 7;
        int refDay = EPOCH_JULIAN_DAY - diff; return (julianDay - refDay) / 7;
    }
    public static int getJulianMondayFromWeeksSinceEpoch(int week) { return MONDAY_BEFORE_JULIAN_EPOCH + week * 7; }
    public String format(String format) {
        // strftime-style patterns: the common ones apps use
        StringBuilder b = new StringBuilder(); Calendar c = to();
        for (int i = 0; i < format.length(); i++) {
            char ch = format.charAt(i);
            if (ch != '%' || i + 1 >= format.length()) { b.append(ch); continue; }
            char f = format.charAt(++i);
            switch (f) {
                case 'Y': b.append(year); break; case 'y': b.append(String.format(Locale.US, "%02d", year % 100)); break;
                case 'm': b.append(String.format(Locale.US, "%02d", month + 1)); break; case 'd': b.append(String.format(Locale.US, "%02d", monthDay)); break;
                case 'e': b.append(String.format(Locale.US, "%2d", monthDay)); break;
                case 'H': b.append(String.format(Locale.US, "%02d", hour)); break; case 'M': b.append(String.format(Locale.US, "%02d", minute)); break;
                case 'S': b.append(String.format(Locale.US, "%02d", second)); break;
                case 'I': b.append(String.format(Locale.US, "%02d", hour % 12 == 0 ? 12 : hour % 12)); break;
                case 'l': b.append(String.format(Locale.US, "%2d", hour % 12 == 0 ? 12 : hour % 12)); break;
                case 'p': b.append(DateUtils.getAMPMString(hour < 12 ? Calendar.AM : Calendar.PM)); break;
                case 'P': b.append(DateUtils.getAMPMString(hour < 12 ? Calendar.AM : Calendar.PM).toLowerCase(Locale.getDefault())); break;
                case 'A': b.append(DateUtils.getDayOfWeekString(weekDay + 1, DateUtils.LENGTH_LONG)); break;
                case 'a': b.append(DateUtils.getDayOfWeekString(weekDay + 1, DateUtils.LENGTH_MEDIUM)); break;
                case 'B': b.append(DateUtils.getMonthString(month, DateUtils.LENGTH_LONG)); break;
                case 'b': case 'h': b.append(DateUtils.getMonthString(month, DateUtils.LENGTH_MEDIUM)); break;
                case 'j': b.append(String.format(Locale.US, "%03d", yearDay + 1)); break;
                case 'Z': b.append(TimeZone.getTimeZone(timezone).getDisplayName(isDst > 0, TimeZone.SHORT, Locale.getDefault())); break;
                case 's': b.append(c.getTimeInMillis() / 1000); break;
                case '%': b.append('%'); break;
                default: b.append('%').append(f);
            }
        }
        return b.toString();
    }
    public String format2445() {
        String d = String.format(Locale.US, "%04d%02d%02d", year, month + 1, monthDay);
        if (allDay) return d;
        String t = String.format(Locale.US, "%sT%02d%02d%02d", d, hour, minute, second);
        return TIMEZONE_UTC.equals(timezone) ? t + "Z" : t;
    }
    public String format3339(boolean allDay) {
        if (allDay) return String.format(Locale.US, "%04d-%02d-%02d", year, month + 1, monthDay);
        if (TIMEZONE_UTC.equals(timezone)) return String.format(Locale.US, "%04d-%02d-%02dT%02d:%02d:%02d.000Z", year, month + 1, monthDay, hour, minute, second);
        long off = gmtoff / 60; String sign = off < 0 ? "-" : "+"; off = Math.abs(off);
        return String.format(Locale.US, "%04d-%02d-%02dT%02d:%02d:%02d.000%s%02d:%02d", year, month + 1, monthDay, hour, minute, second, sign, off / 60, off % 60);
    }
    public boolean parse(String s) {
        if (s == null) throw new NullPointerException("time string is null");
        try {
            int len = s.length(); year = Integer.parseInt(s.substring(0, 4)); month = Integer.parseInt(s.substring(4, 6)) - 1; monthDay = Integer.parseInt(s.substring(6, 8));
            if (len == 8) { allDay = true; hour = minute = second = 0; return false; }
            if (s.charAt(8) != 'T') throw new android.util.TimeFormatException("String is not in RFC 2445 format: " + s);
            allDay = false; hour = Integer.parseInt(s.substring(9, 11)); minute = Integer.parseInt(s.substring(11, 13)); second = Integer.parseInt(s.substring(13, 15));
            if (len > 15 && s.charAt(15) == 'Z') { timezone = TIMEZONE_UTC; return true; }
            return false;
        } catch (RuntimeException e) { if (e instanceof android.util.TimeFormatException) throw e; throw new android.util.TimeFormatException("String is not in RFC 2445 format: " + s); }
    }
    @Override public String toString() { return String.format(Locale.US, "%04d%02d%02dT%02d%02d%02d%s(%d,%d,%d,%d,%d)", year, month + 1, monthDay, hour, minute, second, timezone, weekDay, yearDay, gmtoff, isDst, toMillis(false) / 1000); }
}
