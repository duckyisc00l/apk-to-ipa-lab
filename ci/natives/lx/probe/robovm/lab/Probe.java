package lab;

/** Calls the translated jniprobe library through MobiVM's real JNI, the way an Android app would. */
public class Probe {
    long tag; boolean flag; static int count = 1; static String noted;
    public Probe() {}
    public Probe(long t) { tag = t; }
    static native int add(int a, int b);           // bound by JNI_OnLoad (RegisterNatives)
    static native String hello(String who);
    static native int sum(int[] a);
    native int mixed();
    static native void callback(Runnable r);
    native void fields();
    static native Probe make();
    static native void fail();
    static native int thread();
    static native byte[] bytes(int n);
    static native long direct(java.nio.ByteBuffer b);
    static native int spin(int n);
    static native java.nio.ByteBuffer critical(long[] nd, byte[] buf, int off, int len);
    int mix(int i, float f, long j, double d, String s, boolean z, byte b) {
        return i == 7 && f == 1.5f && j == (1L << 40) && d == 2.25 && "s".equals(s) && z && b == -3 ? 77 : -1;
    }
    static void note(String s, int i) { noted = s + i; }

    static int pass, total;
    static void check(String what, boolean ok) { total++; if (ok) pass++; System.out.println((ok ? "PASS " : "FAIL ") + what); }

    public static void main(String[] args) {
        System.out.println("jniprobe: start");
        int n = lab.natives.Lx.start();
        check("JNI_OnLoad ran for translated libraries (" + n + ")", n >= 1);
        try { check("registered native add", add(2, 3) == 5); } catch (Throwable e) { check("registered native add " + e, false); }
        try { check("String in and out", "hello Jordan 6".equals(hello("Jordan"))); } catch (Throwable e) { check("String " + e, false); }
        try { check("int[] elements", sum(new int[] {1, 2, 3, 4}) == 10); } catch (Throwable e) { check("int[] " + e, false); }
        Probe p = new Probe();
        try { check("CallIntMethod mixed arguments", p.mixed() == 77); } catch (Throwable e) { check("CallIntMethod " + e, false); }
        try { final boolean[] ran = {false}; callback(() -> ran[0] = true); check("callback into a Runnable", ran[0]); } catch (Throwable e) { check("callback " + e, false); }
        try { p.fields(); check("fields set from native", p.tag == 42 && count == 6 && p.flag); } catch (Throwable e) { check("fields " + e, false); }
        try { Probe q = make(); check("NewObject with a long", q != null && q.tag == 99); } catch (Throwable e) { check("NewObject " + e, false); }
        try { fail(); check("ThrowNew reaches Java", false); } catch (IllegalStateException e) { check("ThrowNew reaches Java", "from native".equals(e.getMessage())); } catch (Throwable e) { check("ThrowNew " + e, false); }
        try { check("native thread attaches and calls Java", thread() == 1 && "thread9".equals(noted)); } catch (Throwable e) { check("thread " + e, false); }
        try { byte[] b = bytes(10); check("new byte[] filled", b.length == 10 && b[9] == 27); } catch (Throwable e) { check("bytes " + e, false); }
        try { java.nio.ByteBuffer bb = java.nio.ByteBuffer.allocateDirect(16); check("direct buffer", direct(bb) == 16 && bb.get(15) == 16); } catch (Throwable e) { check("direct " + e, false); }
        try {
            byte[] big = new byte[300000]; for (int i = 0; i < big.length; i++) big[i] = (byte) (i * 31 + (i >> 9));
            int h = 0x811c9dc5; for (int i = 3; i < 3 + 299990; i++) h = (h ^ (big[i] & 255)) * 16777619;
            long[] nd = new long[4]; java.nio.ByteBuffer r = critical(nd, big, 3, 299990);
            check("byte[] and long[] held critical together (libGDX picture loading)", nd[0] == 299990 && (int) nd[1] == h && nd[2] == 300000
                && r != null && r.capacity() == 16 && r.get(15) == 75);
        } catch (Throwable e) { check("critical " + e, false); }
        try {
            long t = System.nanoTime(); int s = 0; for (int i = 0; i < 1000000; i++) s += add(i, 1);
            long callNs = (System.nanoTime() - t) / 1000000;
            t = System.nanoTime(); spin(100000000); long spinMs = (System.nanoTime() - t) / 1000000;
            System.out.println("speed: Java->native call " + callNs + " ns; 100M-step native loop " + spinMs + " ms" + (s == 0 ? "" : ""));
        } catch (Throwable e) { System.out.println("speed: " + e); }
        System.out.println("jniprobe: " + pass + " of " + total + " passed");
    }
}
