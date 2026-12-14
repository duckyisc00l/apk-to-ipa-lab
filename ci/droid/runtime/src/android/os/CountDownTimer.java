package android.os;

public abstract class CountDownTimer {
    private final long mMillisInFuture, mInterval;
    private long mStopTime;
    private boolean mCancelled;
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private final Runnable mTick = new Runnable() {
        public void run() {
            synchronized (CountDownTimer.this) {
                if (mCancelled) return;
                long left = mStopTime - SystemClock.elapsedRealtime();
                if (left <= 0) { onFinish(); return; }
                long start = SystemClock.elapsedRealtime();
                onTick(left);
                long used = SystemClock.elapsedRealtime() - start;
                long delay;
                if (left < mInterval) { delay = left - used; if (delay < 0) delay = 0; }
                else { delay = mInterval - used; while (delay < 0) delay += mInterval; }
                if (!mCancelled) mHandler.postDelayed(this, delay);
            }
        }
    };
    public CountDownTimer(long millisInFuture, long countDownInterval) { mMillisInFuture = millisInFuture; mInterval = countDownInterval; }
    public final synchronized void cancel() { mCancelled = true; mHandler.removeCallbacks(mTick); }
    public final synchronized CountDownTimer start() {
        mCancelled = false;
        if (mMillisInFuture <= 0) { onFinish(); return this; }
        mStopTime = SystemClock.elapsedRealtime() + mMillisInFuture;
        mHandler.post(mTick);
        return this;
    }
    public abstract void onTick(long millisUntilFinished);
    public abstract void onFinish();
}
