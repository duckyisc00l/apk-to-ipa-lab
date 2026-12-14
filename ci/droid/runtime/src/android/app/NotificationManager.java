package android.app;

import java.util.*;
import lab.droid.Droid;

public class NotificationManager {
    public static final int IMPORTANCE_NONE = 0, IMPORTANCE_MIN = 1, IMPORTANCE_LOW = 2, IMPORTANCE_DEFAULT = 3, IMPORTANCE_HIGH = 4, IMPORTANCE_MAX = 5, IMPORTANCE_UNSPECIFIED = -1000;
    public static final int INTERRUPTION_FILTER_ALL = 1;
    private final Map<String, NotificationChannel> mChannels = new LinkedHashMap<String, NotificationChannel>();
    public void notify(int id, Notification n) { n.lab$post(id); }
    public void notify(String tag, int id, Notification n) { notify(tag == null ? id : (tag + id).hashCode(), n); }
    public void cancel(int id) { Droid.be.cancelNotification(id); }
    public void cancel(String tag, int id) { cancel(tag == null ? id : (tag + id).hashCode()); }
    public void cancelAll() { }
    public void createNotificationChannel(NotificationChannel c) { mChannels.put(c.getId(), c); }
    public void createNotificationChannels(List<NotificationChannel> cs) { for (NotificationChannel c : cs) createNotificationChannel(c); }
    public void createNotificationChannelGroup(NotificationChannelGroup g) {}
    public NotificationChannel getNotificationChannel(String id) { return mChannels.get(id); }
    public List<NotificationChannel> getNotificationChannels() { return new ArrayList<NotificationChannel>(mChannels.values()); }
    public void deleteNotificationChannel(String id) { mChannels.remove(id); }
    public boolean areNotificationsEnabled() { return true; }
    public int getImportance() { return IMPORTANCE_DEFAULT; }
    public boolean isNotificationPolicyAccessGranted() { return false; }
    public int getCurrentInterruptionFilter() { return INTERRUPTION_FILTER_ALL; }
    public android.service.notification.StatusBarNotification[] getActiveNotifications() { return new android.service.notification.StatusBarNotification[0]; }
}
