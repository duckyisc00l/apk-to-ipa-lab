package android.app;

import android.content.Intent;
import android.os.IBinder;

/** Runs onHandleIntent on a background thread, one intent at a time. */
public abstract class IntentService extends Service {
    private final String mName;
    private final java.util.concurrent.ExecutorService mExec = java.util.concurrent.Executors.newSingleThreadExecutor();
    public IntentService(String name) { mName = name; }
    public void setIntentRedelivery(boolean e) {}
    @Override public int onStartCommand(final Intent intent, int flags, int startId) {
        mExec.execute(new Runnable() { public void run() {
            try { onHandleIntent(intent); } catch (Throwable t) { lab.droid.Droid.report("IntentService " + mName, t); }
        }});
        return START_NOT_STICKY;
    }
    @Override public IBinder onBind(Intent intent) { return null; }
    protected abstract void onHandleIntent(Intent intent);
}
