package android.os;

public final class Debug {
    public static class MemoryInfo { public int dalvikPss, nativePss, otherPss; public int getTotalPss() { return 100000; } public int getTotalPrivateDirty() { return 50000; } }
    public static boolean isDebuggerConnected() { return false; }
    public static boolean waitingForDebugger() { return false; }
    public static void waitForDebugger() {}
    public static long getNativeHeapSize() { return Runtime.getRuntime().totalMemory(); }
    public static long getNativeHeapAllocatedSize() { return Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory(); }
    public static long getNativeHeapFreeSize() { return Runtime.getRuntime().freeMemory(); }
    public static void getMemoryInfo(MemoryInfo m) {}
    public static long getPss() { return 100000; }
    public static void startMethodTracing() {}
    public static void startMethodTracing(String n) {}
    public static void stopMethodTracing() {}
    public static long threadCpuTimeNanos() { return System.nanoTime(); }
}
