package android.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import java.io.*;
import java.util.Map;
import lab.droid.*;

/**
 * Facts about a media file: its length, ID3 tags and cover picture. The length comes from the platform's media
 * framework where it has one (AVFoundation on iPhone), else from the file's own frames (MP3); tags and the cover
 * picture are read from the ID3v2 header, as Android's retriever reports them.
 */
public class MediaMetadataRetriever implements AutoCloseable {
    public static final int OPTION_PREVIOUS_SYNC = 0, OPTION_NEXT_SYNC = 1, OPTION_CLOSEST_SYNC = 2, OPTION_CLOSEST = 3;
    public static final int METADATA_KEY_CD_TRACK_NUMBER = 0, METADATA_KEY_ALBUM = 1, METADATA_KEY_ARTIST = 2, METADATA_KEY_AUTHOR = 3,
        METADATA_KEY_COMPOSER = 4, METADATA_KEY_DATE = 5, METADATA_KEY_GENRE = 6, METADATA_KEY_TITLE = 7, METADATA_KEY_YEAR = 8,
        METADATA_KEY_DURATION = 9, METADATA_KEY_NUM_TRACKS = 10, METADATA_KEY_WRITER = 11, METADATA_KEY_MIMETYPE = 12,
        METADATA_KEY_ALBUMARTIST = 13, METADATA_KEY_DISC_NUMBER = 14, METADATA_KEY_COMPILATION = 15, METADATA_KEY_HAS_AUDIO = 16,
        METADATA_KEY_HAS_VIDEO = 17, METADATA_KEY_VIDEO_WIDTH = 18, METADATA_KEY_VIDEO_HEIGHT = 19, METADATA_KEY_BITRATE = 20,
        METADATA_KEY_LOCATION = 23, METADATA_KEY_VIDEO_ROTATION = 24, METADATA_KEY_CAPTURE_FRAMERATE = 25,
        METADATA_KEY_HAS_IMAGE = 26, METADATA_KEY_IMAGE_COUNT = 27, METADATA_KEY_VIDEO_FRAME_COUNT = 32, METADATA_KEY_SAMPLERATE = 38, METADATA_KEY_BITS_PER_SAMPLE = 39;

    private String path;
    private Map<String, Object> tags;   // ID3 frames read once per source
    private byte[] picture;

    public MediaMetadataRetriever() {}

    public void setDataSource(String path) {
        if (path == null) throw new IllegalArgumentException("null path");
        if (path.startsWith("file://")) path = Uri.parse(path).getPath();
        if (!path.startsWith("http:") && !path.startsWith("https:") && !new File(path).isFile()) throw new IllegalArgumentException("not a file: " + path);
        this.path = path; tags = null; picture = null; mTracks = null; mTracksRead = false;
    }
    public void setDataSource(String uri, Map<String, String> headers) { setDataSource(uri); }
    public void setDataSource(Context c, Uri uri) {
        if (uri == null) throw new IllegalArgumentException("null uri");
        String s = uri.getScheme();
        if (s == null || "file".equals(s)) { setDataSource(uri.getPath()); return; }
        if ("http".equals(s) || "https".equals(s)) { setDataSource(uri.toString()); return; }
        try {   // content:// and the like: copy to a temporary file the player can open
            InputStream in = c.getContentResolver().openInputStream(uri);
            if (in == null) throw new IllegalArgumentException("can't open " + uri);
            File f = File.createTempFile("mmr", null, c.getCacheDir());
            f.deleteOnExit();
            try (OutputStream out = new FileOutputStream(f)) { byte[] b = new byte[65536]; int n; while ((n = in.read(b)) > 0) out.write(b, 0, n); }
            finally { in.close(); }
            setDataSource(f.getPath());
        } catch (IOException e) { throw new IllegalArgumentException(e); }
    }
    public void setDataSource(FileDescriptor fd, long offset, long length) {
        File f = FdFiles.of(fd);
        if (f == null) throw new IllegalArgumentException("file descriptor of unknown file");
        if (offset <= 0 && (length == Long.MAX_VALUE || length < 0 || length >= f.length())) { setDataSource(f.getPath()); return; }
        try {   // a piece of a bigger file (a raw resource): copy that piece out
            File out = File.createTempFile("mmr", ".mp4"); out.deleteOnExit();
            try (RandomAccessFile in = new RandomAccessFile(f, "r"); OutputStream o = new FileOutputStream(out)) {
                in.seek(offset); byte[] b = new byte[65536]; long left = length; int n;
                while (left > 0 && (n = in.read(b, 0, (int) Math.min(b.length, left))) > 0) { o.write(b, 0, n); left -= n; }
            }
            setDataSource(out.getPath());
        } catch (IOException e) { throw new IllegalArgumentException(e); }
    }
    public void setDataSource(FileDescriptor fd) { setDataSource(fd, 0, Long.MAX_VALUE); }
    public void setDataSource(MediaDataSource ds) { throw new IllegalArgumentException("MediaDataSource is not supported"); }

