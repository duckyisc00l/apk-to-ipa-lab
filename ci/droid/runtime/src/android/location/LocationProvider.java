package android.location;

public class LocationProvider {
    public static final int OUT_OF_SERVICE = 0, TEMPORARILY_UNAVAILABLE = 1, AVAILABLE = 2;
    private final String mName;
    LocationProvider(String name) { mName = name; }
    public String getName() { return mName; }
    public boolean meetsCriteria(Criteria c) { return true; }
    public boolean requiresNetwork() { return LocationManager.NETWORK_PROVIDER.equals(mName); }
    public boolean requiresSatellite() { return LocationManager.GPS_PROVIDER.equals(mName); }
    public boolean requiresCell() { return false; }
    public boolean hasMonetaryCost() { return false; }
    public boolean supportsAltitude() { return true; }
    public boolean supportsSpeed() { return true; }
    public boolean supportsBearing() { return true; }
    public int getPowerRequirement() { return Criteria.POWER_MEDIUM; }
    public int getAccuracy() { return LocationManager.GPS_PROVIDER.equals(mName) ? Criteria.ACCURACY_FINE : Criteria.ACCURACY_COARSE; }
}
