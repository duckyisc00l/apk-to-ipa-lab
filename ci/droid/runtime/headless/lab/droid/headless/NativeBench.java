package lab.droid.headless;

import android.view.View;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.*;

/**
 * The app's own native libraries on the test bench, on an arm64 Linux machine (ci/natives/bench): games and engines
 * run their real code here, drawn by the processor, against the same runtime and NDK shim the iPhone app has. On when
 * -Dlab.bench.so names libbench.so and -Dlab.bench.libs the app's lib/arm64-v8a folder.
 */
public final class NativeBench {
    private NativeBench() {}
    static boolean on;
    static HeadlessBackend be;
    private static native int load0(String[] files);
    private static native String[] javaExports0();
    private static native boolean bind0(Class<?> c, String name, String sig, String sym);
    private static native long window0(long w, int width, int height);
    private static native long read0(long w, int[] size, int[] out);
    private static native void run0(long job);
    private static native String dead0();
    private static native void threads0(String why);
    /** the runtime's own EGL (an app's GLSurfaceView: Godot, libGDX) on the bench's OpenGL ES, for native code that draws into it */
    static native long ctx0(int version, long share); static native long surf0(long window, int w, int h);
    static native boolean cur0(long surf, long ctx); static native void swap0(long surf); static native void free0(long surf, long ctx);
    private static String dead;
    /** why the app's native code stopped (a crash, abort() or exit()), or null while it runs */
    static String dead() { if (on && dead == null) { dead = dead0(); if (dead != null) be.log("droid-crash: native code stopped: " + dead); } return dead; }

    /** before the app starts, as the iPhone app does it: libraries in, constructors, each JNI_OnLoad */
    static void start(HeadlessBackend b) {
        String so = System.getProperty("lab.bench.so"), dir = System.getProperty("lab.bench.libs");
        if (so == null || dir == null) return;
        File[] fs = new File(dir).listFiles(); if (fs == null) return;
        List<String> names = new ArrayList<String>();
        for (File f : fs) if (f.getName().endsWith(".so")) names.add(f.getAbsolutePath());
        if (names.isEmpty()) return;
        Collections.sort(names); be = b;
        String a32 = System.getProperty("lab.bench.a32");
        if (a32 != null) {   // 32-bit ARM libraries, recompiled into one library (ci/natives/a32/bench.sh); Lx.start starts them
            System.load(so); System.load(a32); on = true;
            Set<String> have = new HashSet<String>();
            for (String n : names) { String s = new File(n).getName(); have.add(s.substring(3, s.length() - 3)); }
            lab.natives.Natives.linked = have;
            int n = lab.natives.Lx.start();
            System.out.println("bench: " + names.size() + " 32-bit libraries, recompiled; " + n + " had a JNI_OnLoad");
            return;
        }
        System.load(so);
        load0(names.toArray(new String[0])); on = true;
        Set<String> have = new HashSet<String>();
        for (String n : names) { String s = new File(n).getName(); have.add(s.substring(3, s.length() - 3)); }
        lab.natives.Natives.linked = have;
        int[] k = bind();
        System.out.println("bench: " + names.size() + " native libraries; " + k[0] + " native methods bound by name, " + k[1] + " without a Java side here");
        int n = lab.natives.Lx.start();
        System.out.println("bench: " + n + " libraries had a JNI_OnLoad");
    }

