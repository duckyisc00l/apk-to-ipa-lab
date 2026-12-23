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
    // ---- how hot the phone is: games turn their quality down by it ----
    public static final int THERMAL_STATUS_NONE = 0, THERMAL_STATUS_LIGHT = 1, THERMAL_STATUS_MODERATE = 2, THERMAL_STATUS_SEVERE = 3, THERMAL_STATUS_CRITICAL = 4, THERMAL_STATUS_EMERGENCY = 5, THERMAL_STATUS_SHUTDOWN = 6;
    public interface OnThermalStatusChangedListener { void onThermalStatusChanged(int status); }
    private static volatile int sThermal;
    private static final java.util.Map<OnThermalStatusChangedListener, java.util.concurrent.Executor> sHeat = new java.util.LinkedHashMap<OnThermalStatusChangedListener, java.util.concurrent.Executor>();
    /** from the platform part: iPhone's own four levels in Android's numbers (nominal 0, fair 1, serious 3, critical 4) */
    public static void lab$thermal(int status) {
        if (status == sThermal) return;
        sThermal = status; java.util.Map<OnThermalStatusChangedListener, java.util.concurrent.Executor> l;
        synchronized (sHeat) { l = new java.util.LinkedHashMap<OnThermalStatusChangedListener, java.util.concurrent.Executor>(sHeat); }
        for (java.util.Map.Entry<OnThermalStatusChangedListener, java.util.concurrent.Executor> e : l.entrySet()) tell(e.getKey(), e.getValue());
    }
    private static void tell(final OnThermalStatusChangedListener l, java.util.concurrent.Executor x) {
        Runnable r = new Runnable() { public void run() { l.onThermalStatusChanged(sThermal); } };
        if (x != null) x.execute(r); else Droid.be.post(r, 0);
    }
    public int getCurrentThermalStatus() { return sThermal; }
    public void addThermalStatusListener(OnThermalStatusChangedListener l) { addThermalStatusListener(null, l); }
    /** as on Android, a new listener hears the present level straight away */
    public void addThermalStatusListener(java.util.concurrent.Executor x, OnThermalStatusChangedListener l) { if (l == null) return; synchronized (sHeat) { sHeat.put(l, x); } tell(l, x); }
    public void removeThermalStatusListener(OnThermalStatusChangedListener l) { synchronized (sHeat) { sHeat.remove(l); } }
    /** 1.0 is where Android starts to slow the phone down (severe) */
    public float getThermalHeadroom(int forecastSeconds) { return sThermal == 0 ? 0.6f : sThermal == 1 ? 0.8f : sThermal == 2 ? 0.92f : sThermal == 3 ? 1.0f : 1.1f; }
    public static final int LOCATION_MODE_NO_CHANGE = 0, LOCATION_MODE_GPS_DISABLED_WHEN_SCREEN_OFF = 1, LOCATION_MODE_ALL_DISABLED_WHEN_SCREEN_OFF = 2, LOCATION_MODE_FOREGROUND_ONLY = 3, LOCATION_MODE_THROTTLE_REQUESTS_WHEN_SCREEN_OFF = 4;
    public int getLocationPowerSaveMode() { return LOCATION_MODE_NO_CHANGE; }
}
