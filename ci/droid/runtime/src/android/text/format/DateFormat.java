package android.text.format;

import java.util.*;

public class DateFormat {
    public static boolean is24HourFormat(android.content.Context c) { return true; }
    public static java.text.DateFormat getDateFormat(android.content.Context c) { return java.text.DateFormat.getDateInstance(java.text.DateFormat.SHORT); }
    public static java.text.DateFormat getLongDateFormat(android.content.Context c) { return java.text.DateFormat.getDateInstance(java.text.DateFormat.LONG); }
    public static java.text.DateFormat getMediumDateFormat(android.content.Context c) { return java.text.DateFormat.getDateInstance(java.text.DateFormat.MEDIUM); }
    public static java.text.DateFormat getTimeFormat(android.content.Context c) { return java.text.DateFormat.getTimeInstance(java.text.DateFormat.SHORT); }
    public static String getBestDateTimePattern(Locale l, String skeleton) { return skeleton; }
    public static CharSequence format(CharSequence fmt, long millis) { return format(fmt, new Date(millis)); }
    public static CharSequence format(CharSequence fmt, Date d) { return new java.text.SimpleDateFormat(convert(fmt.toString())).format(d); }
    public static CharSequence format(CharSequence fmt, Calendar c) { return format(fmt, c.getTime()); }
    static String convert(String f) { return f.replace("kk", "HH").replace("aa", "a"); }
}
