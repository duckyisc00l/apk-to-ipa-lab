package android.net;
public class LinkAddress {
    public static final android.os.Parcelable.Creator<LinkAddress> CREATOR = new android.os.Parcel.lab$Ref<LinkAddress>(LinkAddress.class);
    private final java.net.InetAddress mAddr; private final int mLen;
    public LinkAddress(java.net.InetAddress a, int prefixLength) { mAddr = a; mLen = prefixLength; }
    public java.net.InetAddress getAddress() { return mAddr; }
    public int getPrefixLength() { return mLen; }
    public int getFlags() { return 0; }
    public int getScope() { return 0; }
    public String toString() { return (mAddr == null ? "" : mAddr.getHostAddress()) + "/" + mLen; }
}
