package android.graphics;

import android.content.res.Resources;
import java.io.*;
import lab.droid.*;

public class BitmapFactory {
    public static class Options {
        public boolean inJustDecodeBounds, inScaled = true, inMutable, inDither, inPurgeable, inInputShareable, inPreferQualityOverSpeed, inPremultiplied = true;
        public int inSampleSize = 1, inDensity, inTargetDensity, inScreenDensity, outWidth, outHeight;
        public Bitmap.Config inPreferredConfig = Bitmap.Config.ARGB_8888, outConfig;
        public Bitmap inBitmap;
        public String outMimeType;
        public byte[] inTempStorage;
        public boolean mCancel;
        public ColorSpace inPreferredColorSpace, outColorSpace; // API 26; images decode as sRGB (Amethyst)
        public void requestCancelDecode() {}
    }
    private static int sTemp;
    static Bitmap fromFile(String path, float scale, Options o) {
        int[] wh = Droid.be.imageSize(path);
        if (wh == null) return null;
        int sample = o == null ? 1 : Math.max(1, o.inSampleSize);
        int w = Math.max(1, Math.round(wh[0] * scale / sample)), h = Math.max(1, Math.round(wh[1] * scale / sample));
        if (o != null) { o.outWidth = w; o.outHeight = h; o.outMimeType = path.endsWith(".png") ? "image/png" : path.endsWith(".webp") ? "image/webp" : "image/jpeg"; o.outConfig = Bitmap.Config.ARGB_8888; if (o.inJustDecodeBounds) return null; }
        Bitmap b = Bitmap.lab$file(path, w, h);
        if (o != null && o.inMutable) b.mMutable = true;
        return b;
    }
    public static Bitmap decodeFile(String path) { return decodeFile(path, null); }
    public static Bitmap decodeFile(String path, Options o) { return fromFile(path, 1, o); }
    public static Bitmap decodeResource(Resources res, int id) { return decodeResource(res, id, null); }
    public static Bitmap decodeResource(Resources res, int id, Options o) {
        android.graphics.drawable.Drawable d = res.getDrawable(id);
        if (d instanceof android.graphics.drawable.BitmapDrawable) {
            android.graphics.drawable.BitmapDrawable bd = (android.graphics.drawable.BitmapDrawable) d;
            Bitmap src = bd.getBitmap();
            if (src == null) return null;
            if (o != null && !o.inScaled) return fromFile(src.lab$path(), 1, o);
            if (o != null) { o.outWidth = src.getWidth() / Math.max(1, o.inSampleSize); o.outHeight = src.getHeight() / Math.max(1, o.inSampleSize); if (o.inJustDecodeBounds) return null; }
            return o != null && o.inSampleSize > 1 ? Bitmap.createScaledBitmap(src, o.outWidth, o.outHeight, true) : src;
        }
        Droid.missing("BitmapFactory.decodeResource on a non-image drawable");
        return null;
    }
    public static Bitmap decodeResourceStream(Resources res, android.util.TypedValue v, InputStream is, Rect pad, Options o) { return decodeStream(is, pad, o); }
    public static Bitmap decodeStream(InputStream is) { return decodeStream(is, null, null); }
    public static Bitmap decodeStream(InputStream is, Rect outPadding, Options o) {
        if (is == null) return null;
        if (is instanceof FileInputStream) { /* fall through: copy anyway (we don't know the path) */ }
        try {
            File dir = new File(Droid.be.dataDir(), "cache/lab-bitmaps"); dir.mkdirs();
            File f = new File(dir, "b" + (sTemp++) + "-" + System.nanoTime());
            OutputStream out = new FileOutputStream(f); byte[] buf = new byte[65536]; int n; while ((n = is.read(buf)) > 0) out.write(buf, 0, n); out.close();
            return fromFile(f.getPath(), 1, o);
        } catch (IOException e) { return null; }
    }
    public static Bitmap decodeByteArray(byte[] data, int off, int len) { return decodeByteArray(data, off, len, null); }
    public static Bitmap decodeByteArray(byte[] data, int off, int len, Options o) { return decodeStream(new ByteArrayInputStream(data, off, len), null, o); }
    public static Bitmap decodeFileDescriptor(FileDescriptor fd) { return decodeStream(new FileInputStream(fd)); }
    public static Bitmap decodeFileDescriptor(FileDescriptor fd, Rect pad, Options o) { return decodeStream(new FileInputStream(fd), pad, o); }
}
