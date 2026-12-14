package android.net.nsd;

import android.os.Parcel;
import android.os.Parcelable;
import java.net.InetAddress;
import java.util.*;

/** A service on the local network (name, type, host, port, TXT attributes). */
public final class NsdServiceInfo implements Parcelable {
    private String mName, mType; private InetAddress mHost; private int mPort;
    private final Map<String, byte[]> mAttrs = new LinkedHashMap<String, byte[]>();
    private android.net.Network mNetwork;
    public NsdServiceInfo() {}
    public String getServiceName() { return mName; }
    public void setServiceName(String s) { mName = s; }
    public String getServiceType() { return mType; }
    public void setServiceType(String s) { mType = s; }
    public InetAddress getHost() { return mHost; }
    public void setHost(InetAddress h) { mHost = h; }
    public List<InetAddress> getHostAddresses() { return mHost == null ? Collections.<InetAddress>emptyList() : Collections.singletonList(mHost); }
    public void setHostAddresses(List<InetAddress> l) { mHost = l == null || l.isEmpty() ? null : l.get(0); }
    public int getPort() { return mPort; }
    public void setPort(int p) { mPort = p; }
    public android.net.Network getNetwork() { return mNetwork; }
    public void setNetwork(android.net.Network n) { mNetwork = n; }
    public void setAttribute(String key, String value) { setAttribute(key, value == null ? null : value.getBytes(java.nio.charset.StandardCharsets.UTF_8)); }
    public void setAttribute(String key, byte[] value) {
        if (key == null || key.isEmpty() || key.indexOf('=') >= 0) throw new IllegalArgumentException("Key cannot be empty or contain '='");
        mAttrs.put(key, value);
    }
    public void removeAttribute(String key) { mAttrs.remove(key); }
    public Map<String, byte[]> getAttributes() { return Collections.unmodifiableMap(mAttrs); }
    public Set<String> getSubtypes() { return Collections.emptySet(); }
    public void setSubtypes(Set<String> s) { }
    @Override public String toString() { return "name: " + mName + ", type: " + mType + ", host: " + mHost + ", port: " + mPort; }
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel p, int flags) { p.lab$put(this); }
    public static final Creator<NsdServiceInfo> CREATOR = new Creator<NsdServiceInfo>() {
        public NsdServiceInfo createFromParcel(Parcel p) { Object o = p.lab$take(); return o instanceof NsdServiceInfo ? (NsdServiceInfo) o : new NsdServiceInfo(); }
        public NsdServiceInfo[] newArray(int n) { return new NsdServiceInfo[n]; }
    };
}
