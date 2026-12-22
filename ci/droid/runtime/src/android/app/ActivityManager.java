package android.app;

import java.util.*;

public class ActivityManager {
    public android.content.pm.ConfigurationInfo getDeviceConfigurationInfo() { return new android.content.pm.ConfigurationInfo(); }
    public static class MemoryInfo implements android.os.Parcelable { public long availMem = 2L << 30, totalMem = 6L << 30, threshold = 256L << 20; public boolean lowMemory; public int describeContents() { return 0; } public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); } }
    public static class RunningAppProcessInfo { public static final int IMPORTANCE_FOREGROUND = 100, IMPORTANCE_VISIBLE = 200, IMPORTANCE_BACKGROUND = 400; public String processName; public int pid, uid, importance = IMPORTANCE_FOREGROUND; public String[] pkgList; }
    /** one figure for each process asked about: this app's own memory (Unreal's memory watcher reads it every few seconds) */
    public android.os.Debug.MemoryInfo[] getProcessMemoryInfo(int[] pids) {
        android.os.Debug.MemoryInfo[] r = new android.os.Debug.MemoryInfo[pids == null ? 0 : pids.length];
        for (int i = 0; i < r.length; i++) { r[i] = new android.os.Debug.MemoryInfo(); android.os.Debug.getMemoryInfo(r[i]); }
        return r;
    }
    public static class RunningServiceInfo {}
    public static class RunningTaskInfo { public android.content.ComponentName baseActivity, topActivity; public int id = 1, taskId = 1, numActivities, numRunning; public boolean isRunning = true; public android.content.Intent baseIntent; }
    public static class AppTask {}
    public static class TaskDescription implements android.os.Parcelable {
        private String label; private android.graphics.Bitmap iconBitmap; private int icon, primary, background, statusBar, navigationBar;
        public TaskDescription() {}
        public TaskDescription(String label) { this.label = label; }
        public TaskDescription(String label, android.graphics.Bitmap icon) { this.label = label; iconBitmap = icon; }
        public TaskDescription(String label, android.graphics.Bitmap icon, int color) { this.label = label; iconBitmap = icon; primary = color; }
        public TaskDescription(String label, int icon, int color) { this.label = label; this.icon = icon; primary = color; }
        public TaskDescription(String label, int icon) { this.label = label; this.icon = icon; }
        public TaskDescription(TaskDescription o) { if (o != null) { label = o.label; iconBitmap = o.iconBitmap; icon = o.icon; primary = o.primary; background = o.background; statusBar = o.statusBar; navigationBar = o.navigationBar; } }
        public String getLabel() { return label; }
        public android.graphics.Bitmap getIcon() { return iconBitmap; }
        public int getPrimaryColor() { return primary; }
        public int getBackgroundColor() { return background; }
        public int getStatusBarColor() { return statusBar; }
        public int getNavigationBarColor() { return navigationBar; }
        public int describeContents() { return 0; }
        public void writeToParcel(android.os.Parcel p, int flags) {}
        public static final class Builder {
            private final TaskDescription d = new TaskDescription();
            public Builder() {}
            public Builder setLabel(String l) { d.label = l; return this; }
            public Builder setIcon(int res) { d.icon = res; return this; }
            public Builder setPrimaryColor(int c) { d.primary = c; return this; }
            public Builder setBackgroundColor(int c) { d.background = c; return this; }
            public Builder setStatusBarColor(int c) { d.statusBar = c; return this; }
            public Builder setNavigationBarColor(int c) { d.navigationBar = c; return this; }
            public TaskDescription build() { return new TaskDescription(d); }
        }
    }
    public void getMemoryInfo(MemoryInfo out) { long max = Runtime.getRuntime().maxMemory(); out.totalMem = Math.max(out.totalMem, max); }
    public int getMemoryClass() { return 512; }
    public int getLargeMemoryClass() { return 512; }
    public boolean isLowRamDevice() { return false; }
    public static boolean isRunningInTestHarness() { return false; }
    public static boolean isRunningInUserTestHarness() { return false; }
    public static boolean isUserAMonkey() { return false; }
    public List<RunningAppProcessInfo> getRunningAppProcesses() { RunningAppProcessInfo i = new RunningAppProcessInfo(); i.processName = lab.droid.Droid.res.pkg; i.pid = android.os.Process.myPid(); return Collections.singletonList(i); }
    public List<RunningServiceInfo> getRunningServices(int max) { return new ArrayList<RunningServiceInfo>(); }
    /** since Android 5 only the caller's own task is listed: the app's activities, bottom to top */
    @Deprecated public List<RunningTaskInfo> getRunningTasks(int max) {
        List<RunningTaskInfo> r = new ArrayList<RunningTaskInfo>();
        List<Activity> st = lab.droid.Droid.stack; if (st.isEmpty() || max <= 0) return r;
        RunningTaskInfo t = new RunningTaskInfo(); String pkg = lab.droid.Droid.res.pkg;
        t.baseActivity = new android.content.ComponentName(pkg, st.get(0).getClass().getName());
        t.topActivity = new android.content.ComponentName(pkg, st.get(st.size() - 1).getClass().getName());
        t.numActivities = t.numRunning = st.size(); t.baseIntent = st.get(0).getIntent();
        r.add(t); return r;
    }
    public List<AppTask> getAppTasks() { return new ArrayList<AppTask>(); }
    public void killBackgroundProcesses(String pkg) {}
    /** why earlier runs of the app ended: iOS keeps no such record */
    public List<Object> getHistoricalProcessExitReasons(String pkg, int pid, int max) { return new ArrayList<Object>(); }
    public void setProcessStateSummary(byte[] state) {}
    public boolean clearApplicationUserData() { return false; }
    public static void getMyMemoryState(RunningAppProcessInfo out) { out.importance = RunningAppProcessInfo.IMPORTANCE_FOREGROUND; }
}
