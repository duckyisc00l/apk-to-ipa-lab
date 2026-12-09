package lab.droid;

import android.location.Location;
import java.util.*;

/**
 * One stream of fixes from iPhone's Core Location shared by everything in the app that wants location (LocationManager and
 * the Google Play services stand-in's fused location). Core Location runs at the finest accuracy and shortest interval
 * any subscriber asks for, and each subscriber gets fixes no more often than it asked.
 */
public final class Locations {
    public interface Sink { void fix(Location l); void error(String why); }
    static final class Sub { Sink sink; int accuracy; long interval, minInterval; float minDistance; Location last; long lastMs; int left = Integer.MAX_VALUE; String provider; }
    private static final Map<Object, Sub> sSubs = new LinkedHashMap<Object, Sub>();
    private static Object sHandle; private static int sAccuracy = -1; private static long sInterval = -1;
    private static Location sLast; private static double[] sLastV; private static long sLastAt; private static Thread sRepeat;

    static Extras ex() { return Extras.Holder.extras; }
    public static boolean available() { return ex() != null; }

    /**
     * subscribe key (replacing an earlier one with the same key). accuracy: 0 best, 100 block, 3000 city; maxFixes: stop
     * after that many (1 for a single fix), 0 or less for no limit
     */
    public static synchronized void add(Object key, String provider, Sink sink, int accuracy, long interval, long minInterval, float minDistance, int maxFixes) {
        Sub s = new Sub(); s.sink = sink; s.accuracy = accuracy; s.interval = Math.max(0, interval); s.minInterval = Math.max(0, minInterval);
        s.minDistance = minDistance; s.provider = provider; if (maxFixes > 0) s.left = maxFixes;
        sSubs.put(key, s); restart();
    }
    public static synchronized boolean remove(Object key) { boolean had = sSubs.remove(key) != null; if (had) restart(); return had; }
    public static synchronized Location last() {
        if (sLast != null) return new Location(sLast);
        Extras x = ex(); double[] v = x == null ? null : x.lastLocation();
        if (v == null) return null;
        Location l = Location.lab$of("fused", v, v.length > 7 ? (long) v[7] : System.currentTimeMillis());
        return l;
    }

    private static void restart() {
        Extras x = ex(); if (x == null) return;
        int acc = Integer.MAX_VALUE; long iv = Long.MAX_VALUE;
        for (Sub s : sSubs.values()) { acc = Math.min(acc, s.accuracy); iv = Math.min(iv, s.interval); }
        if (sSubs.isEmpty()) { if (sHandle != null) { x.stopLocation(sHandle); sHandle = null; sAccuracy = -1; sInterval = -1; } sLastV = null; return; }   // a later stream repeats only its own fixes
        if (sHandle != null && acc == sAccuracy && iv == sInterval) return;
        if (sHandle != null) x.stopLocation(sHandle);
        sAccuracy = acc; sInterval = iv;
        sHandle = x.startLocation(new Extras.LocationSink() {
            public void location(double[] v, long t) { deliver(v, t); }
            public void error(String why) { fail(why); }
        }, acc, iv);
        repeat();
    }
    /**
     * Core Location only speaks when the position changes; Android's providers keep giving a fix every interval while
     * the phone sits still, and apps count on that (a "waiting for 2 fixes" screen, a run tracker's clock). So while a
     * stream is on, the last fix is given again, with the time now, once an interval passes with nothing new.
     * One sleeping thread, only while someone is listening.
     */
    private static void repeat() {
        if (sRepeat != null) return;
        sRepeat = new Thread("droid-location-repeat") { public void run() {
            while (true) {
                long iv; double[] v = null;
                synchronized (Locations.class) {
                    if (sHandle == null) { sRepeat = null; return; }
                    iv = sInterval > 0 ? Math.max(500, sInterval) : 1000;
                    if (sLastV != null && System.currentTimeMillis() - sLastAt >= iv) v = sLastV;
                }
                if (v != null) deliver(v, System.currentTimeMillis());
                try { Thread.sleep(iv); } catch (InterruptedException e) { synchronized (Locations.class) { sRepeat = null; } return; }
            }
        }};
        sRepeat.setDaemon(true); sRepeat.start();
    }
    static void deliver(double[] v, long t) {
        List<Object[]> out = new ArrayList<Object[]>();
        synchronized (Locations.class) {
            Location base = Location.lab$of("fused", v, t); sLast = base; sLastV = v; sLastAt = System.currentTimeMillis();
            long now = t > 0 ? t : System.currentTimeMillis();   // throttle on the fixes' own times
            for (Iterator<Map.Entry<Object, Sub>> it = sSubs.entrySet().iterator(); it.hasNext(); ) {
                Sub s = it.next().getValue();
                if (s.last != null && now - s.lastMs < (s.minInterval > 0 ? s.minInterval : s.interval * 9 / 10)) continue;
                if (s.last != null && s.minDistance > 0 && s.last.distanceTo(base) < s.minDistance) continue;
                Location l = new Location(base); if (s.provider != null) l.setProvider(s.provider);
                s.last = l; s.lastMs = now;
                out.add(new Object[] { s.sink, l });
                if (--s.left <= 0) it.remove();
            }
            if (out.size() > 0 && sSubs.isEmpty()) restart();
        }
        for (Object[] o : out) { try { ((Sink) o[0]).fix((Location) o[1]); } catch (Throwable e) { Droid.report("location callback", e); } }
    }
    static void fail(String why) {
        List<Sink> out = new ArrayList<Sink>();
        synchronized (Locations.class) { for (Sub s : sSubs.values()) out.add(s.sink); }
        for (Sink s : out) { try { s.error(why); } catch (Throwable e) { Droid.report("location error callback", e); } }
    }
}
