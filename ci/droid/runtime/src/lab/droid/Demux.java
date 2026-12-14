package lab.droid;

import android.media.MediaFormat;
import java.io.*;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/**
 * Container reading for MediaExtractor, all in Java: MP4/M4A/MOV/3GP (sample tables), MP3, ADTS AAC and WAV.
 * Samples come out the way Android's extractor gives them: H.264/HEVC with 00 00 00 01 start codes,
 * AAC as raw frames (csd-0 is the AudioSpecificConfig), codec setup data in csd-0/csd-1.
 */
public final class Demux {
    private Demux() {}

    // ---- random access to the bytes ----
    public interface Source extends Closeable {
        int readAt(long pos, byte[] b, int off, int len) throws IOException;   // -1 at the end
        long size() throws IOException;
    }
    public static Source file(File f, final long start, long length) throws IOException {
        final RandomAccessFile raf = new RandomAccessFile(f, "r");
        final long len = length < 0 || length == Long.MAX_VALUE ? raf.length() - start : Math.min(length, raf.length() - start);
        return new Source() {
            public synchronized int readAt(long pos, byte[] b, int off, int n) throws IOException {
                if (pos >= len) return -1;
                n = (int) Math.min(n, len - pos);
                raf.seek(start + pos); return raf.read(b, off, n);
            }
            public long size() { return len; }
            public void close() throws IOException { raf.close(); }
        };
    }
    public static void readFully(Source s, long pos, byte[] b, int off, int n) throws IOException {
        while (n > 0) { int r = s.readAt(pos, b, off, n); if (r <= 0) throw new EOFException("media file ends early"); pos += r; off += r; n -= r; }
    }

    // ---- a track: format + sample table ----
    public static final class Track {
        public final MediaFormat format = new MediaFormat();
        public long[] offset; public int[] size; public long[] timeUs; public boolean[] sync; public int count;
        /** H.264/HEVC: length of the NAL size field (1, 2 or 4), 0 = copy samples as they are */
        public int nalLength;
        /** ADTS: bytes of header to drop from each sample */
        public int[] skip;
        void add(long off, int sz, long t, boolean key) {
            if (offset == null) { offset = new long[256]; size = new int[256]; timeUs = new long[256]; sync = new boolean[256]; }
            if (count == offset.length) {
                int n = count * 2; offset = java.util.Arrays.copyOf(offset, n); size = java.util.Arrays.copyOf(size, n);
                timeUs = java.util.Arrays.copyOf(timeUs, n); sync = java.util.Arrays.copyOf(sync, n);
            }
            offset[count] = off; size[count] = sz; timeUs[count] = t; sync[count] = key; count++;
        }
        public int maxSize() { int m = 0; for (int i = 0; i < count; i++) m = Math.max(m, size[i]); return m; }
    }

    /** The tracks of a file, or an IOException when it isn't a container this can read */
    public static List<Track> open(Source s) throws IOException {
        byte[] h = new byte[12]; int n = s.readAt(0, h, 0, 12);
        if (n >= 8 && (tag(h, 4, "ftyp") || tag(h, 4, "moov") || tag(h, 4, "mdat") || tag(h, 4, "wide") || tag(h, 4, "free") || tag(h, 4, "skip"))) return mp4(s);
        if (n >= 12 && tag(h, 0, "RIFF") && tag(h, 8, "WAVE")) return wav(s);
        long id3 = 0;
        if (n >= 10 && tag(h, 0, "ID3")) { byte[] t = new byte[10]; readFully(s, 0, t, 0, 10); id3 = 10 + (((t[6] & 0x7f) << 21) | ((t[7] & 0x7f) << 14) | ((t[8] & 0x7f) << 7) | (t[9] & 0x7f)) + ((t[5] & 0x10) != 0 ? 10 : 0); }
        byte[] f = new byte[4];
        if (s.readAt(id3, f, 0, 4) == 4 && (f[0] & 0xff) == 0xff) {
            if ((f[1] & 0xf6) == 0xf0) return adts(s, id3);
            if ((f[1] & 0xe0) == 0xe0) return mp3(s, id3);
        }
        throw new IOException("Failed to instantiate extractor.");
    }
    private static boolean tag(byte[] b, int o, String t) { for (int i = 0; i < t.length(); i++) if (b[o + i] != t.charAt(i)) return false; return true; }

