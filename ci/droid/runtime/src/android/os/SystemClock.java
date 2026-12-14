package android.os;

public final class SystemClock {
    private static final long START = System.nanoTime();
    private SystemClock() {}
    public static long uptimeMillis() { return (System.nanoTime() - START) / 1000000L + 1000; }
    public static long uptimeNanos() { return System.nanoTime() - START; }
    public static long elapsedRealtime() { return uptimeMillis(); }
    public static long elapsedRealtimeNanos() { return System.nanoTime() - START + 1000000000L; }
    public static long currentThreadTimeMillis() { return uptimeMillis(); }
    public static long currentThreadTimeMicro() { return uptimeMillis() * 1000; }
    public static boolean setCurrentTimeMillis(long m) { return false; }
    public static void sleep(long ms) { long end = uptimeMillis() + ms; while (true) { long left = end - uptimeMillis(); if (left <= 0) return; try { Thread.sleep(left); } catch (InterruptedException e) { } } }
}
