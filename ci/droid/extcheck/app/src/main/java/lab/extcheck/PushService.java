package lab.extcheck;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

/** Firebase Cloud Messaging's service: on iPhone the messages come from APNs */
public class PushService extends FirebaseMessagingService {
    @Override public void onMessageReceived(RemoteMessage m) {
        MainActivity.report("push message", true, "data " + m.getData() + (m.getNotification() != null ? ", title " + m.getNotification().getTitle() : ""));
    }
    @Override public void onNewToken(String token) {
        MainActivity.report("push new token", true, token.length() + " characters");
    }
}
