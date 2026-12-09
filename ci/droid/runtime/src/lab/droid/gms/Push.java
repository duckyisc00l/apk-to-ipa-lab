package lab.droid.gms;

import android.app.Activity;
import android.content.Intent;
import android.os.*;
import java.util.*;
import lab.droid.*;

/**
 * Firebase Cloud Messaging on APNs. The app's Firebase library asks Play services for a registration token (a
 * Messenger request, or the older REGISTER intent); it gets the iPhone's APNs device token instead. Pushes that arrive
 * from APNs are handed to the app's Firebase receiver as FCM messages ("data" keys as extras, the alert as the
 * notification), so FirebaseMessagingService.onMessageReceived runs as on Android; a tapped push opens the app with the
 * data as extras. The developer's server must send through APNs with that token (an FCM token can't be minted here).
 */
final class Push {
    static final String RECEIVE = "com.google.android.c2dm.intent.RECEIVE", REGISTRATION = "com.google.android.c2dm.intent.REGISTRATION";
    private static String sToken, sError;
    private static boolean sAsked;
    private static final List<Runnable> sWaiting = new ArrayList<Runnable>();
    private static int sIds;

    static void install() {}

    /** ask APNs once; run each waiter when the token (or error) is known */
    static synchronized void whenToken(Runnable r) {
        if (sToken != null || sError != null) { r.run(); return; }
        sWaiting.add(r);
        if (sAsked) return;
        sAsked = true;
        final Extras x = Gms.ex();
        if (x == null) { token(null, "SERVICE_NOT_AVAILABLE"); return; }
        Gms.flag("Firebase Cloud Messaging -> APNs: the app's push token is the iPhone's APNs device token; the developer's server sends through APNs (needs the aps-environment entitlement and an APNs key)");
        x.pushRegister(new Extras.PushSink() {
            public void token(String hex, String error) { Push.token(hex, error); }
            public void message(Map<String, String> data, String title, String body) { Push.message(data, title, body); }
        });
    }
    static void token(String hex, String error) {
        List<Runnable> run;
        synchronized (Push.class) {
            sToken = hex; sError = hex == null ? (error == null ? "SERVICE_NOT_AVAILABLE" : error) : null;
            if (hex == null) { sAsked = false; Droid.log("droid-gms: APNs registration failed: " + error); }
            run = new ArrayList<Runnable>(sWaiting); sWaiting.clear();
        }
        for (Runnable r : run) r.run();
        if (hex == null) synchronized (Push.class) { sError = null; }   // let a later request try again
    }
    static Bundle result(boolean delete, String pkg) {
        Bundle b = new Bundle();
        if (delete) { b.putString("unregistered", pkg); return b; }
        if (sToken != null) b.putString("registration_id", sToken);
        else b.putString("error", "SERVICE_NOT_AVAILABLE");
        return b;
    }

    // ---- the Messenger that MessengerIpcClient (Firebase, GCM) binds to ----
    static IBinder messenger() {
        Handler h = new Handler(Looper.getMainLooper()) {
            @Override public void handleMessage(final Message m) {
                final Messenger to = m.replyTo; final int what = m.what, id = m.arg1;
                Bundle d = m.getData();
                if (what == 0 && m.obj instanceof Intent) {   // the old form: the request is an Intent
                    final Intent req = (Intent) m.obj;
                    final boolean del = "1".equals(req.getStringExtra("delete"));
                    whenToken(new Runnable() { public void run() {
                        Intent out = new Intent(REGISTRATION); out.putExtras(result(del, Droid.res.pkg));
                        Message r = Message.obtain(); r.obj = out;
                        send(to != null ? to : (Messenger) req.getParcelableExtra("google.messenger"), r);
                    }});
                    return;
                }
                final String pkg = d == null ? Droid.res.pkg : d.getString("pkg", Droid.res.pkg);
                final Bundle sub = d == null ? null : d.getBundle("data");
                if (what == 0 || what == 1) {
                    final boolean del = sub != null && sub.get("delete") != null;
                    if (del) { reply(to, what, id, result(true, pkg)); return; }
                    whenToken(new Runnable() { public void run() { reply(to, what, id, result(false, pkg)); } });
                } else if (what == 2) {   // a message was handled (ack): nothing to tell APNs
                } else {
                    Bundle b = new Bundle(); b.putBoolean("unsupported", true);
                    Message r = Message.obtain(); r.what = what; r.arg1 = id; r.setData(b); send(to, r);
                }
            }
        };
        return new Messenger(h).getBinder();
    }
    static void reply(Messenger to, int what, int id, Bundle data) {
        if (what == 0) { Intent out = new Intent(REGISTRATION); out.putExtras(data); Message r = Message.obtain(); r.obj = out; send(to, r); return; }
        Bundle b = new Bundle(); b.putBundle("data", data);
        Message r = Message.obtain(); r.what = what; r.arg1 = id; r.setData(b);
        send(to, r);
    }
    static void send(Messenger to, Message m) { if (to == null) return; try { to.send(m); } catch (RemoteException e) { Droid.log("droid-gms: push reply " + e); } }

