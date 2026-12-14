package android.net;

/** What the current network can do: internet, validated, not metered, Wi-Fi. */
public final class NetworkCapabilities {
    public static final int NET_CAPABILITY_MMS = 0, NET_CAPABILITY_SUPL = 1, NET_CAPABILITY_INTERNET = 12, NET_CAPABILITY_NOT_METERED = 11, NET_CAPABILITY_NOT_RESTRICTED = 13,
        NET_CAPABILITY_TRUSTED = 14, NET_CAPABILITY_NOT_VPN = 15, NET_CAPABILITY_VALIDATED = 16, NET_CAPABILITY_CAPTIVE_PORTAL = 17, NET_CAPABILITY_NOT_ROAMING = 18,
        NET_CAPABILITY_FOREGROUND = 19, NET_CAPABILITY_NOT_CONGESTED = 20, NET_CAPABILITY_NOT_SUSPENDED = 21, NET_CAPABILITY_TEMPORARILY_NOT_METERED = 25;
    public static final int TRANSPORT_CELLULAR = 0, TRANSPORT_WIFI = 1, TRANSPORT_BLUETOOTH = 2, TRANSPORT_ETHERNET = 3, TRANSPORT_VPN = 4;
    private final int[] mCaps; private final int mTransport;
    NetworkCapabilities(int transport, int... caps) { mTransport = transport; mCaps = caps; }
    public NetworkCapabilities() { this(TRANSPORT_WIFI); }
    public NetworkCapabilities(NetworkCapabilities o) { this(o.mTransport, o.mCaps); }
    static NetworkCapabilities online() { return new NetworkCapabilities(TRANSPORT_WIFI, NET_CAPABILITY_INTERNET, NET_CAPABILITY_VALIDATED, NET_CAPABILITY_NOT_METERED,
        NET_CAPABILITY_NOT_RESTRICTED, NET_CAPABILITY_TRUSTED, NET_CAPABILITY_NOT_VPN, NET_CAPABILITY_NOT_ROAMING, NET_CAPABILITY_FOREGROUND, NET_CAPABILITY_NOT_CONGESTED, NET_CAPABILITY_NOT_SUSPENDED); }
    public boolean hasCapability(int c) { for (int x : mCaps) if (x == c) return true; return false; }
    public int[] getCapabilities() { return mCaps.clone(); }
    public boolean hasTransport(int t) { return t == mTransport; }
    public int[] getTransportTypes() { return new int[] { mTransport }; }
    public int getLinkDownstreamBandwidthKbps() { return 100000; }
    public int getLinkUpstreamBandwidthKbps() { return 20000; }
    public int getSignalStrength() { return -50; }
    public NetworkSpecifier getNetworkSpecifier() { return null; }
    public TransportInfo getTransportInfo() { return null; }
}
