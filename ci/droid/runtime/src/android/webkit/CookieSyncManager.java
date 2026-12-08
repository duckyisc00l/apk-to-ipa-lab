package android.webkit;
@Deprecated public final class CookieSyncManager {
    private static final CookieSyncManager INSTANCE = new CookieSyncManager();
    public static CookieSyncManager createInstance(android.content.Context c) { return INSTANCE; }
    public static CookieSyncManager getInstance() { return INSTANCE; }
    public void sync() {} public void startSync() {} public void stopSync() {} public void resetSync() {}
}