    // ================= MP4 =================
    private static final class Box { String type; long start, body, end; }
    private static Box box(Source s, long pos, long limit) throws IOException {
        if (pos + 8 > limit) return null;
        byte[] b = new byte[16]; readFully(s, pos, b, 0, 8);
        long sz = u32(b, 0); Box x = new Box(); x.type = new String(b, 4, 4, "ISO-8859-1"); x.start = pos; x.body = pos + 8;
        if (sz == 1) { readFully(s, pos + 8, b, 8, 8); sz = (u32(b, 8) << 32) | u32(b, 12); x.body = pos + 16; }
        else if (sz == 0) sz = limit - pos;
        if (sz < 8) return null;
        x.end = Math.min(limit, pos + sz);
        return x;
    }
    private static long u32(byte[] b, int o) { return ((b[o] & 0xffL) << 24) | ((b[o + 1] & 0xff) << 16) | ((b[o + 2] & 0xff) << 8) | (b[o + 3] & 0xff); }
    private static int u16(byte[] b, int o) { return ((b[o] & 0xff) << 8) | (b[o + 1] & 0xff); }
    private static byte[] body(Source s, Box b) throws IOException {
        long n = b.end - b.body; if (n > 64 << 20) throw new IOException("box too big: " + b.type);
        byte[] d = new byte[(int) n]; readFully(s, b.body, d, 0, d.length); return d;
    }
    private static Box child(Source s, Box parent, long from, String type) throws IOException {
        for (long p = from; ; ) { Box c = box(s, p, parent.end); if (c == null) return null; if (c.type.equals(type)) return c; p = c.end; }
    }

    private static List<Track> mp4(Source s) throws IOException {
        long size = s.size(); Box moov = null;
        for (long p = 0; ; ) { Box b = box(s, p, size); if (b == null) break; if (b.type.equals("moov")) { moov = b; break; } p = b.end; }
        if (moov == null) throw new IOException("MP4 without a moov box");
        List<Track> out = new ArrayList<Track>();
        for (long p = moov.body; ; ) {
            Box b = box(s, p, moov.end); if (b == null) break;
            if (b.type.equals("trak")) { Track t = trak(s, b); if (t != null) out.add(t); }
            p = b.end;
        }
        if (out.isEmpty()) throw new IOException("MP4 without playable tracks");
        return out;
    }