    public String extractMetadata(int key) {
        if (path == null) throw new IllegalStateException("no data source");
        switch (key) {
            case METADATA_KEY_DURATION: { int ms = duration(); return ms < 0 ? null : Integer.toString(ms); }
            case METADATA_KEY_HAS_AUDIO: { MediaFormat a = track("audio/"); return a != null || video() == null ? "yes" : null; }
            case METADATA_KEY_HAS_VIDEO: return video() != null ? "yes" : null;
            case METADATA_KEY_VIDEO_WIDTH: { MediaFormat v = video(); return v == null ? null : Integer.toString(v.getInteger(MediaFormat.KEY_WIDTH)); }
            case METADATA_KEY_VIDEO_HEIGHT: { MediaFormat v = video(); return v == null ? null : Integer.toString(v.getInteger(MediaFormat.KEY_HEIGHT)); }
            case METADATA_KEY_VIDEO_ROTATION: { MediaFormat v = video(); return v == null ? null : Integer.toString(v.containsKey(MediaFormat.KEY_ROTATION) ? v.getInteger(MediaFormat.KEY_ROTATION) : 0); }
            case METADATA_KEY_NUM_TRACKS: { java.util.List<Demux.Track> t = tracks(); return t == null ? null : Integer.toString(t.size()); }
            case METADATA_KEY_VIDEO_FRAME_COUNT: { java.util.List<Demux.Track> ts = tracks(); if (ts != null) for (Demux.Track t : ts) if (t.format.getString(MediaFormat.KEY_MIME).startsWith("video/")) return Integer.toString(t.count); return null; }
            case METADATA_KEY_CAPTURE_FRAMERATE: { MediaFormat v = video(); return v == null || !v.containsKey(MediaFormat.KEY_FRAME_RATE) ? null : Integer.toString(v.getInteger(MediaFormat.KEY_FRAME_RATE)); }
            case METADATA_KEY_SAMPLERATE: { MediaFormat a = track("audio/"); return a == null || !a.containsKey(MediaFormat.KEY_SAMPLE_RATE) ? null : Integer.toString(a.getInteger(MediaFormat.KEY_SAMPLE_RATE)); }
            case METADATA_KEY_BITRATE: { long len = new File(path).length(); int ms = duration(); return len <= 0 || ms <= 0 ? null : Long.toString(len * 8000L / ms); }
            case METADATA_KEY_MIMETYPE: return video() != null ? "video/mp4" : mime();
            case METADATA_KEY_HAS_IMAGE: return null;
            default: {
                String id = ID3.get(key);
                if (id == null) return null;
                Object v = tags().get(id);
                return v instanceof String ? (String) v : null;
            }
        }
    }
    public byte[] getEmbeddedPicture() { if (path == null) throw new IllegalStateException("no data source"); tags(); return picture; }
    /** a picture from the video (thumbnails, previews): the platform's decoder makes it, upright */
    public Bitmap getFrameAtTime(long timeUs, int option) { return getScaledFrameAtTime(timeUs, option, 0, 0); }
    public Bitmap getFrameAtTime(long timeUs) { return getFrameAtTime(timeUs, OPTION_CLOSEST_SYNC); }
    public Bitmap getFrameAtTime() { return getFrameAtTime(-1); }
    public Bitmap getFrameAtTime(long timeUs, int option, BitmapParams p) { return getFrameAtTime(timeUs, option); }
    public Bitmap getScaledFrameAtTime(long timeUs, int option, int w, int h) {
        if (path == null) throw new IllegalStateException("no data source");
        if (video() == null && !path.startsWith("http")) return null;
        long t = timeUs;
        if (t < 0) { MediaFormat v = video(); long d = v != null && v.containsKey(MediaFormat.KEY_DURATION) ? v.getLong(MediaFormat.KEY_DURATION) : 0; t = Math.min(1000000L, d / 3); }   // Android picks a representative frame
        byte[] jpeg = null;
        try { jpeg = Droid.be.av().videoFrame(path, t, w, h); } catch (Throwable e) { Droid.report("MediaMetadataRetriever frame", e); }
        return jpeg == null ? null : android.graphics.BitmapFactory.decodeByteArray(jpeg, 0, jpeg.length);
    }
    public Bitmap getScaledFrameAtTime(long timeUs, int option, int w, int h, BitmapParams p) { return getScaledFrameAtTime(timeUs, option, w, h); }
    public Bitmap getFrameAtIndex(int i) {
        java.util.List<Demux.Track> ts = tracks();
        if (ts != null) for (Demux.Track t : ts) if (t.format.getString(MediaFormat.KEY_MIME).startsWith("video/")) return i >= 0 && i < t.count ? getFrameAtTime(t.timeUs[i], OPTION_CLOSEST) : null;
        return null;
    }
    public Bitmap getFrameAtIndex(int i, BitmapParams p) { return getFrameAtIndex(i); }
    public java.util.List<Bitmap> getFramesAtIndex(int first, int n) { java.util.List<Bitmap> l = new java.util.ArrayList<Bitmap>(); for (int k = 0; k < n; k++) l.add(getFrameAtIndex(first + k)); return l; }
    public static final class BitmapParams {
        private Bitmap.Config mPref = Bitmap.Config.ARGB_8888, mActual = Bitmap.Config.ARGB_8888;
        public void setPreferredConfig(Bitmap.Config c) { if (c != null) mPref = c; }
        public Bitmap.Config getPreferredConfig() { return mPref; }
        public Bitmap.Config getActualConfig() { return mActual; }
    }

