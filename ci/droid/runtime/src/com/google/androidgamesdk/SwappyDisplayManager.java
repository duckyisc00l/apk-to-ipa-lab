package com.google.androidgamesdk;

import android.app.Activity;

/**
 * Swappy's display helper (Android Frame Pacing, used by Unity 2022+). On Android, Swappy loads this class from a dex
 * file inside its own library; here it is part of the runtime. It tells Swappy the screen's one refresh rate.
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
                try { nOnSetSupportedRefreshPeriods(mCookie, new long[] { period }, new int[] { 1 }); } catch (Throwable e) { /* not registered */ }
                try { nOnRefreshPeriodChanged(mCookie, period, 0, 0); } catch (Throwable e) { /* not registered */ }
            }
        };
        t.setDaemon(true); t.start();
    }
    public void setPreferredDisplayModeId(int modeId) {}
    public void terminate() { mDone = true; }

    private native void nOnRefreshPeriodChanged(long cookie, long refreshPeriod, long appOffset, long sfOffset);
    private native void nOnSetSupportedRefreshPeriods(long cookie, long[] refreshPeriods, int[] modeIds);
}
