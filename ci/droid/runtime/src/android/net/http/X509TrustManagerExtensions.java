package android.net.http;

import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.X509TrustManager;

/** Checks a server's chain with the given trust manager (the platform's on iPhone); the chain checked is the chain returned. */
public class X509TrustManagerExtensions {
    private final X509TrustManager mTm;
    public X509TrustManagerExtensions(X509TrustManager tm) { if (tm == null) throw new IllegalArgumentException("tm is null"); mTm = tm; }
    public List<X509Certificate> checkServerTrusted(X509Certificate[] chain, String authType, String host) throws CertificateException {
        mTm.checkServerTrusted(chain, authType); return Arrays.asList(chain);
    }
    public boolean isUserAddedCertificate(X509Certificate cert) { return false; }
    public boolean isSameTrustConfiguration(String a, String b) { return true; }
}
