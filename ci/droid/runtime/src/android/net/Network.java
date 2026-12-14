package android.net;

/** The device's one network, as the app sees it. */
public class Network {
    public static final android.os.Parcelable.Creator<Network> CREATOR = new android.os.Parcel.lab$Ref<Network>(Network.class);
    static final Network DEFAULT = new Network(100);
    private final int mId;
    Network(int id) { mId = id; }
    public long getNetworkHandle() { return mId; }
    public java.net.URLConnection openConnection(java.net.URL url) throws java.io.IOException { return url.openConnection(); }
    public java.net.InetAddress[] getAllByName(String host) throws java.net.UnknownHostException { return java.net.InetAddress.getAllByName(host); }
    public java.net.InetAddress getByName(String host) throws java.net.UnknownHostException { return java.net.InetAddress.getByName(host); }
    public javax.net.SocketFactory getSocketFactory() { return javax.net.SocketFactory.getDefault(); }
    public void bindSocket(java.net.Socket s) {}
    @Override public boolean equals(Object o) { return o instanceof Network && ((Network) o).mId == mId; }
    @Override public int hashCode() { return mId * 11; }
    @Override public String toString() { return String.valueOf(mId); }
}