    private static Track trak(Source s, Box trak) throws IOException {
        Box mdia = child(s, trak, trak.body, "mdia"); if (mdia == null) return null;
        Box mdhd = child(s, mdia, mdia.body, "mdhd"), hdlr = child(s, mdia, mdia.body, "hdlr"), minf = child(s, mdia, mdia.body, "minf");
        if (mdhd == null || hdlr == null || minf == null) return null;
        Box stbl = child(s, minf, minf.body, "stbl"); if (stbl == null) return null;
        byte[] md = body(s, mdhd); long timescale, duration; int lang;
        if (md[0] == 1) { timescale = u32(md, 20); duration = (u32(md, 24) << 32) | u32(md, 28); lang = u16(md, 32); }
        else { timescale = u32(md, 12); duration = u32(md, 16); lang = u16(md, 20); }
        if (timescale == 0) return null;
        String handler = new String(body(s, hdlr), 8, 4, "ISO-8859-1");
        Track t = new Track(); MediaFormat f = t.format;
        Box tkhd = child(s, trak, trak.body, "tkhd");
        if (tkhd != null) {
            byte[] th = body(s, tkhd); int v1 = th[0] == 1 ? 12 : 0;
            f.setInteger("track-id", (int) u32(th, 12 + (v1 > 0 ? 8 : 0)));
            int m = 40 + v1;   // the 3x3 matrix: a b at m, c d at m+12
            if (th.length >= m + 16) {
                int a = (int) u32(th, m), bb = (int) u32(th, m + 4), c = (int) u32(th, m + 12);
                int rot = a == 0 && bb == 0x10000 && c == -0x10000 ? 90 : a == 0 && bb == -0x10000 && c == 0x10000 ? 270 : a == -0x10000 ? 180 : 0;
                if (rot != 0) f.setInteger(MediaFormat.KEY_ROTATION, rot);
            }
        }
        if (duration > 0 && duration != 0xffffffffL) f.setLong(MediaFormat.KEY_DURATION, duration * 1000000L / timescale);
        if (lang != 0 && lang != 0x55c4) f.setString(MediaFormat.KEY_LANGUAGE, "" + (char) (((lang >> 10) & 31) + 0x60) + (char) (((lang >> 5) & 31) + 0x60) + (char) ((lang & 31) + 0x60));
        Box stsd = child(s, stbl, stbl.body, "stsd"); if (stsd == null) return null;
        Box entry = box(s, stsd.body + 8, stsd.end); if (entry == null) return null;
        if (!sampleEntry(s, entry, handler, t)) { Droid.log("MediaExtractor: track " + handler + "/" + entry.type + " not supported, left out"); return null; }
        samples(s, stbl, timescale, t);
        if (t.count == 0) return null;
        // edit list: the first real entry's media time is where presentation starts (B-frame delay, encoder delay)
        Box edts = child(s, trak, trak.body, "edts"), elst = edts == null ? null : child(s, edts, edts.body, "elst");
        if (elst != null) {
            byte[] el = body(s, elst); int v = el[0], ne = (int) u32(el, 4), p = 8;
            for (int i = 0; i < ne && p + (v == 1 ? 20 : 12) <= el.length; i++) {
                long mt = v == 1 ? (u32(el, p + 8) << 32) | u32(el, p + 12) : (int) u32(el, p + 4);
                p += v == 1 ? 20 : 12;
                if (mt == -1 || mt == 0xffffffffL) continue;
                if (handler.equals("soun")) { if (mt > 0 && mt < 1 << 16) f.setInteger(MediaFormat.KEY_ENCODER_DELAY, (int) mt); break; }   // as Android: audio keeps its times, the priming is the encoder delay
                long shift = mt * 1000000L / timescale;
                if (shift > 0) for (int k = 0; k < t.count; k++) t.timeUs[k] = Math.max(0, t.timeUs[k] - shift);
                break;
            }
        }
        f.setInteger(MediaFormat.KEY_MAX_INPUT_SIZE, t.maxSize() + (t.nalLength > 0 && t.nalLength < 4 ? t.maxSize() / 2 + 64 : 0));
        if (handler.equals("vide") && duration > 0) f.setInteger(MediaFormat.KEY_FRAME_RATE, Math.max(1, Math.round(t.count * (float) timescale / duration)));
        return t;
    }

