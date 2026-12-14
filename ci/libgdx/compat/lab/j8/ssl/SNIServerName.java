package lab.j8.ssl;

import java.util.Arrays;

/** javax.net.ssl.SNIServerName, which MobiVM's runtime lacks (Rewrite points apps here). MobiVM's TLS sends the host
 *  name it connects to by itself, so these values are kept for the app's own use only. */
public abstract class SNIServerName {
    private final int type; private final byte[] encoded;
    protected SNIServerName(int type, byte[] encoded) {
        if (type < 0 || type > 255) throw new IllegalArgumentException("Server name type out of range");
        if (encoded == null) throw new NullPointerException();
        this.type = type; this.encoded = encoded.clone();
    }
    public final int getType() { return type; }
    public final byte[] getEncoded() { return encoded.clone(); }
    @Override public boolean equals(Object o) { return o instanceof SNIServerName && getClass() == o.getClass() && type == ((SNIServerName) o).type && Arrays.equals(encoded, ((SNIServerName) o).encoded); }
    @Override public int hashCode() { return 17 * type + Arrays.hashCode(encoded); }
    @Override public String toString() { return type == StandardConstants.SNI_HOST_NAME ? "type=host_name (0)" : "type=(" + type + ")"; }
}
