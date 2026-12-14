package android.app.job;

import android.app.Service;
import android.os.IBinder;

/** What a Service uses to take jobs when it is not a JobService (androidx's JobIntentService does this on Android 8+).
 *  Here jobs reach JobService subclasses directly, so the engine has no binder of its own. */
public abstract class JobServiceEngine {
    private final Service service;
    public JobServiceEngine(Service service) { if (service == null) throw new NullPointerException(); this.service = service; }
    public final IBinder getBinder() { return null; }
    public abstract boolean onStartJob(JobParameters params);
    public abstract boolean onStopJob(JobParameters params);
    public void onNetworkChanged(JobParameters params) {}
    public void jobFinished(JobParameters params, boolean needsReschedule) { JobScheduler.lab$finished(params, needsReschedule); }
}
