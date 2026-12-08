package android.net;
public final class IpPrefix {
    private final java.net.InetAddress mAddr; private final int mLen;
    public IpPrefix(java.net.InetAddress a, int prefixLength) { mAddr = a; mLen = prefixLength; }
    public java.net.InetAddress getAddress() { return mAddr; }
    public int getPrefixLength() { return mLen; }
    public boolean contains(java.net.InetAddress a) { return false; }
}