    /** Java_pkg_Class_method[__sig] functions tied to their Java methods (MobiVM finds them by name in the iPhone app) */
    private static int[] bind() {
        int ok = 0, no = 0; ClassLoader l = NativeBench.class.getClassLoader(); Set<String> seen = new HashSet<String>();
        for (String sym : javaExports0()) {
            if (!seen.add(sym)) continue;
            String rest = sym.substring(5), want = null; int dd = overload(rest);
            if (dd >= 0) { want = unescape(rest.substring(dd + 2)); rest = rest.substring(0, dd); }
            int cut = -1; for (int i = rest.length() - 1; i > 0; i--) if (rest.charAt(i) == '_' && (i + 1 >= rest.length() || !Character.isDigit(rest.charAt(i + 1)) || rest.charAt(i + 1) > '3')) { cut = i; break; }
            if (cut < 0) { no++; continue; }
            String cls = unescape(rest.substring(0, cut)).replace('/', '.'), m = unescape(rest.substring(cut + 1));
            Class<?> c;
            try { c = Class.forName(cls, false, l); } catch (Throwable t) { no++; continue; }
            boolean hit = false;
            try {
                for (Method x : c.getDeclaredMethods()) {
                    if (!x.getName().equals(m) || !Modifier.isNative(x.getModifiers())) continue;
                    String sig = sig(x); if (want != null && !sig.startsWith("(" + want + ")")) continue;
                    if (bind0(c, m, sig, sym)) hit = true;
                }
            } catch (Throwable t) { System.out.println("bench: " + cls + ": " + t); }
            if (hit) ok++; else no++;
        }
        return new int[] { ok, no };
    }
    private static int overload(String s) { for (int i = 1; i + 1 < s.length(); i++) if (s.charAt(i) == '_' && s.charAt(i + 1) == '_') return i; return -1; }
    private static String unescape(String s) {
        StringBuilder o = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i); if (c != '_') { o.append(c); continue; }
            char n = i + 1 < s.length() ? s.charAt(i + 1) : 0;
            if (n == '1') { o.append('_'); i++; } else if (n == '2') { o.append(';'); i++; } else if (n == '3') { o.append('['); i++; }
            else if (n == '0' && i + 5 < s.length()) { o.append((char) Integer.parseInt(s.substring(i + 2, i + 6), 16)); i += 5; } else o.append('/');
        }
        return o.toString();
    }
    private static String sig(Method m) { StringBuilder b = new StringBuilder("("); for (Class<?> p : m.getParameterTypes()) b.append(type(p)); return b.append(')').append(type(m.getReturnType())).toString(); }
    private static String type(Class<?> c) {
        if (c.isArray()) return c.getName().replace('.', '/');
        if (!c.isPrimitive()) return "L" + c.getName().replace('.', '/') + ";";
        return c == void.class ? "V" : c == int.class ? "I" : c == long.class ? "J" : c == boolean.class ? "Z" : c == byte.class ? "B" : c == char.class ? "C" : c == short.class ? "S" : c == float.class ? "F" : "D";
    }

    // ---- windows native code draws into ----
    private static final Map<View, Long> layers = Collections.synchronizedMap(new WeakHashMap<View, Long>());
    static long layer(View v) {
        if (!on || v == null) return 0;
        int w = v.getWidth(), h = v.getHeight(); if (w <= 0 || h <= 0) return 0;
        Long old = layers.get(v); long q = window0(old == null ? 0 : old, w, h); layers.put(v, q);
        return q;
    }
    static void draw(Graphics2D g, View v, int w, int h) {
        Long q = layers.get(v); if (q == null) return;
        int[] size = new int[2]; read0(q, size, null); if (size[0] <= 0) return;
        int[] px = new int[size[0] * size[1]]; read0(q, size, px);
        BufferedImage i = new BufferedImage(size[0], size[1], BufferedImage.TYPE_INT_RGB); i.setRGB(0, 0, size[0], size[1], px, 0, size[0]);
        g.drawImage(i, 0, 0, w, h, null);
    }
    /** for the report: how many frames native code has drawn, and whether the last one shows anything but one colour */
    static String report() {
        if (!on) return null;
        StringBuilder b = new StringBuilder(); if (dead() != null) b.append("STOPPED: ").append(dead).append('\n');
        for (Map.Entry<View, Long> e : new ArrayList<Map.Entry<View, Long>>(layers.entrySet())) {
            int[] size = new int[2]; long n = read0(e.getValue(), size, null); int colours = 0;
            if (size[0] > 0) { int[] px = new int[size[0] * size[1]]; read0(e.getValue(), size, px); Set<Integer> s = new HashSet<Integer>(); for (int i = 0; i < px.length && s.size() < 64; i += 97) s.add(px[i]); colours = s.size(); }
            b.append("native frames: ").append(n).append(" in ").append(e.getKey().getClass().getSimpleName()).append(" ").append(size[0]).append('x').append(size[1]).append(", ").append(colours >= 64 ? "64 or more" : String.valueOf(colours)).append(" colours on screen\n");
        }
        return b.length() == 0 ? "native frames: none (no window was asked for)\n" : b.toString();
    }
    private static long frames = -1;
    /** after each screenshot: when native code has drawn nothing since the last one, the console gets every thread's place in the app's libraries (three times at most) */
    static void stuck() {
        if (!on || dead() != null || dumps >= 3) return;
        long n = 0; for (Long q : new ArrayList<Long>(layers.values())) { int[] size = new int[2]; n += read0(q, size, null); }
        if (n == frames) { dumps++; threads0("no new frame since the last screenshot (" + n + " so far)"); }
        frames = n;
    }
    private static int dumps;

    /** called by native threads: run a job on the app's main thread */
    @SuppressWarnings("unused") private static void post(final long job, long unused) { be.post(new Runnable() { public void run() { run0(job); } }, 0); }
}
