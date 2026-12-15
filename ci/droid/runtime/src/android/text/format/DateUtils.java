package android.text.format;

import java.util.*;

public class DateUtils {
    public static final long SECOND_IN_MILLIS = 1000, MINUTE_IN_MILLIS = 60000, HOUR_IN_MILLIS = 3600000, DAY_IN_MILLIS = 86400000, WEEK_IN_MILLIS = 604800000, YEAR_IN_MILLIS = 31449600000L;
    public static final int FORMAT_SHOW_TIME = 1, FORMAT_SHOW_WEEKDAY = 2, FORMAT_SHOW_YEAR = 4, FORMAT_NO_YEAR = 8, FORMAT_SHOW_DATE = 16, FORMAT_NO_MONTH_DAY = 32,
            FORMAT_ABBREV_TIME = 0x4000, FORMAT_ABBREV_WEEKDAY = 0x8000, FORMAT_ABBREV_MONTH = 0x10000, FORMAT_NUMERIC_DATE = 0x20000, FORMAT_ABBREV_RELATIVE = 0x40000, FORMAT_ABBREV_ALL = 0x80000, FORMAT_24HOUR = 128, FORMAT_12HOUR = 64,
            FORMAT_NO_NOON = 0x200, FORMAT_NO_MIDNIGHT = 0x800, FORMAT_UTC = 0x2000, FORMAT_CAP_AMPM = 0x100, FORMAT_CAP_NOON = 0x400, FORMAT_CAP_MIDNIGHT = 0x1000;
    public static CharSequence getRelativeTimeSpanString(long time) { return getRelativeTimeSpanString(time, System.currentTimeMillis(), MINUTE_IN_MILLIS); }
    public static CharSequence getRelativeTimeSpanString(long time, long now, long minRes) { return getRelativeTimeSpanString(time, now, minRes, 0); }
    public static CharSequence getRelativeTimeSpanString(long time, long now, long minRes, int flags) {
        long d = Math.abs(now - time); boolean past = now >= time; String s;
        if (d < MINUTE_IN_MILLIS && minRes < MINUTE_IN_MILLIS) s = (d / 1000) + " seconds";
        else if (d < HOUR_IN_MILLIS) { if (d < MINUTE_IN_MILLIS) return "Just now"; s = (d / MINUTE_IN_MILLIS) + " minutes"; }
        else if (d < DAY_IN_MILLIS) s = (d / HOUR_IN_MILLIS) + " hours";
        else if (d < WEEK_IN_MILLIS) { long days = d / DAY_IN_MILLIS; if (days == 1) return past ? "Yesterday" : "Tomorrow"; s = days + " days"; }
        else return formatDateTime(null, time, FORMAT_SHOW_DATE);
        return past ? s + " ago" : "In " + s;
    }
    public static CharSequence getRelativeTimeSpanString(android.content.Context c, long millis) { return getRelativeTimeSpanString(millis); }
    public static CharSequence getRelativeTimeSpanString(android.content.Context c, long millis, boolean withPreposition) { return getRelativeTimeSpanString(millis); }
    public static String formatDateTime(android.content.Context c, long millis, int flags) { return format(millis, flags, (flags & FORMAT_UTC) != 0 ? TimeZone.getTimeZone("UTC") : TimeZone.getDefault()); }
    private static String pattern(int flags, boolean date, boolean time) {
        StringBuilder p = new StringBuilder();
        boolean abbrevMonth = (flags & (FORMAT_ABBREV_MONTH | FORMAT_ABBREV_ALL)) != 0;
        if ((flags & FORMAT_SHOW_WEEKDAY) != 0) p.append((flags & (FORMAT_ABBREV_WEEKDAY | FORMAT_ABBREV_ALL)) != 0 ? "EEE" : "EEEE").append(date || time ? ", " : "");
        if (date) {
            boolean year = (flags & FORMAT_NO_YEAR) == 0;
            if ((flags & FORMAT_NUMERIC_DATE) != 0) p.append((flags & FORMAT_NO_MONTH_DAY) != 0 ? "M" : "M/d").append(year ? "/yyyy" : "");
            else if ((flags & FORMAT_NO_MONTH_DAY) != 0) p.append(abbrevMonth ? "MMM" : "MMMM").append(year ? " yyyy" : "");
            else p.append(abbrevMonth ? "MMM d" : "MMMM d").append(year ? ", yyyy" : "");
        }
        if (time) p.append(date ? ", " : "").append((flags & FORMAT_24HOUR) != 0 ? "HH:mm" : "h:mm a");
        return p.toString();
    }
    private static String format(long millis, int flags, TimeZone tz) {
        boolean time = (flags & FORMAT_SHOW_TIME) != 0, date = (flags & FORMAT_SHOW_DATE) != 0 || !time && (flags & FORMAT_SHOW_WEEKDAY) == 0;
        java.text.SimpleDateFormat f = new java.text.SimpleDateFormat(pattern(flags, date, time)); f.setTimeZone(tz);
        return f.format(new Date(millis));
    }
    // as Android: an all-day range ends the moment before its end; one day, or one month without days, reads as a single date
    public static String formatDateRange(android.content.Context c, long start, long end, int flags) {
        return formatDateRange(c, new java.util.Formatter(new StringBuilder(50), Locale.getDefault()), start, end, flags).toString();
    }
    public static java.util.Formatter formatDateRange(android.content.Context c, java.util.Formatter f, long start, long end, int flags) { return formatDateRange(c, f, start, end, flags, null); }
    public static java.util.Formatter formatDateRange(android.content.Context c, java.util.Formatter f, long start, long end, int flags, String timeZone) {
        TimeZone tz = (flags & FORMAT_UTC) != 0 ? TimeZone.getTimeZone("UTC") : timeZone != null ? TimeZone.getTimeZone(timeZone) : TimeZone.getDefault();
        boolean time = (flags & FORMAT_SHOW_TIME) != 0;
        if (!time && end > start) end -= 1;
        Calendar a = Calendar.getInstance(tz), b = Calendar.getInstance(tz); a.setTimeInMillis(start); b.setTimeInMillis(end);
        boolean sameDay = a.get(Calendar.YEAR) == b.get(Calendar.YEAR) && a.get(Calendar.DAY_OF_YEAR) == b.get(Calendar.DAY_OF_YEAR);
        boolean sameMonth = a.get(Calendar.YEAR) == b.get(Calendar.YEAR) && a.get(Calendar.MONTH) == b.get(Calendar.MONTH);
        String out;
        if (start == end || sameDay && !time || sameMonth && (flags & FORMAT_NO_MONTH_DAY) != 0) out = format(start, flags, tz);
        else if (sameDay) out = format(start, flags, tz) + " – " + format(end, flags & ~(FORMAT_SHOW_DATE | FORMAT_SHOW_WEEKDAY | FORMAT_SHOW_YEAR), tz);
        else out = format(start, flags, tz) + " – " + format(end, flags, tz);
        try { f.out().append(out); } catch (java.io.IOException e) { throw new RuntimeException(e); }
        return f;
    }
    public static String formatElapsedTime(long seconds) { long h = seconds / 3600, m = (seconds % 3600) / 60, s = seconds % 60; return h > 0 ? String.format("%d:%02d:%02d", h, m, s) : String.format("%02d:%02d", m, s); }
    public static String formatElapsedTime(StringBuilder b, long seconds) { return formatElapsedTime(seconds); }
    public static boolean isToday(long when) { Calendar a = Calendar.getInstance(), b = Calendar.getInstance(); b.setTimeInMillis(when); return a.get(Calendar.YEAR) == b.get(Calendar.YEAR) && a.get(Calendar.DAY_OF_YEAR) == b.get(Calendar.DAY_OF_YEAR); }
    public static final int LENGTH_LONG = 10, LENGTH_MEDIUM = 20, LENGTH_SHORT = 30, LENGTH_SHORTER = 40, LENGTH_SHORTEST = 50;
    /** a weekday's name (Calendar.SUNDAY .. SATURDAY) in the user's language, at Android's lengths */
    public static String getDayOfWeekString(int dayOfWeek, int abbrev) {
        java.text.DateFormatSymbols d = java.text.DateFormatSymbols.getInstance(Locale.getDefault());
        String[] n = abbrev == LENGTH_LONG ? d.getWeekdays() : d.getShortWeekdays();
        String s = dayOfWeek >= 1 && dayOfWeek < n.length ? n[dayOfWeek] : "";
        if (abbrev == LENGTH_SHORTEST && s.length() > 1) return s.substring(0, 1);
        if (abbrev == LENGTH_SHORTER && s.length() > 2) return s.substring(0, 2);
        return s;
    }
    public static String getMonthString(int month, int abbrev) {
        java.text.DateFormatSymbols d = java.text.DateFormatSymbols.getInstance(Locale.getDefault());
        String[] n = abbrev == LENGTH_LONG ? d.getMonths() : d.getShortMonths();
        String s = month >= 0 && month < n.length ? n[month] : "";
        return abbrev == LENGTH_SHORTEST && s.length() > 1 ? s.substring(0, 1) : s;
    }
    /** "AM" or "PM" (Calendar.AM / PM) in the user's language */
    public static String getAMPMString(int ampm) { String[] a = java.text.DateFormatSymbols.getInstance(Locale.getDefault()).getAmPmStrings(); return a[ampm == java.util.Calendar.PM ? 1 : 0]; }
}
