package lab.droid;

/**
 * Camera frames (Av.Frame, YUV 4:2:0 in any row and pixel layout) copied into the layouts Android apps expect: NV21
 * (Y then V,U interleaved), which is what an old-style Camera preview callback gets and what a camera2 ImageReader's
 * YUV_420_888 image is laid over (U and V planes with pixel stride 2, as on most phones). Sizes that differ from the
 * frame are scaled to the nearest pixel, cropping the middle when the shape differs (4:3 out of a 16:9 frame), as a
 * phone camera does rather than squashing the picture.
 */
public final class Yuv {
    private Yuv() {}
    private static final ThreadLocal<byte[][]> TMP = new ThreadLocal<byte[][]>();
    private static byte[][] tmp(int n) {
        byte[][] t = TMP.get();
        if (t == null || t[0].length < n) { t = new byte[][] { new byte[n], new byte[n], new byte[n] }; TMP.set(t); }
        return t;
    }

    /** frame into dst as NV21 of w x h (w, h even): w*h bytes of Y, then w*h/2 of V,U pairs */
    public static void toNv21(Av.Frame f, byte[] dst, int w, int h) {
        int fw = f.width & ~1, fh = f.height & ~1;
        // the part of the frame used: all of it, or the middle band of the output's shape
        int sw = fw, sh = fh, sx = 0, sy = 0;
        if ((long) fw * h > (long) fh * w) { sw = (int) ((long) fh * w / h) & ~1; sx = ((fw - sw) / 2) & ~1; }
        else if ((long) fw * h < (long) fh * w) { sh = (int) ((long) fw * h / w) & ~1; sy = ((fh - sh) / 2) & ~1; }
        byte[][] t = tmp(Math.max(f.yRow, Math.max(f.uvRow, fw)) + 8);
        byte[] row = t[0], ur = t[1], vr = t[2];
        boolean same = sw == w && sh == h;
        for (int r = 0; r < h; r++) {
            int sr = sy + (same ? r : (int) ((long) r * sh / h));
            java.nio.ByteBuffer y = f.y.duplicate(); y.position(sr * f.yRow + sx);
            if (same) { y.get(dst, r * w, w); continue; }
            y.get(row, 0, sw);
            int o = r * w;
            for (int c = 0; c < w; c++) dst[o + c] = row[(int) ((long) c * sw / w)];
        }
        int cw = w / 2, ch = h / 2, scw = sw / 2, sch = sh / 2, px = f.uvPixel <= 0 ? 1 : f.uvPixel, n = (scw - 1) * px + 1;
        for (int r = 0; r < ch; r++) {
            int sr = sy / 2 + (same ? r : (int) ((long) r * sch / ch));
            java.nio.ByteBuffer u = f.u.duplicate(), v = f.v.duplicate();
            int at = sr * f.uvRow + (sx / 2) * px;
            u.position(at); v.position(at);
            u.get(ur, 0, Math.min(n, u.remaining())); v.get(vr, 0, Math.min(n, v.remaining()));
            int o = w * h + r * w;
            for (int c = 0; c < cw; c++) {
                int s = (same ? c : (int) ((long) c * scw / cw)) * px;
                dst[o + 2 * c] = vr[s]; dst[o + 2 * c + 1] = ur[s];
            }
        }
    }
}
