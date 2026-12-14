package android.app.usage;

/** iOS gives apps no usage history of other apps: every query is empty and the app is never put in a restricted bucket. */
public final class UsageStatsManager {
    public static final int INTERVAL_DAILY = 0, INTERVAL_WEEKLY = 1, INTERVAL_MONTHLY = 2, INTERVAL_YEARLY = 3, INTERVAL_BEST = 4;
    public static final int STANDBY_BUCKET_EXEMPTED = 5, STANDBY_BUCKET_ACTIVE = 10, STANDBY_BUCKET_WORKING_SET = 20, STANDBY_BUCKET_FREQUENT = 30,
            STANDBY_BUCKET_RARE = 40, STANDBY_BUCKET_RESTRICTED = 45, STANDBY_BUCKET_NEVER = 50;
    public java.util.List<UsageStats> queryUsageStats(int interval, long begin, long end) { return new java.util.ArrayList<UsageStats>(); }
    public java.util.Map<String, UsageStats> queryAndAggregateUsageStats(long begin, long end) { return new java.util.HashMap<String, UsageStats>(); }
    public UsageEvents queryEvents(long begin, long end) { return new UsageEvents(); }
    public UsageEvents queryEventsForSelf(long begin, long end) { return new UsageEvents(); }
    public boolean isAppInactive(String pkg) { return false; }
    public int getAppStandbyBucket() { return STANDBY_BUCKET_ACTIVE; }
}