    // ---- the container's tracks (MP4/MOV through Demux), read once per source ----
    private java.util.List<Demux.Track> mTracks; private boolean mTracksRead;
    private java.util.List<Demux.Track> tracks() {
        if (!mTracksRead) {
            mTracksRead = true;
            if (path != null && !path.startsWith("http")) {
                try { Demux.Source src = Demux.file(new File(path), 0, -1); try { mTracks = Demux.open(src); } finally { try { src.close(); } catch (IOException e) {} } }
                catch (Throwable t) { mTracks = null; }
            }
        }
        return mTracks;
    }
    private MediaFormat track(String prefix) { java.util.List<Demux.Track> ts = tracks(); if (ts != null) for (Demux.Track t : ts) { String m = t.format.getString(MediaFormat.KEY_MIME); if (m != null && m.startsWith(prefix)) return t.format; } return null; }
    private MediaFormat video() { return track("video/"); }
    public Bitmap getPrimaryImage() { return null; }
    public void release() { path = null; tags = null; picture = null; mTracks = null; mTracksRead = false; }
    public void close() { release(); }

    private String mime() {
        String p = path.toLowerCase();
        if (p.endsWith(".mp3")) return "audio/mpeg";
        if (p.endsWith(".m4a") || p.endsWith(".mp4") || p.endsWith(".aac")) return "audio/mp4";
        if (p.endsWith(".ogg") || p.endsWith(".opus")) return "audio/ogg";
        if (p.endsWith(".flac")) return "audio/flac";
        return null;
    }

    private int duration() {
        int ms = -1;
        try { ms = Droid.be.audio().fileDuration(path); } catch (Throwable t) { Droid.report("MediaMetadataRetriever duration", t); }
        if (ms <= 0 && !path.startsWith("http")) ms = mp3Duration(new File(path));
        return ms;
    }

