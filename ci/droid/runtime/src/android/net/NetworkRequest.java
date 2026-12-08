package android.net;

public class NetworkRequest {
    final java.util.Set<Integer> caps = new java.util.HashSet<Integer>(), transports = new java.util.HashSet<Integer>();
    public boolean hasCapability(int c) { return caps.contains(c); }
    public boolean hasTransport(int t) { return transports.contains(t); }
    public int[] getCapabilities() { int[] r = new int[caps.size()]; int i = 0; for (int c : caps) r[i++] = c; return r; }
    public int[] getTransportTypes() { int[] r = new int[transports.size()]; int i = 0; for (int c : transports) r[i++] = c; return r; }
    public boolean canBeSatisfiedBy(NetworkCapabilities nc) {
        for (int c : caps) if (!nc.hasCapability(c)) return false;
        if (transports.isEmpty()) return true;
        for (int t : transports) if (nc.hasTransport(t)) return true;
        return false;
    }
    public static class Builder {
        private final NetworkRequest r = new NetworkRequest();
        public Builder() { r.caps.add(NetworkCapabilities.NET_CAPABILITY_INTERNET); r.caps.add(NetworkCapabilities.NET_CAPABILITY_NOT_RESTRICTED); r.caps.add(NetworkCapabilities.NET_CAPABILITY_TRUSTED); r.caps.add(NetworkCapabilities.NET_CAPABILITY_NOT_VPN); }
        public Builder(NetworkRequest o) { r.caps.addAll(o.caps); r.transports.addAll(o.transports); }
        public Builder addCapability(int c) { r.caps.add(c); return this; }
        public Builder removeCapability(int c) { r.caps.remove(c); return this; }
        public Builder addTransportType(int t) { r.transports.add(t); return this; }
        public Builder removeTransportType(int t) { r.transports.remove(t); return this; }
        public Builder clearCapabilities() { r.caps.clear(); return this; }
        public Builder setNetworkSpecifier(String s) { return this; }
        public Builder setNetworkSpecifier(NetworkSpecifier s) { return this; }
        public Builder setIncludeOtherUidNetworks(boolean b) { return this; }
        public NetworkRequest build() { NetworkRequest n = new NetworkRequest(); n.caps.addAll(r.caps); n.transports.addAll(r.transports); return n; }
    }
}
