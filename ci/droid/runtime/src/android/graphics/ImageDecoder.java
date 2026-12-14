package android.graphics;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.*;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;
import lab.droid.Droid;

/**
 * ImageDecoder (API 28) on top of the runtime's file-backed bitmaps: every source becomes one image file, its size is read
 * from the file's header without decoding, and the bitmap is made at the asked size in one go, so a thumbnail never decodes the
 * full picture first. Animated GIF and WebP decode as their first frame.
 */
public final class ImageDecoder implements AutoCloseable {
    public static final int ALLOCATOR_DEFAULT = 0, ALLOCATOR_SOFTWARE = 1, ALLOCATOR_SHARED_MEMORY = 2, ALLOCATOR_HARDWARE = 3,
            MEMORY_POLICY_LOW_RAM = 0, MEMORY_POLICY_DEFAULT = 1;
    @Deprecated public static final int ERROR_SOURCE_INCOMPLETE = 1, ERROR_SOURCE_ERROR = 2, ERROR_SOURCE_EXCEPTION = 3;

    public interface OnHeaderDecodedListener { void onHeaderDecoded(ImageDecoder decoder, ImageInfo info, Source source); }
    public interface OnPartialImageListener { boolean onPartialImage(DecodeException e); }

    public static class DecodeException extends IOException {
        public static final int SOURCE_EXCEPTION = 1, SOURCE_INCOMPLETE = 2, SOURCE_MALFORMED_DATA = 3;
        final int mError; final transient Source mSource;
        DecodeException(int error, String msg, Throwable cause, Source s) { super(msg, cause); mError = error; mSource = s; }
        public int getError() { return mError; }
        public Source getSource() { return mSource; }
    }

    public static class ImageInfo {
        final int mW, mH; final String mMime;
        ImageInfo(int w, int h, String mime) { mW = w; mH = h; mMime = mime; }
        public android.util.Size getSize() { return new android.util.Size(mW, mH); }
        public String getMimeType() { return mMime; }
        public boolean isAnimated() { return false; }
        public ColorSpace getColorSpace() { return ColorSpace.get(ColorSpace.Named.SRGB); }
    }

    /** Where the image comes from. Each source turns into one file the first time it is decoded. */
    public static abstract class Source {
        private File mFile;
        Resources mRes;
        abstract InputStream open() throws IOException;
        File direct() { return null; }
        final synchronized File file() throws IOException {
            if (mFile != null) return mFile;
            File d = direct();
            if (d != null && d.isFile()) return mFile = d;
            File dir = new File(Droid.be.dataDir(), "cache/lab-bitmaps"); dir.mkdirs();
            File f = new File(dir, "dec" + Integer.toHexString(System.identityHashCode(this)) + "-" + System.nanoTime());
            InputStream in = open();
            if (in == null) throw new FileNotFoundException("no image data");
            try { OutputStream out = new FileOutputStream(f); try { byte[] b = new byte[65536]; int n; while ((n = in.read(b)) > 0) out.write(b, 0, n); } finally { out.close(); } }
            finally { in.close(); }
            return mFile = f;
        }
    }
    private static final class FileSource extends Source { final File f; FileSource(File f) { this.f = f; } InputStream open() throws IOException { return new FileInputStream(f); } File direct() { return f; } }
    private static final class BytesSource extends Source { final byte[] b; final int off, len; BytesSource(byte[] b, int off, int len) { this.b = b; this.off = off; this.len = len; } InputStream open() { return new ByteArrayInputStream(b, off, len); } }

