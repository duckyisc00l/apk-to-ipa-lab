package lab.j8.ssl;

import java.net.Socket;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.X509TrustManager;

/** javax.net.ssl.X509ExtendedTrustManager, which MobiVM's runtime lacks (Rewrite points apps here), so an app's own
 *  trust manager that extends it still loads. MobiVM's TLS calls the two-argument checks every X509TrustManager has,
 *  which such a subclass must implement as well, so no certificate check is skipped. */
public abstract class X509ExtendedTrustManager implements X509TrustManager {
    protected X509ExtendedTrustManager() {}
    public abstract void checkClientTrusted(X509Certificate[] chain, String authType, Socket socket) throws CertificateException;
    public abstract void checkServerTrusted(X509Certificate[] chain, String authType, Socket socket) throws CertificateException;
    public abstract void checkClientTrusted(X509Certificate[] chain, String authType, SSLEngine engine) throws CertificateException;
    public abstract void checkServerTrusted(X509Certificate[] chain, String authType, SSLEngine engine) throws CertificateException;
}
