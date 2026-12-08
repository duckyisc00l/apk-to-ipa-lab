package android.app.job;

import java.util.*;
import lab.droid.Droid;

/**
 * Background jobs, run inside the app while it is open (iPhone lets apps run code in the background only in narrow
 * cases): each job starts after its minimum delay, on the main thread like Android, and periodic ones repeat.
 * Jobs a closed app had pending run at its next launch if the app schedules them again (WorkManager does).
 * A job that waits for content to change (addTriggerContentUri, as gallery apps watch MediaStore) stays pending until
 * {@link #lab$contentChanged} reports a change under one of its URIs; it doesn't run on its own.
 */
public abstract class JobScheduler {
    public static final int RESULT_FAILURE = 0, RESULT_SUCCESS = 1;
    public abstract int schedule(JobInfo job);
    public abstract int enqueue(JobInfo job, JobWorkItem work);
    public abstract void cancel(int jobId);
    public abstract void cancelAll();
    public abstract List<JobInfo> getAllPendingJobs();
    public abstract JobInfo getPendingJob(int jobId);
    public JobScheduler forNamespace(String ns) { return this; }
    public void cancelInAllNamespaces() { cancelAll(); }

    private static final Map<Integer, JobInfo> sPending = new LinkedHashMap<Integer, JobInfo>();
    private static final Map<Integer, Integer> sGeneration = new HashMap<Integer, Integer>();

    public static JobScheduler lab$get() { return INSTANCE; }
    private static final JobScheduler INSTANCE = new JobScheduler() {
        public int schedule(JobInfo job) { plan(job, job.minLatency, 0); return RESULT_SUCCESS; }
        public int enqueue(JobInfo job, JobWorkItem work) { return schedule(job); }
        public void cancel(int id) { synchronized (sPending) { sPending.remove(id); bump(id); } }
        public void cancelAll() { synchronized (sPending) { for (Integer id : new ArrayList<Integer>(sPending.keySet())) bump(id); sPending.clear(); } }
        public List<JobInfo> getAllPendingJobs() { synchronized (sPending) { return new ArrayList<JobInfo>(sPending.values()); } }
        public JobInfo getPendingJob(int id) { synchronized (sPending) { return sPending.get(id); } }
    };
    private static int bump(int id) { Integer g = sGeneration.get(id); int n = g == null ? 1 : g + 1; sGeneration.put(id, n); return n; }

    private static void plan(final JobInfo job, long delay, final int attempt) {
        final int gen;
        synchronized (sPending) { sPending.put(job.id, job); gen = bump(job.id); }
        if (job.triggers.length > 0 && attempt == 0 && !job.lab$fired) return;   // waits for a content change
        Droid.be.post(new Runnable() { public void run() {
            synchronized (sPending) { Integer g = sGeneration.get(job.id); if (g == null || g != gen) return; if (!job.periodic) sPending.remove(job.id); }
            start(job, attempt);
            if (job.periodic) plan(job, job.interval, 0);
        }}, Math.max(0, delay));
    }
    private static void start(final JobInfo job, final int attempt) {
        final String cls = job.service.getClassName();
        Droid.guard("job " + cls, new Runnable() { public void run() {
            android.app.Service s = lab.droid.Services.get(cls);
            if (!(s instanceof JobService)) { Droid.log("droid: job service " + cls + " not created"); return; }
            ((JobService) s).onStartJob(new JobParameters(job, false, attempt));
        }});
    }
    /** content changed under uri (a ContentResolver.notifyChange): start the pending jobs that watch it */
    public static void lab$contentChanged(android.net.Uri uri) {
        if (uri == null) return;
        String u = uri.toString(); List<JobInfo> due = new ArrayList<JobInfo>();
        synchronized (sPending) {
            for (JobInfo j : sPending.values()) for (JobInfo.TriggerContentUri t : j.triggers) {
                String w = t.getUri() == null ? "" : t.getUri().toString();
                if (u.equals(w) || ((t.getFlags() & JobInfo.TriggerContentUri.FLAG_NOTIFY_FOR_DESCENDANTS) != 0 && u.startsWith(w.endsWith("/") ? w : w + "/"))) { due.add(j); break; }
            }
        }
        for (JobInfo j : due) { j.lab$fired = true; plan(j, Math.max(0, j.triggerDelay), 0); j.lab$fired = false; }
    }
    static void lab$finished(JobParameters p, boolean reschedule) {
        if (!reschedule) return;
        JobInfo j = p.info; int attempt = p.attempt + 1;
        long delay = j.backoffPolicy == JobInfo.BACKOFF_POLICY_LINEAR ? j.backoff * attempt : j.backoff * (1L << Math.min(attempt - 1, 10));
        plan(j, Math.min(delay, JobInfo.MAX_BACKOFF_DELAY_MILLIS), attempt);
    }
}
