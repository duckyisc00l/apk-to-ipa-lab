package lab.droid;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * H.264 / HEVC bitstream helpers for the video decoders: split Annex B access units into NAL units, read the picture
 * size from a sequence parameter set, and build the avcC / hvcC records Apple's decoders take.
 */
public final class Nal {
    private Nal() {}

    /** the NAL units of an access unit: Annex B (start codes) or, when it has none, 4-byte length prefixes */
    public static List<byte[]> split(byte[] b, int off, int len) {
        List<byte[]> out = new ArrayList<byte[]>();
        int end = off + len;
        int sc = startCode(b, off, end);
        if (sc != off) {
            // no start code at the front: length-prefixed (avcC style), or one bare NAL unit
            int p = off; boolean ok = len >= 5;
            while (ok && p + 4 <= end) { int n = ((b[p] & 0xff) << 24) | ((b[p + 1] & 0xff) << 16) | ((b[p + 2] & 0xff) << 8) | (b[p + 3] & 0xff); if (n <= 0 || p + 4 + n > end) { ok = false; break; } p += 4 + n; }
            if (ok && p == end) {
                p = off;
                while (p + 4 <= end) { int n = ((b[p] & 0xff) << 24) | ((b[p + 1] & 0xff) << 16) | ((b[p + 2] & 0xff) << 8) | (b[p + 3] & 0xff); out.add(copy(b, p + 4, n)); p += 4 + n; }
                return out;
            }
            if (sc < 0) { if (len > 0) out.add(copy(b, off, len)); return out; }
        }
        int p = sc;
        while (p >= 0 && p < end) {
            int s = p + ((p + 2 < end && b[p + 2] == 1) ? 3 : 4);
            int next = startCode(b, s, end);
            int e = next < 0 ? end : next;
            while (e > s && b[e - 1] == 0) e--;   // trailing zero bytes belong to the next start code
            if (e > s) out.add(copy(b, s, e - s));
            p = next;
        }
        return out;
    }
    /** position of the next 00 00 01 or 00 00 00 01 at or after from, or -1 */
    static int startCode(byte[] b, int from, int end) {
        for (int i = from; i + 2 < end; i++) {
            if (b[i] != 0 || b[i + 1] != 0) continue;
            if (b[i + 2] == 1) return i;
            if (b[i + 2] == 0 && i + 3 < end && b[i + 3] == 1) return i;
        }
        return -1;
    }
    static byte[] copy(byte[] b, int off, int len) { byte[] r = new byte[len]; System.arraycopy(b, off, r, 0, len); return r; }

    public static int avcType(byte[] nal) { return nal.length == 0 ? -1 : nal[0] & 0x1f; }
    public static int hevcType(byte[] nal) { return nal.length == 0 ? -1 : (nal[0] >> 1) & 0x3f; }

    /** NAL units joined with 4-byte big-endian lengths (the sample layout of avcC/hvcC streams) */
    public static byte[] lengthPrefixed(List<byte[]> nals) {
        int n = 0; for (byte[] x : nals) n += 4 + x.length;
        byte[] r = new byte[n]; int p = 0;
        for (byte[] x : nals) { r[p] = (byte) (x.length >>> 24); r[p + 1] = (byte) (x.length >>> 16); r[p + 2] = (byte) (x.length >>> 8); r[p + 3] = (byte) x.length; System.arraycopy(x, 0, r, p + 4, x.length); p += 4 + x.length; }
        return r;
    }

