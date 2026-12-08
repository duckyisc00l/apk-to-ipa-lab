package android.app;

import java.util.*;

public class ActivityManager {
    public static class MemoryInfo implements android.os.Parcelable { public long availMem = 2L << 30, totalMem = 6L << 30, threshold = 256L << 20; public boolean lowMemory; public int describeContents() { return 0; } public void writeToParcel(android.os.Parcel p, int f) {} }
    public static class RunningAppProcessInfo { public static final int IMPORTANCE_FOREGROUND = 100, IMPORTANCE_VISIBLE = 200, IMPORTANCE_BACKGROUND = 400; public String processName; public int pid, uid, importance = IMPORTANCE_FOREGROUND; public String[] pkgList; }
    public static class RunningServiceInfo {}
    public static class RunningTaskInfo {}
    public static class AppTask {}
    public static class TaskDescription { public TaskDescription() {} public TaskDescription(String label) {} public TaskDescription(String label, android.graphics.Bitmap icon, int color) {} public TaskDescription(String label, int icon, int color) {} public TaskDescription(String label, int icon) {} }
    public void getMemoryInfo(MemoryInfo out) { long max = Runtime.getRuntime().maxMemory(); out.totalMem = Math.max(out.totalMem, max); }
    public int getMemoryClass() { return 512; }
    public int getLargeMemoryClass() { return 512; }
    public boolean isLowRamDevice() { return false; }
    public static boolean isRunningInTestHarness() { return false; }
    public static boolean isUserAMonkey() { return false; }
    public List<RunningAppProcessInfo> getRunningAppProcesses() { RunningAppProcessInfo i = new RunningAppProcessInfo(); i.processName = lab.droid.Droid.res.pkg; i.pid = android.os.Process.myPid(); return Collections.singletonList(i); }
    public List<RunningServiceInfo> getRunningServices(int max) { return new ArrayList<RunningServiceInfo>(); }
    public List<AppTask> getAppTasks() { return new ArrayList<AppTask>(); }
    public void killBackgroundProcesses(String pkg) {}
    /** why earlier runs of the app ended: iOS keeps no such record */
    public List<Object> getHistoricalProcessExitReasons(String pkg, int pid, int max) { return new ArrayList<Object>(); }
    public void setProcessStateSummary(byte[] state) {}
    public boolean clearApplicationUserData() { return false; }
    public static void getMyMemoryState(RunningAppProcessInfo out) { out.importance = RunningAppProcessInfo.IMPORTANCE_FOREGROUND; }
}
