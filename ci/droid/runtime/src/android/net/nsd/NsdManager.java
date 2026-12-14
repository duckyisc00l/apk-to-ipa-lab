package android.net.nsd;

import java.util.*;
import lab.droid.Droid;

/**
 * Finding and announcing services on the local network (mDNS / Bonjour). Here a search starts and finds nothing, and
 * an announced service is reported as registered without being sent out: iPhone apps reach Bonjour only with a
 * local-network permission and Apple's own API, which this runtime doesn't wire up yet. Callbacks come on the main
 * thread, after the call returns, as on Android.
 */
public final class NsdManager {
    public static final int PROTOCOL_DNS_SD = 1;
    public static final int FAILURE_INTERNAL_ERROR = 0, FAILURE_ALREADY_ACTIVE = 3, FAILURE_MAX_LIMIT = 4, FAILURE_OPERATION_NOT_RUNNING = 5, FAILURE_BAD_PARAMETERS = 6;
    public static final String ACTION_NSD_STATE_CHANGED = "android.net.nsd.STATE_CHANGED", EXTRA_NSD_STATE = "nsd_state";
    public static final int NSD_STATE_DISABLED = 1, NSD_STATE_ENABLED = 2;

    public interface DiscoveryListener {
        void onStartDiscoveryFailed(String serviceType, int errorCode);
        void onStopDiscoveryFailed(String serviceType, int errorCode);
        void onDiscoveryStarted(String serviceType);
        void onDiscoveryStopped(String serviceType);
        void onServiceFound(NsdServiceInfo serviceInfo);
        void onServiceLost(NsdServiceInfo serviceInfo);
    }
    public interface RegistrationListener {
        void onRegistrationFailed(NsdServiceInfo serviceInfo, int errorCode);
        void onUnregistrationFailed(NsdServiceInfo serviceInfo, int errorCode);
        void onServiceRegistered(NsdServiceInfo serviceInfo);
        void onServiceUnregistered(NsdServiceInfo serviceInfo);
    }
    public interface ResolveListener {
        void onResolveFailed(NsdServiceInfo serviceInfo, int errorCode);
        void onServiceResolved(NsdServiceInfo serviceInfo);
    }
    public interface ServiceInfoCallback {
        void onServiceInfoCallbackRegistrationFailed(int errorCode);
        void onServiceUpdated(NsdServiceInfo serviceInfo);
        void onServiceLost();
        void onServiceInfoCallbackUnregistered();
    }

    private final Map<Object, String> mActive = new IdentityHashMap<Object, String>();
    private static boolean sTold;
    private static void tell() { if (!sTold) { sTold = true; Droid.missing("NsdManager: local network service discovery isn't connected on iPhone yet; searches find nothing"); } }
    private static void post(Runnable r) { if (Droid.be != null) Droid.be.post(r, 0); else r.run(); }

    public void discoverServices(final String serviceType, int protocolType, final DiscoveryListener l) {
        if (l == null || serviceType == null || serviceType.isEmpty()) throw new IllegalArgumentException("listener and service type are required");
        synchronized (mActive) { if (mActive.containsKey(l)) throw new IllegalArgumentException("listener already in use"); mActive.put(l, serviceType); }
        tell();
        post(new Runnable() { public void run() { l.onDiscoveryStarted(serviceType); } });
    }
    public void discoverServices(String serviceType, int protocolType, android.net.Network network, java.util.concurrent.Executor e, DiscoveryListener l) { discoverServices(serviceType, protocolType, l); }
    public void discoverServices(String serviceType, int protocolType, android.net.NetworkRequest req, java.util.concurrent.Executor e, DiscoveryListener l) { discoverServices(serviceType, protocolType, l); }
    public void stopServiceDiscovery(final DiscoveryListener l) {
        final String type; synchronized (mActive) { type = mActive.remove(l); }
        if (type == null) throw new IllegalArgumentException("listener not registered");
        post(new Runnable() { public void run() { l.onDiscoveryStopped(type); } });
    }
    public void registerService(final NsdServiceInfo info, int protocolType, final RegistrationListener l) {
        if (l == null || info == null) throw new IllegalArgumentException("listener and service info are required");
        synchronized (mActive) { if (mActive.containsKey(l)) throw new IllegalArgumentException("listener already in use"); mActive.put(l, String.valueOf(info.getServiceType())); }
        tell();
        post(new Runnable() { public void run() { l.onServiceRegistered(info); } });
    }
    public void registerService(NsdServiceInfo info, int protocolType, java.util.concurrent.Executor e, RegistrationListener l) { registerService(info, protocolType, l); }
    public void unregisterService(final RegistrationListener l) {
        synchronized (mActive) { if (mActive.remove(l) == null) throw new IllegalArgumentException("listener not registered"); }
        post(new Runnable() { public void run() { l.onServiceUnregistered(new NsdServiceInfo()); } });
    }
    public void resolveService(final NsdServiceInfo info, final ResolveListener l) {
        post(new Runnable() { public void run() { l.onResolveFailed(info, FAILURE_INTERNAL_ERROR); } });
    }
    public void resolveService(NsdServiceInfo info, java.util.concurrent.Executor e, ResolveListener l) { resolveService(info, l); }
    public void stopServiceResolution(ResolveListener l) { }
    public void registerServiceInfoCallback(NsdServiceInfo info, java.util.concurrent.Executor e, final ServiceInfoCallback cb) {
        post(new Runnable() { public void run() { cb.onServiceInfoCallbackRegistrationFailed(FAILURE_INTERNAL_ERROR); } });
    }
    public void unregisterServiceInfoCallback(ServiceInfoCallback cb) { }
}
