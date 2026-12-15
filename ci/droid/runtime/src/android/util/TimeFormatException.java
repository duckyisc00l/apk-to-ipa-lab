package android.util;

/** thrown by Time.parse for a string that isn't a date in the expected format */
public class TimeFormatException extends RuntimeException {
    public TimeFormatException(String s) { super(s); }
}
