package lab.droid.ios;

import java.io.FileDescriptor;
import java.net.InetAddress;
import java.net.SocketException;
import java.nio.ByteBuffer;
import libcore.io.ErrnoException;
import libcore.io.ForwardingOs;
import libcore.io.GaiException;
import libcore.io.Libcore;
import libcore.io.OsConstants;
import libcore.io.StructAddrinfo;

/**
 * The converter's offline setting on iPhone (lab.droid.Offline): every Java connection goes through Libcore.os, as on
 * Android, so this wraps it the way Android's own BlockGuardOs does. A host name that isn't this device's own doesn't
 * resolve (UnknownHostException, "No address associated with hostname", as Android says in airplane mode) and a
 * connection or datagram to an address off this device fails with "Network is unreachable". The device's own address
 * (localhost, 127.0.0.1, ::1) still works, for apps that talk to a server of their own on the phone.
 */
public final class IosOffline {
    public static synchronized void install() {
        if (Libcore.os instanceof Cut) return;
        Libcore.os = new Cut(Libcore.os);
    }

    static boolean local(InetAddress a) { return a == null || a.isLoopbackAddress() || a.isAnyLocalAddress(); }

    static final class Cut extends ForwardingOs {
        Cut(libcore.io.Os os) { super(os); }
        @Override public InetAddress[] getaddrinfo(String host, StructAddrinfo hints) throws GaiException {
            if (host == null || host.equals("localhost") || host.endsWith(".localhost")) return super.getaddrinfo(host, hints);
            throw new GaiException("getaddrinfo", OsConstants.EAI_NODATA);
        }
        @Override public void connect(FileDescriptor fd, InetAddress a, int port) throws ErrnoException, SocketException {
            if (!local(a)) throw new ErrnoException("connect", OsConstants.ENETUNREACH);
            super.connect(fd, a, port);
        }
        @Override public int sendto(FileDescriptor fd, ByteBuffer b, int flags, InetAddress a, int port) throws ErrnoException, SocketException {
            if (a != null && !local(a)) throw new ErrnoException("sendto", OsConstants.ENETUNREACH);
            return super.sendto(fd, b, flags, a, port);
        }
        @Override public int sendto(FileDescriptor fd, byte[] b, int off, int n, int flags, InetAddress a, int port) throws ErrnoException, SocketException {
            if (a != null && !local(a)) throw new ErrnoException("sendto", OsConstants.ENETUNREACH);
            return super.sendto(fd, b, off, n, flags, a, port);
        }
    }

    private IosOffline() {}
}
