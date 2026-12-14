package android.webkit;
public class WebStorage {
    private static final WebStorage INSTANCE = new WebStorage();
    public static WebStorage getInstance() { return INSTANCE; }
    public void deleteAllData() {}
    public void deleteOrigin(String origin) {}
    public void getOrigins(ValueCallback<java.util.Map> cb) { if (cb != null) cb.onReceiveValue(new java.util.HashMap()); }
}
