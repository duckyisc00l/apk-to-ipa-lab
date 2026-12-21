package lab.droid.headless;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Collections;
import java.util.List;

/**
 * The converter's offline setting on the Linux test bench (lab.droid.Offline). The iPhone build cuts connections at the
 * system-call layer (lab.droid.ios.IosOffline); the bench's Java has no such layer to wrap, so every connection that
 * asks Java's proxy settings (HTTP clients, sockets) is sent to a proxy that isn't there, and fails as a phone with no
 * network would. The device's own address still works.
 */
public final class HeadlessOffline {
    public static void install() {
        final ProxySelector old = ProxySelector.getDefault();
        final Proxy nowhere = new Proxy(Proxy.Type.SOCKS, InetSocketAddress.createUnresolved("127.0.0.1", 1));
        ProxySelector.setDefault(new ProxySelector() {
            @Override public List<Proxy> select(URI u) {
                String h = u == null ? null : u.getHost();
                if (h != null && (h.equals("localhost") || h.startsWith("127.") || h.equals("::1") || h.equals("[::1]"))) return old != null ? old.select(u) : Collections.singletonList(Proxy.NO_PROXY);
                return Collections.singletonList(nowhere);
            }
            @Override public void connectFailed(URI u, SocketAddress a, IOException e) {}
        });
    }
    private HeadlessOffline() {}
}
