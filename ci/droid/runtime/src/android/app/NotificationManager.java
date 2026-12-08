package android.app;

import android.service.notification.StatusBarNotification;
import java.util.*;
import lab.droid.Droid;

/**
 * Posts notifications as iPhone local notifications and keeps what the app posted, so getActiveNotifications,
 * cancel and cancelAll behave as on Android for the app's own notifications. Channels and channel groups are kept and
 * read back; iOS has one notification switch per app.
 */
public class NotificationManager {
    public static final int IMPORTANCE_NONE = 0, IMPORTANCE_MIN = 1, IMPORTANCE_LOW = 2, IMPORTANCE_DEFAULT = 3, IMPORTANCE_HIGH = 4, IMPORTANCE_MAX = 5, IMPORTANCE_UNSPECIFIED = -1000;
    public static final int INTERRUPTION_FILTER_UNKNOWN = 0, INTERRUPTION_FILTER_ALL = 1, INTERRUPTION_FILTER_PRIORITY = 2, INTERRUPTION_FILTER_NONE = 3, INTERRUPTION_FILTER_ALARMS = 4;
    public static final int BUBBLE_PREFERENCE_NONE = 0, BUBBLE_PREFERENCE_ALL = 1, BUBBLE_PREFERENCE_SELECTED = 2;
    public static final String ACTION_NOTIFICATION_POLICY_ACCESS_GRANTED_CHANGED = "android.app.action.NOTIFICATION_POLICY_ACCESS_GRANTED_CHANGED",
        ACTION_NOTIFICATION_POLICY_CHANGED = "android.app.action.NOTIFICATION_POLICY_CHANGED", ACTION_INTERRUPTION_FILTER_CHANGED = "android.app.action.INTERRUPTION_FILTER_CHANGED",
        ACTION_APP_BLOCK_STATE_CHANGED = "android.app.action.APP_BLOCK_STATE_CHANGED", ACTION_NOTIFICATION_CHANNEL_BLOCK_STATE_CHANGED = "android.app.action.NOTIFICATION_CHANNEL_BLOCK_STATE_CHANGED",
        ACTION_NOTIFICATION_CHANNEL_GROUP_BLOCK_STATE_CHANGED = "android.app.action.NOTIFICATION_CHANNEL_GROUP_BLOCK_STATE_CHANGED",
        EXTRA_BLOCKED_STATE = "android.app.extra.BLOCKED_STATE", EXTRA_NOTIFICATION_CHANNEL_ID = "android.app.extra.NOTIFICATION_CHANNEL_ID",
        EXTRA_NOTIFICATION_CHANNEL_GROUP_ID = "android.app.extra.NOTIFICATION_CHANNEL_GROUP_ID";
    // one app, one notification shade: the state is shared by every instance
    private static final Map<String, NotificationChannel> sChannels = new LinkedHashMap<String, NotificationChannel>();
    private static final Map<String, NotificationChannelGroup> sGroups = new LinkedHashMap<String, NotificationChannelGroup>();
    private static final Map<String, StatusBarNotification> sActive = new LinkedHashMap<String, StatusBarNotification>();
    private static int sFilter = INTERRUPTION_FILTER_ALL;
    public NotificationManager() {}
    public static NotificationManager from(android.content.Context c) { return (NotificationManager) c.getSystemService(android.content.Context.NOTIFICATION_SERVICE); }

    private static String key(String tag, int id) { return (tag == null ? "" : tag) + "\u0000" + id; }
    /** the iOS notification id for an Android tag and id */
    static int lab$nativeId(String tag, int id) { return tag == null ? id : (tag + id).hashCode(); }
    /** record a posted notification and show it (also used by Service.startForeground) */
    static void lab$record(String tag, int id, Notification n) {
        String pkg = Droid.res == null ? "" : Droid.res.pkg;
        synchronized (sActive) { sActive.put(key(tag, id), new StatusBarNotification(pkg, pkg, id, tag, 0, 0, 0, n, null, System.currentTimeMillis())); }
        n.lab$post(lab$nativeId(tag, id));
    }
    public void notify(int id, Notification n) { notify(null, id, n); }
    public void notify(String tag, int id, Notification n) { if (n == null) throw new IllegalArgumentException("notification is null"); lab$record(tag, id, n); }
    public void notifyAsPackage(String pkg, String tag, int id, Notification n) { notify(tag, id, n); }
    public void cancel(int id) { cancel(null, id); }
    public void cancel(String tag, int id) { synchronized (sActive) { sActive.remove(key(tag, id)); } Droid.be.cancelNotification(lab$nativeId(tag, id)); }
    public void cancelAsPackage(String pkg, String tag, int id) { cancel(tag, id); }
    public void cancelAll() {
        List<StatusBarNotification> all; synchronized (sActive) { all = new ArrayList<StatusBarNotification>(sActive.values()); sActive.clear(); }
        for (StatusBarNotification s : all) Droid.be.cancelNotification(lab$nativeId(s.getTag(), s.getId()));
    }
    public StatusBarNotification[] getActiveNotifications() { synchronized (sActive) { return sActive.values().toArray(new StatusBarNotification[0]); } }

