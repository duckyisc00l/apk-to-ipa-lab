package lab.j8.ssl;

/** javax.net.ssl.SNIMatcher, which MobiVM's runtime lacks (Rewrite points apps here). */
public abstract class SNIMatcher {
    private final int type;
    protected SNIMatcher(int type) {
        if (type < 0 || type > 255) throw new IllegalArgumentException("Server name type out of range");
        this.type = type;
    }
    public final int getType() { return type; }
    public abstract boolean matches(SNIServerName serverName);
}
