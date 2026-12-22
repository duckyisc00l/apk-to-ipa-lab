package lab.droid;

import android.content.*;
import android.os.Bundle;
import android.os.Handler;
import java.util.*;

/**
 * In-app broadcasts: sendBroadcast reaches receivers registered with registerReceiver, receivers declared in the
 * manifest, and an explicit component. A broadcast addressed to another app's package goes to the extension that
 * stands in for that app (Google Play services), if any. Ordered broadcasts run one receiver after another, passing
 * the result along, and end at the sender's own final receiver.
 */
public final class Broadcasts {
    private static final Map<BroadcastReceiver, IntentFilter> sReceivers = new LinkedHashMap<BroadcastReceiver, IntentFilter>();
    public static synchronized void register(BroadcastReceiver r, IntentFilter f) { sReceivers.put(r, f); }
    /** Android's sticky broadcasts that apps read by registering a null receiver: only the battery's state here */
    public static android.content.Intent sticky(IntentFilter f) {
        if (f == null || !f.hasAction(android.content.Intent.ACTION_BATTERY_CHANGED)) return null;
        android.os.BatteryManager b = new android.os.BatteryManager();
        android.content.Intent i = new android.content.Intent(android.content.Intent.ACTION_BATTERY_CHANGED);
        i.putExtra(android.os.BatteryManager.EXTRA_LEVEL, b.getIntProperty(android.os.BatteryManager.BATTERY_PROPERTY_CAPACITY));
        i.putExtra(android.os.BatteryManager.EXTRA_SCALE, 100);
        i.putExtra(android.os.BatteryManager.EXTRA_STATUS, b.getIntProperty(android.os.BatteryManager.BATTERY_PROPERTY_STATUS));
        i.putExtra(android.os.BatteryManager.EXTRA_PLUGGED, b.isCharging() ? android.os.BatteryManager.BATTERY_PLUGGED_USB : 0);
        i.putExtra(android.os.BatteryManager.EXTRA_PRESENT, true);
        i.putExtra(android.os.BatteryManager.EXTRA_HEALTH, 2);
        i.putExtra(android.os.BatteryManager.EXTRA_TEMPERATURE, 250);
        i.putExtra(android.os.BatteryManager.EXTRA_VOLTAGE, 3900);
        i.putExtra(android.os.BatteryManager.EXTRA_TECHNOLOGY, "Li-ion");
        return i;
    }
    public static synchronized void unregister(BroadcastReceiver r) { if (sReceivers.remove(r) == null) throw new IllegalArgumentException("Receiver not registered: " + r); }
    public static void send(Context c, Intent intent) { send(c, intent, false, null, null, 0, null, null); }

    public static void send(final Context c, final Intent intent, final boolean ordered, final BroadcastReceiver finalReceiver, Handler h, int code, String data, Bundle extras) {
        String pkg = intent.getPackage() != null ? intent.getPackage() : intent.getComponent() != null ? intent.getComponent().getPackageName() : null;
        if (pkg != null && !pkg.equals(Droid.res.pkg)) {   // another app's receiver
            if (!Extensions.outbound(intent, "broadcast")) Droid.missing("broadcast to " + pkg + " " + intent.getAction());
            if (finalReceiver != null) deliver(c, intent, Collections.singletonList(finalReceiver), 0, new BroadcastReceiver.PendingResult(code, data, extras, ordered));
            return;
        }
        final List<BroadcastReceiver> targets = new ArrayList<BroadcastReceiver>();
        Set<String> classes = new HashSet<String>();
        if (intent.getComponent() != null) add(targets, classes, intent.getComponent().getClassName());
        else {
            synchronized (Broadcasts.class) { for (Map.Entry<BroadcastReceiver, IntentFilter> e : sReceivers.entrySet()) if (intent.getAction() != null && e.getValue().match(null, intent, false, "Broadcasts") >= 0) targets.add(e.getKey()); }
            // receivers declared in the manifest for this action
            for (Object o : Res.map(Droid.res.manifest.get("receivers")).entrySet()) {
                Map.Entry<?, ?> e = (Map.Entry<?, ?>) o;
                if (e.getValue() instanceof List && ((List<?>) e.getValue()).contains(intent.getAction())) add(targets, classes, String.valueOf(e.getKey()));
            }
        }
        if (finalReceiver != null) targets.add(finalReceiver);
        if (ordered) { deliver(c, intent, targets, 0, new BroadcastReceiver.PendingResult(code, data, extras, true)); return; }
        for (final BroadcastReceiver r : targets) {
            final BroadcastReceiver.PendingResult pr = new BroadcastReceiver.PendingResult(code, data, extras, false);
            Droid.be.post(new Runnable() { public void run() { receive(c, intent, r, pr); } }, 0);
        }
    }
    private static void add(List<BroadcastReceiver> targets, Set<String> classes, String cls) {
        if (!classes.add(cls)) return;
        try { Object r = Class.forName(cls).newInstance(); if (r instanceof BroadcastReceiver) targets.add((BroadcastReceiver) r); }
        catch (Throwable t) { Droid.log("droid: receiver " + cls + ": " + t); }
    }
    private static void receive(Context c, final Intent intent, final BroadcastReceiver r, BroadcastReceiver.PendingResult pr) {
        final Context ctx = c.getApplicationContext() == null ? c : c.getApplicationContext();
        r.lab$setPending(pr);
        if (intent.getBooleanExtra(Widgets.lab$PREVIEW, false)) {   // our own widget drawing before any is placed: Android never sends this
            Widgets.drawing = true;
            try { r.onReceive(ctx, intent); } catch (AppQuit q) { throw q; } catch (Throwable t) { Droid.log("droid: widget drawing (no widget placed yet) " + r.getClass().getName() + ": " + t); }
            finally { Widgets.drawing = false; }
            return;
        }
        Droid.guard("onReceive", new Runnable() { public void run() { r.onReceive(ctx, intent); } });
    }
    /** ordered: the next receiver runs once this one is done (at once, or when its goAsync result is finished) */
    private static void deliver(final Context c, final Intent intent, final List<BroadcastReceiver> targets, final int i, final BroadcastReceiver.PendingResult pr) {
        if (i >= targets.size()) return;
        final boolean last = i == targets.size() - 1;
        Droid.be.post(new Runnable() { public void run() {
            final boolean[] done = new boolean[1];
            pr.lab$onFinish(new Runnable() { public void run() {
                if (done[0]) return; done[0] = true;
                if (pr.getAbortBroadcast() && !last) { deliver(c, intent, targets, targets.size() - 1, pr); return; }   // the final receiver still runs
                deliver(c, intent, targets, i + 1, pr);
            }});
            BroadcastReceiver r = targets.get(i);
            receive(c, intent, r, pr);
            if (!asyncTaken(r, pr)) pr.finish();
        }}, 0);
    }
    /** goAsync hands the result to the receiver, which finishes it later */
    private static boolean asyncTaken(BroadcastReceiver r, BroadcastReceiver.PendingResult pr) {
        return r.lab$pending() != pr;
    }
}
