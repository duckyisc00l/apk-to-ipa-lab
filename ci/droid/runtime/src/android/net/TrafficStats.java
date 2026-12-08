package android.net;

import java.net.Socket;

/** TrafficStats: iPhone gives apps no per-socket data counts, so tags are kept per thread and the totals read as unsupported. */
public class TrafficStats {
    public static final int UNSUPPORTED = -1;
    private static final ThreadLocal<Integer> TAG = new ThreadLocal<Integer>() { @Override protected Integer initialValue() { return 0; } };
    public static void setThreadStatsTag(int tag) { TAG.set(tag); }
    public static int getThreadStatsTag() { return TAG.get(); }
    public static int getAndSetThreadStatsTag(int tag) { int o = TAG.get(); TAG.set(tag); return o; }
    public static void clearThreadStatsTag() { TAG.set(0); }
    public static void setThreadStatsUid(int uid) {}
    public static void clearThreadStatsUid() {}
    public static void tagSocket(Socket s) {}
    public static void untagSocket(Socket s) {}
    public static void tagDatagramSocket(java.net.DatagramSocket s) {}
    public static void untagDatagramSocket(java.net.DatagramSocket s) {}
    public static void tagFileDescriptor(java.io.FileDescriptor fd) {}
    public static void untagFileDescriptor(java.io.FileDescriptor fd) {}
    public static void incrementOperationCount(int n) {}
    public static void incrementOperationCount(int tag, int n) {}
    public static long getMobileTxBytes() { return UNSUPPORTED; }
    public static long getMobileRxBytes() { return UNSUPPORTED; }
    public static long getMobileTxPackets() { return UNSUPPORTED; }
    public static long getMobileRxPackets() { return UNSUPPORTED; }
    public static long getTotalTxBytes() { return UNSUPPORTED; }
    public static long getTotalRxBytes() { return UNSUPPORTED; }
    public static long getTotalTxPackets() { return UNSUPPORTED; }
    public static long getTotalRxPackets() { return UNSUPPORTED; }
    public static long getUidTxBytes(int uid) { return UNSUPPORTED; }
    public static long getUidRxBytes(int uid) { return UNSUPPORTED; }
    public static long getUidTxPackets(int uid) { return UNSUPPORTED; }
    public static long getUidRxPackets(int uid) { return UNSUPPORTED; }
}