    private static boolean sampleEntry(Source s, Box e, String handler, Track t) throws IOException {
        MediaFormat f = t.format; String ty = e.type;
        if (handler.equals("vide")) {
            byte[] b = new byte[78]; readFully(s, e.body, b, 0, 78);
            f.setInteger(MediaFormat.KEY_WIDTH, u16(b, 24)); f.setInteger(MediaFormat.KEY_HEIGHT, u16(b, 26));
            long kids = e.body + 78;
            if (ty.equals("avc1") || ty.equals("avc3")) {
                f.setString(MediaFormat.KEY_MIME, MediaFormat.MIMETYPE_VIDEO_AVC);
                Box c = child(s, e, kids, "avcC"); if (c == null) return ty.equals("avc3");
                byte[] a = body(s, c); t.nalLength = (a[4] & 3) + 1;
                ByteArrayOutputStream sps = new ByteArrayOutputStream(), pps = new ByteArrayOutputStream();
                int p = 5, ns = a[p++] & 31;
                for (int i = 0; i < ns; i++) { int l = u16(a, p); p += 2; startCode(sps); sps.write(a, p, l); p += l; }
                int np = a[p++] & 0xff;
                for (int i = 0; i < np; i++) { int l = u16(a, p); p += 2; startCode(pps); pps.write(a, p, l); p += l; }
                f.setByteBuffer("csd-0", ByteBuffer.wrap(sps.toByteArray())); f.setByteBuffer("csd-1", ByteBuffer.wrap(pps.toByteArray()));
                if (a.length > 3) { f.setInteger(MediaFormat.KEY_PROFILE, avcProfile(a[1] & 0xff)); }
                return true;
            }
            if (ty.equals("hvc1") || ty.equals("hev1")) {
                f.setString(MediaFormat.KEY_MIME, MediaFormat.MIMETYPE_VIDEO_HEVC);
                Box c = child(s, e, kids, "hvcC"); if (c == null) return ty.equals("hev1");
                byte[] a = body(s, c); t.nalLength = (a[21] & 3) + 1;
                ByteArrayOutputStream csd = new ByteArrayOutputStream();
                int p = 23, arrays = a[22] & 0xff;
                for (int i = 0; i < arrays; i++) {
                    p++; int nn = u16(a, p); p += 2;
                    for (int j = 0; j < nn; j++) { int l = u16(a, p); p += 2; startCode(csd); csd.write(a, p, l); p += l; }
                }
                f.setByteBuffer("csd-0", ByteBuffer.wrap(csd.toByteArray()));
                return true;
            }
            if (ty.equals("mp4v")) { f.setString(MediaFormat.KEY_MIME, MediaFormat.MIMETYPE_VIDEO_MPEG4); esds(s, e, kids, f); return true; }
            if (ty.equals("vp09")) { f.setString(MediaFormat.KEY_MIME, MediaFormat.MIMETYPE_VIDEO_VP9); return true; }
            if (ty.equals("av01")) { f.setString(MediaFormat.KEY_MIME, MediaFormat.MIMETYPE_VIDEO_AV1); Box c = child(s, e, kids, "av1C"); if (c != null) f.setByteBuffer("csd-0", ByteBuffer.wrap(body(s, c))); return true; }
            if (ty.equals("s263") || ty.equals("h263")) { f.setString(MediaFormat.KEY_MIME, MediaFormat.MIMETYPE_VIDEO_H263); return true; }
            return false;
        }
        if (handler.equals("soun")) {
            byte[] b = new byte[28]; readFully(s, e.body, b, 0, 28);
            int ver = u16(b, 8), ch = u16(b, 16); long rate = u32(b, 24) >>> 16;
            long kids = e.body + 28 + (ver == 1 ? 16 : ver == 2 ? 36 : 0);
            if (ver == 2) { byte[] v2 = new byte[36]; readFully(s, e.body + 28, v2, 0, 36); rate = Math.round(Double.longBitsToDouble((u32(v2, 4) << 32) | u32(v2, 8))); ch = (int) u32(v2, 12); }
            f.setInteger(MediaFormat.KEY_CHANNEL_COUNT, ch); f.setInteger(MediaFormat.KEY_SAMPLE_RATE, (int) rate);
            if (ty.equals("mp4a")) {
                f.setString(MediaFormat.KEY_MIME, MediaFormat.MIMETYPE_AUDIO_AAC);
                int oti = esds(s, e, kids, f);
                if (oti == 0x69 || oti == 0x6b) { f.setString(MediaFormat.KEY_MIME, MediaFormat.MIMETYPE_AUDIO_MPEG); f.removeKey("csd-0"); }
                ByteBuffer csd = f.getByteBuffer("csd-0");
                if (csd != null && csd.remaining() >= 2 && f.getString(MediaFormat.KEY_MIME).equals(MediaFormat.MIMETYPE_AUDIO_AAC)) {
                    int obj = (csd.get(0) & 0xff) >> 3; f.setInteger(MediaFormat.KEY_AAC_PROFILE, obj);
                    int sri = ((csd.get(0) & 7) << 1) | ((csd.get(1) & 0xff) >> 7), chc = (csd.get(1) >> 3) & 15;
                    if (sri < SR.length) f.setInteger(MediaFormat.KEY_SAMPLE_RATE, SR[sri]);
                    if (chc > 0 && chc < 7) f.setInteger(MediaFormat.KEY_CHANNEL_COUNT, chc);
                }
                f.setInteger("is-adts", 0);
                return true;
            }
            if (ty.equals(".mp3")) { f.setString(MediaFormat.KEY_MIME, MediaFormat.MIMETYPE_AUDIO_MPEG); return true; }
            if (ty.equals("Opus")) { f.setString(MediaFormat.KEY_MIME, MediaFormat.MIMETYPE_AUDIO_OPUS); return true; }
            if (ty.equals("fLaC")) { f.setString(MediaFormat.KEY_MIME, MediaFormat.MIMETYPE_AUDIO_FLAC); return true; }
            if (ty.equals("samr")) { f.setString(MediaFormat.KEY_MIME, MediaFormat.MIMETYPE_AUDIO_AMR_NB); return true; }
            if (ty.equals("sawb")) { f.setString(MediaFormat.KEY_MIME, MediaFormat.MIMETYPE_AUDIO_AMR_WB); return true; }
            if (ty.equals("ac-3")) { f.setString(MediaFormat.KEY_MIME, MediaFormat.MIMETYPE_AUDIO_AC3); return true; }
            if (ty.equals("ec-3")) { f.setString(MediaFormat.KEY_MIME, MediaFormat.MIMETYPE_AUDIO_EAC3); return true; }
            if (ty.equals("alac")) { f.setString(MediaFormat.KEY_MIME, "audio/alac"); return true; }
            return false;
        }
        if (handler.equals("text") || handler.equals("sbtl") || handler.equals("subt")) {
            if (ty.equals("tx3g")) { f.setString(MediaFormat.KEY_MIME, "text/3gpp-tt"); return true; }
            if (ty.equals("wvtt")) { f.setString(MediaFormat.KEY_MIME, MediaFormat.MIMETYPE_TEXT_VTT); return true; }
        }
        return false;
    }
    private static final int[] SR = { 96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350 };
    private static void startCode(ByteArrayOutputStream o) { o.write(0); o.write(0); o.write(0); o.write(1); }
    private static int avcProfile(int p) { switch (p) { case 66: return 1; case 77: return 2; case 88: return 4; case 100: return 8; case 110: return 16; case 122: return 32; case 244: return 64; default: return 1; } }