    /** the payload without emulation-prevention bytes (00 00 03 -> 00 00) */
    static byte[] rbsp(byte[] nal, int from) {
        ByteArrayOutputStream o = new ByteArrayOutputStream(nal.length);
        int zeros = 0;
        for (int i = from; i < nal.length; i++) {
            int v = nal[i] & 0xff;
            if (zeros >= 2 && v == 3) { zeros = 0; continue; }
            o.write(v); zeros = v == 0 ? zeros + 1 : 0;
        }
        return o.toByteArray();
    }
    static final class Bits {
        final byte[] b; int pos;
        Bits(byte[] b) { this.b = b; }
        int bit() { if (pos >= b.length * 8) { pos++; return 0; } int v = (b[pos >> 3] >> (7 - (pos & 7))) & 1; pos++; return v; }
        int u(int n) { int v = 0; for (int i = 0; i < n; i++) v = (v << 1) | bit(); return v; }
        void skip(int n) { pos += n; }
        int ue() { int z = 0; while (bit() == 0 && z < 32) z++; return z == 0 ? 0 : (int) ((1L << z) - 1 + u(z)); }
        int se() { int k = ue(); return (k & 1) != 0 ? (k + 1) / 2 : -(k / 2); }
    }

    /** H.264 SPS: {width, height, profile, level} or null */
    public static int[] avcSps(byte[] sps) {
        try {
            Bits r = new Bits(rbsp(sps, 1));
            int profile = r.u(8); r.skip(8); int level = r.u(8); r.ue();
            int chroma = 1, bdl = 0, bdc = 0;
            if (profile == 100 || profile == 110 || profile == 122 || profile == 244 || profile == 44 || profile == 83 || profile == 86 || profile == 118 || profile == 128 || profile == 138 || profile == 139 || profile == 134 || profile == 135) {
                chroma = r.ue(); if (chroma == 3) r.skip(1);
                bdl = r.ue(); bdc = r.ue(); r.skip(1);
                if (r.bit() == 1) for (int i = 0; i < (chroma != 3 ? 8 : 12); i++) if (r.bit() == 1) { int last = 8, next = 8; for (int j = 0; j < (i < 6 ? 16 : 64); j++) { if (next != 0) next = (last + r.se() + 256) % 256; last = next == 0 ? last : next; } }
            }
            r.ue();
            int poc = r.ue();
            if (poc == 0) r.ue();
            else if (poc == 1) { r.skip(1); r.se(); r.se(); int n = r.ue(); for (int i = 0; i < n; i++) r.se(); }
            r.ue(); r.skip(1);
            int wmbs = r.ue() + 1, hmu = r.ue() + 1;
            int frameMbsOnly = r.bit();
            if (frameMbsOnly == 0) r.skip(1);
            r.skip(1);
            int w = wmbs * 16, h = (2 - frameMbsOnly) * hmu * 16;
            if (r.bit() == 1) {
                int cl = r.ue(), cr = r.ue(), ct = r.ue(), cb = r.ue();
                int cx = chroma == 0 ? 1 : chroma == 3 ? 1 : 2, cy = (chroma == 1 ? 2 : 1) * (2 - frameMbsOnly);
                w -= (cl + cr) * cx; h -= (ct + cb) * cy;
            }
            return w > 0 && h > 0 ? new int[] { w, h, profile, level, chroma, bdl, bdc } : null;
        } catch (Throwable t) { return null; }
    }

    /** HEVC SPS: {width, height, chromaFormat, bitDepthLuma, bitDepthChroma, maxSubLayersMinus1, temporalIdNesting} and the 12 general profile_tier_level bytes */
    public static int[] hevcSps(byte[] sps, byte[] ptlOut) {
        try {
            byte[] p = rbsp(sps, 2);
            Bits r = new Bits(p);
            r.skip(4); int maxSub = r.u(3); int nesting = r.u(1);
            int ptlStart = r.pos / 8;
            if (ptlOut != null) System.arraycopy(p, ptlStart, ptlOut, 0, Math.min(12, p.length - ptlStart));
            r.skip(96);
            boolean[] prof = new boolean[8], lev = new boolean[8];
            for (int i = 0; i < maxSub; i++) { prof[i] = r.bit() == 1; lev[i] = r.bit() == 1; }
            if (maxSub > 0) for (int i = maxSub; i < 8; i++) r.skip(2);
            for (int i = 0; i < maxSub; i++) { if (prof[i]) r.skip(88); if (lev[i]) r.skip(8); }
            r.ue();
            int chroma = r.ue(); if (chroma == 3) r.skip(1);
            int w = r.ue(), h = r.ue();
            if (r.bit() == 1) {
                int cl = r.ue(), cr = r.ue(), ct = r.ue(), cb = r.ue();
                int sx = chroma == 1 || chroma == 2 ? 2 : 1, sy = chroma == 1 ? 2 : 1;
                w -= (cl + cr) * sx; h -= (ct + cb) * sy;
            }
            int bl = r.ue() + 8, bc = r.ue() + 8;
            return w > 0 && h > 0 ? new int[] { w, h, chroma, bl, bc, maxSub, nesting } : null;
        } catch (Throwable t) { return null; }
    }

