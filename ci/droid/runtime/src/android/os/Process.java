package android.os;

public class Process {
    public static final int THREAD_PRIORITY_DEFAULT = 0, THREAD_PRIORITY_BACKGROUND = 10, THREAD_PRIORITY_FOREGROUND = -2, THREAD_PRIORITY_DISPLAY = -4,
            THREAD_PRIORITY_URGENT_DISPLAY = -8, THREAD_PRIORITY_AUDIO = -16, THREAD_PRIORITY_URGENT_AUDIO = -19, THREAD_PRIORITY_LOWEST = 19,
            THREAD_PRIORITY_MORE_FAVORABLE = -1, THREAD_PRIORITY_LESS_FAVORABLE = 1, SYSTEM_UID = 1000, FIRST_APPLICATION_UID = 10000, LAST_APPLICATION_UID = 19999;
    public static int myPid() { return 4242; }
    public static int myUid() { return 10042; }
    public static int myTid() { return (int) Thread.currentThread().getId(); }
    public static UserHandle myUserHandle() { return UserHandle.lab$me(); }
    public static boolean is64Bit() { return true; }
    public static boolean isIsolated() { return false; }
    public static boolean isSdkSandbox() { return false; }
    public static long getElapsedCpuTime() { return SystemClock.elapsedRealtime(); }
    public static long getStartElapsedRealtime() { return 0; }
    public static long getStartUptimeMillis() { return 0; }
    public static void setThreadPriority(int p) {}
    public static void setThreadPriority(int tid, int p) {}
    public static int getThreadPriority(int tid) { return 0; }
    public static void killProcess(int pid) { lab.droid.Droid.log("droid: killProcess ignored (iPhone apps can't quit themselves)"); }
    public static void sendSignal(int pid, int signal) {}
    public static String myProcessName() { return lab.droid.Droid.res.pkg; }
    public static int getUidForName(String n) { return -1; }
    public static long getStartRequestedElapsedRealtime() { return getStartElapsedRealtime(); }
    public static long getStartRequestedUptimeMillis() { return getStartUptimeMillis(); }
}
