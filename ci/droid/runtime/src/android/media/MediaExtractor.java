package android.media;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import lab.droid.Demux;
import lab.droid.Droid;

/** Android's MediaExtractor on the lab's own container readers (lab.droid.Demux): MP4/M4A/MOV/3GP, MP3, ADTS AAC, WAV */
public final class MediaExtractor {
    public static final int SAMPLE_FLAG_SYNC = 1, SAMPLE_FLAG_ENCRYPTED = 2, SAMPLE_FLAG_PARTIAL_FRAME = 4;
    public static final int SEEK_TO_PREVIOUS_SYNC = 0, SEEK_TO_NEXT_SYNC = 1, SEEK_TO_CLOSEST_SYNC = 2;

    public static final class CasInfo {
        public int getSystemId() { return 0; }
        public ByteBuffer getPrivateData() { return null; }
    }

    private Demux.Source mSrc;
    private List<Demux.Track> mTracks = Collections.emptyList();
    private boolean[] mSel = new boolean[0];
    private int[] mPos = new int[0];
    private byte[] mTmp = new byte[0];

    public MediaExtractor() {}

    // ---- sources ----
    public void setDataSource(String path) throws IOException { setDataSource(path, null); }
    public void setDataSource(String path, Map<String, String> headers) throws IOException {
        if (path == null) throw new IllegalArgumentException("path is null");
        if (path.startsWith("http://") || path.startsWith("https://")) { open(download(path, headers)); return; }
        if (path.startsWith("file://")) path = Uri.parse(path).getPath();
        open(new File(path));
    }
    public void setDataSource(Context c, Uri u, Map<String, String> headers) throws IOException {
        String s = u.getScheme();
        if (s == null || "file".equals(s)) { open(new File(u.getPath())); return; }
        if ("http".equals(s) || "https".equals(s)) { open(download(u.toString(), headers)); return; }
        if ("android.resource".equals(s)) {
            List<String> seg = u.getPathSegments(); int id = 0;
            if (seg.size() == 1) id = Integer.parseInt(seg.get(0)); else if (seg.size() >= 2) id = c.getResources().getIdentifier(seg.get(1), seg.get(0), u.getAuthority());
            open(c.getResources().openRawResourceFd(id).lab$file()); return;
        }
        android.os.ParcelFileDescriptor pfd = c.getContentResolver().openFileDescriptor(u, "r");
        if (pfd != null && pfd.lab$file() != null) { open(pfd.lab$file()); return; }
        InputStream in = c.getContentResolver().openInputStream(u);
        if (in == null) throw new IOException("can't open " + u);
        open(copy(in));
    }
    public void setDataSource(AssetFileDescriptor afd) throws IOException { open(Demux.file(afd.lab$file(), afd.getStartOffset(), afd.getDeclaredLength())); }
    public void setDataSource(FileDescriptor fd) throws IOException { setDataSource(fd, 0, Long.MAX_VALUE); }
    public void setDataSource(FileDescriptor fd, long offset, long length) throws IOException {
        File f = lab.droid.FdFiles.of(fd);
        if (f == null) throw new IOException("MediaExtractor: file descriptor of unknown file");
        open(Demux.file(f, offset, length));
    }
    public void setDataSource(final MediaDataSource d) throws IOException {
        open(new Demux.Source() {
            public int readAt(long pos, byte[] b, int off, int len) throws IOException { int r = d.readAt(pos, b, off, len); return r == 0 ? -1 : r; }
            public long size() throws IOException { long n = d.getSize(); return n < 0 ? Long.MAX_VALUE : n; }
            public void close() throws IOException { d.close(); }
        });
    }

