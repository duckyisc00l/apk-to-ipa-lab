package android.webkit;
public class GeolocationPermissions {
    public interface Callback { void invoke(String origin, boolean allow, boolean retain); }
    private static final GeolocationPermissions INSTANCE = new GeolocationPermissions();
    public static GeolocationPermissions getInstance() { return INSTANCE; }
    public void getOrigins(ValueCallback<java.util.Set<String>> cb) { if (cb != null) cb.onReceiveValue(new java.util.HashSet<String>()); }
    public void getAllowed(String origin, ValueCallback<Boolean> cb) { if (cb != null) cb.onReceiveValue(Boolean.FALSE); }
    public void clear(String origin) {}
    public void clearAll() {}
}
