package android.app;

import lab.droid.Droid;

/** Alarms fire while the app is open (iPhone apps can't wake themselves); a notification alarm also shows as a local notification. */
public class AlarmManager {
    public static final int RTC_WAKEUP = 0, RTC = 1, ELAPSED_REALTIME_WAKEUP = 2, ELAPSED_REALTIME = 3;
    public static final long INTERVAL_FIFTEEN_MINUTES = 900000, INTERVAL_HALF_HOUR = 1800000, INTERVAL_HOUR = 3600000, INTERVAL_HALF_DAY = 43200000, INTERVAL_DAY = 86400000;
    public interface OnAlarmListener { void onAlarm(); }
    public static class AlarmClockInfo implements android.os.Parcelable { private final long mTime; public AlarmClockInfo(long t, PendingIntent p) { mTime = t; } public long getTriggerTime() { return mTime; } public int describeContents() { return 0; } public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); } }
    private static long delay(int type, long at) { return Math.max(0, type == RTC || type == RTC_WAKEUP ? at - System.currentTimeMillis() : at - android.os.SystemClock.elapsedRealtime()); }
    private final java.util.Map<PendingIntent, Runnable> mPending = new java.util.HashMap<PendingIntent, Runnable>();
    public void set(int type, long at, final PendingIntent op) {
        Runnable r = new Runnable() { public void run() { if (mPending.remove(op) == this) try { op.send(); } catch (Exception e) { Droid.report("alarm", e); } } };
        mPending.put(op, r);
        Droid.be.post(r, delay(type, at));
    }
    public void setExact(int type, long at, PendingIntent op) { set(type, at, op); }
    public void setExactAndAllowWhileIdle(int type, long at, PendingIntent op) { set(type, at, op); }
    public void setAndAllowWhileIdle(int type, long at, PendingIntent op) { set(type, at, op); }
    public void setWindow(int type, long start, long len, PendingIntent op) { set(type, start, op); }
    public void setRepeating(int type, long at, long interval, PendingIntent op) { set(type, at, op); }
    public void setInexactRepeating(int type, long at, long interval, PendingIntent op) { set(type, at, op); }
    public void setAlarmClock(AlarmClockInfo info, PendingIntent op) { set(RTC, info.getTriggerTime(), op); }
    public void set(int type, long at, String tag, final OnAlarmListener l, android.os.Handler h) { Droid.be.post(new Runnable() { public void run() { l.onAlarm(); } }, delay(type, at)); }
    public void setExact(int type, long at, String tag, OnAlarmListener l, android.os.Handler h) { set(type, at, tag, l, h); }
    public void cancel(PendingIntent op) { mPending.remove(op); }
    public void cancel(OnAlarmListener l) {}
    public boolean canScheduleExactAlarms() { return true; }
    public AlarmClockInfo getNextAlarmClock() { return null; }
    public void setTimeZone(String tz) {}
}