    public void createNotificationChannel(NotificationChannel c) {
        synchronized (sChannels) {
            NotificationChannel old = sChannels.get(c.getId());
            // as Android: re-creating a channel only updates its name, description and group; the user's settings stay
            if (old != null) { old.setName(c.getName()); old.setDescription(c.getDescription()); if (c.getGroup() != null) old.setGroup(c.getGroup()); if (c.getImportance() < old.getImportance()) old.setImportance(c.getImportance()); }
            else sChannels.put(c.getId(), c);
        }
    }
    public void createNotificationChannels(List<NotificationChannel> cs) { for (NotificationChannel c : cs) createNotificationChannel(c); }
    public NotificationChannel getNotificationChannel(String id) { synchronized (sChannels) { return sChannels.get(id); } }
    public NotificationChannel getNotificationChannel(String parentId, String conversationId) {
        synchronized (sChannels) { for (NotificationChannel c : sChannels.values()) if (parentId.equals(c.getParentChannelId()) && conversationId.equals(c.getConversationId())) return c; return sChannels.get(parentId); }
    }
    public List<NotificationChannel> getNotificationChannels() { synchronized (sChannels) { return new ArrayList<NotificationChannel>(sChannels.values()); } }
    public void deleteNotificationChannel(String id) { synchronized (sChannels) { sChannels.remove(id); } }

    public void createNotificationChannelGroup(NotificationChannelGroup g) { synchronized (sChannels) { NotificationChannelGroup old = sGroups.get(g.getId()); if (old == null) sGroups.put(g.getId(), g); else old.setDescription(g.getDescription()); } }
    public void createNotificationChannelGroups(List<NotificationChannelGroup> gs) { for (NotificationChannelGroup g : gs) createNotificationChannelGroup(g); }
    private static NotificationChannelGroup withChannels(NotificationChannelGroup g) {
        NotificationChannelGroup r = new NotificationChannelGroup(g.getId(), g.getName()); r.setDescription(g.getDescription());
        for (NotificationChannel c : sChannels.values()) if (g.getId().equals(c.getGroup())) r.lab$channels.add(c);
        return r;
    }
    public NotificationChannelGroup getNotificationChannelGroup(String id) { synchronized (sChannels) { NotificationChannelGroup g = sGroups.get(id); return g == null ? null : withChannels(g); } }
    public List<NotificationChannelGroup> getNotificationChannelGroups() { synchronized (sChannels) { List<NotificationChannelGroup> r = new ArrayList<NotificationChannelGroup>(); for (NotificationChannelGroup g : sGroups.values()) r.add(withChannels(g)); return r; } }
    public void deleteNotificationChannelGroup(String id) {
        synchronized (sChannels) { sGroups.remove(id); for (Iterator<NotificationChannel> it = sChannels.values().iterator(); it.hasNext(); ) if (id.equals(it.next().getGroup())) it.remove(); }
    }

    public boolean areNotificationsEnabled() { return true; }
    public boolean areNotificationsPaused() { return false; }
    public boolean areBubblesAllowed() { return false; }
    public boolean areBubblesEnabled() { return false; }
    public int getBubblePreference() { return BUBBLE_PREFERENCE_NONE; }
    public boolean canUseFullScreenIntent() { return false; }
    public boolean canPostPromotedNotifications() { return false; }
    public boolean canNotifyAsPackage(String pkg) { return false; }
    public boolean shouldHideSilentStatusBarIcons() { return false; }
    public int getImportance() { return IMPORTANCE_DEFAULT; }
    public boolean isNotificationPolicyAccessGranted() { return false; }
    public boolean isNotificationListenerAccessGranted(android.content.ComponentName c) { return false; }
    public int getCurrentInterruptionFilter() { return sFilter; }
    public void setInterruptionFilter(int f) { if (isNotificationPolicyAccessGranted()) sFilter = f; else throw new SecurityException("Notification policy access denied"); }
    public void setNotificationDelegate(String pkg) {}
    public String getNotificationDelegate() { return null; }
}