    // ---- MP3: Xing/Info frame count when present, else every frame's samples added up ----
    private static final int[][] BITRATE = {   // kbps by [version 1 layer 3, 2, 1 | version 2/2.5 layer 3, 2, 1][index]
        {0, 32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320}, {0, 32, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384},
        {0, 32, 64, 96, 128, 160, 192, 224, 256, 288, 320, 352, 384, 416, 448}, {0, 8, 16, 24, 32, 40, 48, 56, 64, 80, 96, 112, 128, 144, 160},
        {0, 8, 16, 24, 32, 40, 48, 56, 64, 80, 96, 112, 128, 144, 160}, {0, 32, 48, 56, 64, 80, 96, 112, 128, 144, 160, 176, 192, 224, 256} };
    private static final int[][] RATE = { {11025, 12000, 8000}, {0, 0, 0}, {22050, 24000, 16000}, {44100, 48000, 32000} };   // by version bits

    static int mp3Duration(File f) {
        try (InputStream in = new BufferedInputStream(new FileInputStream(f), 65536)) {
            byte[] h = new byte[10];
            if (read(in, h, 10) < 10) return -1;
            if (h[0] == 'I' && h[1] == 'D' && h[2] == '3') { long skip = syncsafe(h, 6) + ((h[5] & 0x10) != 0 ? 20 : 10); skipFully(in, skip - 10); h = new byte[4]; if (read(in, h, 4) < 4) return -1; }
            byte[] hdr = new byte[4]; System.arraycopy(h, 0, hdr, 0, 4);
            double seconds = 0; int frames = 0, lost = 0;
            while (true) {
                int b1 = hdr[1] & 0xFF, b2 = hdr[2] & 0xFF, b3 = hdr[3] & 0xFF;
                int ver = (b1 >> 3) & 3, layer = (b1 >> 1) & 3, bi = b2 >> 4, ri = (b2 >> 2) & 3, pad = (b2 >> 1) & 1;
                boolean ok = (hdr[0] & 0xFF) == 0xFF && (b1 & 0xE0) == 0xE0 && ver != 1 && layer != 0 && bi != 0 && bi != 15 && ri != 3;
                if (!ok) {   // not a frame start: slide one byte and look again
                    if (++lost > 65536) break;
                    hdr[0] = hdr[1]; hdr[1] = hdr[2]; hdr[2] = hdr[3]; int n = in.read(); if (n < 0) break; hdr[3] = (byte) n; continue;
                }
                lost = 0;
                int rate = RATE[ver][ri];
                int kbps = BITRATE[(ver == 3 ? 0 : 3) + (layer - 1)][bi];
                int samples = layer == 3 ? 384 : layer == 2 || ver == 3 ? 1152 : 576;
                int len = layer == 3 ? (12 * kbps * 1000 / rate + pad) * 4 : samples / 8 * kbps * 1000 / rate + pad;
                if (len < 4) break;
                byte[] body = new byte[len - 4];
                int got = read(in, body, body.length);
                if (frames == 0) {   // Xing / Info / VBRI header in the first frame gives the frame count at once
                    int xf = xingFrames(body);
                    if (xf > 0) return (int) Math.round(xf * (double) samples / rate * 1000);
                }
                seconds += (double) samples / rate; frames++;
                if (got < body.length || read(in, hdr, 4) < 4) break;
            }
            return frames == 0 ? -1 : (int) Math.round(seconds * 1000);
        } catch (IOException e) { return -1; }
    }
    private static int xingFrames(byte[] b) {
        for (int i = 0; i + 12 <= Math.min(b.length, 64); i++) {
            if ((b[i] == 'X' && b[i + 1] == 'i' && b[i + 2] == 'n' && b[i + 3] == 'g') || (b[i] == 'I' && b[i + 1] == 'n' && b[i + 2] == 'f' && b[i + 3] == 'o')) {
                if ((b[i + 7] & 1) == 0) return -1;
                return int32(b, i + 8);
            }
            if (b[i] == 'V' && b[i + 1] == 'B' && b[i + 2] == 'R' && b[i + 3] == 'I' && i + 18 <= b.length) return int32(b, i + 14);
        }
        return -1;
    }
    private static int int32(byte[] b, int o) { return ((b[o] & 0xFF) << 24) | ((b[o + 1] & 0xFF) << 16) | ((b[o + 2] & 0xFF) << 8) | (b[o + 3] & 0xFF); }
    private static long syncsafe(byte[] b, int o) { return ((b[o] & 0x7F) << 21) | ((b[o + 1] & 0x7F) << 14) | ((b[o + 2] & 0x7F) << 7) | (b[o + 3] & 0x7F); }
    private static void skipFully(InputStream in, long n) throws IOException { while (n > 0) { long s = in.skip(n); if (s <= 0) { if (in.read() < 0) return; s = 1; } n -= s; } }
    private static int read(InputStream in, byte[] b, int n) throws IOException { int got = 0; while (got < n) { int r = in.read(b, got, n - got); if (r < 0) break; got += r; } return got; }