    /** esds: the decoder config's object type; its DecoderSpecificInfo becomes csd-0 */
    private static int esds(Source s, Box e, long kids, MediaFormat f) throws IOException {
        Box c = child(s, e, kids, "esds"); if (c == null) { Box wave = child(s, e, kids, "wave"); if (wave != null) c = child(s, wave, wave.body, "esds"); }
        if (c == null) return 0;
        byte[] d = body(s, c); int p = 4, oti = 0;
        while (p < d.length) {
            int tg = d[p++] & 0xff; int len = 0, k = 0;
            do { if (p >= d.length) return oti; len = (len << 7) | (d[p] & 0x7f); } while ((d[p++] & 0x80) != 0 && ++k < 4);
            if (tg == 3) { int fl = d[p + 2] & 0xff; p += 3; if ((fl & 0x80) != 0) p += 2; if ((fl & 0x40) != 0) p += 1 + (d[p] & 0xff); if ((fl & 0x20) != 0) p += 2; continue; }
            if (tg == 4) {
                oti = d[p] & 0xff; long avg = u32(d, p + 9); if (avg > 0) f.setInteger(MediaFormat.KEY_BIT_RATE, (int) avg);
                p += 13; continue;
            }
            if (tg == 5) { byte[] csd = new byte[Math.min(len, d.length - p)]; System.arraycopy(d, p, csd, 0, csd.length); f.setByteBuffer("csd-0", ByteBuffer.wrap(csd)); return oti; }
            p += len;
        }
        return oti;
    }

