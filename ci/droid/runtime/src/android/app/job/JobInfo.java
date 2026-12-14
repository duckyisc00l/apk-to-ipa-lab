package android.app.job;

import android.content.ComponentName;
import android.os.PersistableBundle;

public class JobInfo {
    public static final int NETWORK_TYPE_NONE = 0, NETWORK_TYPE_ANY = 1, NETWORK_TYPE_UNMETERED = 2, NETWORK_TYPE_NOT_ROAMING = 3, NETWORK_TYPE_CELLULAR = 4;
    public static final int BACKOFF_POLICY_LINEAR = 0, BACKOFF_POLICY_EXPONENTIAL = 1, PRIORITY_DEFAULT = 300, PRIORITY_HIGH = 400, PRIORITY_LOW = 200, PRIORITY_MIN = 100, PRIORITY_MAX = 500;
    public static final long DEFAULT_INITIAL_BACKOFF_MILLIS = 30000L, MAX_BACKOFF_DELAY_MILLIS = 5 * 60 * 60 * 1000L;
    final int id; final ComponentName service; final PersistableBundle extras; final android.os.Bundle transientExtras;
    final long minLatency, maxDelay, interval, flex, backoff; final boolean periodic, persisted, charging, idle, batteryNotLow, storageNotLow, expedited, important;
    final int networkType, backoffPolicy, priority; final android.net.NetworkRequest networkRequest; final android.content.ClipData clipData;
    private JobInfo(Builder b) {
        id = b.id; service = b.service; extras = b.extras; transientExtras = b.transientExtras; minLatency = b.minLatency; maxDelay = b.maxDelay; interval = b.interval; flex = b.flex;
        triggers = b.triggers.toArray(new TriggerContentUri[0]); triggerDelay = b.triggerDelay < 0 ? 10000 : b.triggerDelay; triggerMaxDelay = b.triggerMaxDelay;
        backoff = b.backoff; periodic = b.periodic; persisted = b.persisted; charging = b.charging; idle = b.idle; batteryNotLow = b.batteryNotLow; storageNotLow = b.storageNotLow;
        expedited = b.expedited; important = b.important; networkType = b.networkType; backoffPolicy = b.backoffPolicy; priority = b.priority; networkRequest = b.networkRequest; clipData = b.clipData;
    }
    public int getId() { return id; }
    public ComponentName getService() { return service; }
    public PersistableBundle getExtras() { return extras; }
    public android.os.Bundle getTransientExtras() { return transientExtras; }
    public android.content.ClipData getClipData() { return clipData; }
    public long getMinLatencyMillis() { return minLatency; }
    public long getMaxExecutionDelayMillis() { return maxDelay; }
    public boolean isPeriodic() { return periodic; }
    public long getIntervalMillis() { return interval; }
    public long getFlexMillis() { return flex; }
    public boolean isPersisted() { return persisted; }
    public boolean isRequireCharging() { return charging; }
    public boolean isRequireDeviceIdle() { return idle; }
    public boolean isRequireBatteryNotLow() { return batteryNotLow; }
    public boolean isRequireStorageNotLow() { return storageNotLow; }
    public boolean isExpedited() { return expedited; }
    public boolean isImportantWhileForeground() { return important; }
    public int getNetworkType() { return networkType; }
    public android.net.NetworkRequest getRequiredNetwork() { return networkRequest; }
    public long getInitialBackoffMillis() { return backoff; }
    public int getBackoffPolicy() { return backoffPolicy; }
    public int getPriority() { return priority; }
    public boolean isPrefetch() { return false; }
    public static long getMinPeriodMillis() { return 15 * 60 * 1000L; }
    public static long getMinFlexMillis() { return 5 * 60 * 1000L; }
    public static final class TriggerContentUri {
        public static final int FLAG_NOTIFY_FOR_DESCENDANTS = 1;
        final android.net.Uri uri; final int flags;
        public TriggerContentUri(android.net.Uri u, int flags) { uri = u; this.flags = flags; }
        public android.net.Uri getUri() { return uri; }
        public int getFlags() { return flags; }
        boolean matches(android.net.Uri changed) {
            if (uri == null || changed == null) return false;
            String a = uri.toString(), c = changed.toString();
            return c.equals(a) || (flags & FLAG_NOTIFY_FOR_DESCENDANTS) != 0 && c.startsWith(a.endsWith("/") ? a : a + "/");
        }
    }
    final TriggerContentUri[] triggers; final long triggerDelay, triggerMaxDelay;
    public TriggerContentUri[] getTriggerContentUris() { return triggers.length == 0 ? null : triggers.clone(); }
    public long getTriggerContentUpdateDelay() { return triggerDelay; }
    public long getTriggerContentMaxDelay() { return triggerMaxDelay; }
    public static final class Builder {
        int id; ComponentName service; PersistableBundle extras = new PersistableBundle(); android.os.Bundle transientExtras = new android.os.Bundle();
        long minLatency, maxDelay, interval, flex, backoff = DEFAULT_INITIAL_BACKOFF_MILLIS; boolean periodic, persisted, charging, idle, batteryNotLow, storageNotLow, expedited, important;
        int networkType, backoffPolicy = BACKOFF_POLICY_EXPONENTIAL, priority = PRIORITY_DEFAULT; android.net.NetworkRequest networkRequest; android.content.ClipData clipData;
        public Builder(int jobId, ComponentName jobService) { id = jobId; service = jobService; }
        public Builder setExtras(PersistableBundle e) { extras = e; return this; }
        public Builder setTransientExtras(android.os.Bundle e) { transientExtras = e; return this; }
        public Builder setClipData(android.content.ClipData c, int grantFlags) { clipData = c; return this; }
        public Builder setRequiredNetworkType(int t) { networkType = t; return this; }
        public Builder setRequiredNetwork(android.net.NetworkRequest r) { networkRequest = r; if (r != null && networkType == 0) networkType = NETWORK_TYPE_ANY; return this; }
        public Builder setEstimatedNetworkBytes(long d, long u) { return this; }
        public Builder setMinimumNetworkChunkBytes(long b) { return this; }
        public Builder setRequiresCharging(boolean b) { charging = b; return this; }
        public Builder setRequiresBatteryNotLow(boolean b) { batteryNotLow = b; return this; }
        public Builder setRequiresDeviceIdle(boolean b) { idle = b; return this; }
        public Builder setRequiresStorageNotLow(boolean b) { storageNotLow = b; return this; }
        final java.util.List<TriggerContentUri> triggers = new java.util.ArrayList<TriggerContentUri>(); long triggerDelay = -1, triggerMaxDelay = -1;
        public Builder addTriggerContentUri(TriggerContentUri u) { if (u != null) triggers.add(u); return this; }
        public Builder setTriggerContentUpdateDelay(long d) { triggerDelay = d; return this; }
        public Builder setTriggerContentMaxDelay(long d) { triggerMaxDelay = d; return this; }
        public Builder setPeriodic(long intervalMillis) { return setPeriodic(intervalMillis, intervalMillis); }
        public Builder setPeriodic(long intervalMillis, long flexMillis) { periodic = true; interval = Math.max(intervalMillis, getMinPeriodMillis()); flex = flexMillis; return this; }
        public Builder setMinimumLatency(long m) { minLatency = m; return this; }
        public Builder setOverrideDeadline(long m) { maxDelay = m; return this; }
        public Builder setBackoffCriteria(long initial, int policy) { backoff = initial; backoffPolicy = policy; return this; }
        public Builder setExpedited(boolean e) { expedited = e; return this; }
        public Builder setUserInitiated(boolean u) { return this; }
        public Builder setImportantWhileForeground(boolean i) { important = i; return this; }
        public Builder setPrefetch(boolean p) { return this; }
        public Builder setPersisted(boolean p) { persisted = p; return this; }
        public Builder setPriority(int p) { priority = p; return this; }
        public JobInfo build() { return new JobInfo(this); }
    }
}
