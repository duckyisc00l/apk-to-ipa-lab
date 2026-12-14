package android.location;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.*;
import java.util.*;
import java.util.concurrent.Executor;
import lab.droid.*;

/**
 * Location for the app from iPhone's Core Location. Every provider (gps, network, fused, passive) reads the same Core
 * Location stream, at the accuracy the provider implies. Listeners hear back on their Looper (main by default), and
 * PendingIntents get KEY_LOCATION_CHANGED as on Android. Without permission (the person said no in iPhone's prompt)
 * requests throw SecurityException, as Android does.
 */
public class LocationManager {
    public static final String GPS_PROVIDER = "gps", NETWORK_PROVIDER = "network", PASSIVE_PROVIDER = "passive", FUSED_PROVIDER = "fused";
    public static final String KEY_LOCATION_CHANGED = "location", KEY_LOCATIONS = "locations", KEY_PROVIDER_ENABLED = "providerEnabled",
            KEY_PROXIMITY_ENTERING = "entering", KEY_STATUS_CHANGED = "status", KEY_FLUSH_COMPLETE = "flushComplete";
    public static final String PROVIDERS_CHANGED_ACTION = "android.location.PROVIDERS_CHANGED", MODE_CHANGED_ACTION = "android.location.MODE_CHANGED",
            EXTRA_PROVIDER_NAME = "android.location.extra.PROVIDER_NAME", EXTRA_PROVIDER_ENABLED = "android.location.extra.PROVIDER_ENABLED",
            EXTRA_LOCATION_ENABLED = "android.location.extra.LOCATION_ENABLED";

    public LocationManager() {}
    static int accuracyFor(String provider) { return PASSIVE_PROVIDER.equals(provider) ? 3000 : NETWORK_PROVIDER.equals(provider) ? 100 : 0; }
    static void check(String provider) {
        if (provider == null) throw new IllegalArgumentException("invalid provider: null");
        if (!Permissions.granted("android.permission.ACCESS_FINE_LOCATION") && !Permissions.granted("android.permission.ACCESS_COARSE_LOCATION"))
            throw new SecurityException("\"" + provider + "\" location provider requires ACCESS_FINE_LOCATION or ACCESS_COARSE_LOCATION permission.");
    }

    public List<String> getAllProviders() { return new ArrayList<String>(Arrays.asList(PASSIVE_PROVIDER, GPS_PROVIDER, NETWORK_PROVIDER, FUSED_PROVIDER)); }
    public List<String> getProviders(boolean enabledOnly) { return enabledOnly && !isLocationEnabled() ? new ArrayList<String>() : getAllProviders(); }
    public List<String> getProviders(Criteria c, boolean enabledOnly) { return getProviders(enabledOnly); }
    public String getBestProvider(Criteria c, boolean enabledOnly) { return c != null && c.getAccuracy() == Criteria.ACCURACY_COARSE ? NETWORK_PROVIDER : GPS_PROVIDER; }
    public LocationProvider getProvider(String name) { return getAllProviders().contains(name) ? new LocationProvider(name) : null; }
    public boolean hasProvider(String name) { return getAllProviders().contains(name); }
    public boolean isProviderEnabled(String provider) { return isLocationEnabled() && hasProvider(provider); }
    public boolean isLocationEnabled() { return Locations.available() && (Extras.Holder.extras.locationPermission() >= 0); }

    public Location getLastKnownLocation(String provider) {
        check(provider);
        Location l = Locations.last(); if (l != null) l.setProvider(provider);
        return l;
    }

