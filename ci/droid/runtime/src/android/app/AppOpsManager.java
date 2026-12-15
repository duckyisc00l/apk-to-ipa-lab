package android.app;

/** App-ops: every operation an app asks about is allowed for that app itself (iOS asks the person, through the permission parts). */
public class AppOpsManager {
    public static final int MODE_ALLOWED = 0, MODE_IGNORED = 1, MODE_ERRORED = 2, MODE_DEFAULT = 3, MODE_FOREGROUND = 4;
    public static final String OPSTR_GET_USAGE_STATS = "android:get_usage_stats", OPSTR_SYSTEM_ALERT_WINDOW = "android:system_alert_window",
            OPSTR_PICTURE_IN_PICTURE = "android:picture_in_picture", OPSTR_COARSE_LOCATION = "android:coarse_location", OPSTR_FINE_LOCATION = "android:fine_location",
            OPSTR_CAMERA = "android:camera", OPSTR_RECORD_AUDIO = "android:record_audio", OPSTR_MANAGE_EXTERNAL_STORAGE = "android:manage_external_storage",
            OPSTR_MOCK_LOCATION = "android:mock_location", OPSTR_WRITE_SETTINGS = "android:write_settings";
    public interface OnOpChangedListener { void onOpChanged(String op, String packageName); }
    /** usage stats, drawing over other apps and the like are things an iPhone app can't have: those say "ignored" */
    private static int mode(String op) {
        if (op == null) return MODE_ALLOWED;
        if (op.equals(OPSTR_GET_USAGE_STATS) || op.equals(OPSTR_SYSTEM_ALERT_WINDOW) || op.equals(OPSTR_MANAGE_EXTERNAL_STORAGE)
                || op.equals(OPSTR_MOCK_LOCATION) || op.equals(OPSTR_WRITE_SETTINGS)) return MODE_IGNORED;
        return MODE_ALLOWED;
    }
    public int checkOpNoThrow(String op, int uid, String pkg) { return mode(op); }
    public int checkOp(String op, int uid, String pkg) { return mode(op); }
    public int unsafeCheckOpNoThrow(String op, int uid, String pkg) { return mode(op); }
    public int unsafeCheckOp(String op, int uid, String pkg) { return mode(op); }
    public int unsafeCheckOpRawNoThrow(String op, int uid, String pkg) { return mode(op); }
    public int noteOpNoThrow(String op, int uid, String pkg) { return mode(op); }
    public int noteOpNoThrow(String op, int uid, String pkg, String tag, String msg) { return mode(op); }
    public int noteOp(String op, int uid, String pkg) { return mode(op); }
    public int noteOp(String op, int uid, String pkg, String tag, String msg) { return mode(op); }
    public int noteProxyOpNoThrow(String op, String pkg) { return mode(op); }
    public int noteProxyOpNoThrow(String op, String pkg, int uid) { return mode(op); }
    public int noteProxyOpNoThrow(String op, String pkg, int uid, String tag, String msg) { return mode(op); }
    public int startOpNoThrow(String op, int uid, String pkg) { return mode(op); }
    public void finishOp(String op, int uid, String pkg) {}
    public void checkPackage(int uid, String pkg) {}
    public static String permissionToOp(String permission) { return permission == null ? null : "android:" + permission.substring(permission.lastIndexOf('.') + 1).toLowerCase(); }
    public void startWatchingMode(String op, String pkg, OnOpChangedListener l) {}
    public void startWatchingMode(String op, String pkg, int flags, OnOpChangedListener l) {}
    public void stopWatchingMode(OnOpChangedListener l) {}
    /** told when another app starts or stops using an op (the camera, the microphone): no other app runs here, so never */
    public interface OnOpActiveChangedListener { void onOpActiveChanged(String op, int uid, String packageName, boolean active); }
    public void startWatchingActive(String[] ops, java.util.concurrent.Executor e, OnOpActiveChangedListener l) {}
    public void stopWatchingActive(OnOpActiveChangedListener l) {}
    /** told of each private-data access the app makes (location, camera ...): iPhone reports none of these, so it's kept and never called */
    public static abstract class OnOpNotedCallback {
        public OnOpNotedCallback() { }
        public abstract void onNoted(SyncNotedAppOp op);
        public abstract void onSelfNoted(SyncNotedAppOp op);
        public abstract void onAsyncNoted(AsyncNotedAppOp op);
    }
    public static final class SyncNotedAppOp { private final String op; SyncNotedAppOp(String op) { this.op = op; } public String getOp() { return op; } public String getAttributionTag() { return null; } }
    public static final class AsyncNotedAppOp { private final String op; AsyncNotedAppOp(String op) { this.op = op; } public String getOp() { return op; } public String getMessage() { return ""; } public String getAttributionTag() { return null; } public int getNotingUid() { return android.os.Process.myUid(); } public long getTime() { return 0; } }
    private OnOpNotedCallback lab$noted;
    public void setOnOpNotedCallback(java.util.concurrent.Executor e, OnOpNotedCallback cb) {
        if (cb != null && lab$noted != null) throw new IllegalStateException("COLLECTION_MODE_NOTE_OP_CALLBACK already set");
        lab$noted = cb;
    }
}