    private static void samples(Source s, Box stbl, long timescale, Track t) throws IOException {
        byte[] stts = need(s, stbl, "stts"), stsc = need(s, stbl, "stsc");
        Box ctb = child(s, stbl, stbl.body, "ctts"), ssb = child(s, stbl, stbl.body, "stss");
        Box szb = child(s, stbl, stbl.body, "stsz"), sz2 = szb == null ? child(s, stbl, stbl.body, "stz2") : null;
        Box cob = child(s, stbl, stbl.body, "stco"), co64 = cob == null ? child(s, stbl, stbl.body, "co64") : null;
        if ((szb == null && sz2 == null) || (cob == null && co64 == null)) return;
        // sizes
        byte[] sz = body(s, szb != null ? szb : sz2); int n = (int) u32(sz, 8); int[] size = new int[n];
        if (szb != null) { long fixed = u32(sz, 4); for (int i = 0; i < n; i++) size[i] = fixed != 0 ? (int) fixed : (int) u32(sz, 12 + 4 * i); }
        else { int bits = sz[7] & 0xff; for (int i = 0; i < n; i++) size[i] = bits == 4 ? ((sz[12 + i / 2] >> ((i & 1) == 0 ? 4 : 0)) & 15) : bits == 8 ? sz[12 + i] & 0xff : u16(sz, 12 + 2 * i); }
        // chunk offsets
        byte[] co = body(s, cob != null ? cob : co64); int nc = (int) u32(co, 4); long[] chunk = new long[nc];
        for (int i = 0; i < nc; i++) chunk[i] = cob != null ? u32(co, 8 + 4 * i) : (u32(co, 8 + 8 * i) << 32) | u32(co, 12 + 8 * i);
        // sample offsets from stsc
        long[] off = new long[n]; int entries = (int) u32(stsc, 4), si = 0;
        for (int e = 0; e < entries && si < n; e++) {
            int first = (int) u32(stsc, 8 + 12 * e) - 1, per = (int) u32(stsc, 12 + 12 * e);
            int last = e + 1 < entries ? (int) u32(stsc, 8 + 12 * (e + 1)) - 1 : nc;
            for (int c = first; c < last && c < nc && si < n; c++) { long o = chunk[c]; for (int k = 0; k < per && si < n; k++) { off[si] = o; o += size[si]; si++; } }
        }
        n = si;
        // decode times, then presentation times (ctts; signed in version 1 and in practice)
        long[] dts = new long[n]; int ne = (int) u32(stts, 4); long d = 0; int i = 0;
        for (int e = 0; e < ne && i < n; e++) { long cnt = u32(stts, 8 + 8 * e), delta = u32(stts, 12 + 8 * e); for (long k = 0; k < cnt && i < n; k++) { dts[i++] = d; d += delta; } }
        for (; i < n; i++) dts[i] = d;
        if (ctb != null) {
            byte[] ct = body(s, ctb); int ce = (int) u32(ct, 4); i = 0;
            for (int e = 0; e < ce && i < n; e++) { long cnt = u32(ct, 8 + 8 * e); int o = (int) u32(ct, 12 + 8 * e); for (long k = 0; k < cnt && i < n; k++) dts[i++] += o; }
        }
        boolean[] sync = new boolean[n];
        if (ssb == null) java.util.Arrays.fill(sync, true);
        else { byte[] ss = body(s, ssb); int ns = (int) u32(ss, 4); for (int k = 0; k < ns; k++) { int x = (int) u32(ss, 8 + 4 * k) - 1; if (x >= 0 && x < n) sync[x] = true; } }
        t.offset = off; t.size = size; t.sync = sync; t.timeUs = new long[n]; t.count = n;
        for (int k = 0; k < n; k++) t.timeUs[k] = Math.max(0, dts[k]) * 1000000L / timescale;
        if (!t.format.containsKey(MediaFormat.KEY_DURATION) && n > 0) t.format.setLong(MediaFormat.KEY_DURATION, d * 1000000L / timescale);
    }
    private static byte[] need(Source s, Box stbl, String type) throws IOException { Box b = child(s, stbl, stbl.body, type); if (b == null) throw new IOException("MP4 track without " + type); return body(s, b); }

