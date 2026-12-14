package android.text.format;

import java.util.*;

public class DateUtils {
    public static final long SECOND_IN_MILLIS = 1000, MINUTE_IN_MILLIS = 60000, HOUR_IN_MILLIS = 3600000, DAY_IN_MILLIS = 86400000, WEEK_IN_MILLIS = 604800000, YEAR_IN_MILLIS = 31449600000L;
    public static final int FORMAT_SHOW_TIME = 1, FORMAT_SHOW_WEEKDAY = 2, FORMAT_SHOW_YEAR = 4, FORMAT_NO_YEAR = 8, FORMAT_SHOW_DATE = 16, FORMAT_NO_MONTH_DAY = 32,
            FORMAT_ABBREV_TIME = 0x4000, FORMAT_ABBREV_WEEKDAY = 0x8000, FORMAT_ABBREV_MONTH = 0x10000, FORMAT_NUMERIC_DATE = 0x20000, FORMAT_ABBREV_RELATIVE = 0x40000, FORMAT_ABBREV_ALL = 0x80000, FORMAT_24HOUR = 128, FORMAT_12HOUR = 64;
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
    public static String formatDateTime(android.content.Context c, long millis, int flags) {
        StringBuilder p = new StringBuilder();
        if ((flags & FORMAT_SHOW_WEEKDAY) != 0) p.append((flags & FORMAT_ABBREV_WEEKDAY) != 0 || (flags & FORMAT_ABBREV_ALL) != 0 ? "EEE, " : "EEEE, ");
        if ((flags & FORMAT_SHOW_DATE) != 0 || (flags & FORMAT_SHOW_TIME) == 0) p.append((flags & FORMAT_NUMERIC_DATE) != 0 ? "M/d" : (flags & (FORMAT_ABBREV_MONTH | FORMAT_ABBREV_ALL)) != 0 ? "MMM d" : "MMMM d").append((flags & FORMAT_NO_YEAR) != 0 ? "" : (flags & FORMAT_NUMERIC_DATE) != 0 ? "/yyyy" : ", yyyy");
        if ((flags & FORMAT_SHOW_TIME) != 0) p.append(p.length() > 0 ? ", " : "").append((flags & FORMAT_24HOUR) != 0 ? "HH:mm" : "h:mm a");
        return new java.text.SimpleDateFormat(p.toString()).format(new Date(millis));
    }
    public static String formatElapsedTime(long seconds) { long h = seconds / 3600, m = (seconds % 3600) / 60, s = seconds % 60; return h > 0 ? String.format("%d:%02d:%02d", h, m, s) : String.format("%02d:%02d", m, s); }
    public static String formatElapsedTime(StringBuilder b, long seconds) { return formatElapsedTime(seconds); }
    public static boolean isToday(long when) { Calendar a = Calendar.getInstance(), b = Calendar.getInstance(); b.setTimeInMillis(when); return a.get(Calendar.YEAR) == b.get(Calendar.YEAR) && a.get(Calendar.DAY_OF_YEAR) == b.get(Calendar.DAY_OF_YEAR); }
    public static String formatDateRange(android.content.Context c, long start, long end, int flags) { return formatDateTime(c, start, flags) + " – " + formatDateTime(c, end, flags); }
}
