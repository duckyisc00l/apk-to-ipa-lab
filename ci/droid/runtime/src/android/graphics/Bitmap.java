package android.graphics;

import java.io.*;
import lab.droid.*;

/**
 * A bitmap is either an image file (decoded resources, files, streams) or a drawing (Bitmap.createBitmap + Canvas),
 * which is kept as recorded drawing calls and replayed wherever the bitmap is drawn. Reading pixels back isn't supported yet.
 */
public final class Bitmap implements android.os.Parcelable {
    public void prepareToDraw() {}
    public static final android.os.Parcelable.Creator<Bitmap> CREATOR = new android.os.Parcel.lab$Ref<Bitmap>(Bitmap.class);
    public enum Config { ALPHA_8, RGB_565, ARGB_4444, ARGB_8888, RGBA_F16, HARDWARE, RGBA_1010102 }
    public enum CompressFormat { JPEG, PNG, WEBP, WEBP_LOSSY, WEBP_LOSSLESS }
    public static final int DENSITY_NONE = 0;
    String mPath;              // image file, or null for a drawing
    final Recorder mRec;       // the drawing for createBitmap bitmaps
    int mWidth, mHeight, mDensity = 480;
    float mSrcL, mSrcT, mSrcR, mSrcB;   // crop of the source image in its own pixels (0..1 fractions)
    Config mConfig = Config.ARGB_8888;
    boolean mRecycled, mMutable, mHasAlpha = true;

    Bitmap(String path, int w, int h) { mPath = path; mWidth = w; mHeight = h; mRec = null; mSrcR = 1; mSrcB = 1; }
    Bitmap(int w, int h, Config c) { mPath = null; mWidth = w; mHeight = h; mRec = new Recorder(); mConfig = c == null ? Config.ARGB_8888 : c; mMutable = true; mSrcR = 1; mSrcB = 1; }
    public static Bitmap lab$file(String path, int w, int h) { return new Bitmap(path, w, h); }
    public String lab$path() { return mPath; }
    public Recorder lab$recording() { return mRec; }
    /** draw this bitmap into dst (pixels) on a native canvas */
    public void lab$draw(NCanvas c, float l, float t, float r, float b, int alpha) {
        if (mRecycled) return;
        if (mPath != null) {
            if (mSrcL == 0 && mSrcT == 0 && mSrcR == 1 && mSrcB == 1) { c.image(mPath, l, t, r, b, alpha, 0); return; }
            // a crop: draw the whole image scaled so the crop lands on dst, clipped to dst
            float fw = (r - l) / (mSrcR - mSrcL), fh = (b - t) / (mSrcB - mSrcT);
            c.save(); c.clipRect(l, t, r, b); c.image(mPath, l - mSrcL * fw, t - mSrcT * fh, l - mSrcL * fw + fw, t - mSrcT * fh + fh, alpha, 0); c.restore();
            return;
        }
        c.save(); c.clipRect(l, t, r, b); c.translate(l, t);
        if (mWidth > 0 && mHeight > 0) c.scale((r - l) / mWidth, (b - t) / mHeight);
        if (alpha < 255) c.setAlpha(alpha / 255f);
        mRec.replay(c); c.restore();
    }

