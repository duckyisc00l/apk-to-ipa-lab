package lab.droid.headless;

import lab.droid.Audio;
import lab.droid.Droid;

/** Sound on the Linux bench: nothing is heard, but streams keep real time (so blocking writes pace the app as on a phone) and log what they would play. */
final class HeadlessAudio implements Audio {
    public int fileDuration(String path) { return -1; }   // the retriever reads MP3 frames itself
    public Pcm openPcm(final int rate, final int channels, final int bufferFrames) {
        Droid.log("audio: pcm stream " + rate + " Hz, " + channels + " ch, buffer " + bufferFrames + " frames");
        return new Pcm() {
            long written, playedBase; long since = -1; boolean released; float peak; int writes;
            long played() { return since < 0 ? playedBase : Math.min(written, playedBase + (System.nanoTime() - since) * rate / 1000000000L); }
            public synchronized void play() { if (since < 0) since = System.nanoTime(); }
            public synchronized void pause() { playedBase = played(); since = -1; }
            public synchronized void flush() { written = played(); }
            public int write(float[] d, int frames) {
                for (int i = 0; i < frames * channels && i < d.length; i++) peak = Math.max(peak, Math.abs(d[i]));
                ++writes; if (writes == 3 || writes == 30 || writes == 300) Droid.log("audio: pcm peak " + Math.round(peak * 100) / 100f + " after " + writes + " writes");
                synchronized (this) { written += frames; }
                while (!released) {
                    long wait; synchronized (this) { if (since < 0 || written - played() <= bufferFrames) break; wait = (written - played() - bufferFrames) * 1000L / rate; }
                    try { Thread.sleep(Math.max(1, Math.min(50, wait))); } catch (InterruptedException e) { break; }
                }
                return frames;
            }
            public synchronized long framesPlayed() { return played(); }
            public void setVolume(float v) {}
            public void release() { released = true; }
        };
    }
    public Player openPlayer(final String src) {
        Droid.log("audio: player " + src);
        return new Player() {
            long since = -1; int base; boolean loop; Runnable end;
            public void prepare(Runnable ready, Failure failed) {
                if (src.startsWith("http") || new java.io.File(src).isFile()) Droid.be.post(ready, 0);
                else failed.failed("no such file: " + src);
            }
            public void play() { if (since < 0) since = System.currentTimeMillis(); }
            public void pause() { base = position(); since = -1; }
            public void seek(int ms) { base = ms; if (since >= 0) since = System.currentTimeMillis(); }
            public int position() { return since < 0 ? base : base + (int) (System.currentTimeMillis() - since); }
            int[] probe;   // duration ms, video width, height: read from the file's own container (MP4, MP3, ...)
            int[] probe() {
                if (probe != null) return probe;
                probe = new int[] { -1, 0, 0 };
                if (src.startsWith("http")) return probe;
                try { lab.droid.Demux.Source s = lab.droid.Demux.file(new java.io.File(src), 0, -1);
                    try { for (lab.droid.Demux.Track t : lab.droid.Demux.open(s)) {
                        android.media.MediaFormat f = t.format;
                        probe[0] = Math.max(probe[0], (int) (f.getLong("durationUs", -1000) / 1000));
                        if (f.getString("mime", "").startsWith("video/")) { probe[1] = f.getInteger("width", 0); probe[2] = f.getInteger("height", 0); }
                    } } finally { s.close(); }
                } catch (Throwable e) { Droid.log("audio: can't read " + src + ": " + e); }
                return probe;
            }
            public int duration() { return probe()[0]; }
            public boolean playing() { return since >= 0; }
            public void setVolume(float v) {}
            public void setLooping(boolean on) { loop = on; }
            public void setSpeed(float s) {}
            public void onEnd(Runnable r) { end = r; }
            public void setVideo(lab.droid.Av.Sink s) { if (s != null) Droid.log("audio: player shows video in a surface"); }
            public int[] videoSize() { int[] p = probe(); return p[1] > 0 ? new int[] { p[1], p[2] } : null; }
            public void release() { since = -1; }
        };
    }
    /** no codecs on the bench: each packet decodes to silence of the codec's frame length, so players' pipelines can be exercised */
    public Decoder openDecoder(final String mime, final int rate, final int channels, byte[] csd) {
        final int frames = mime.equals("audio/mpeg") ? 1152 : mime.equals("audio/mp4a-latm") ? 1024 : mime.equals("audio/flac") ? 4096 : -1;
        if (frames < 0) return null;
        Droid.log("audio: decoder " + mime + " " + rate + " Hz x" + channels + (csd == null ? "" : ", csd " + csd.length + " bytes"));
        return new Decoder() {
            int packets;
            public short[] decode(byte[] p, int off, int len) { if (++packets == 50) Droid.log("audio: decoded 50 " + mime + " packets"); return new short[frames * Math.max(1, channels)]; }
            public int sampleRate() { return rate; }
            public int channels() { return Math.max(1, channels); }
            public void reset() {}
            public void release() {}
        };
    }
}
