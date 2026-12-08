package android.graphics.fonts;

import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/** One font file with its weight and slant. Fonts from memory are written to the cache so the platform can load them. */
public final class Font {
    private final File mFile; private final FontStyle mStyle; private final int mTtc; private final FontVariationAxis[] mAxes;
    private Font(File f, FontStyle s, int ttc, FontVariationAxis[] axes) { mFile = f; mStyle = s; mTtc = ttc; mAxes = axes; }
    public File getFile() { return mFile; }
    public FontStyle getStyle() { return mStyle; }
    public int getTtcIndex() { return mTtc; }
    public FontVariationAxis[] getAxes() { return mAxes == null ? null : mAxes.clone(); }
    public android.os.LocaleList getLocaleList() { return android.os.LocaleList.getEmptyLocaleList(); }
    public ByteBuffer getBuffer() {
        try { byte[] b = new byte[(int) mFile.length()]; java.io.DataInputStream in = new java.io.DataInputStream(new java.io.FileInputStream(mFile)); try { in.readFully(b); } finally { in.close(); } return ByteBuffer.wrap(b).asReadOnlyBuffer(); } catch (Exception e) { return ByteBuffer.allocate(0); }
    }
    public long getSourceIdentifier() { return mFile == null ? 0 : mFile.getAbsolutePath().hashCode(); }
    public String toString() { return "Font {path=" + mFile + ", style=" + mStyle + ", ttcIndex=" + mTtc + "}"; }
    public boolean equals(Object o) { return o instanceof Font && String.valueOf(((Font) o).mFile).equals(String.valueOf(mFile)) && ((Font) o).mStyle.equals(mStyle) && ((Font) o).mTtc == mTtc; }
    public int hashCode() { return String.valueOf(mFile).hashCode() * 31 + mStyle.hashCode(); }

    public static final class Builder {
        private File mFile; private IOException mError; private int mWeight = -1, mSlant = -1, mTtc; private FontVariationAxis[] mAxes;
        public Builder(ByteBuffer buffer) { mFile = cache(buffer); }
        public Builder(File file) { mFile = file; }
        public Builder(android.os.ParcelFileDescriptor fd) { mFile = fd.lab$file(); }
        public Builder(android.os.ParcelFileDescriptor fd, long offset, long size) {
            if (offset == 0 && (size < 0 || size >= fd.getStatSize())) { mFile = fd.lab$file(); return; }
            try {
                java.io.RandomAccessFile r = new java.io.RandomAccessFile(fd.lab$file(), "r");
                try { byte[] b = new byte[(int) size]; r.seek(offset); r.readFully(b); mFile = cache(ByteBuffer.wrap(b)); } finally { r.close(); }
            } catch (IOException e) { mError = e; }
        }
        public Builder(android.content.res.AssetManager am, String path) { mFile = (am != null ? am : new android.content.res.AssetManager()).lab$file(path); }
        public Builder(android.content.res.Resources res, int id) {
            String[] n = lab.droid.Droid.res.name(id);
            String f = n == null ? null : lab.droid.Res.str(lab.droid.Res.map(lab.droid.Droid.res.xml.get("files")).get(n[0] + "/" + n[1]));
            if (f == null) mError = new IOException("no font resource #0x" + Integer.toHexString(id)); else mFile = new File(lab.droid.Droid.be.bundleDir(), f);
        }
        public Builder(Font font) { mFile = font.mFile; mWeight = font.mStyle.getWeight(); mSlant = font.mStyle.getSlant(); mTtc = font.mTtc; mAxes = font.mAxes; }
        public Builder setWeight(int w) { mWeight = w; return this; }
        public Builder setSlant(int s) { mSlant = s; return this; }
        public Builder setTtcIndex(int i) { mTtc = i; return this; }
        public Builder setFontVariationSettings(String s) { mAxes = FontVariationAxis.fromFontVariationSettings(s); return this; }
        public Builder setFontVariationSettings(FontVariationAxis[] a) { mAxes = a == null ? null : a.clone(); return this; }
        public Font build() throws IOException {
            if (mError != null) throw mError;
            if (mFile == null || !mFile.isFile()) throw new IOException("Font file not found: " + mFile);
            int w = mWeight, s = mSlant;
            if (w < 0 || s < 0) {   // like Android, read them from the file's OS/2 table when not given
                int[] ws = os2(mFile); if (w < 0) w = ws[0]; if (s < 0) s = ws[1];
            }
            return new Font(mFile, new FontStyle(w, s), mTtc, mAxes);
        }
        private static File cache(ByteBuffer b) {
            try {
                ByteBuffer d = b.duplicate(); d.rewind(); byte[] bytes = new byte[d.remaining()]; d.get(bytes);
                java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-1"); byte[] h = md.digest(bytes);
                StringBuilder name = new StringBuilder(); for (int i = 0; i < 10; i++) name.append(String.format("%02x", h[i] & 255));
                File dir = new File(lab.droid.Droid.be.dataDir(), "cache/fonts"); dir.mkdirs();
                File f = new File(dir, name + (bytes.length > 4 && bytes[0] == 'O' && bytes[1] == 'T' ? ".otf" : ".ttf"));
                if (!f.isFile() || f.length() != bytes.length) { java.io.FileOutputStream o = new java.io.FileOutputStream(f); try { o.write(bytes); } finally { o.close(); } }
                return f;
            } catch (Exception e) { return null; }
        }
        /** usWeightClass and the italic bit from a TrueType/OpenType file's OS/2 table; 400 upright when unreadable */
        static int[] os2(File f) {
            try {
                java.io.RandomAccessFile r = new java.io.RandomAccessFile(f, "r");
                try {
                    r.seek(4); int n = r.readUnsignedShort();
                    for (int i = 0; i < n; i++) {
                        r.seek(12 + i * 16); byte[] tag = new byte[4]; r.readFully(tag); r.readInt(); long off = r.readInt() & 0xffffffffL;
                        if (tag[0] == 'O' && tag[1] == 'S' && tag[2] == '/' && tag[3] == '2') {
                            r.seek(off + 4); int weight = r.readUnsignedShort();
                            r.seek(off + 62); int sel = r.readUnsignedShort();
                            return new int[] { weight <= 0 ? 400 : weight, (sel & 1) != 0 ? FontStyle.FONT_SLANT_ITALIC : FontStyle.FONT_SLANT_UPRIGHT };
                        }
                    }
                } finally { r.close(); }
            } catch (Exception e) {}
            return new int[] { 400, FontStyle.FONT_SLANT_UPRIGHT };
        }
    }
}
