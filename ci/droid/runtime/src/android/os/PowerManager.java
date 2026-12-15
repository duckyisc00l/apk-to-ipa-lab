package android.os;

import lab.droid.Droid;

public final class PowerManager {
    public static final int PARTIAL_WAKE_LOCK = 1, SCREEN_DIM_WAKE_LOCK = 6, SCREEN_BRIGHT_WAKE_LOCK = 10, FULL_WAKE_LOCK = 26, ACQUIRE_CAUSES_WAKEUP = 0x10000000, ON_AFTER_RELEASE = 0x20000000;
    public final class WakeLock {
        private final int mFlags; private boolean mHeld;
        WakeLock(int flags) { mFlags = flags; }
        public void acquire() { mHeld = true; if (mFlags != PARTIAL_WAKE_LOCK) Droid.be.keepAwake(true); }
        public void acquire(long timeout) { acquire(); }
        public void release() { mHeld = false; if (mFlags != PARTIAL_WAKE_LOCK) Droid.be.keepAwake(false); }
        public void release(int flags) { release(); }
        public boolean isHeld() { return mHeld; }
        public void setReferenceCounted(boolean r) {}
        public void setWorkSource(WorkSource ws) {}
    }
    public WakeLock newWakeLock(int flags, String tag) { return new WakeLock(flags); }
    public boolean isInteractive() { return true; }
    @Deprecated public boolean isScreenOn() { return true; }
    public boolean isPowerSaveMode() { return false; }
    public boolean isDeviceIdleMode() { return false; }
    public boolean isIgnoringBatteryOptimizations(String pkg) { return true; }
    public boolean isSustainedPerformanceModeSupported() { return false; }
    public int getCurrentThermalStatus() { return 0; }
    public static final int LOCATION_MODE_NO_CHANGE = 0, LOCATION_MODE_GPS_DISABLED_WHEN_SCREEN_OFF = 1, LOCATION_MODE_ALL_DISABLED_WHEN_SCREEN_OFF = 2, LOCATION_MODE_FOREGROUND_ONLY = 3, LOCATION_MODE_THROTTLE_REQUESTS_WHEN_SCREEN_OFF = 4;
    public int getLocationPowerSaveMode() { return LOCATION_MODE_NO_CHANGE; }
}
