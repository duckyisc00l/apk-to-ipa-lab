package lab.droid;

import android.content.*;
import java.util.*;

/** In-app broadcasts: sendBroadcast reaches receivers registered with registerReceiver (and LocalBroadcastManager in apps). */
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
    public static void send(final Context c, final Intent intent) {
        final List<BroadcastReceiver> targets = new ArrayList<BroadcastReceiver>();
        synchronized (Broadcasts.class) { for (Map.Entry<BroadcastReceiver, IntentFilter> e : sReceivers.entrySet()) if (intent.getAction() != null && e.getValue().hasAction(intent.getAction())) targets.add(e.getKey()); }
        // receivers declared in the manifest for this action
        for (Object o : Res.map(Droid.res.manifest.get("receivers")).entrySet()) {
            Map.Entry<?, ?> e = (Map.Entry<?, ?>) o;
            if (e.getValue() instanceof List && ((List<?>) e.getValue()).contains(intent.getAction())) {
                try { targets.add((BroadcastReceiver) Class.forName(String.valueOf(e.getKey())).newInstance()); } catch (Throwable t) { Droid.log("droid: receiver " + e.getKey() + ": " + t); }
            }
        }
        if (intent.getComponent() != null) {
            try { Object r = Class.forName(intent.getComponent().getClassName()).newInstance(); if (r instanceof BroadcastReceiver) targets.add((BroadcastReceiver) r); } catch (Throwable t) { }
        }
        for (final BroadcastReceiver r : targets) Droid.be.post(new Runnable() { public void run() { Droid.guard("onReceive", new Runnable() { public void run() { r.onReceive(c.getApplicationContext() == null ? c : c.getApplicationContext(), intent); } }); } }, 0);
    }
}