    public static Source createSource(File f) { if (f == null) throw new NullPointerException("file"); return new FileSource(f); }
    public static Source createSource(byte[] data) { return createSource(data, 0, data.length); }
    public static Source createSource(byte[] data, int off, int len) {
        if (data == null) throw new NullPointerException("data");
        if (off < 0 || len < 0 || off + len > data.length) throw new ArrayIndexOutOfBoundsException("off " + off + " len " + len);
        return new BytesSource(data, off, len);
    }
    public static Source createSource(ByteBuffer buf) {
        ByteBuffer d = buf.slice(); byte[] b = new byte[d.remaining()]; d.get(b); return new BytesSource(b, 0, b.length);
    }
    public static Source createSource(final ContentResolver cr, final Uri uri) {
        return new Source() {
            InputStream open() throws IOException { return cr.openInputStream(uri); }
            File direct() { return "file".equals(uri.getScheme()) && uri.getPath() != null ? new File(uri.getPath()) : null; }
        };
    }
    public static Source createSource(final ContentResolver cr, final Uri uri, final Resources res) { Source s = createSource(cr, uri); s.mRes = res; return s; }
    public static Source createSource(final AssetManager am, final String name) { return new Source() { InputStream open() throws IOException { return am.open(name); } }; }
    public static Source createSource(final Resources res, final int id) {
        Source s = new Source() {
            InputStream open() throws IOException { return res.openRawResource(id); }
            File direct() {
                try { Drawable d = res.getDrawable(id); if (d instanceof BitmapDrawable && ((BitmapDrawable) d).getBitmap() != null) { String p = ((BitmapDrawable) d).getBitmap().lab$path(); return p == null ? null : new File(p); } }
                catch (RuntimeException e) {}
                return null;
            }
        };
        s.mRes = res;
        return s;
    }
    public static Source createSource(final Callable<AssetFileDescriptor> c) {
        return new Source() { InputStream open() throws IOException { try { return c.call().createInputStream(); } catch (IOException e) { throw e; } catch (Exception e) { throw new IOException(e); } } };
    }

    public static boolean isMimeTypeSupported(String mime) {
        if (mime == null) throw new NullPointerException("mime");
        String m = mime.toLowerCase(java.util.Locale.ROOT);
        return m.equals("image/png") || m.equals("image/jpeg") || m.equals("image/webp") || m.equals("image/gif") || m.equals("image/heif")
                || m.equals("image/heic") || m.equals("image/bmp") || m.equals("image/x-ico") || m.equals("image/vnd.wap.wbmp");
    }

    /** Reads the first bytes to name the format, since a cached copy has no file extension. */
    static String sniff(File f) {
        byte[] h = new byte[12]; int n = 0;
        try { InputStream in = new FileInputStream(f); try { int r; while (n < 12 && (r = in.read(h, n, 12 - n)) > 0) n += r; } finally { in.close(); } } catch (IOException e) { return null; }
        if (n >= 8 && (h[0] & 0xff) == 0x89 && h[1] == 'P' && h[2] == 'N' && h[3] == 'G') return "image/png";
        if (n >= 3 && (h[0] & 0xff) == 0xff && (h[1] & 0xff) == 0xd8) return "image/jpeg";
        if (n >= 12 && h[0] == 'R' && h[1] == 'I' && h[2] == 'F' && h[3] == 'F' && h[8] == 'W' && h[9] == 'E' && h[10] == 'B' && h[11] == 'P') return "image/webp";
        if (n >= 6 && h[0] == 'G' && h[1] == 'I' && h[2] == 'F') return "image/gif";
        if (n >= 2 && h[0] == 'B' && h[1] == 'M') return "image/bmp";
        if (n >= 12 && h[4] == 'f' && h[5] == 't' && h[6] == 'y' && h[7] == 'p') return h[8] == 'a' && h[9] == 'v' && h[10] == 'i' ? "image/avif" : "image/heif";
        return null;
    }

    final Source mSource; final ImageInfo mInfo;
    int mTargetW, mTargetH, mAllocator, mMemoryPolicy = MEMORY_POLICY_DEFAULT; boolean mMutable, mUnpremul, mDecodeAsAlphaMask; Rect mCrop;
    PostProcessor mPost; OnPartialImageListener mPartial; ColorSpace mColorSpace;
    private ImageDecoder(Source s, ImageInfo info) { mSource = s; mInfo = info; mTargetW = info.mW; mTargetH = info.mH; }