    // ---- ID3v2.3/2.4 text frames and the front cover ----
    private static final java.util.Map<Integer, String> ID3 = new java.util.HashMap<Integer, String>();
    static {
        ID3.put(METADATA_KEY_TITLE, "TIT2"); ID3.put(METADATA_KEY_ARTIST, "TPE1"); ID3.put(METADATA_KEY_ALBUM, "TALB");
        ID3.put(METADATA_KEY_ALBUMARTIST, "TPE2"); ID3.put(METADATA_KEY_GENRE, "TCON"); ID3.put(METADATA_KEY_COMPOSER, "TCOM");
        ID3.put(METADATA_KEY_CD_TRACK_NUMBER, "TRCK"); ID3.put(METADATA_KEY_YEAR, "TYER"); ID3.put(METADATA_KEY_DATE, "TDRC");
        ID3.put(METADATA_KEY_AUTHOR, "TEXT"); ID3.put(METADATA_KEY_WRITER, "TEXT"); ID3.put(METADATA_KEY_DISC_NUMBER, "TPOS");
    }
    private Map<String, Object> tags() {
        if (tags != null) return tags;
        tags = new java.util.HashMap<String, Object>();
        if (path.startsWith("http")) return tags;
        try (InputStream in = new BufferedInputStream(new FileInputStream(path))) {
            byte[] h = new byte[10];
            if (read(in, h, 10) < 10 || h[0] != 'I' || h[1] != 'D' || h[2] != '3') return tags;
            int major = h[3];
            long size = syncsafe(h, 6);
            if (size > 32 << 20 || major < 3) return tags;
            byte[] t = new byte[(int) size];
            read(in, t, t.length);
            int i = (h[5] & 0x40) != 0 ? 4 + (major == 4 ? (int) syncsafe(t, 0) - 4 : int32(t, 0)) : 0;   // extended header
            while (i + 10 <= t.length && t[i] != 0) {
                String id = new String(t, i, 4, "ISO-8859-1");
                int len = major == 4 ? (int) syncsafe(t, i + 4) : int32(t, i + 4);
                int at = i + 10;
                if (len <= 0 || at + len > t.length) break;
                if (id.charAt(0) == 'T' && !tags.containsKey(id)) tags.put(id, text(t, at, len));
                else if (id.equals("APIC") && picture == null) picture = apic(t, at, len);
                i = at + len;
            }
        } catch (Exception e) { /* tags stay as read so far */ }
        return tags;
    }
    private static String text(byte[] b, int o, int n) throws UnsupportedEncodingException {
        if (n < 1) return "";
        String cs = enc(b[o]);
        String s = new String(b, o + 1, n - 1, cs);
        int z = s.indexOf('\0'); return (z >= 0 ? s.substring(0, z) : s).trim();
    }
    private static String enc(byte e) { return e == 1 ? "UTF-16" : e == 2 ? "UTF-16BE" : e == 3 ? "UTF-8" : "ISO-8859-1"; }
    private static byte[] apic(byte[] b, int o, int n) {
        int end = o + n, e = b[o], i = o + 1;
        while (i < end && b[i] != 0) i++;           // mime type
        i += 2;                                     // its terminator and the picture type
        if (e == 1 || e == 2) { while (i + 1 < end && (b[i] != 0 || b[i + 1] != 0)) i += 2; i += 2; }   // description, two-byte text
        else { while (i < end && b[i] != 0) i++; i++; }
        if (i >= end) return null;
        byte[] out = new byte[end - i]; System.arraycopy(b, i, out, 0, out.length); return out;
    }
}