    /** startService/sendBroadcast REGISTER (older Firebase and GCM): the answer is a REGISTRATION intent */
    static void legacy(final Intent i) {
        final boolean del = "com.google.android.c2dm.intent.UNREGISTER".equals(i.getAction()) || "1".equals(i.getStringExtra("delete"));
        whenToken(new Runnable() { public void run() {
            Intent out = new Intent(REGISTRATION); out.putExtras(result(del, Droid.res.pkg));
            Object m = i.getParcelableExtra("google.messenger");
            if (m instanceof Messenger) { Message r = Message.obtain(); r.obj = out; send((Messenger) m, r); return; }
            out.setPackage(Droid.res.pkg);
            Droid.app.sendBroadcast(out);
        }});
    }

    /** a push from APNs, as an FCM message */
    static void message(Map<String, String> data, String title, String body) {
        Map<String, String> d = new LinkedHashMap<String, String>(data);
        boolean opened = d.remove("lab.opened") != null;
        Intent i = new Intent(RECEIVE);
        for (Map.Entry<String, String> e : d.entrySet()) i.putExtra(e.getKey(), e.getValue());
        String mid = first(d, "google.message_id", "gcm.message_id", "message_id");
        if (mid == null) mid = "0:" + System.currentTimeMillis() + "%apns" + (++sIds);
        i.putExtra("google.message_id", mid);
        if (!d.containsKey("from")) { String s = senderId(); if (s != null) i.putExtra("from", s); }
        if (!d.containsKey("google.sent_time")) i.putExtra("google.sent_time", System.currentTimeMillis());
        if (opened) { open(i, d); return; }
        if ((title != null || body != null) && !d.containsKey("gcm.notification.title") && !d.containsKey("gcm.notification.body")) {
            if (title != null) i.putExtra("gcm.notification.title", title);
            if (body != null) i.putExtra("gcm.notification.body", body);
            i.putExtra("gcm.n.e", "1");
        }
        i.setPackage(Droid.res.pkg);
        i.addFlags(0x10000000);   // FLAG_RECEIVER_FOREGROUND: Firebase starts its service directly
        if (android.content.pm.PackageManager.lab$find("receiver", RECEIVE) == null && android.content.pm.PackageManager.lab$find("service", "com.google.firebase.MESSAGING_EVENT") == null) {
            Droid.log("droid-gms: a push arrived but the app has no Firebase Messaging receiver"); return;
        }
        Droid.app.sendOrderedBroadcast(i, null);
    }
    /** a tapped notification opens the app (its click_action, or the launcher activity) with the message's data as extras */
    static void open(Intent msg, Map<String, String> d) {
        String action = first(d, "gcm.notification.click_action", "click_action", "gcm.n.click_action");
        Intent i = action != null ? new Intent(action) : Droid.app.getPackageManager().getLaunchIntentForPackage(Droid.res.pkg);
        if (i == null) return;
        i.setPackage(Droid.res.pkg);
        if (msg.getExtras() != null) i.putExtras(msg.getExtras());
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        Activity top = Droid.top();
        if (top != null && i.getComponent() != null && top.getClass().getName().equals(i.getComponent().getClassName())) { top.lab$newIntent(i); return; }
        try { Droid.app.startActivity(i); } catch (Throwable t) { Droid.log("droid-gms: open from push " + t); }
    }
    static String first(Map<String, String> d, String... keys) { for (String k : keys) if (d.get(k) != null) return d.get(k); return null; }
    static String senderId() {
        try { int id = Droid.app.getResources().getIdentifier("gcm_defaultSenderId", "string", Droid.res.pkg); return id == 0 ? null : Droid.app.getString(id); } catch (Throwable t) { return null; }
    }
}
