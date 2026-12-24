package libcore.io;

import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;

/**
 * Android's system font files, for Java code that reads them by path (Godot's file access looks for
 * /system/etc/fonts.xml and drew boxes for letters without it). The app carries Roboto and a short fonts.xml in its
 * droid/fonts folder; every file java.io opens goes through BlockGuardOs, so ../../../RtAdd.java puts these there.
 * (Native code's own opens: ../../../../natives/lx/shim/lx_ndk.c.)
 * The same for the few /proc and /sys files Android code reads about its own process and the processor, which an iPhone
 * doesn't have: Unreal's GameActivity takes its memory use from /proc/self/status and, without it, every Unreal 5 game
 * started with "The app hit an error" over the picture (Dec 24).
 */
public final class LabBlockGuardOs {
    private LabBlockGuardOs() {}
    static String at(String p) {
        if (p == null) return p;
        if (p.startsWith("/proc/") || p.startsWith("/sys/devices/system/cpu/")) return proc(p);
        if (!p.startsWith("/system/")) return p;
        String d = System.getProperty("lab.fonts"); if (d == null) return p;
        if (p.equals("/system/etc/fonts.xml")) return d + "/fonts.xml";
        if (!p.startsWith("/system/fonts/")) return p;
        String n = p.substring(14); return n.equals("Roboto-Medium.ttf") || n.equals("Roboto-Bold.ttf") || n.indexOf('/') >= 0 || n.isEmpty() ? d + "/" + n : d + "/Roboto-Regular.ttf";
    }
    private static boolean made;
    private static String proc(String p) {
        String d = System.getProperty("lab.proc"); if (d == null) return p;
        String me = System.getProperty("lab.pid"); if (me != null && p.startsWith("/proc/" + me + "/")) p = "/proc/self" + p.substring(6 + me.length());
        synchronized (LabBlockGuardOs.class) { if (!made) { made = true; try { make(d, me == null ? "1" : me); } catch (Throwable t) { } } }
        File f = new File(d + p); return f.isFile() ? f.getPath() : p;
    }
    /** fixed pictures of these files (the same as the native layer's): made once, in the app's own folder */
    private static void make(String d, String pid) throws Exception {
        int n = Math.max(1, Runtime.getRuntime().availableProcessors()); long kb = Long.getLong("lab.memkb", 4L << 20); String cpu = "/sys/devices/system/cpu/";
        put(d, "/proc/self/status", "Name:\tapp\nUmask:\t0077\nState:\tR (running)\nTgid:\t" + pid + "\nPid:\t" + pid + "\nPPid:\t1\nTracerPid:\t0\nVmPeak:\t 4194304 kB\nVmSize:\t 4194304 kB\n"
            + "VmHWM:\t  262144 kB\nVmRSS:\t  262144 kB\nVmData:\t 1048576 kB\nVmStk:\t    8192 kB\nVmSwap:\t       0 kB\nThreads:\t24\n");
        put(d, "/proc/self/cmdline", System.getProperty("lab.package", "app") + "\0");
        put(d, "/proc/meminfo", "MemTotal:       " + kb + " kB\nMemFree:        " + kb / 4 + " kB\nMemAvailable:   " + kb / 2 + " kB\nBuffers:        0 kB\nCached:         0 kB\nSwapTotal:      0 kB\nSwapFree:       0 kB\n");
        StringBuilder c = new StringBuilder(), s = new StringBuilder("cpu  100 0 100 1000 0 0 0 0 0 0\n");
        for (int i = 0; i < n; i++) {
            c.append("processor\t: ").append(i).append("\nBogoMIPS\t: 48.00\nFeatures\t: fp asimd evtstrm aes pmull sha1 sha2 crc32 atomics fphp asimdhp asimdrdm lrcpc dcpop asimddp\n"
                + "CPU implementer\t: 0x61\nCPU architecture: 8\nCPU variant\t: 0x0\nCPU part\t: 0x022\nCPU revision\t: 0\n\n");
            s.append("cpu").append(i).append(" 100 0 100 1000 0 0 0 0 0 0\n");
            for (String k : new String[] { "cpuinfo_max_freq", "scaling_max_freq", "scaling_cur_freq" }) put(d, cpu + "cpu" + i + "/cpufreq/" + k, "3000000\n");
            put(d, cpu + "cpu" + i + "/cpufreq/cpuinfo_min_freq", "600000\n");
        }
        put(d, "/proc/cpuinfo", c.append("Hardware\t: Apple\n").toString()); put(d, "/proc/stat", s.toString());
        for (String k : new String[] { "possible", "present", "online" }) put(d, cpu + k, (n == 1 ? "0" : "0-" + (n - 1)) + "\n");
    }
    private static void put(String d, String p, String text) throws Exception {
        File f = new File(d + p); f.getParentFile().mkdirs(); FileOutputStream o = new FileOutputStream(f); try { o.write(text.getBytes("US-ASCII")); } finally { o.close(); }
    }
    /** in place of BlockGuardOs's own, which only adds StrictMode's disk checks */
    public static FileDescriptor open$over(BlockGuardOs self, String path, int flags, int mode) throws ErrnoException { return self.os.open(at(path), flags, mode); }
    public static boolean access(BlockGuardOs self, String path, int mode) throws ErrnoException { return self.os.access(at(path), mode); }
    public static StructStat stat(BlockGuardOs self, String path) throws ErrnoException { return self.os.stat(at(path)); }
    public static StructStat lstat(BlockGuardOs self, String path) throws ErrnoException { return self.os.lstat(at(path)); }
}