    // ================= MP3 =================
    private static final int[][] BR = {   // kbps by [version index: 0 MPEG1, 1 MPEG2/2.5][bitrate index] for layer III
        { 0, 32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 0 }, { 0, 8, 16, 24, 32, 40, 48, 56, 64, 80, 96, 112, 128, 144, 160, 0 } };
    private static final int[] MR = { 44100, 48000, 32000 };
    private static List<Track> mp3(Source s, long start) throws IOException {
        Track t = new Track(); long size = s.size(), pos = start, us = 0; int rate = 0, ch = 2, bitrate = 0;
        InputStream in = new BufferedInputStream(new SourceStream(s, start), 65536); byte[] h = new byte[4]; long at = start;
        while (pos + 4 <= size) {
            if (at != pos) { long k = pos - at; while (k > 0) { long sk = in.skip(k); if (sk <= 0) break; k -= sk; at += sk; } if (at != pos) break; }
            if (in.read(h, 0, 4) < 4) break; at += 4;
            int b1 = h[1] & 0xff, b2 = h[2] & 0xff;
            boolean ok = (h[0] & 0xff) == 0xff && (b1 & 0xe0) == 0xe0 && ((b1 >> 1) & 3) == 1;
            int ver = (b1 >> 3) & 3, bri = b2 >> 4, sri = (b2 >> 2) & 3;
            if (!ok || ver == 1 || bri == 0 || bri == 15 || sri == 3) { if (t.count > 0 && pos - t.offset[t.count - 1] > 8192) break; pos++; continue; }
            int sr = MR[sri] >> (ver == 3 ? 0 : ver == 2 ? 1 : 2), kb = BR[ver == 3 ? 0 : 1][bri], pad = (b2 >> 1) & 1;
            int spf = ver == 3 ? 1152 : 576, len = spf / 8 * kb * 1000 / sr + pad;
            if (len < 4) { pos++; continue; }
            if (rate == 0) { rate = sr; ch = ((h[3] & 0xff) >> 6) == 3 ? 1 : 2; bitrate = kb * 1000; }
            t.add(pos, (int) Math.min(len, size - pos), us, true); us += spf * 1000000L / sr;
            pos += len;
        }
        in.close();
        if (t.count == 0) throw new IOException("no MP3 frames");
        t.format.setString(MediaFormat.KEY_MIME, MediaFormat.MIMETYPE_AUDIO_MPEG);
        t.format.setInteger(MediaFormat.KEY_SAMPLE_RATE, rate); t.format.setInteger(MediaFormat.KEY_CHANNEL_COUNT, ch);
        t.format.setInteger(MediaFormat.KEY_BIT_RATE, bitrate); t.format.setLong(MediaFormat.KEY_DURATION, us);
        t.format.setInteger(MediaFormat.KEY_MAX_INPUT_SIZE, t.maxSize());
        List<Track> l = new ArrayList<Track>(); l.add(t); return l;
    }

    // ================= ADTS AAC =================
    private static List<Track> adts(Source s, long start) throws IOException {
        Track t = new Track(); long size = s.size(), pos = start, us = 0; byte[] h = new byte[7]; int[] skip = new int[64];
        int rate = 0, ch = 0, prof = 0, sri = 0;
        while (pos + 7 <= size) {
            if (s.readAt(pos, h, 0, 7) < 7) break;
            if ((h[0] & 0xff) != 0xff || (h[1] & 0xf6) != 0xf0) break;
            int hl = (h[1] & 1) == 0 ? 9 : 7, len = ((h[3] & 3) << 11) | ((h[4] & 0xff) << 3) | ((h[5] & 0xff) >> 5);
            if (len <= hl) break;
            if (rate == 0) { prof = ((h[2] & 0xff) >> 6) + 1; sri = ((h[2] & 0xff) >> 2) & 15; ch = ((h[2] & 1) << 2) | ((h[3] & 0xff) >> 6); rate = sri < SR.length ? SR[sri] : 44100; }
            if (t.count == skip.length) skip = java.util.Arrays.copyOf(skip, skip.length * 2);
            skip[t.count] = hl; t.add(pos + hl, len - hl, us, true); us += 1024 * 1000000L / rate; pos += len;
        }
        if (t.count == 0) throw new IOException("no ADTS frames");
        t.skip = null;
        MediaFormat f = t.format;
        f.setString(MediaFormat.KEY_MIME, MediaFormat.MIMETYPE_AUDIO_AAC); f.setInteger(MediaFormat.KEY_SAMPLE_RATE, rate); f.setInteger(MediaFormat.KEY_CHANNEL_COUNT, ch);
        f.setInteger(MediaFormat.KEY_AAC_PROFILE, prof); f.setInteger("is-adts", 0);
        f.setByteBuffer("csd-0", ByteBuffer.wrap(new byte[] { (byte) ((prof << 3) | (sri >> 1)), (byte) (((sri & 1) << 7) | (ch << 3)) }));
        f.setLong(MediaFormat.KEY_DURATION, us); f.setInteger(MediaFormat.KEY_MAX_INPUT_SIZE, t.maxSize());
        List<Track> l = new ArrayList<Track>(); l.add(t); return l;
    }

