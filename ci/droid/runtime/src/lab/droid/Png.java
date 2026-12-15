package lab.droid;

import java.io.*;
import java.util.zip.*;

/** A small PNG writer (8-bit RGBA, no interlace) for pixels an app hands to Bitmap: createBitmap(int[]), setPixels, compress. */
public final class Png {
    private Png() {}

    /** ARGB pixels (Android's order, not premultiplied) to PNG bytes */
    public static byte[] encode(int[] px, int off, int stride, int w, int h) {
        try {
            ByteArrayOutputStream z = new ByteArrayOutputStream(w * h + 64);
            DeflaterOutputStream d = new DeflaterOutputStream(z, new Deflater(Deflater.BEST_SPEED), 65536);
            byte[] row = new byte[w * 4 + 1];
            for (int y = 0; y < h; y++) {
                int i = off + y * stride;
                for (int x = 0, j = 1; x < w; x++, j += 4) {
                    int c = px[i + x];
                    row[j] = (byte) (c >> 16); row[j + 1] = (byte) (c >> 8); row[j + 2] = (byte) c; row[j + 3] = (byte) (c >>> 24);
                }
                d.write(row);
            }
            d.finish();
            ByteArrayOutputStream out = new ByteArrayOutputStream(z.size() + 64);
            out.write(new byte[] { (byte) 0x89, 'P', 'N', 'G', 13, 10, 26, 10 });
            ByteArrayOutputStream ih = new ByteArrayOutputStream(13);
            DataOutputStream ihd = new DataOutputStream(ih);
            ihd.writeInt(w); ihd.writeInt(h); ihd.writeByte(8); ihd.writeByte(6); ihd.writeByte(0); ihd.writeByte(0); ihd.writeByte(0);
            chunk(out, "IHDR", ih.toByteArray());
            chunk(out, "IDAT", z.toByteArray());
            chunk(out, "IEND", new byte[0]);
            return out.toByteArray();
        } catch (IOException e) { return null; }
    }

    private static void chunk(ByteArrayOutputStream out, String type, byte[] data) throws IOException {
        DataOutputStream o = new DataOutputStream(out);
        byte[] t = type.getBytes("ISO-8859-1");
        o.writeInt(data.length); o.write(t); o.write(data);
        CRC32 crc = new CRC32(); crc.update(t); crc.update(data);
        o.writeInt((int) crc.getValue());
    }

    /** the pixels as a PNG file in the app's cache (the same pixels give the same file), or null */
    public static String file(int[] px, int off, int stride, int w, int h) {
        if (w <= 0 || h <= 0) return null;
        int hash = 17;
        for (int y = 0; y < h; y++) { int i = off + y * stride; for (int x = 0; x < w; x++) hash = hash * 31 + px[i + x]; }
        try {
            File dir = new File(Droid.be.dataDir(), "cache/lab-pixels");
            dir.mkdirs();
            File f = new File(dir, w + "x" + h + "-" + Integer.toHexString(hash) + ".png");
            if (f.length() > 0) return f.getPath();
            byte[] b = encode(px, off, stride, w, h);
            if (b == null) return null;
            File tmp = new File(dir, f.getName() + ".tmp" + Thread.currentThread().getId());
            FileOutputStream o = new FileOutputStream(tmp);
            try { o.write(b); } finally { o.close(); }
            if (!tmp.renameTo(f)) { tmp.delete(); return f.length() > 0 ? f.getPath() : null; }
            return f.getPath();
        } catch (Throwable e) { return null; }
    }
}
