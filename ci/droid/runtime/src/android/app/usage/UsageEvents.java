package android.app.usage;

public final class UsageEvents implements android.os.Parcelable {
    public static final class Event {
        public static final int NONE = 0, ACTIVITY_RESUMED = 1, MOVE_TO_FOREGROUND = 1, ACTIVITY_PAUSED = 2, MOVE_TO_BACKGROUND = 2, CONFIGURATION_CHANGE = 5,
                USER_INTERACTION = 7, SHORTCUT_INVOCATION = 8, STANDBY_BUCKET_CHANGED = 11, SCREEN_INTERACTIVE = 15, SCREEN_NON_INTERACTIVE = 16,
                KEYGUARD_SHOWN = 17, KEYGUARD_HIDDEN = 18, FOREGROUND_SERVICE_START = 19, FOREGROUND_SERVICE_STOP = 20, ACTIVITY_STOPPED = 23,
                DEVICE_SHUTDOWN = 26, DEVICE_STARTUP = 27;
        public String getPackageName() { return null; }
        public String getClassName() { return null; }
        public long getTimeStamp() { return 0; }
        public int getEventType() { return NONE; }
        public String getShortcutId() { return null; }
        public int getAppStandbyBucket() { return UsageStatsManager.STANDBY_BUCKET_ACTIVE; }
        public android.content.res.Configuration getConfiguration() { return null; }
    }
    public boolean hasNextEvent() { return false; }
    public boolean getNextEvent(Event e) { return false; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}
}
