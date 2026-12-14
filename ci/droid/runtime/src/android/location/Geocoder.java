package android.location;

import android.content.Context;
import java.io.IOException;
import java.util.*;
import lab.droid.Extras;

/** Addresses from iPhone's geocoder (Core Location's CLGeocoder, Apple Maps data). */
public final class Geocoder {
    public interface GeocodeListener { void onGeocode(List<Address> addresses); default void onError(String message) {} }
    private final Locale mLocale;
    public Geocoder(Context c) { this(c, Locale.getDefault()); }
    public Geocoder(Context c, Locale l) { mLocale = l; }
    public static boolean isPresent() { return Extras.Holder.extras != null; }
    private List<Address> run(String q, double lat, double lon, int max) throws IOException {
        Extras x = Extras.Holder.extras;
        if (x == null) throw new IOException("Geocoder not available");
        List<String[]> r = x.geocode(q, lat, lon, max);
        if (r == null) throw new IOException("Geocoder failed (no network?)");
        List<Address> out = new ArrayList<Address>();
        for (String[] a : r) { if (out.size() >= Math.max(1, max)) break; out.add(Address.lab$of(a, mLocale)); }
        return out;
    }
    public List<Address> getFromLocation(double lat, double lon, int max) throws IOException {
        if (lat < -90 || lat > 90 || lon < -180 || lon > 180) throw new IllegalArgumentException("latitude or longitude out of range");
        return run(null, lat, lon, max);
    }
    public List<Address> getFromLocationName(String name, int max) throws IOException {
        if (name == null) throw new IllegalArgumentException("locationName == null");
        return run(name, Double.NaN, Double.NaN, max);
    }
    public List<Address> getFromLocationName(String name, int max, double llLat, double llLon, double urLat, double urLon) throws IOException {
        return getFromLocationName(name, max);
    }
    public void getFromLocation(final double lat, final double lon, final int max, final GeocodeListener l) { async(null, lat, lon, max, l); }
    public void getFromLocationName(String name, int max, GeocodeListener l) { async(name, Double.NaN, Double.NaN, max, l); }
    public void getFromLocationName(String name, int max, double a, double b, double c, double d, GeocodeListener l) { async(name, Double.NaN, Double.NaN, max, l); }
    private void async(final String q, final double lat, final double lon, final int max, final GeocodeListener l) {
        new Thread(new Runnable() { public void run() {
            try { l.onGeocode(Geocoder.this.run(q, lat, lon, max)); } catch (Throwable t) { l.onError(String.valueOf(t.getMessage())); }
        }}, "geocoder").start();
    }
}
