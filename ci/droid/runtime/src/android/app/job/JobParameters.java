package android.app.job;

import android.os.PersistableBundle;

public class JobParameters {
    public static final int STOP_REASON_UNDEFINED = 0, STOP_REASON_CANCELLED_BY_APP = 1, STOP_REASON_PREEMPT = 2, STOP_REASON_TIMEOUT = 3, STOP_REASON_DEVICE_STATE = 4, STOP_REASON_CONSTRAINT_CONNECTIVITY = 7;
    final JobInfo info; final boolean overrideDeadlineExpired; int stopReason; int attempt;
    android.net.Uri[] triggered;
    JobParameters(JobInfo info, boolean expired, int attempt) { this.info = info; overrideDeadlineExpired = expired; this.attempt = attempt; }
    public int getJobId() { return info.id; }
    public PersistableBundle getExtras() { return info.extras; }
    public android.os.Bundle getTransientExtras() { return info.transientExtras; }
    public android.content.ClipData getClipData() { return info.clipData; }
    public int getClipGrantFlags() { return 0; }
    public boolean isOverrideDeadlineExpired() { return overrideDeadlineExpired; }
    public boolean isExpeditedJob() { return info.expedited; }
    public boolean isUserInitiatedJob() { return false; }
    public android.net.Uri[] getTriggeredContentUris() { return triggered; }
    public String[] getTriggeredContentAuthorities() {
        if (triggered == null) return null;
        java.util.LinkedHashSet<String> a = new java.util.LinkedHashSet<String>(); for (android.net.Uri u : triggered) if (u.getAuthority() != null) a.add(u.getAuthority());
        return a.toArray(new String[0]);
    }
    public android.net.Network getNetwork() { return info.networkType == 0 && info.networkRequest == null ? null : new android.net.ConnectivityManager().getActiveNetwork(); }
    public int getStopReason() { return stopReason; }
    public JobWorkItem dequeueWork() { return null; }
    public void completeWork(JobWorkItem w) {}
}
