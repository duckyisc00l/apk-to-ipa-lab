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
}
