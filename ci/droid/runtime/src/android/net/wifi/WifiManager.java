package android.net.wifi;

import java.util.Collections;
import java.util.List;

/** Wi-Fi as an iPhone app sees it: no control over the radio, so reads report "on, connected" and locks are bookkeeping. */
public class WifiManager {
    public static final int WIFI_MODE_FULL = 1, WIFI_MODE_SCAN_ONLY = 2, WIFI_MODE_FULL_HIGH_PERF = 3, WIFI_MODE_FULL_LOW_LATENCY = 4;
    public static final int WIFI_STATE_DISABLING = 0, WIFI_STATE_DISABLED = 1, WIFI_STATE_ENABLING = 2, WIFI_STATE_ENABLED = 3, WIFI_STATE_UNKNOWN = 4;
    public static final String WIFI_STATE_CHANGED_ACTION = "android.net.wifi.WIFI_STATE_CHANGED", NETWORK_STATE_CHANGED_ACTION = "android.net.wifi.STATE_CHANGE",
            SCAN_RESULTS_AVAILABLE_ACTION = "android.net.wifi.SCAN_RESULTS", EXTRA_WIFI_STATE = "wifi_state", EXTRA_NETWORK_INFO = "networkInfo", ACTION_PICK_WIFI_NETWORK = "android.net.wifi.PICK_WIFI_NETWORK";

    public class WifiLock {
        private int mCount; private boolean mRefCounted = true; private final String mTag;
        WifiLock(String tag) { mTag = tag; }
        public void acquire() { mCount++; }
        public void release() { if (mRefCounted) { if (mCount > 0) mCount--; } else mCount = 0; }
        public void setReferenceCounted(boolean r) { mRefCounted = r; }
        public boolean isHeld() { return mCount > 0; }
        public void setWorkSource(android.os.WorkSource ws) {}
        public String toString() { return "WifiLock{" + mTag + "}"; }
    }
    public class MulticastLock {
        private int mCount; private boolean mRefCounted = true;
        public void acquire() { mCount++; }
        public void release() { if (mRefCounted) { if (mCount > 0) mCount--; } else mCount = 0; }
        public void setReferenceCounted(boolean r) { mRefCounted = r; }
        public boolean isHeld() { return mCount > 0; }
    }

    public WifiLock createWifiLock(int mode, String tag) { return new WifiLock(tag); }
    public WifiLock createWifiLock(String tag) { return new WifiLock(tag); }
    public MulticastLock createMulticastLock(String tag) { return new MulticastLock(); }
    public boolean isWifiEnabled() { return true; }
    public int getWifiState() { return WIFI_STATE_ENABLED; }
    public boolean setWifiEnabled(boolean e) { return false; }
    public WifiInfo getConnectionInfo() { return new WifiInfo(); }
    public List<ScanResult> getScanResults() { return Collections.emptyList(); }
    public boolean startScan() { return false; }
    public boolean is5GHzBandSupported() { return true; }
    public boolean isScanAlwaysAvailable() { return false; }
    public static int calculateSignalLevel(int rssi, int numLevels) { if (rssi <= -100) return 0; if (rssi >= -55) return numLevels - 1; return (int) ((rssi + 100) * (numLevels - 1) / 45f); }
    public int calculateSignalLevel(int rssi) { return calculateSignalLevel(rssi, 5); }
    public int getMaxSignalLevel() { return 4; }
    public static int compareSignalLevel(int a, int b) { return a - b; }
    public android.net.DhcpInfo getDhcpInfo() { return new android.net.DhcpInfo(); }
    public boolean isScanThrottleEnabled() { return true; }
}
