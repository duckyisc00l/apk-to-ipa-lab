package lab.droid;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * The part of a video decoder every platform shares: keeps the parameter sets (from csd and in-band), knows the picture
 * size, and turns MediaCodec's Annex B access units into length-prefixed samples for the platform decoder.
 */
public abstract class VideoStream implements Av.VideoDecoder {
    protected final boolean hevc;
    protected final List<byte[]> vps = new ArrayList<byte[]>(), sps = new ArrayList<byte[]>(), pps = new ArrayList<byte[]>();
    protected volatile int[] size;
    private boolean formatDirty;
    protected long samples;

    protected VideoStream(String mime, byte[][] csd) {
        hevc = "video/hevc".equals(mime);
        if (csd != null) for (byte[] c : csd) if (c != null) for (byte[] n : Nal.split(c, 0, c.length)) paramSet(n);
        if (!sps.isEmpty()) { readSize(); formatDirty = true; }
    }
    public int[] size() { return size; }

    /** true when the NAL unit was a parameter set (kept, not part of the picture data) */
    private boolean paramSet(byte[] n) {
        int t = hevc ? Nal.hevcType(n) : Nal.avcType(n);
        List<byte[]> into = hevc ? (t == 32 ? vps : t == 33 ? sps : t == 34 ? pps : null) : (t == 7 ? sps : t == 8 ? pps : null);
        if (into == null) return false;
        for (byte[] x : into) if (Arrays.equals(x, n)) return true;
        if (into == sps) { sps.clear(); pps.clear(); }
        if (into == vps) vps.clear();
        if (into.size() < 8) into.add(n);
        formatDirty = true;
        return true;
    }
    private void readSize() {
        int[] s = hevc ? Nal.hevcSps(sps.get(0), null) : Nal.avcSps(sps.get(0));
        if (s != null) size = new int[] { s[0], s[1] };
    }

    public final synchronized void queue(byte[] d, int off, int len, long ptsUs) {
        List<byte[]> pic = new ArrayList<byte[]>(); boolean key = false;
        for (byte[] n : Nal.split(d, off, len)) {
            if (paramSet(n)) continue;
            int t = hevc ? Nal.hevcType(n) : Nal.avcType(n);
            if (hevc ? (t == 35 || t == 38 || t == 39 || t == 40) : (t == 9 || t == 12)) continue;   // access unit delimiters, filler
            if (hevc ? (t >= 16 && t <= 21) : t == 5) key = true;
            pic.add(n);
        }
        if (formatDirty && !sps.isEmpty() && !pps.isEmpty()) { formatDirty = false; readSize(); onFormat(); }
        if (pic.isEmpty()) return;
        samples++;
        onSample(Nal.lengthPrefixed(pic), ptsUs, key);
    }
    /** the parameter sets changed (or came for the first time): make the platform's format description */
    protected abstract void onFormat();
    /** one picture's NAL units, 4-byte length-prefixed, in decode order */
    protected abstract void onSample(byte[] data, long ptsUs, boolean key);
    protected byte[] avcC() { return Nal.avcC(sps, pps); }
    protected byte[] hvcC() { return Nal.hvcC(vps, sps, pps); }
}
