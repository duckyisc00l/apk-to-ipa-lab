package android.net.wifi;

/** The connection report: iOS hides SSID, BSSID and MAC from apps, so these read as Android's own "unknown" values. */
public class WifiInfo implements android.os.Parcelable {
    public static final String LINK_SPEED_UNITS = "Mbps", FREQUENCY_UNITS = "MHz";
    public String getSSID() { return "<unknown ssid>"; }
    public String getBSSID() { return "02:00:00:00:00:00"; }
    public String getMacAddress() { return "02:00:00:00:00:00"; }
    public int getRssi() { return -55; }
    public int getLinkSpeed() { return 0; }
    public int getFrequency() { return 0; }
    public int getIpAddress() { return 0; }
    public int getNetworkId() { return -1; }
    public boolean getHiddenSSID() { return false; }
    public android.net.wifi.SupplicantState getSupplicantState() { return SupplicantState.COMPLETED; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}
}
