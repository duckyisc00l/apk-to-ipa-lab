package lab.j8.ssl;

import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLSession;

/** javax.net.ssl.ExtendedSSLSession, which MobiVM's runtime lacks (Rewrite points apps here). MobiVM's own sessions
 *  are plain SSLSessions, so an app's "instanceof ExtendedSSLSession" test is false and it takes its older path. */
public abstract class ExtendedSSLSession implements SSLSession {
    public ExtendedSSLSession() {}
    public abstract String[] getLocalSupportedSignatureAlgorithms();
    public abstract String[] getPeerSupportedSignatureAlgorithms();
    public List<SNIServerName> getRequestedServerNames() { throw new UnsupportedOperationException(); }
    public List<byte[]> getStatusResponses() { return Collections.emptyList(); }
}
