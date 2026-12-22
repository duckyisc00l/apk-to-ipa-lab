package android.os;

public final class Debug {
    public static class MemoryInfo {
        public int dalvikPss, dalvikPrivateDirty, dalvikSharedDirty, nativePss, nativePrivateDirty, nativeSharedDirty, otherPss, otherPrivateDirty, otherSharedDirty;   // KB
        public int getTotalPss() { return dalvikPss + nativePss + otherPss > 0 ? dalvikPss + nativePss + otherPss : 100000; }
        public int getTotalPrivateDirty() { return dalvikPrivateDirty + nativePrivateDirty + otherPrivateDirty > 0 ? dalvikPrivateDirty + nativePrivateDirty + otherPrivateDirty : 50000; }
        public int getTotalPrivateClean() { return 0; }
        public int getTotalSharedDirty() { return 0; }
        public int getTotalSharedClean() { return 0; }
        public int getTotalSwappablePss() { return 0; }
        public java.util.Map<String, String> getMemoryStats() {
            java.util.Map<String, String> m = new java.util.HashMap<String, String>(); String t = String.valueOf(getTotalPss());
            m.put("summary.total-pss", t); m.put("summary.java-heap", String.valueOf(dalvikPss)); m.put("summary.native-heap", String.valueOf(nativePss)); m.put("summary.private-other", String.valueOf(otherPss));
            for (String k : new String[] { "summary.code", "summary.stack", "summary.graphics", "summary.system", "summary.total-swap" }) m.put(k, "0");
            return m;
        }
        public String getMemoryStat(String name) { return getMemoryStats().get(name); }
    }
    public static boolean isDebuggerConnected() { return false; }
    public static boolean waitingForDebugger() { return false; }
    public static void waitForDebugger() {}
    public static long getNativeHeapSize() { return Runtime.getRuntime().totalMemory(); }
    public static long getNativeHeapAllocatedSize() { return Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory(); }
    public static long getNativeHeapFreeSize() { return Runtime.getRuntime().freeMemory(); }
    public static void getMemoryInfo(MemoryInfo m) {
        if (m == null) return;
        int java = (int) ((Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) >> 10); m.dalvikPss = m.dalvikPrivateDirty = java; m.nativePss = m.nativePrivateDirty = Math.max(0, 100000 - java);
    }
    public static long getPss() { return 100000; }
    public static void startMethodTracing() {}
    public static void startMethodTracing(String n) {}
    public static void stopMethodTracing() {}
    public static long threadCpuTimeNanos() { return System.nanoTime(); }
}