    private void open(File f) throws IOException {
        if (!f.isFile()) throw new IOException("Failed to instantiate extractor. (no such file " + f + ")");
        open(Demux.file(f, 0, -1));
    }
    private void open(Demux.Source s) throws IOException {
        release();
        try { mTracks = Demux.open(s); }
        catch (IOException e) { s.close(); throw e; }
        catch (RuntimeException e) { s.close(); throw new IOException("Failed to instantiate extractor. (" + e + ")"); }
        mSrc = s; mSel = new boolean[mTracks.size()]; mPos = new int[mTracks.size()];
        StringBuilder b = new StringBuilder();
        for (Demux.Track t : mTracks) b.append(' ').append(t.format.getString(MediaFormat.KEY_MIME)).append(" x").append(t.count);
        Droid.log("extractor: " + mTracks.size() + " track(s):" + b);
    }
    private static File download(String url, Map<String, String> headers) throws IOException {
        java.net.HttpURLConnection c = (java.net.HttpURLConnection) new java.net.URL(url).openConnection();
        if (headers != null) for (Map.Entry<String, String> e : headers.entrySet()) c.setRequestProperty(e.getKey(), e.getValue());
        return copy(c.getInputStream());
    }
    private static File copy(InputStream in) throws IOException {
        File f = File.createTempFile("extract", ".media");
        f.deleteOnExit();
        FileOutputStream o = new FileOutputStream(f);
        try { byte[] b = new byte[65536]; int n; while ((n = in.read(b)) > 0) o.write(b, 0, n); } finally { o.close(); in.close(); }
        return f;
    }

    public CasInfo getCasInfo(int index) { return null; }
    public void release() {
        if (mSrc != null) try { mSrc.close(); } catch (IOException e) {}
        mSrc = null; mTracks = Collections.emptyList(); mSel = new boolean[0]; mPos = new int[0];
    }
    @Override protected void finalize() { release(); }

    // ---- tracks ----
    public int getTrackCount() { return mTracks.size(); }
    public MediaFormat getTrackFormat(int i) { return new MediaFormat(track(i).format); }
    public DrmInitData getDrmInitData() { return null; }
    public List<AudioPresentation> getAudioPresentations(int i) { return new ArrayList<AudioPresentation>(); }
    public Map<UUID, byte[]> getPsshInfo() { return null; }
    public void selectTrack(int i) { track(i); mSel[i] = true; }
    public void unselectTrack(int i) { track(i); mSel[i] = false; }
    private Demux.Track track(int i) { if (i < 0 || i >= mTracks.size()) throw new IllegalArgumentException("no track " + i); return mTracks.get(i); }