    // ================= WAV =================
    private static List<Track> wav(Source s) throws IOException {
        long size = s.size(), p = 12; byte[] h = new byte[8]; int fmt = 0, ch = 0, rate = 0, bits = 0;
        while (p + 8 <= size) {
            readFully(s, p, h, 0, 8); long len = (h[4] & 0xffL) | ((h[5] & 0xff) << 8) | ((h[6] & 0xff) << 16) | ((h[7] & 0xffL) << 24);
            if (tag(h, 0, "fmt ")) {
                byte[] f = new byte[16]; readFully(s, p + 8, f, 0, 16);
                fmt = (f[0] & 0xff) | ((f[1] & 0xff) << 8); ch = (f[2] & 0xff) | ((f[3] & 0xff) << 8);
                rate = (int) ((f[4] & 0xffL) | ((f[5] & 0xff) << 8) | ((f[6] & 0xff) << 16) | ((f[7] & 0xffL) << 24)); bits = (f[14] & 0xff) | ((f[15] & 0xff) << 8);
            } else if (tag(h, 0, "data")) {
                if (rate == 0 || ch == 0 || bits == 0) break;
                if (len == 0 || len == 0xffffffffL || p + 8 + len > size) len = size - p - 8;
                Track t = new Track(); int frame = ch * bits / 8, chunk = Math.max(frame, 4096 / frame * frame);
                for (long o = 0; o < len; o += chunk) t.add(p + 8 + o, (int) Math.min(chunk, len - o), o / frame * 1000000L / rate, true);
                MediaFormat f = t.format;
                f.setString(MediaFormat.KEY_MIME, MediaFormat.MIMETYPE_AUDIO_RAW); f.setInteger(MediaFormat.KEY_SAMPLE_RATE, rate); f.setInteger(MediaFormat.KEY_CHANNEL_COUNT, ch);
                f.setInteger(MediaFormat.KEY_PCM_ENCODING, fmt == 3 ? 4 : bits == 8 ? 3 : bits == 24 ? 21 : bits == 32 ? 22 : 2);
                f.setLong(MediaFormat.KEY_DURATION, len / frame * 1000000L / rate); f.setInteger(MediaFormat.KEY_MAX_INPUT_SIZE, chunk);
                List<Track> l = new ArrayList<Track>(); l.add(t); return l;
            }
            p += 8 + len + (len & 1);
        }
        throw new IOException("WAV without audio data");
    }

    private static final class SourceStream extends InputStream {
        private final Source s; private long pos;
        SourceStream(Source s, long pos) { this.s = s; this.pos = pos; }
        @Override public int read() throws IOException { byte[] b = new byte[1]; return read(b, 0, 1) < 1 ? -1 : b[0] & 0xff; }
        @Override public int read(byte[] b, int o, int n) throws IOException { int r = s.readAt(pos, b, o, n); if (r > 0) pos += r; return r; }
        @Override public long skip(long n) throws IOException { long m = Math.max(0, Math.min(n, s.size() - pos)); pos += m; return m; }
    }
}