    public void setTargetSize(int w, int h) { if (w <= 0 || h <= 0) throw new IllegalArgumentException("Dimensions must be positive! provided (" + w + ", " + h + ")"); mTargetW = w; mTargetH = h; }
    public void setTargetSampleSize(int s) { if (s <= 0) throw new IllegalArgumentException("sampleSize must be positive! provided " + s); mTargetW = Math.max(1, (mInfo.mW + s - 1) / s); mTargetH = Math.max(1, (mInfo.mH + s - 1) / s); }
    public void setAllocator(int a) { if (a < ALLOCATOR_DEFAULT || a > ALLOCATOR_HARDWARE) throw new IllegalArgumentException("invalid allocator " + a); mAllocator = a; }
    public int getAllocator() { return mAllocator; }
    public void setMutableRequired(boolean m) { mMutable = m; }
    public boolean isMutableRequired() { return mMutable; }
    @Deprecated public ImageDecoder setMutable(boolean m) { mMutable = m; return this; }
    public void setUnpremultipliedRequired(boolean u) { mUnpremul = u; }
    public boolean isUnpremultipliedRequired() { return mUnpremul; }
    public void setDecodeAsAlphaMaskEnabled(boolean e) { mDecodeAsAlphaMask = e; }
    public boolean isDecodeAsAlphaMaskEnabled() { return mDecodeAsAlphaMask; }
    public void setMemorySizePolicy(int p) { mMemoryPolicy = p; }
    public int getMemorySizePolicy() { return mMemoryPolicy; }
    public void setCrop(Rect r) { mCrop = r; }
    public Rect getCrop() { return mCrop; }
    public void setPostProcessor(PostProcessor p) { mPost = p; }
    public PostProcessor getPostProcessor() { return mPost; }
    public void setOnPartialImageListener(OnPartialImageListener l) { mPartial = l; }
    public OnPartialImageListener getOnPartialImageListener() { return mPartial; }
    public void setTargetColorSpace(ColorSpace c) { mColorSpace = c; }
    public void close() {}

    private static ImageDecoder header(Source s, OnHeaderDecodedListener l) throws IOException {
        File f;
        try { f = s.file(); } catch (IOException e) { throw new DecodeException(DecodeException.SOURCE_EXCEPTION, "Failed to read the image source", e, s); }
        int[] wh = Droid.be.imageSize(f.getPath());
        if (wh == null || wh[0] <= 0 || wh[1] <= 0) throw new DecodeException(DecodeException.SOURCE_MALFORMED_DATA, "Failed to create image decoder with message 'unimplemented'Input contained an error.", null, s);
        String mime = sniff(f);
        ImageDecoder d = new ImageDecoder(s, new ImageInfo(wh[0], wh[1], mime == null ? "image/unknown" : mime));
        if (l != null) l.onHeaderDecoded(d, d.mInfo, s);
        return d;
    }
    private Bitmap bitmap() throws IOException {
        Bitmap b = Bitmap.lab$file(mSource.file().getPath(), mTargetW, mTargetH);
        if (mCrop != null) {
            Rect c = mCrop;
            if (c.left < 0 || c.top < 0 || c.right > mTargetW || c.bottom > mTargetH || c.width() <= 0 || c.height() <= 0) throw new IllegalStateException("Subset " + c + " not contained by scaled image bounds: (" + mTargetW + " x " + mTargetH + ")");
            b = Bitmap.createBitmap(b, c.left, c.top, c.width(), c.height());
        }
        if (mPost != null) {
            if (!b.isMutable()) b = b.copy(Bitmap.Config.ARGB_8888, true);
            mPost.onPostProcess(new Canvas(b));
        }
        else if (mMutable && !b.isMutable()) b = b.copy(Bitmap.Config.ARGB_8888, true);
        return b;
    }
    public static Bitmap decodeBitmap(Source s) throws IOException { return decodeBitmap(s, null); }
    public static Bitmap decodeBitmap(Source s, OnHeaderDecodedListener l) throws IOException {
        if (s == null) throw new NullPointerException("source");
        ImageDecoder d = header(s, l);
        if (d.mAllocator == ALLOCATOR_HARDWARE && d.mMutable) throw new IllegalStateException("Cannot make mutable HARDWARE Bitmap!");
        return d.bitmap();
    }
    public static Drawable decodeDrawable(Source s) throws IOException { return decodeDrawable(s, null); }
    public static Drawable decodeDrawable(Source s, OnHeaderDecodedListener l) throws IOException {
        if (s == null) throw new NullPointerException("source");
        ImageDecoder d = header(s, l);
        return new BitmapDrawable(s.mRes, d.bitmap());
    }
}