    // ---- reading ----
    /** the selected track whose next sample comes first */
    private int current() {
        int best = -1; long bt = Long.MAX_VALUE;
        for (int i = 0; i < mSel.length; i++) {
            if (!mSel[i]) continue; Demux.Track t = mTracks.get(i);
            if (mPos[i] >= t.count) continue;
            long ts = t.timeUs[mPos[i]];
            if (ts < bt || (ts == bt && best >= 0 && t.offset[mPos[i]] < mTracks.get(best).offset[mPos[best]])) { bt = ts; best = i; }
        }
        return best;
    }
    public int getSampleTrackIndex() { return current(); }
    public long getSampleTime() { int i = current(); return i < 0 ? -1 : mTracks.get(i).timeUs[mPos[i]]; }
    public int getSampleFlags() { int i = current(); return i < 0 ? -1 : mTracks.get(i).sync[mPos[i]] ? SAMPLE_FLAG_SYNC : 0; }
    public long getSampleSize() {
        int i = current(); if (i < 0) return -1;
        Demux.Track t = mTracks.get(i); int n = t.size[mPos[i]];
        if (t.nalLength == 1 || t.nalLength == 2) { try { return convert(t, mPos[i], null); } catch (IOException e) { return n; } }
        return n;
    }
    public boolean getSampleCryptoInfo(MediaCodec.CryptoInfo info) { return false; }
    public boolean advance() {
        int i = current(); if (i < 0) return false;
        mPos[i]++;
        return current() >= 0;
    }
    public int readSampleData(ByteBuffer buf, int offset) {
        int i = current(); if (i < 0) return -1;
        Demux.Track t = mTracks.get(i); int k = mPos[i], n = t.size[k];
        try {
            if (t.nalLength == 1 || t.nalLength == 2) {
                int m = convert(t, k, null);
                if (m > buf.capacity() - offset) throw new IllegalArgumentException("sample of " + m + " bytes doesn't fit the buffer");
                byte[] out = new byte[m]; convert(t, k, out); put(buf, offset, out, m); return m;
            }
            if (n > buf.capacity() - offset) throw new IllegalArgumentException("sample of " + n + " bytes doesn't fit the buffer");
            if (mTmp.length < n) mTmp = new byte[Math.max(n, mTmp.length * 3 / 2)];
            Demux.readFully(mSrc, t.offset[k], mTmp, 0, n);
            if (t.nalLength == 4) {   // length prefixes become start codes, in place
                for (int p = 0; p + 4 <= n; ) {
                    int l = ((mTmp[p] & 0xff) << 24) | ((mTmp[p + 1] & 0xff) << 16) | ((mTmp[p + 2] & 0xff) << 8) | (mTmp[p + 3] & 0xff);
                    mTmp[p] = 0; mTmp[p + 1] = 0; mTmp[p + 2] = 0; mTmp[p + 3] = 1;
                    if (l < 0) break; p += 4 + l;
                }
            }
            put(buf, offset, mTmp, n);
            return n;
        } catch (IOException e) { Droid.log("extractor: read failed: " + e); return -1; }
    }
    private static void put(ByteBuffer buf, int offset, byte[] b, int n) {
        ByteBuffer d = buf.duplicate(); d.clear(); d.position(offset); d.put(b, 0, n);
        buf.position(offset); buf.limit(offset + n);
    }
    /** 1- or 2-byte NAL lengths: output grows to 4-byte start codes. out == null only measures */
    private int convert(Demux.Track t, int k, byte[] out) throws IOException {
        int n = t.size[k]; byte[] in = new byte[n]; Demux.readFully(mSrc, t.offset[k], in, 0, n);
        int L = t.nalLength, p = 0, o = 0;
        while (p + L <= n) {
            int l = L == 1 ? in[p] & 0xff : ((in[p] & 0xff) << 8) | (in[p + 1] & 0xff); p += L;
            l = Math.min(l, n - p);
            if (out != null) { out[o] = 0; out[o + 1] = 0; out[o + 2] = 0; out[o + 3] = 1; System.arraycopy(in, p, out, o + 4, l); }
            o += 4 + l; p += l;
        }
        return o;
    }

    public void seekTo(long timeUs, int mode) {
        for (int i = 0; i < mSel.length; i++) {
            if (!mSel[i]) continue;
            Demux.Track t = mTracks.get(i);
            int prev = -1, next = -1;
            for (int k = 0; k < t.count; k++) {
                if (!t.sync[k]) continue;
                if (t.timeUs[k] <= timeUs) prev = k; else { next = k; break; }
            }
            int pick;
            if (mode == SEEK_TO_NEXT_SYNC) pick = prev >= 0 && t.timeUs[prev] == timeUs ? prev : next >= 0 ? next : t.count;
            else if (mode == SEEK_TO_CLOSEST_SYNC) pick = prev < 0 ? (next < 0 ? 0 : next) : next < 0 ? prev : (timeUs - t.timeUs[prev] <= t.timeUs[next] - timeUs ? prev : next);
            else pick = prev >= 0 ? prev : (next >= 0 ? next : 0);
            mPos[i] = pick;
        }
    }

    public long getCachedDuration() { return -1; }
    public boolean hasCacheReachedEndOfStream() { return true; }
    public void setLogSessionId(android.media.metrics.LogSessionId id) {}
    public android.media.metrics.LogSessionId getLogSessionId() { return android.media.metrics.LogSessionId.LOG_SESSION_ID_NONE; }
    public android.os.PersistableBundle getMetrics() { return new android.os.PersistableBundle(); }
}
