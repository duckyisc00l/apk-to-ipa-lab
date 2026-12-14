package lab.droid.ios;

import lab.droid.Droid;
import org.robovm.apple.foundation.*;
import org.robovm.objc.block.*;
import org.robovm.apple.usernotifications.*;

/** Android notifications (NotificationManager, AlarmManager reminders) as iOS local notifications. */
final class Notifications {
    private Notifications() {}
    static boolean asked;
    static void setup() {
        try {
            UNUserNotificationCenter.currentNotificationCenter().setDelegate(new UNUserNotificationCenterDelegateAdapter() {
                @Override public void willPresentNotification(UNUserNotificationCenter c, UNNotification n, VoidBlock1<UNNotificationPresentationOptions> done) {
                    // a push while the app is open goes to the app (as Firebase messages do on Android) and isn't shown as a banner
                    if (n.getRequest().getTrigger() instanceof UNPushNotificationTrigger) { IosExtras.pushReceived(n.getRequest().getContent()); done.invoke(UNNotificationPresentationOptions.None); return; }
                    done.invoke(UNNotificationPresentationOptions.with(UNNotificationPresentationOptions.Banner, UNNotificationPresentationOptions.Sound, UNNotificationPresentationOptions.List));
                }
                @Override public void didReceiveNotificationResponse(UNUserNotificationCenter c, UNNotificationResponse r, Runnable done) {
                    // a tapped push opens the app with its data, as on Android
                    if (r.getNotification().getRequest().getTrigger() instanceof UNPushNotificationTrigger) IosExtras.pushOpened(r.getNotification().getRequest().getContent());
                    if (done != null) done.run();
                }
            });
        } catch (Throwable t) { Droid.log("droid: notifications unavailable: " + t); }
    }
    static void show(final int id, final String title, final String text, final long delayMs) {
        final UNUserNotificationCenter c = UNUserNotificationCenter.currentNotificationCenter();
        Runnable add = new Runnable() { public void run() {
            UNMutableNotificationContent content = new UNMutableNotificationContent();
            content.setTitle(title == null ? "" : title); content.setBody(text == null ? "" : text); content.setSound(UNNotificationSound.getDefaultSound());
            UNTimeIntervalNotificationTrigger trig = new UNTimeIntervalNotificationTrigger(Math.max(1, delayMs / 1000.0), false);
            c.addNotificationRequest(new UNNotificationRequest("droid-" + id, content, trig), null);
        }};
        if (asked) { add.run(); return; }
        asked = true;
        final Runnable then = add;
        c.requestAuthorization(UNAuthorizationOptions.with(UNAuthorizationOptions.Alert, UNAuthorizationOptions.Sound, UNAuthorizationOptions.Badge), new VoidBlock2<Boolean, NSError>() {
            public void invoke(Boolean ok, NSError e) { if (ok) then.run(); else Droid.log("droid: notifications not allowed"); }
        });
    }
    static void cancel(int id) {
        UNUserNotificationCenter c = UNUserNotificationCenter.currentNotificationCenter();
        c.removePendingNotificationRequests(new NSArray<NSString>(new NSString("droid-" + id)));
        c.removeDeliveredNotifications(new NSArray<NSString>(new NSString("droid-" + id)));
    }
}
