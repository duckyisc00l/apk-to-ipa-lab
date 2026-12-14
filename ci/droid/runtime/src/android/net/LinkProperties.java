package android.net;

import java.util.Collections;
import java.util.List;

public final class LinkProperties {
    public LinkProperties() {}
    public String getInterfaceName() { return "en0"; }
    public List<java.net.InetAddress> getDnsServers() { return Collections.emptyList(); }
    public String getDomains() { return null; }
    public boolean isPrivateDnsActive() { return false; }
    public String getPrivateDnsServerName() { return null; }
    public ProxyInfo getHttpProxy() { return null; }
    public int getMtu() { return 1500; }
    public List<LinkAddress> getLinkAddresses() { return Collections.emptyList(); }
    public List<RouteInfo> getRoutes() { return Collections.emptyList(); }
    public boolean isIpv4Provisioned() { return true; }
    public boolean isIpv6Provisioned() { return false; }
    public java.net.Inet4Address getDhcpServerAddress() { return null; }
    public IpPrefix getNat64Prefix() { return null; }
}
