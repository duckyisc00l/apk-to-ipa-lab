package lab.droid.headless;

import lab.droid.Audio;
import lab.droid.Droid;

/** Sound on the Linux bench: nothing is heard, but streams keep real time (so blocking writes pace the app as on a phone) and log what they would play. */
final class HeadlessAudio implements Audio {
    /** from the file's own container (MP4, WAV...); MP3 is left to the retriever, which counts its frames */
    public int fileDuration(String path) {
        if (path == null || path.startsWith("http") || path.toLowerCase().endsWith(".mp3")) return -1;
        try { lab.droid.Demux.Source s = lab.droid.Demux.file(new java.io.File(path), 0, -1);
            try { int ms = -1; for (lab.droid.Demux.Track t : lab.droid.Demux.open(s)) ms = Math.max(ms, (int) (t.format.getLong("durationUs", -1000) / 1000)); return ms; }
            finally { s.close(); }
        } catch (Throwable e) { return -1; }
    }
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
            public synchronized int space() { return (int) Math.max(0, bufferFrames - (written - played())); }
            public void setVolume(float v) {}
            public void release() { released = true; }
        };
    }
    /** no microphone on the bench: a quiet 440 Hz tone arrives in real time, so recording apps see sound and keep pace */
    public Mic openMic(final int rate, final int channels) {
        Droid.log("audio: microphone " + rate + " Hz, " + channels + " ch (bench tone)");
        return new Mic() {
            long since = -1, given; boolean released;
            public synchronized boolean start() { if (since < 0) { since = System.nanoTime(); given = 0; } return true; }
            public synchronized void stop() { since = -1; notifyAll(); }
            public int read(float[] out, int frames, boolean blocking) {
                long from, n;
                synchronized (this) {
                    while (true) {
                        if (since < 0 || released) return 0;
                        long have = (System.nanoTime() - since) * rate / 1000000000L - given;
                        if (have > 0 || !blocking) { n = Math.min(Math.max(0, have), frames); break; }
                        try { wait(5); } catch (InterruptedException e) { return 0; }
                    }
                    from = given; given += n;
                }
                for (int i = 0; i < n; i++) {
                    float v = (float) (0.3 * Math.sin(2 * Math.PI * 440 * (from + i) / rate));
                    for (int c = 0; c < channels; c++) out[i * channels + c] = v;
                }
                return (int) n;
            }
            public synchronized void release() { released = true; since = -1; notifyAll(); }
        };
    }
    /** the bench writes the tone as 16-bit WAV, whatever the name says, so players and extractors on the bench can read it back */
    /** the bench speaks into the log, taking about 60 ms a character, one utterance after another */
    private final Speech speech = new Speech() {
        final java.util.concurrent.ExecutorService q = java.util.concurrent.Executors.newSingleThreadExecutor(new java.util.concurrent.ThreadFactory() {
            public Thread newThread(Runnable r) { Thread t = new Thread(r, "lab-tts"); t.setDaemon(true); return t; } });
        volatile int gen; volatile boolean busy;
        public void speak(final String text, String lang, final float rate, float pitch, float volume, final String id, final Events ev) {
            final int g = gen;
            q.execute(new Runnable() { public void run() {
                if (g != gen) { ev.stopped(id); return; }
                busy = true; Droid.log("tts: says \"" + text + "\"");
                ev.started(id);
                long end = System.currentTimeMillis() + (long) (Math.min(text.length(), 200) * 60 / Math.max(0.25f, rate));
                while (System.currentTimeMillis() < end && g == gen) try { Thread.sleep(10); } catch (InterruptedException e) { break; }
                busy = false;
                if (g == gen) ev.done(id); else ev.stopped(id);
            } });
        }
        public void stop() { gen++; }
        public boolean speaking() { return busy; }
        public String[] languages() { return new String[] { "en-US", "en-GB", "fr-FR", "de-DE", "es-ES", "it-IT", "ja-JP" }; }
    };
    public Speech speech() { return speech; }

    public Recorder openRecorder(final String path, final int rate, final int channels, int bitRate) {
        Droid.log("audio: recorder " + path + " " + rate + " Hz, " + channels + " ch (bench tone, WAV)");
        return new Recorder() {
            long since = -1, done; boolean taken;
            public synchronized boolean start() { since = System.nanoTime(); return true; }
            public synchronized void pause() { if (since >= 0) { done += System.nanoTime() - since; since = -1; } }
            public synchronized void resume() { if (since < 0) since = System.nanoTime(); }
            public synchronized int maxAmplitude() { if (since < 0) return 0; boolean first = !taken; taken = true; return first ? 0 : 9830; }
            public void stop() {
                long ns; synchronized (this) { pause(); ns = done; }
                int frames = (int) Math.min(Integer.MAX_VALUE / 4, ns * rate / 1000000000L), ch = Math.max(1, channels);
                try (java.io.DataOutputStream o = new java.io.DataOutputStream(new java.io.BufferedOutputStream(new java.io.FileOutputStream(path)))) {
                    int data = frames * ch * 2;
                    o.writeBytes("RIFF"); o.writeInt(Integer.reverseBytes(36 + data)); o.writeBytes("WAVEfmt ");
                    o.writeInt(Integer.reverseBytes(16)); o.writeShort(Short.reverseBytes((short) 1)); o.writeShort(Short.reverseBytes((short) ch));
                    o.writeInt(Integer.reverseBytes(rate)); o.writeInt(Integer.reverseBytes(rate * ch * 2)); o.writeShort(Short.reverseBytes((short) (ch * 2))); o.writeShort(Short.reverseBytes((short) 16));
                    o.writeBytes("data"); o.writeInt(Integer.reverseBytes(data));
                    for (int i = 0; i < frames; i++) { short v = (short) (9830 * Math.sin(2 * Math.PI * 440 * i / rate)); for (int c = 0; c < ch; c++) o.writeShort(Short.reverseBytes(v)); }
                } catch (java.io.IOException e) { Droid.log("audio: recorder: " + e); }
                Droid.log("audio: recorded " + (ns / 1000000) + " ms to " + path);
            }
            public void release() {}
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
