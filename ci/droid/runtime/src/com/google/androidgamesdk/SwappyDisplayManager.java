package com.google.androidgamesdk;

import android.app.Activity;

/**
 * Swappy's display helper (Android Frame Pacing, used by Unity 2019 and later). On Android, Swappy loads this class
 * from a dex file inside its own library; here it is part of the runtime. It tells Swappy the screen's one refresh
 * rate. Swappy looks up every one of these names when it starts and gives up on all of them if one is missing: newer
 * versions speak of refresh periods and display modes, older ones (Unity 2020.3) of refresh rates.
 */
public class SwappyDisplayManager {
    private final long mCookie;
    private volatile boolean mDone;

    public SwappyDisplayManager(long cookie, Activity activity) {
        mCookie = cookie;
        float hz = 60f;
        try { hz = activity.getWindowManager().getDefaultDisplay().getRefreshRate(); } catch (Throwable t) { /* 60 */ }
        final long period = (long) (1e9 / Math.max(1f, hz));
        // told a moment later, from another thread, as Android's display listener would (Swappy may hold a lock now)
        Thread t = new Thread("SwappyDisplayManager") {
            @Override public void run() {
                try { Thread.sleep(50); } catch (InterruptedException e) { return; }
                if (mDone) return;
                long[] p = { period }; int[] m = { 1 };
                try { nSetSupportedRefreshPeriods(mCookie, p, m); } catch (Throwable e) { /* an older Swappy */ }
                try { nSetSupportedRefreshRates(mCookie, p, m); } catch (Throwable e) { /* a newer Swappy */ }
                try { nOnRefreshPeriodChanged(mCookie, period, 0, 0); } catch (Throwable e) { /* an older Swappy */ }
                try { nOnRefreshRateChanged(mCookie, period, 0, 0); } catch (Throwable e) { /* a newer Swappy */ }
            }
        };
        t.setDaemon(true); t.start();
    }
    public void setPreferredDisplayModeId(int modeId) {}
    public void setPreferredRefreshRate(int modeId) {}
    public void terminate() { mDone = true; }

    private native void nOnRefreshPeriodChanged(long cookie, long refreshPeriod, long appOffset, long sfOffset);
    private native void nSetSupportedRefreshPeriods(long cookie, long[] refreshPeriods, int[] modeIds);
    private native void nOnRefreshRateChanged(long cookie, long refreshPeriod, long appOffset, long sfOffset);
    private native void nSetSupportedRefreshRates(long cookie, long[] refreshPeriods, int[] modeIds);
}
