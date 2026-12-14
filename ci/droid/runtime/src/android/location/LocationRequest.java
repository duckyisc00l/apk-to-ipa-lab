package android.location;

/** android.location.LocationRequest (API 31): what LocationManager.requestLocationUpdates takes. */
public final class LocationRequest implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<LocationRequest> CREATOR = new android.os.Parcel.lab$Ref<LocationRequest>(LocationRequest.class);
    public static final long PASSIVE_INTERVAL = Long.MAX_VALUE;
    public static final int QUALITY_HIGH_ACCURACY = 100, QUALITY_BALANCED_POWER_ACCURACY = 102, QUALITY_LOW_POWER = 104;
    private final long mInterval, mMinInterval, mDuration, mMaxDelay; private final int mQuality, mMax; private final float mMinDistance;
    private LocationRequest(Builder b) { mInterval = b.interval; mMinInterval = b.minInterval < 0 ? b.interval : b.minInterval; mDuration = b.duration; mMaxDelay = b.maxDelay; mQuality = b.quality; mMax = b.max; mMinDistance = b.minDistance; }
    public long getIntervalMillis() { return mInterval; }
    public long getMinUpdateIntervalMillis() { return mMinInterval; }
    public long getDurationMillis() { return mDuration; }
    public long getMaxUpdateDelayMillis() { return mMaxDelay; }
    public int getQuality() { return mQuality; }
    public int getMaxUpdates() { return mMax; }
    public float getMinUpdateDistanceMeters() { return mMinDistance; }
    public boolean isLocationSettingsIgnored() { return false; }
    public boolean isLowPower() { return mQuality == QUALITY_LOW_POWER; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); }
    public static final class Builder {
        long interval, minInterval = -1, duration = Long.MAX_VALUE, maxDelay; int quality = QUALITY_BALANCED_POWER_ACCURACY, max = Integer.MAX_VALUE; float minDistance;
        public Builder(long intervalMillis) { interval = intervalMillis; }
        public Builder(LocationRequest r) { interval = r.mInterval; minInterval = r.mMinInterval; duration = r.mDuration; maxDelay = r.mMaxDelay; quality = r.mQuality; max = r.mMax; minDistance = r.mMinDistance; }
        public Builder setIntervalMillis(long v) { interval = v; return this; }
        public Builder setMinUpdateIntervalMillis(long v) { minInterval = v; return this; }
        public Builder clearMinUpdateIntervalMillis() { minInterval = -1; return this; }
        public Builder setDurationMillis(long v) { duration = v; return this; }
        public Builder setMaxUpdateDelayMillis(long v) { maxDelay = v; return this; }
        public Builder setQuality(int q) { quality = q; return this; }
        public Builder setMaxUpdates(int m) { max = m; return this; }
        public Builder setMinUpdateDistanceMeters(float d) { minDistance = d; return this; }
        public LocationRequest build() { return new LocationRequest(this); }
    }
}