    /** AVCDecoderConfigurationRecord from SPS and PPS NAL units */
    public static byte[] avcC(List<byte[]> sps, List<byte[]> pps) {
        ByteArrayOutputStream o = new ByteArrayOutputStream();
        byte[] s0 = sps.get(0);
        o.write(1); o.write(s0.length > 1 ? s0[1] : 66); o.write(s0.length > 2 ? s0[2] : 0); o.write(s0.length > 3 ? s0[3] : 30);
        o.write(0xFF); o.write(0xE0 | sps.size());
        for (byte[] s : sps) { o.write(s.length >> 8); o.write(s.length); o.write(s, 0, s.length); }
        o.write(pps.size());
        for (byte[] s : pps) { o.write(s.length >> 8); o.write(s.length); o.write(s, 0, s.length); }
        int prof = s0.length > 1 ? s0[1] & 255 : 66;
        if (prof == 100 || prof == 110 || prof == 122 || prof == 144) {   // the high profiles' extra fields
            int[] v = avcSps(s0);
            o.write(0xFC | (v == null ? 1 : v[4])); o.write(0xF8 | (v == null ? 0 : v[5])); o.write(0xF8 | (v == null ? 0 : v[6])); o.write(0);
        }
        return o.toByteArray();
    }

    /** HEVCDecoderConfigurationRecord from VPS, SPS and PPS NAL units */
    public static byte[] hvcC(List<byte[]> vps, List<byte[]> sps, List<byte[]> pps) {
        byte[] ptl = new byte[12];
        int[] s = hevcSps(sps.get(0), ptl);
        if (s == null) s = new int[] { 0, 0, 1, 8, 8, 0, 1 };
        ByteArrayOutputStream o = new ByteArrayOutputStream();
        o.write(1); o.write(ptl, 0, 12);
        o.write(0xF0); o.write(0x00);                // min_spatial_segmentation_idc 0
        o.write(0xFC);                                // parallelismType 0
        o.write(0xFC | (s[2] & 3));
        o.write(0xF8 | ((s[3] - 8) & 7));
        o.write(0xF8 | ((s[4] - 8) & 7));
        o.write(0); o.write(0);                       // avgFrameRate
        o.write(((s[5] + 1) << 3) | (s[6] << 2) | 3); // numTemporalLayers, temporalIdNested, 4-byte lengths
        List<List<byte[]>> arrays = new ArrayList<List<byte[]>>(); int[] types = { 32, 33, 34 };
        arrays.add(vps); arrays.add(sps); arrays.add(pps);
        int n = 0; for (List<byte[]> a : arrays) if (!a.isEmpty()) n++;
        o.write(n);
        for (int i = 0; i < 3; i++) {
            List<byte[]> a = arrays.get(i); if (a.isEmpty()) continue;
            o.write(0x80 | types[i]); o.write(a.size() >> 8); o.write(a.size());
            for (byte[] x : a) { o.write(x.length >> 8); o.write(x.length); o.write(x, 0, x.length); }
        }
        return o.toByteArray();
    }
}
