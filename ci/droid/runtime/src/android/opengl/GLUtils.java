package android.opengl;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import lab.droid.Droid;
import lab.droid.gl.GlPlatform;
import lab.droid.gl.GlHolder;

/** Bitmap uploads to GL textures. The platform turns the bitmap (image file or recorded drawing) into RGBA pixels. */
public final class GLUtils {
    private GLUtils() {}
    private static final int GL_RGBA = 0x1908, GL_RGB = 0x1907, GL_ALPHA = 0x1906, GL_UNSIGNED_BYTE = 0x1401, GL_UNSIGNED_SHORT_5_6_5 = 0x8363;

    public static int getInternalFormat(Bitmap b) {
        if (b == null) throw new NullPointerException("getInternalFormat can't be used with a null Bitmap");
        if (b.isRecycled()) throw new IllegalArgumentException("bitmap is recycled");
        return b.getConfig() == Bitmap.Config.ALPHA_8 ? GL_ALPHA : b.getConfig() == Bitmap.Config.RGB_565 ? GL_RGB : GL_RGBA;
    }
    public static int getType(Bitmap b) {
        if (b == null) throw new NullPointerException("getType can't be used with a null Bitmap");
        return b.getConfig() == Bitmap.Config.RGB_565 ? GL_UNSIGNED_SHORT_5_6_5 : GL_UNSIGNED_BYTE;
    }
    /** RGBA bytes (or what format/type ask for: RGB, RGB 565, alpha) for the bitmap, or null if it can't be read */
    static ByteBuffer bytes(Bitmap b, int format, int type) {
        if (b == null) throw new NullPointerException("texImage2D can't be used with a null Bitmap");
        if (b.isRecycled()) throw new IllegalArgumentException("bitmap is recycled");
        GlPlatform e = GlPlatform.Holder.platform;
        int[] px = e == null ? null : e.pixels(b);
        int n = b.getWidth() * b.getHeight();
        if (px == null || px.length < n) { Droid.missing("GLUtils: pixels of this bitmap"); px = new int[n]; }
        ByteBuffer out;
        if (type == GL_UNSIGNED_SHORT_5_6_5) {
            out = ByteBuffer.allocateDirect(n * 2).order(ByteOrder.nativeOrder());
            for (int i = 0; i < n; i++) { int c = px[i]; out.putShort((short) (((c >> 8) & 0xF800) | ((c >> 5) & 0x07E0) | ((c >> 3) & 0x001F))); }
        } else if (format == GL_RGB) {
            out = ByteBuffer.allocateDirect(n * 3);
            for (int i = 0; i < n; i++) { int c = px[i]; out.put((byte) (c >> 16)).put((byte) (c >> 8)).put((byte) c); }
        } else if (format == GL_ALPHA) {
            out = ByteBuffer.allocateDirect(n);
            for (int i = 0; i < n; i++) out.put((byte) (px[i] >>> 24));
        } else {   // RGBA, premultiplied like Android's bitmaps
            out = ByteBuffer.allocateDirect(n * 4);
            for (int i = 0; i < n; i++) {
                int c = px[i], a = c >>> 24;
                int r = (c >> 16) & 255, g = (c >> 8) & 255, bl = c & 255;
                if (a < 255) { r = r * a / 255; g = g * a / 255; bl = bl * a / 255; }
                out.put((byte) r).put((byte) g).put((byte) bl).put((byte) a);
            }
        }
        out.position(0);
        return out;
    }
    private static void unpackAlign(int format, int type, int w) {
        int bpp = type == GL_UNSIGNED_SHORT_5_6_5 ? 2 : format == GL_RGB ? 3 : format == GL_ALPHA ? 1 : 4;
        GlHolder.gl.glPixelStorei(0x0CF5 /* GL_UNPACK_ALIGNMENT */, (w * bpp) % 4 == 0 ? 4 : 1);
    }
    public static void texImage2D(int target, int level, int internalformat, Bitmap b, int type, int border) {
        if (border != 0) throw new IllegalArgumentException("border must be 0");
        int format = internalformat < 0 ? getInternalFormat(b) : internalformat;
        int t = type < 0 ? getType(b) : type;
        unpackAlign(format, t, b.getWidth());
        GlHolder.gl.glTexImage2D(target, level, format, b.getWidth(), b.getHeight(), 0, format, t, bytes(b, format, t));
    }
    public static void texImage2D(int target, int level, int internalformat, Bitmap b, int border) { texImage2D(target, level, internalformat, b, -1, border); }
    public static void texImage2D(int target, int level, Bitmap b, int border) { texImage2D(target, level, -1, b, -1, border); }
    public static void texSubImage2D(int target, int level, int x, int y, Bitmap b) { texSubImage2D(target, level, x, y, b, -1, -1); }
    public static void texSubImage2D(int target, int level, int x, int y, Bitmap b, int format, int type) {
        int f = format < 0 ? getInternalFormat(b) : format, t = type < 0 ? getType(b) : type;
        unpackAlign(f, t, b.getWidth());
        GlHolder.gl.glTexSubImage2D(target, level, x, y, b.getWidth(), b.getHeight(), f, t, bytes(b, f, t));
    }
    public static String getEGLErrorString(int error) {
        switch (error) {
            case EGL14.EGL_SUCCESS: return "EGL_SUCCESS";
            case EGL14.EGL_NOT_INITIALIZED: return "EGL_NOT_INITIALIZED";
            case EGL14.EGL_BAD_ACCESS: return "EGL_BAD_ACCESS";
            case EGL14.EGL_BAD_ALLOC: return "EGL_BAD_ALLOC";
            case EGL14.EGL_BAD_ATTRIBUTE: return "EGL_BAD_ATTRIBUTE";
            case EGL14.EGL_BAD_CONFIG: return "EGL_BAD_CONFIG";
            case EGL14.EGL_BAD_CONTEXT: return "EGL_BAD_CONTEXT";
            case EGL14.EGL_BAD_CURRENT_SURFACE: return "EGL_BAD_CURRENT_SURFACE";
            case EGL14.EGL_BAD_DISPLAY: return "EGL_BAD_DISPLAY";
            case EGL14.EGL_BAD_MATCH: return "EGL_BAD_MATCH";
            case EGL14.EGL_BAD_NATIVE_PIXMAP: return "EGL_BAD_NATIVE_PIXMAP";
            case EGL14.EGL_BAD_NATIVE_WINDOW: return "EGL_BAD_NATIVE_WINDOW";
            case EGL14.EGL_BAD_PARAMETER: return "EGL_BAD_PARAMETER";
            case EGL14.EGL_BAD_SURFACE: return "EGL_BAD_SURFACE";
            case 0x300E: return "EGL_CONTEXT_LOST";
            default: return "0x" + Integer.toHexString(error);
        }
    }
}
