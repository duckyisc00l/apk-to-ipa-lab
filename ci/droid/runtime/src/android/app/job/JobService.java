package android.app.job;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

public abstract class JobService extends Service {
    public static final String PERMISSION_BIND = "android.permission.BIND_JOB_SERVICE";
    public final IBinder onBind(Intent i) { return null; }
    public abstract boolean onStartJob(JobParameters params);
    public abstract boolean onStopJob(JobParameters params);
    public void onNetworkChanged(JobParameters params) {}
    /** the job is done; reschedule asks for a retry after its backoff */
    public final void jobFinished(JobParameters params, boolean wantsReschedule) { JobScheduler.lab$finished(params, wantsReschedule); }
    public final void setNotification(JobParameters p, int id, android.app.Notification n, int policy) {}
    public final void updateEstimatedNetworkBytes(JobParameters p, long d, long u) {}
    public final void updateTransferredNetworkBytes(JobParameters p, long d, long u) {}
}
