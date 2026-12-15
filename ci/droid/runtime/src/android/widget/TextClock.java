package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/** A TextView that shows the current time and updates itself every second while it is on screen. */
public class TextClock extends TextView {
    public static final CharSequence DEFAULT_FORMAT_12_HOUR = "h:mm a", DEFAULT_FORMAT_24_HOUR = "H:mm";
    private CharSequence m12 = DEFAULT_FORMAT_12_HOUR, m24 = DEFAULT_FORMAT_24_HOUR;
    private String mTimeZone;
    private boolean mAttached;
    private final Runnable mTick = new Runnable() {
        public void run() { refreshTime(); if (mAttached) postDelayed(this, 1000 - System.currentTimeMillis() % 1000); }
    };
    public TextClock(Context c) { this(c, null); }
    public TextClock(Context c, AttributeSet a) { this(c, a, 0); }
    public TextClock(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public TextClock(Context c, AttributeSet a, int s, int r) {
        super(c, a, s, r);
        if (a != null) {
            String f12 = a.getAttributeValue("http://schemas.android.com/apk/res/android", "format12Hour");
            String f24 = a.getAttributeValue("http://schemas.android.com/apk/res/android", "format24Hour");
            String tz = a.getAttributeValue("http://schemas.android.com/apk/res/android", "timeZone");
            if (f12 != null && !f12.startsWith("@")) m12 = f12;
            if (f24 != null && !f24.startsWith("@")) m24 = f24;
            if (tz != null) mTimeZone = tz;
        }
        // as on Android, the time is shown once the clock is on screen, not while it is built: subclasses that
        // reformat it in setText (Fossify Clock's am/pm sizing) have not set their own fields yet
    }
    public CharSequence getFormat12Hour() { return m12; }
    public void setFormat12Hour(CharSequence f) { m12 = f; refreshTime(); }
    public CharSequence getFormat24Hour() { return m24; }
    public void setFormat24Hour(CharSequence f) { m24 = f; refreshTime(); }
    public boolean is24HourModeEnabled() { return android.text.format.DateFormat.is24HourFormat(getContext()); }
    public String getTimeZone() { return mTimeZone; }
    public void setTimeZone(String tz) { mTimeZone = tz; refreshTime(); }
    public void refreshTime() {
        if (!mAttached) return;   // Android shows the time only while the clock is attached
        CharSequence f = is24HourModeEnabled() ? (m24 != null ? m24 : m12) : (m12 != null ? m12 : m24);
        if (f == null) f = DEFAULT_FORMAT_24_HOUR;
        try {
            SimpleDateFormat d = new SimpleDateFormat(f.toString(), Locale.getDefault());
            if (mTimeZone != null) d.setTimeZone(TimeZone.getTimeZone(mTimeZone));
            setText(d.format(new Date()));
        } catch (IllegalArgumentException e) { setText(f); }
    }
    @Override protected void onAttachedToWindow() { super.onAttachedToWindow(); mAttached = true; refreshTime(); removeCallbacks(mTick); post(mTick); }
    @Override protected void onDetachedFromWindow() { super.onDetachedFromWindow(); mAttached = false; removeCallbacks(mTick); }
}
