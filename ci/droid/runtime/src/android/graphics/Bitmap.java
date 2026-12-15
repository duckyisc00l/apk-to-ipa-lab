package android.graphics;

import java.io.*;
import lab.droid.*;

/**
 * A bitmap is either an image file (decoded resources, files, streams) or a drawing (Bitmap.createBitmap + Canvas),
 * which is kept as recorded drawing calls and replayed wherever the bitmap is drawn. Reading pixels draws the bitmap
 * into a pixel buffer once (kept until the drawing changes); pixels an app hands in become a small PNG in the drawing.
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
    public static Bitmap createBitmap(int[] colors, int w, int h, Config config) { return createBitmap(colors, 0, w, w, h, config); }
    public static Bitmap createBitmap(int[] colors, int off, int stride, int w, int h, Config config) {
        if (colors == null) throw new NullPointerException("colors");
        if (w <= 0 || h <= 0) throw new IllegalArgumentException("width and height must be > 0");
        if (Math.abs(stride) < w || off < 0 || off + (h - 1) * stride + w > colors.length) throw new ArrayIndexOutOfBoundsException("colors is too short");
        Bitmap b = createBitmap(w, h, config);
        b.lab$putPixels(colors, off, stride, 0, 0, w, h);
        b.mMutable = false;
        return b;
    }
    public static Bitmap createBitmap(android.util.DisplayMetrics d, int[] colors, int w, int h, Config config) { return createBitmap(colors, w, h, config); }
    public static Bitmap createBitmap(android.util.DisplayMetrics d, int[] colors, int off, int stride, int w, int h, Config config) { return createBitmap(colors, off, stride, w, h, config); }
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
    /** bytes per pixel as Android stores the config (ALPHA_8 one, RGB_565 and ARGB_4444 two); RGBA_F16 is kept at 8888 here */
    private int lab$bpp() { return mConfig == Config.ALPHA_8 ? 1 : mConfig == Config.RGB_565 || mConfig == Config.ARGB_4444 ? 2 : 4; }
    public final int getRowBytes() { return mWidth * lab$bpp(); }
    public final int getByteCount() { return mWidth * mHeight * lab$bpp(); }
    public final int getAllocationByteCount() { return getByteCount(); }
    public int getGenerationId() { return System.identityHashCode(this); }
    public void reconfigure(int w, int h, Config c) { mWidth = w; mHeight = h; }
    public void setWidth(int w) { mWidth = w; }
    public void setHeight(int h) { mHeight = h; }
    public void eraseColor(int c) { if (mRec != null) { mRec.clear(); if (c != 0) mRec.fill(c); } }
    public void eraseColor(long c) { eraseColor(Color.toArgb(c)); }
    // ---- pixels ----
    private int[] mPx;          // the bitmap drawn into pixels (ARGB, width x height), valid while mPxVer matches
    private long mPxVer = -1;
    private long lab$ver() { return mRec == null ? 0 : mRec.lab$version(); }
    /** this bitmap's pixels (ARGB, not premultiplied, width x height); drawn once and kept until the drawing changes */
    public int[] lab$pixels() {
        long v = lab$ver();
        int n = Math.max(0, mWidth) * Math.max(0, mHeight);
        if (mPx != null && mPxVer == v && mPx.length == n) return mPx;
        Extras e = Extras.Holder.extras;
        int[] px = e == null || n == 0 ? null : e.pixels(this);
        if (px == null || px.length < n) { if (n > 0) Droid.missing("Bitmap pixels of this bitmap"); px = new int[n]; }
        mPx = px; mPxVer = v;
        return px;
    }
    private void lab$check(int x, int y) {
        if (mRecycled) throw new IllegalStateException("Can't call getPixel() on a recycled bitmap");
        if (x < 0) throw new IllegalArgumentException("x must be >= 0");
        if (y < 0) throw new IllegalArgumentException("y must be >= 0");
        if (x >= mWidth) throw new IllegalArgumentException("x must be < bitmap.width()");
        if (y >= mHeight) throw new IllegalArgumentException("y must be < bitmap.height()");
    }
    private void lab$checkArea(int x, int y, int w, int h, int off, int stride, int len) {
        lab$check(x, y);
        if (w < 0 || h < 0) throw new IllegalArgumentException("width and height must be >= 0");
        if (x + w > mWidth) throw new IllegalArgumentException("x + width must be <= bitmap.width()");
        if (y + h > mHeight) throw new IllegalArgumentException("y + height must be <= bitmap.height()");
        if (Math.abs(stride) < w) throw new IllegalArgumentException("abs(stride) must be >= width");
        if (w > 0 && h > 0) {
            int last = off + (h - 1) * stride, lo = Math.min(off, last), hi = Math.max(off, last) + w;
            if (lo < 0 || hi > len) throw new ArrayIndexOutOfBoundsException();
        }
    }
    private void lab$mutable() {
        if (!mMutable) throw new IllegalStateException("Cannot modify an immutable bitmap");
    }
    /** draw pixels into the drawing (as a small PNG) and into the kept pixels */
    private void lab$putPixels(int[] px, int off, int stride, int x, int y, int w, int h) {
        if (w <= 0 || h <= 0) return;
        if (mRec == null) { Droid.missing("Bitmap.setPixels on an image file bitmap"); return; }
        int[] keep = mPx != null && mPxVer == lab$ver() ? mPx : null;
        String p = Png.file(px, off, stride, w, h);
        if (p == null) { Droid.missing("Bitmap.setPixels (couldn't write the pixels)"); return; }
        if (x == 0 && y == 0 && w == mWidth && h == mHeight) mRec.clear();   // the whole bitmap: replace, not draw over
        mRec.image(p, x, y, x + w, y + h, 255, 0);
        if (keep == null && x == 0 && y == 0 && w == mWidth && h == mHeight) keep = new int[w * h];
        if (keep != null) {
            for (int r = 0; r < h; r++) System.arraycopy(px, off + r * stride, keep, (y + r) * mWidth + x, w);
            mPx = keep; mPxVer = lab$ver();
        }
    }
    public int getPixel(int x, int y) { lab$check(x, y); return lab$pixels()[y * mWidth + x]; }
    public void setPixel(int x, int y, int c) {
        lab$mutable(); lab$check(x, y);
        boolean kept = mPx != null && mPxVer == lab$ver();
        if (mRec != null) mRec.rect(x, y, x + 1, y + 1, 0, c, 0, 0);
        if (kept) { mPx[y * mWidth + x] = c; mPxVer = lab$ver(); }
    }
    public void getPixels(int[] px, int off, int stride, int x, int y, int w, int h) {
        if (w == 0 || h == 0) return;
        lab$checkArea(x, y, w, h, off, stride, px.length);
        int[] s = lab$pixels();
        for (int r = 0; r < h; r++) System.arraycopy(s, (y + r) * mWidth + x, px, off + r * stride, w);
    }
    public void setPixels(int[] px, int off, int stride, int x, int y, int w, int h) {
        lab$mutable();
        if (w == 0 || h == 0) return;
        lab$checkArea(x, y, w, h, off, stride, px.length);
        lab$putPixels(px, off, stride, x, y, w, h);
    }
    /** Android's ARGB_8888 memory order: R, G, B, A bytes per pixel */
    public void copyPixelsToBuffer(java.nio.Buffer b) {
        int[] s = lab$pixels();
        if (b instanceof java.nio.ByteBuffer) {
            java.nio.ByteBuffer bb = (java.nio.ByteBuffer) b;
            int bpp = lab$bpp();
            if (bb.remaining() < s.length * bpp) throw new RuntimeException("Buffer not large enough for pixels");
            if (bpp == 1) { for (int c : s) bb.put((byte) (c >>> 24)); }   // ALPHA_8: the alpha byte only (Lawnchair's icon normalizer)
            else if (mConfig == Config.RGB_565) { for (int c : s) { int v = ((c >> 19) & 31) << 11 | ((c >> 10) & 63) << 5 | ((c >> 3) & 31); bb.put((byte) v).put((byte) (v >> 8)); } }
            else if (bpp == 2) { for (int c : s) { int v = ((c >> 20) & 15) << 12 | ((c >> 12) & 15) << 8 | ((c >> 4) & 15) << 4 | (c >>> 28); bb.put((byte) v).put((byte) (v >> 8)); } }   // ARGB_4444, stored RGBA
            else for (int c : s) bb.put((byte) (c >> 16)).put((byte) (c >> 8)).put((byte) c).put((byte) (c >>> 24));
        } else if (b instanceof java.nio.IntBuffer) {
            java.nio.IntBuffer ib = (java.nio.IntBuffer) b;
            if (ib.remaining() < s.length) throw new RuntimeException("Buffer not large enough for pixels");
            boolean le = ib.order() == java.nio.ByteOrder.LITTLE_ENDIAN;
            for (int c : s) { int rgba = ((c >> 16) & 255) << 24 | ((c >> 8) & 255) << 16 | (c & 255) << 8 | (c >>> 24); ib.put(le ? Integer.reverseBytes(rgba) : rgba); }
        } else Droid.missing("Bitmap.copyPixelsToBuffer to a " + (b == null ? "null" : b.getClass().getSimpleName()));
    }
    public void copyPixelsFromBuffer(java.nio.Buffer b) {
        lab$mutable();
        int n = mWidth * mHeight; int[] px = new int[n];
        if (b instanceof java.nio.ByteBuffer) {
            java.nio.ByteBuffer bb = (java.nio.ByteBuffer) b;
            int bpp = lab$bpp();
            if (bb.remaining() < n * bpp) throw new RuntimeException("Buffer not large enough for pixels");
            if (bpp == 1) { for (int i = 0; i < n; i++) px[i] = (bb.get() & 255) << 24; }
            else if (mConfig == Config.RGB_565) { for (int i = 0; i < n; i++) { int v = (bb.get() & 255) | (bb.get() & 255) << 8; int r = (v >> 11) & 31, g = (v >> 5) & 63, bl = v & 31; px[i] = 0xff000000 | (r << 3 | r >> 2) << 16 | (g << 2 | g >> 4) << 8 | (bl << 3 | bl >> 2); } }
            else if (bpp == 2) { for (int i = 0; i < n; i++) { int v = (bb.get() & 255) | (bb.get() & 255) << 8; px[i] = ((v & 15) * 17) << 24 | ((v >> 12) & 15) * 17 << 16 | ((v >> 8) & 15) * 17 << 8 | ((v >> 4) & 15) * 17; } }
            else for (int i = 0; i < n; i++) { int r = bb.get() & 255, g = bb.get() & 255, bl = bb.get() & 255, a = bb.get() & 255; px[i] = a << 24 | r << 16 | g << 8 | bl; }
        } else if (b instanceof java.nio.IntBuffer) {
            java.nio.IntBuffer ib = (java.nio.IntBuffer) b;
            if (ib.remaining() < n) throw new RuntimeException("Buffer not large enough for pixels");
            boolean le = ib.order() == java.nio.ByteOrder.LITTLE_ENDIAN;
            for (int i = 0; i < n; i++) { int v = ib.get(); if (le) v = Integer.reverseBytes(v); px[i] = (v & 255) << 24 | (v >>> 8); }
        } else { Droid.missing("Bitmap.copyPixelsFromBuffer from a " + (b == null ? "null" : b.getClass().getSimpleName())); return; }
        lab$putPixels(px, 0, mWidth, 0, 0, mWidth, mHeight);
    }
    public Bitmap extractAlpha() { return copy(Config.ALPHA_8, true); }
    public boolean sameAs(Bitmap o) { return o == this || (o != null && mPath != null && mPath.equals(o.mPath) && mWidth == o.mWidth && mHeight == o.mHeight); }
    public boolean compress(CompressFormat format, int quality, OutputStream stream) {
        if (mPath == null) {   // a drawing: its pixels as PNG (asked-for JPEG/WebP get PNG too; image readers go by the bytes)
            byte[] png = Png.encode(lab$pixels(), 0, mWidth, mWidth, mHeight);
            if (png == null) return false;
            try { stream.write(png); return true; } catch (IOException e) { return false; }
        }
        try { InputStream in = new FileInputStream(mPath); byte[] buf = new byte[65536]; int n; while ((n = in.read(buf)) > 0) stream.write(buf, 0, n); in.close(); return true; }
        catch (IOException e) { return false; }
    }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); }
}
