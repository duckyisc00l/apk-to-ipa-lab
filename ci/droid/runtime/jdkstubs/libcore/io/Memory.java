package libcore.io;

import java.lang.reflect.Field;
import java.nio.ByteOrder;

/**
 * Android's libcore.io.Memory for the headless test bench (the iPhone build has MobiVM's own): libraries such as
 * protobuf-lite look for this class to tell they're on Android, then read and write native memory through it.
 */
public final class Memory {
    private Memory() {}
    private static final sun.misc.Unsafe U;
    static {
        try { Field f = sun.misc.Unsafe.class.getDeclaredField("theUnsafe"); f.setAccessible(true); U = (sun.misc.Unsafe) f.get(null); }
        catch (Exception e) { throw new ExceptionInInitializerError(e); }
    }
    private static final boolean LITTLE = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN;
    public static byte peekByte(long a) { return U.getByte(a); }
    public static byte peekByte(int a) { return U.getByte(a & 0xffffffffL); }
    public static void pokeByte(long a, byte v) { U.putByte(a, v); }
    public static void pokeByte(int a, byte v) { U.putByte(a & 0xffffffffL, v); }
    public static short peekShort(long a, boolean swap) { short v = U.getShort(a); return swap ? Short.reverseBytes(v) : v; }
    public static int peekInt(long a, boolean swap) { int v = U.getInt(a); return swap ? Integer.reverseBytes(v) : v; }
    public static long peekLong(long a, boolean swap) { long v = U.getLong(a); return swap ? Long.reverseBytes(v) : v; }
    public static void pokeShort(long a, short v, boolean swap) { U.putShort(a, swap ? Short.reverseBytes(v) : v); }
    public static void pokeInt(long a, int v, boolean swap) { U.putInt(a, swap ? Integer.reverseBytes(v) : v); }
    public static void pokeLong(long a, long v, boolean swap) { U.putLong(a, swap ? Long.reverseBytes(v) : v); }
    public static void peekByteArray(long a, byte[] dst, int off, int n) { for (int i = 0; i < n; i++) dst[off + i] = U.getByte(a + i); }
    public static void peekByteArray(int a, byte[] dst, int off, int n) { peekByteArray(a & 0xffffffffL, dst, off, n); }
    public static void pokeByteArray(long a, byte[] src, int off, int n) { for (int i = 0; i < n; i++) U.putByte(a + i, src[off + i]); }
    public static void pokeByteArray(int a, byte[] src, int off, int n) { pokeByteArray(a & 0xffffffffL, src, off, n); }
    public static int peekInt(byte[] src, int off, ByteOrder o) {
        if (o == ByteOrder.BIG_ENDIAN) return (src[off] & 0xff) << 24 | (src[off + 1] & 0xff) << 16 | (src[off + 2] & 0xff) << 8 | src[off + 3] & 0xff;
        return (src[off + 3] & 0xff) << 24 | (src[off + 2] & 0xff) << 16 | (src[off + 1] & 0xff) << 8 | src[off] & 0xff;
    }
    static boolean little() { return LITTLE; }
}
