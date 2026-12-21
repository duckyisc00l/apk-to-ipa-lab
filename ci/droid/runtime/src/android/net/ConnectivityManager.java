package android.net;

import android.os.Handler;
import java.util.ArrayList;
import lab.droid.Droid;
import lab.droid.Offline;

/**
 * Network status. Reported as online over Wi-Fi, unmetered, which is what an app needs to start its normal work;
 * real connection errors still surface from the requests themselves.
 */
public class ConnectivityManager {
    public static final int TYPE_MOBILE = 0, TYPE_WIFI = 1, TYPE_ETHERNET = 9, TYPE_VPN = 17, TYPE_NONE = -1;
    public static final int RESTRICT_BACKGROUND_STATUS_DISABLED = 1, RESTRICT_BACKGROUND_STATUS_WHITELISTED = 2, RESTRICT_BACKGROUND_STATUS_ENABLED = 3;
    @Deprecated public static final String CONNECTIVITY_ACTION = "android.net.conn.CONNECTIVITY_CHANGE";
    public static final String EXTRA_NO_CONNECTIVITY = "noConnectivity";
    private final ArrayList<NetworkCallback> mCallbacks = new ArrayList<NetworkCallback>();
    public ConnectivityManager() {}

    public static class NetworkCallback {
        public static final int FLAG_INCLUDE_LOCATION_INFO = 1;
        public NetworkCallback() {}
        public NetworkCallback(int flags) {}
        public void onPreCheck(Network n) {}
        public void onAvailable(Network n) {}
        public void onBlockedStatusChanged(Network n, boolean blocked) {}
        public void onLosing(Network n, int maxMsToLive) {}
        public void onLost(Network n) {}
        public void onUnavailable() {}
        public void onCapabilitiesChanged(Network n, NetworkCapabilities c) {}
        public void onLinkPropertiesChanged(Network n, LinkProperties p) {}
    }
    public interface OnNetworkActiveListener { void onNetworkActive(); }

    // with the converter's offline setting, as Android in airplane mode: no network at all (lab.droid.Offline)
    public Network getActiveNetwork() { return Offline.on() ? null : Network.DEFAULT; }
    public Network[] getAllNetworks() { return Offline.on() ? new Network[0] : new Network[] { Network.DEFAULT }; }
    @Deprecated public NetworkInfo getActiveNetworkInfo() { return Offline.on() ? null : new NetworkInfo(TYPE_WIFI, 0, "WIFI", ""); }
    @Deprecated public NetworkInfo getNetworkInfo(int type) { return type == TYPE_WIFI ? getActiveNetworkInfo() : null; }
    @Deprecated public NetworkInfo getNetworkInfo(Network n) { return getActiveNetworkInfo(); }
    @Deprecated public NetworkInfo[] getAllNetworkInfo() { return Offline.on() ? new NetworkInfo[0] : new NetworkInfo[] { getActiveNetworkInfo() }; }
    public NetworkCapabilities getNetworkCapabilities(Network n) { return n == null || Offline.on() ? null : NetworkCapabilities.online(); }
    public LinkProperties getLinkProperties(Network n) { return new LinkProperties(); }
    public boolean isActiveNetworkMetered() { return false; }
    public int getRestrictBackgroundStatus() { return RESTRICT_BACKGROUND_STATUS_DISABLED; }
    public boolean isDefaultNetworkActive() { return !Offline.on(); }
    public boolean bindProcessToNetwork(Network n) { return true; }
    public Network getBoundNetworkForProcess() { return null; }
    public void reportNetworkConnectivity(Network n, boolean hasConnectivity) {}
    public void addDefaultNetworkActiveListener(OnNetworkActiveListener l) {}
    public void removeDefaultNetworkActiveListener(OnNetworkActiveListener l) {}

    private void announce(final NetworkCallback cb, final NetworkRequest req) {
        synchronized (mCallbacks) { mCallbacks.add(cb); }
        if (Offline.on()) return;   // no network comes up; a request with a time limit hears onUnavailable (below)
        Droid.be.post(new Runnable() { public void run() {
            synchronized (mCallbacks) { if (!mCallbacks.contains(cb)) return; }
            NetworkCapabilities c = NetworkCapabilities.online();
            if (req != null && !req.canBeSatisfiedBy(c)) { cb.onUnavailable(); return; }
            cb.onAvailable(Network.DEFAULT);
            cb.onCapabilitiesChanged(Network.DEFAULT, c);
            cb.onLinkPropertiesChanged(Network.DEFAULT, new LinkProperties());
            cb.onBlockedStatusChanged(Network.DEFAULT, false);
        }}, 0);
    }
    public void registerDefaultNetworkCallback(NetworkCallback cb) { announce(cb, null); }
    public void registerDefaultNetworkCallback(NetworkCallback cb, Handler h) { announce(cb, null); }
    public void registerNetworkCallback(NetworkRequest r, NetworkCallback cb) { announce(cb, r); }
    public void registerNetworkCallback(NetworkRequest r, NetworkCallback cb, Handler h) { announce(cb, r); }
    public void registerNetworkCallback(NetworkRequest r, android.app.PendingIntent op) {}
    public void registerBestMatchingNetworkCallback(NetworkRequest r, NetworkCallback cb, Handler h) { announce(cb, r); }
    public void requestNetwork(NetworkRequest r, NetworkCallback cb) { announce(cb, r); }
    public void requestNetwork(NetworkRequest r, NetworkCallback cb, Handler h) { announce(cb, r); }
    public void requestNetwork(NetworkRequest r, final NetworkCallback cb, int timeoutMs) {
        announce(cb, r);
        if (Offline.on()) Droid.be.post(new Runnable() { public void run() { synchronized (mCallbacks) { if (!mCallbacks.contains(cb)) return; } cb.onUnavailable(); } }, Math.max(0, timeoutMs));
    }
    public void unregisterNetworkCallback(NetworkCallback cb) { synchronized (mCallbacks) { mCallbacks.remove(cb); } }
    public void unregisterNetworkCallback(android.app.PendingIntent op) {}
}
