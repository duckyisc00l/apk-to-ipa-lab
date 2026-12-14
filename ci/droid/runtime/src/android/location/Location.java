package android.location;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;

/** A place and time from iPhone's Core Location (through the runtime's location parts). */
public class Location implements Parcelable {
    public static final Parcelable.Creator<Location> CREATOR = new Parcel.lab$Ref<Location>(Location.class);
    public static final int FORMAT_DEGREES = 0, FORMAT_MINUTES = 1, FORMAT_SECONDS = 2;
    private String mProvider;
    private long mTime, mElapsedNanos;
    private double mLat, mLon, mAlt;
    private float mSpeed, mBearing, mAcc, mVAcc, mSpeedAcc, mBearingAcc;
    private boolean mHasAlt, mHasSpeed, mHasBearing, mHasAcc, mHasVAcc, mHasSpeedAcc, mHasBearingAcc, mMock;
    private double mMsl; private float mMslAcc; private boolean mHasMsl, mHasMslAcc;
    private Bundle mExtras;
    public Location(String provider) { mProvider = provider; }
    public Location(Location l) { set(l); }
    public void set(Location l) {
        mProvider = l.mProvider; mTime = l.mTime; mElapsedNanos = l.mElapsedNanos; mLat = l.mLat; mLon = l.mLon; mAlt = l.mAlt; mSpeed = l.mSpeed; mBearing = l.mBearing;
        mAcc = l.mAcc; mVAcc = l.mVAcc; mSpeedAcc = l.mSpeedAcc; mBearingAcc = l.mBearingAcc; mHasAlt = l.mHasAlt; mHasSpeed = l.mHasSpeed; mHasBearing = l.mHasBearing;
        mHasAcc = l.mHasAcc; mHasVAcc = l.mHasVAcc; mHasSpeedAcc = l.mHasSpeedAcc; mHasBearingAcc = l.mHasBearingAcc; mMock = l.mMock;
        mMsl = l.mMsl; mMslAcc = l.mMslAcc; mHasMsl = l.mHasMsl; mHasMslAcc = l.mHasMslAcc; mExtras = l.mExtras == null ? null : new Bundle(l.mExtras);
    }
    public void reset() { set(new Location((String) null)); }
    /** from the runtime's {lat, lon, alt, acc, speed, course, vacc} (-1 = unknown) */
    public static Location lab$of(String provider, double[] v, long timeMs) {
        Location l = new Location(provider);
        l.setLatitude(v[0]); l.setLongitude(v[1]);
        if (v.length > 2 && (v.length <= 6 || v[6] >= 0)) l.setAltitude(v[2]);
        if (v.length > 3 && v[3] >= 0) l.setAccuracy((float) v[3]);
        if (v.length > 4 && v[4] >= 0) l.setSpeed((float) v[4]);
        if (v.length > 5 && v[5] >= 0) l.setBearing((float) v[5]);
        if (v.length > 6 && v[6] >= 0) l.setVerticalAccuracyMeters((float) v[6]);
        l.setTime(timeMs); l.setElapsedRealtimeNanos(SystemClock.elapsedRealtimeNanos() - Math.max(0, System.currentTimeMillis() - timeMs) * 1000000L);
        return l;
    }
    public String getProvider() { return mProvider; }
    public void setProvider(String p) { mProvider = p; }
    public long getTime() { return mTime; }
    public void setTime(long t) { mTime = t; }
    public long getElapsedRealtimeNanos() { return mElapsedNanos; }
    public void setElapsedRealtimeNanos(long n) { mElapsedNanos = n; }
    public long getElapsedRealtimeMillis() { return mElapsedNanos / 1000000L; }
    public long getElapsedRealtimeAgeMillis() { return SystemClock.elapsedRealtime() - getElapsedRealtimeMillis(); }
    public long getElapsedRealtimeAgeMillis(long now) { return now - getElapsedRealtimeMillis(); }
    public double getElapsedRealtimeUncertaintyNanos() { return 0; }
    public void setElapsedRealtimeUncertaintyNanos(double n) {}
    public boolean hasElapsedRealtimeUncertaintyNanos() { return false; }
    public double getLatitude() { return mLat; }
    public void setLatitude(double v) { mLat = v; }
    public double getLongitude() { return mLon; }
    public void setLongitude(double v) { mLon = v; }
    public boolean hasAltitude() { return mHasAlt; }
    public double getAltitude() { return mAlt; }
    public void setAltitude(double v) { mAlt = v; mHasAlt = true; }
    public void removeAltitude() { mAlt = 0; mHasAlt = false; }
    public boolean hasSpeed() { return mHasSpeed; }
    public float getSpeed() { return mSpeed; }
    public void setSpeed(float v) { mSpeed = v; mHasSpeed = true; }
    public void removeSpeed() { mSpeed = 0; mHasSpeed = false; }
    public boolean hasBearing() { return mHasBearing; }
    public float getBearing() { return mBearing; }
    public void setBearing(float v) { while (v < 0) v += 360; while (v >= 360) v -= 360; mBearing = v; mHasBearing = true; }
    public void removeBearing() { mBearing = 0; mHasBearing = false; }
    public boolean hasAccuracy() { return mHasAcc; }
    public float getAccuracy() { return mAcc; }
    public void setAccuracy(float v) { mAcc = v; mHasAcc = true; }
    public void removeAccuracy() { mAcc = 0; mHasAcc = false; }
    public boolean hasVerticalAccuracy() { return mHasVAcc; }
    public float getVerticalAccuracyMeters() { return mVAcc; }
    public void setVerticalAccuracyMeters(float v) { mVAcc = v; mHasVAcc = true; }
    public void removeVerticalAccuracy() { mHasVAcc = false; }
    public boolean hasSpeedAccuracy() { return mHasSpeedAcc; }
    public float getSpeedAccuracyMetersPerSecond() { return mSpeedAcc; }
    public void setSpeedAccuracyMetersPerSecond(float v) { mSpeedAcc = v; mHasSpeedAcc = true; }
    public void removeSpeedAccuracy() { mHasSpeedAcc = false; }
    public boolean hasBearingAccuracy() { return mHasBearingAcc; }
    public float getBearingAccuracyDegrees() { return mBearingAcc; }
    public void setBearingAccuracyDegrees(float v) { mBearingAcc = v; mHasBearingAcc = true; }
    public void removeBearingAccuracy() { mHasBearingAcc = false; }
    public boolean hasMslAltitude() { return mHasMsl; }
    public double getMslAltitudeMeters() { return mMsl; }
    public void setMslAltitudeMeters(double v) { mMsl = v; mHasMsl = true; }
    public void removeMslAltitude() { mHasMsl = false; }
    public boolean hasMslAltitudeAccuracy() { return mHasMslAcc; }
    public float getMslAltitudeAccuracyMeters() { return mMslAcc; }
    public void setMslAltitudeAccuracyMeters(float v) { mMslAcc = v; mHasMslAcc = true; }
    public void removeMslAltitudeAccuracy() { mHasMslAcc = false; }
    public boolean isFromMockProvider() { return mMock; }
    public boolean isMock() { return mMock; }
    public void setMock(boolean m) { mMock = m; }
    public boolean isComplete() { return mProvider != null && mHasAcc && mTime != 0 && mElapsedNanos != 0; }
    public Bundle getExtras() { return mExtras; }
    public void setExtras(Bundle b) { mExtras = b == null ? null : new Bundle(b); }
    public float distanceTo(Location d) { float[] r = new float[2]; computeDistanceAndBearing(mLat, mLon, d.mLat, d.mLon, r); return r[0]; }
    public float bearingTo(Location d) { float[] r = new float[2]; computeDistanceAndBearing(mLat, mLon, d.mLat, d.mLon, r); return r[1]; }
    public static void distanceBetween(double lat1, double lon1, double lat2, double lon2, float[] results) {
        if (results == null || results.length < 1) throw new IllegalArgumentException("results is null or has length < 1");
        float[] r = new float[2]; computeDistanceAndBearing(lat1, lon1, lat2, lon2, r);
        results[0] = r[0]; if (results.length > 1) results[1] = r[1]; if (results.length > 2) results[2] = r[1];
    }
    /** great-circle distance (haversine, Earth radius 6371008.8 m) and initial bearing */
    private static void computeDistanceAndBearing(double lat1, double lon1, double lat2, double lon2, float[] r) {
        double p1 = Math.toRadians(lat1), p2 = Math.toRadians(lat2), dp = p2 - p1, dl = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dp / 2) * Math.sin(dp / 2) + Math.cos(p1) * Math.cos(p2) * Math.sin(dl / 2) * Math.sin(dl / 2);
        r[0] = (float) (6371008.8 * 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a)));
        double y = Math.sin(dl) * Math.cos(p2), x = Math.cos(p1) * Math.sin(p2) - Math.sin(p1) * Math.cos(p2) * Math.cos(dl);
        r[1] = (float) Math.toDegrees(Math.atan2(y, x));
    }
    public static String convert(double c, int fmt) {
        StringBuilder sb = new StringBuilder(); if (c < 0) { sb.append('-'); c = -c; }
        java.text.DecimalFormat df = new java.text.DecimalFormat("###.#####", java.text.DecimalFormatSymbols.getInstance(java.util.Locale.US));
        if (fmt == FORMAT_MINUTES || fmt == FORMAT_SECONDS) {
            int deg = (int) Math.floor(c); sb.append(deg).append(':'); c = (c - deg) * 60;
            if (fmt == FORMAT_SECONDS) { int min = (int) Math.floor(c); sb.append(min).append(':'); c = (c - min) * 60; }
        }
        return sb.append(df.format(c)).toString();
    }
    public static double convert(String s) {
        boolean neg = s.startsWith("-"); if (neg) s = s.substring(1);
        String[] p = s.split(":"); double v = 0, div = 1;
        for (String x : p) { v += Double.parseDouble(x) / div; div *= 60; }
        return neg ? -v : v;
    }
    @Override public String toString() { return "Location[" + mProvider + " " + String.format(java.util.Locale.US, "%.6f,%.6f", mLat, mLon) + (mHasAcc ? " hAcc=" + mAcc : "") + " et=" + mElapsedNanos + "]"; }
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel p, int f) { p.lab$put(new Location(this)); }
}
