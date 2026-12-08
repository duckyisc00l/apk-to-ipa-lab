package android.util;

/** The public face of Android's leak detector (API 30). Off here, as on a release build. */
public final class CloseGuard {
    private final dalvik.system.CloseGuard mGuard = dalvik.system.CloseGuard.get();
    public CloseGuard() {}
    public void open(String closeMethodName) { mGuard.open(closeMethodName); }
    public void close() { mGuard.close(); }
    public void warnIfOpen() { mGuard.warnIfOpen(); }
}
