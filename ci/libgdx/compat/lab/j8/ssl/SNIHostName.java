package lab.j8.ssl;

import java.net.IDN;
import java.nio.charset.Charset;
import java.util.regex.Pattern;

/** javax.net.ssl.SNIHostName, which MobiVM's runtime lacks (Rewrite points apps here). */
public final class SNIHostName extends SNIServerName {
    private static final Charset ASCII = Charset.forName("US-ASCII");
    private final String hostname;
    public SNIHostName(String hostname) {
        super(StandardConstants.SNI_HOST_NAME, ascii(hostname).getBytes(ASCII));
        this.hostname = ascii(hostname);
        if (this.hostname.isEmpty() || this.hostname.endsWith(".")) throw new IllegalArgumentException("Server name value of host_name cannot have the trailing dot");
    }
    public SNIHostName(byte[] encoded) { super(StandardConstants.SNI_HOST_NAME, encoded); this.hostname = IDN.toASCII(new String(encoded, ASCII)); }
    private static String ascii(String h) { if (h == null) throw new NullPointerException(); return IDN.toASCII(h, IDN.USE_STD3_ASCII_RULES); }
    public String getAsciiName() { return hostname; }
    public static SNIMatcher createSNIMatcher(String regex) {
        if (regex == null) throw new NullPointerException();
        final Pattern p = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
        return new SNIMatcher(StandardConstants.SNI_HOST_NAME) {
            public boolean matches(SNIServerName n) {
                if (n.getType() != StandardConstants.SNI_HOST_NAME) throw new IllegalArgumentException();
                String h = n instanceof SNIHostName ? ((SNIHostName) n).getAsciiName() : new SNIHostName(n.getEncoded()).getAsciiName();
                return p.matcher(h).matches() || p.matcher(IDN.toUnicode(h)).matches();
            }
        };
    }
    @Override public boolean equals(Object o) { return o instanceof SNIHostName && hostname.equalsIgnoreCase(((SNIHostName) o).hostname); }
    @Override public int hashCode() { return 527 + hostname.toUpperCase(java.util.Locale.ENGLISH).hashCode(); }
    @Override public String toString() { return "type=host_name (0), value=" + hostname; }
}