    // ---- listeners ----
    private static final class ToListener implements Locations.Sink {
        final LocationListener l; final Handler h; final Executor e; final String provider;
        ToListener(LocationListener l, Looper looper, Executor e, String provider) { this.l = l; this.e = e; this.provider = provider; h = e == null ? new Handler(looper == null ? Looper.getMainLooper() : looper) : null; }
        void run(Runnable r) { if (e != null) e.execute(r); else h.post(r); }
        public void fix(final Location loc) { run(new Runnable() { public void run() { l.onLocationChanged(loc); } }); }
        public void error(String why) { run(new Runnable() { public void run() { l.onProviderDisabled(provider); } }); }
    }
    private static final class ToIntent implements Locations.Sink {
        final PendingIntent p; ToIntent(PendingIntent p) { this.p = p; }
        public void fix(Location loc) { Intent i = new Intent(); i.putExtra(KEY_LOCATION_CHANGED, loc); try { p.send(Droid.app, 0, i); } catch (PendingIntent.CanceledException e) {} }
        public void error(String why) { Intent i = new Intent(); i.putExtra(KEY_PROVIDER_ENABLED, false); try { p.send(Droid.app, 0, i); } catch (PendingIntent.CanceledException e) {} }
    }
    private void listen(String provider, long minTime, float minDistance, LocationListener l, Looper looper, Executor e, int max) {
        if (l == null) throw new IllegalArgumentException("invalid null listener");
        check(provider);
        Locations.add(l, provider, new ToListener(l, looper, e, provider), accuracyFor(provider), Math.max(minTime, 0), minTime, minDistance, max);
    }
    public void requestLocationUpdates(String provider, long minTime, float minDistance, LocationListener l) { listen(provider, minTime, minDistance, l, Looper.myLooper(), null, 0); }
    public void requestLocationUpdates(String provider, long minTime, float minDistance, LocationListener l, Looper looper) { listen(provider, minTime, minDistance, l, looper, null, 0); }
    public void requestLocationUpdates(String provider, long minTime, float minDistance, Executor e, LocationListener l) { listen(provider, minTime, minDistance, l, null, e, 0); }
    public void requestLocationUpdates(long minTime, float minDistance, Criteria c, LocationListener l, Looper looper) { listen(getBestProvider(c, true), minTime, minDistance, l, looper, null, 0); }
    public void requestLocationUpdates(long minTime, float minDistance, Criteria c, Executor e, LocationListener l) { listen(getBestProvider(c, true), minTime, minDistance, l, null, e, 0); }
    public void requestLocationUpdates(String provider, LocationRequest r, Executor e, LocationListener l) { listen(provider, r.getIntervalMillis(), r.getMinUpdateDistanceMeters(), l, null, e, r.getMaxUpdates() == Integer.MAX_VALUE ? 0 : r.getMaxUpdates()); }
    public void requestLocationUpdates(String provider, long minTime, float minDistance, PendingIntent p) {
        check(provider); Locations.add(p, provider, new ToIntent(p), accuracyFor(provider), minTime, minTime, minDistance, 0);
    }
    public void requestLocationUpdates(long minTime, float minDistance, Criteria c, PendingIntent p) { requestLocationUpdates(getBestProvider(c, true), minTime, minDistance, p); }
    public void requestLocationUpdates(String provider, LocationRequest r, PendingIntent p) { requestLocationUpdates(provider, r.getIntervalMillis(), r.getMinUpdateDistanceMeters(), p); }
    public void requestSingleUpdate(String provider, LocationListener l, Looper looper) { listen(provider, 0, 0, l, looper, null, 1); }
    public void requestSingleUpdate(Criteria c, LocationListener l, Looper looper) { listen(getBestProvider(c, true), 0, 0, l, looper, null, 1); }
    public void requestSingleUpdate(String provider, PendingIntent p) { check(provider); Locations.add(p, provider, new ToIntent(p), accuracyFor(provider), 0, 0, 0, 1); }
    public void requestSingleUpdate(Criteria c, PendingIntent p) { requestSingleUpdate(getBestProvider(c, true), p); }
    public void removeUpdates(LocationListener l) { Locations.remove(l); }
    public void removeUpdates(PendingIntent p) { Locations.remove(p); }
    public void requestFlush(String provider, LocationListener l, int requestCode) { l.onFlushComplete(requestCode); }

    // ---- the rest: no Android-only hardware details on iPhone ----
    public boolean addGpsStatusListener(Object l) { return false; }
    public void removeGpsStatusListener(Object l) {}
    public boolean addNmeaListener(Object l) { return false; }
    public void removeNmeaListener(Object l) {}
    public boolean registerGnssStatusCallback(Object cb) { return false; }
    public boolean registerGnssStatusCallback(Object cb, Handler h) { return false; }
    public boolean registerGnssStatusCallback(Executor e, Object cb) { return false; }
    public void unregisterGnssStatusCallback(Object cb) {}
    public void addProximityAlert(double lat, double lon, float radius, long expiration, PendingIntent p) { Droid.missing("LocationManager.addProximityAlert (geofences)"); }
    public void removeProximityAlert(PendingIntent p) {}
    public void addTestProvider(String name, boolean a, boolean b, boolean c, boolean d, boolean e, boolean f, boolean g, int h, int i) { throw new SecurityException("mock locations aren't available on iPhone"); }
    public void removeTestProvider(String provider) {}
    public void setTestProviderLocation(String provider, Location l) { throw new SecurityException("mock locations aren't available on iPhone"); }
    public void setTestProviderEnabled(String provider, boolean e) {}
    public boolean sendExtraCommand(String provider, String command, Bundle extras) { return false; }
    public String getGnssHardwareModelName() { return null; }
    public int getGnssYearOfHardware() { return 0; }
}
