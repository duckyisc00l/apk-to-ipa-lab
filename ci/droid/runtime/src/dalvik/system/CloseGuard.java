package dalvik.system;

/** Android's leak detector for unclosed resources. Off here, as on a release Android build: open/close/warnIfOpen do nothing. */
public final class CloseGuard {
    public interface Reporter { void report(String message, Throwable allocationSite); }
    private static final CloseGuard NOOP = new CloseGuard();
    private static volatile Reporter sReporter = new Reporter() { public void report(String m, Throwable t) {} };
    private String mSite;
    public static CloseGuard get() { return new CloseGuard(); }
    public static void setEnabled(boolean e) {}
    public static boolean isEnabled() { return false; }
    public static void setReporter(Reporter r) { if (r != null) sReporter = r; }
    public static Reporter getReporter() { return sReporter; }
    public void open(String closer) { mSite = closer; }
    public void close() { mSite = null; }
    public void warnIfOpen() {}
}
