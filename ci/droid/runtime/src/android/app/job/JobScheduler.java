package android.app.job;

import java.util.*;
import lab.droid.Droid;

/**
 * Background jobs, run inside the app while it is open (iPhone lets apps run code in the background only in narrow
 * cases): each job starts after its minimum delay, on the main thread like Android, and periodic ones repeat.
 * Jobs a closed app had pending run at its next launch if the app schedules them again (WorkManager does).
 * A job with content triggers waits, as on Android, until the app changes that content (ContentResolver.notifyChange).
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
        public int schedule(JobInfo job) {
            if (job.triggers.length > 0) { synchronized (sPending) { sPending.put(job.id, job); bump(job.id); sChanged.remove(job.id); } return RESULT_SUCCESS; }
            plan(job, job.minLatency, 0); return RESULT_SUCCESS;
        }
        public int enqueue(JobInfo job, JobWorkItem work) { return schedule(job); }
        public void cancel(int id) { synchronized (sPending) { sPending.remove(id); bump(id); } }
        public void cancelAll() { synchronized (sPending) { for (Integer id : new ArrayList<Integer>(sPending.keySet())) bump(id); sPending.clear(); } }
        public List<JobInfo> getAllPendingJobs() { synchronized (sPending) { return new ArrayList<JobInfo>(sPending.values()); } }
        public JobInfo getPendingJob(int id) { synchronized (sPending) { return sPending.get(id); } }
    };
    private static final Map<Integer, LinkedHashSet<android.net.Uri>> sChanged = new HashMap<Integer, LinkedHashSet<android.net.Uri>>();
    /** Content changed: start (after their update delay) the waiting jobs that watch it, with the changed addresses. */
    public static void lab$contentChanged(android.net.Uri uri) {
        if (uri == null) return;
        List<JobInfo> due = new ArrayList<JobInfo>();
        synchronized (sPending) {
            for (JobInfo j : sPending.values()) {
                if (j.triggers.length == 0) continue;
                boolean hit = false; for (JobInfo.TriggerContentUri t : j.triggers) if (t.matches(uri)) { hit = true; break; }
                if (!hit) continue;
                LinkedHashSet<android.net.Uri> set = sChanged.get(j.id);
                if (set == null) { set = new LinkedHashSet<android.net.Uri>(); sChanged.put(j.id, set); due.add(j); }
                if (set.size() < 50) set.add(uri);
            }
        }
        for (final JobInfo j : due) {
            final int gen; synchronized (sPending) { gen = bump(j.id); }
            Droid.be.post(new Runnable() { public void run() {
                LinkedHashSet<android.net.Uri> set;
                synchronized (sPending) { Integer g = sGeneration.get(j.id); if (g == null || g != gen) return; sPending.remove(j.id); set = sChanged.remove(j.id); }
                startWith(j, 0, set == null ? null : set.toArray(new android.net.Uri[0]));
            }}, Math.max(0, j.triggerDelay));
        }
    }
    private static int bump(int id) { Integer g = sGeneration.get(id); int n = g == null ? 1 : g + 1; sGeneration.put(id, n); return n; }

    private static void plan(final JobInfo job, long delay, final int attempt) {
        final int gen;
        synchronized (sPending) { sPending.put(job.id, job); gen = bump(job.id); }
        Droid.be.post(new Runnable() { public void run() {
            synchronized (sPending) { Integer g = sGeneration.get(job.id); if (g == null || g != gen) return; if (!job.periodic) sPending.remove(job.id); }
            start(job, attempt);
            if (job.periodic) plan(job, job.interval, 0);
        }}, Math.max(0, delay));
    }
    private static void start(final JobInfo job, final int attempt) { startWith(job, attempt, null); }
    private static void startWith(final JobInfo job, final int attempt, final android.net.Uri[] triggered) {
        final String cls = job.service.getClassName();
        Droid.guard("job " + cls, new Runnable() { public void run() {
            android.app.Service s = lab.droid.Services.get(cls);
            if (!(s instanceof JobService)) { Droid.log("droid: job service " + cls + " not created"); return; }
            JobParameters p = new JobParameters(job, false, attempt); p.triggered = triggered;
            ((JobService) s).onStartJob(p);
        }});
    }
    static void lab$finished(JobParameters p, boolean reschedule) {
        if (!reschedule) return;
        JobInfo j = p.info; int attempt = p.attempt + 1;
        long delay = j.backoffPolicy == JobInfo.BACKOFF_POLICY_LINEAR ? j.backoff * attempt : j.backoff * (1L << Math.min(attempt - 1, 10));
        plan(j, Math.min(delay, JobInfo.MAX_BACKOFF_DELAY_MILLIS), attempt);
    }
}
