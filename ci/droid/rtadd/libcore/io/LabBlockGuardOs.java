package libcore.io;

import java.io.FileDescriptor;

/**
 * Android's system font files, for Java code that reads them by path (Godot's file access looks for
 * /system/etc/fonts.xml and drew boxes for letters without it). The app carries Roboto and a short fonts.xml in its
 * droid/fonts folder; every file java.io opens goes through BlockGuardOs, so ../../../RtAdd.java puts these there.
 * (Native code's own opens: ../../../../natives/lx/shim/lx_ndk.c.)
 */
public final class LabBlockGuardOs {
    private LabBlockGuardOs() {}
    static String at(String p) {
        if (p == null || !p.startsWith("/system/")) return p;
        String d = System.getProperty("lab.fonts"); if (d == null) return p;
        if (p.equals("/system/etc/fonts.xml")) return d + "/fonts.xml";
        if (!p.startsWith("/system/fonts/")) return p;
        String n = p.substring(14); return n.equals("Roboto-Medium.ttf") || n.equals("Roboto-Bold.ttf") || n.indexOf('/') >= 0 || n.isEmpty() ? d + "/" + n : d + "/Roboto-Regular.ttf";
    }
    /** in place of BlockGuardOs's own, which only adds StrictMode's disk checks */
    public static FileDescriptor open$over(BlockGuardOs self, String path, int flags, int mode) throws ErrnoException { return self.os.open(at(path), flags, mode); }
    public static boolean access(BlockGuardOs self, String path, int mode) throws ErrnoException { return self.os.access(at(path), mode); }
    public static StructStat stat(BlockGuardOs self, String path) throws ErrnoException { return self.os.stat(at(path)); }
    public static StructStat lstat(BlockGuardOs self, String path) throws ErrnoException { return self.os.lstat(at(path)); }
}