    public static Bitmap createBitmap(int w, int h, Config config) { if (w <= 0 || h <= 0) throw new IllegalArgumentException("width and height must be > 0"); return new Bitmap(w, h, config); }
    public static Bitmap createBitmap(int w, int h, Config config, boolean hasAlpha) { return createBitmap(w, h, config); }
    public static Bitmap createBitmap(android.util.DisplayMetrics d, int w, int h, Config config) { return createBitmap(w, h, config); }
    public static Bitmap createBitmap(int w, int h, Config config, boolean hasAlpha, ColorSpace cs) { return createBitmap(w, h, config); }
    public static Bitmap createBitmap(android.util.DisplayMetrics d, int w, int h, Config config, boolean hasAlpha) { return createBitmap(w, h, config); }
    public static Bitmap createBitmap(android.util.DisplayMetrics d, int w, int h, Config config, boolean hasAlpha, ColorSpace cs) { return createBitmap(w, h, config); }
    public ColorSpace getColorSpace() { return mConfig == Config.ALPHA_8 ? null : ColorSpace.get(ColorSpace.Named.SRGB); }
    public void setColorSpace(ColorSpace cs) {}
    public static Bitmap createBitmap(int[] colors, int w, int h, Config config) { Bitmap b = createBitmap(w, h, config); Droid.missing("Bitmap from pixel arrays"); return b; }
    public static Bitmap createBitmap(int[] colors, int off, int stride, int w, int h, Config config) { return createBitmap(colors, w, h, config); }
    public static Bitmap createBitmap(Bitmap src) { return src.copy(src.mConfig, true); }
    public static Bitmap createBitmap(Bitmap src, int x, int y, int w, int h) { return createBitmap(src, x, y, w, h, null, false); }
    public static Bitmap createBitmap(Bitmap src, int x, int y, int w, int h, Matrix m, boolean filter) {
        Bitmap b;
        if (src.mPath != null) {
            b = new Bitmap(src.mPath, w, h);
            float sw = src.mSrcR - src.mSrcL, sh = src.mSrcB - src.mSrcT;
            b.mSrcL = src.mSrcL + sw * x / src.mWidth; b.mSrcR = src.mSrcL + sw * (x + w) / src.mWidth;
            b.mSrcT = src.mSrcT + sh * y / src.mHeight; b.mSrcB = src.mSrcT + sh * (y + h) / src.mHeight;
        } else {
            b = new Bitmap(w, h, src.mConfig);
            b.mRec.save(); b.mRec.translate(-x, -y); src.mRec.replay(b.mRec); b.mRec.restore();
        }
        if (m != null && !m.isIdentity()) {
            RectF r = new RectF(0, 0, w, h); m.mapRect(r);
            Bitmap t = new Bitmap(Math.max(1, Math.round(r.width())), Math.max(1, Math.round(r.height())), src.mConfig);
            t.mRec.save(); t.mRec.translate(-r.left, -r.top);
            t.mRec.concat(m.v[0], m.v[3], m.v[1], m.v[4], m.v[2], m.v[5]);
            final Bitmap fb = b;
            fb.lab$draw(t.mRec, 0, 0, w, h, 255);
            t.mRec.restore();
            return t;
        }
        return b;
    }
    public static Bitmap createScaledBitmap(Bitmap src, int w, int h, boolean filter) {
        if (src.mPath != null) { Bitmap b = new Bitmap(src.mPath, w, h); b.mSrcL = src.mSrcL; b.mSrcT = src.mSrcT; b.mSrcR = src.mSrcR; b.mSrcB = src.mSrcB; return b; }
        Bitmap b = new Bitmap(w, h, src.mConfig); src.lab$draw(b.mRec, 0, 0, w, h, 255); return b;
    }
    public Bitmap copy(Config config, boolean mutable) {
        if (mPath != null) { Bitmap b = new Bitmap(mPath, mWidth, mHeight); b.mSrcL = mSrcL; b.mSrcT = mSrcT; b.mSrcR = mSrcR; b.mSrcB = mSrcB; b.mMutable = mutable; return b; }
        Bitmap b = new Bitmap(mWidth, mHeight, config); mRec.replay(b.mRec); return b;
    }
    public final int getWidth() { return mWidth; }
    public final int getHeight() { return mHeight; }
    public int getScaledWidth(int density) { return mDensity == 0 || density == 0 ? mWidth : Math.round(mWidth * density / (float) mDensity); }
    public int getScaledHeight(int density) { return mDensity == 0 || density == 0 ? mHeight : Math.round(mHeight * density / (float) mDensity); }
    public int getScaledWidth(Canvas c) { return mWidth; }
    public int getScaledHeight(Canvas c) { return mHeight; }
    public int getScaledWidth(android.util.DisplayMetrics m) { return mWidth; }
    public int getScaledHeight(android.util.DisplayMetrics m) { return mHeight; }
    public int getDensity() { return mDensity; }
    public void setDensity(int d) { mDensity = d; }
    public final Config getConfig() { return mConfig; }
    public void setConfig(Config c) { mConfig = c; }
    public final boolean isMutable() { return mMutable; }
    public final boolean isRecycled() { return mRecycled; }
    public void recycle() { mRecycled = true; }
    public final boolean hasAlpha() { return mHasAlpha; }
    public void setHasAlpha(boolean a) { mHasAlpha = a; }
    public final boolean hasMipMap() { return false; }
    public final void setHasMipMap(boolean m) {}
    public final boolean isPremultiplied() { return true; }
    public final void setPremultiplied(boolean p) {}
    public final int getRowBytes() { return mWidth * 4; }
    public final int getByteCount() { return mWidth * mHeight * 4; }
    public final int getAllocationByteCount() { return getByteCount(); }
    public int getGenerationId() { return System.identityHashCode(this); }
    public void reconfigure(int w, int h, Config c) { mWidth = w; mHeight = h; }
    public void setWidth(int w) { mWidth = w; }
    public void setHeight(int h) { mHeight = h; }
    public void eraseColor(int c) { if (mRec != null) { mRec.clear(); if (c != 0) mRec.fill(c); } }
    public void eraseColor(long c) { eraseColor(Color.toArgb(c)); }
    public int getPixel(int x, int y) { Droid.missing("Bitmap.getPixel"); return 0; }
    public void setPixel(int x, int y, int c) { Droid.missing("Bitmap.setPixel"); if (mRec != null) mRec.rect(x, y, x + 1, y + 1, 0, c, 0, 0); }
    public void getPixels(int[] px, int off, int stride, int x, int y, int w, int h) { Droid.missing("Bitmap.getPixels"); }
    public void setPixels(int[] px, int off, int stride, int x, int y, int w, int h) { Droid.missing("Bitmap.setPixels"); }
    public void copyPixelsToBuffer(java.nio.Buffer b) { Droid.missing("Bitmap.copyPixelsToBuffer"); }
    public void copyPixelsFromBuffer(java.nio.Buffer b) { Droid.missing("Bitmap.copyPixelsFromBuffer"); }
    public Bitmap extractAlpha() { return copy(Config.ALPHA_8, true); }
    public boolean sameAs(Bitmap o) { return o == this || (o != null && mPath != null && mPath.equals(o.mPath) && mWidth == o.mWidth && mHeight == o.mHeight); }
    public boolean compress(CompressFormat format, int quality, OutputStream stream) {
        if (mPath == null) { Droid.missing("Bitmap.compress of a drawn bitmap"); return false; }
        try { InputStream in = new FileInputStream(mPath); byte[] buf = new byte[65536]; int n; while ((n = in.read(buf)) > 0) stream.write(buf, 0, n); in.close(); return true; }
        catch (IOException e) { return false; }
    }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); }
}
