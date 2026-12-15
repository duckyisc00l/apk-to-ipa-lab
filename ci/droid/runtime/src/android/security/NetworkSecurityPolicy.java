package android.security;

import java.util.Map;
import lab.droid.Droid;
import lab.droid.Res;

/** Whether the app may use plain http: from the manifest's usesCleartextTraffic, as Android decides it (allowed by
 *  default for apps that target Android 8 or lower, refused from Android 9). A network security config file's per-domain
 *  rules aren't read; its presence leaves the manifest's answer. */
public class NetworkSecurityPolicy {
    private static final NetworkSecurityPolicy INSTANCE = new NetworkSecurityPolicy();
    private NetworkSecurityPolicy() { }
    public static NetworkSecurityPolicy getInstance() { return INSTANCE; }
    public boolean isCleartextTrafficPermitted() {
        try {
            Map<String, Object> m = Droid.res.manifest;
            String v = Res.str(m.get("usesCleartextTraffic"));
            if (v != null) return !"false".equals(v);
            String t = Res.str(m.get("targetSdk"));
            return t != null && Integer.parseInt(t) < 28;
        } catch (RuntimeException e) { return false; }
    }
    public boolean isCleartextTrafficPermitted(String hostname) { return isCleartextTrafficPermitted(); }
    public boolean isCertificateTransparencyVerificationRequired(String hostname) { return false; }
}
