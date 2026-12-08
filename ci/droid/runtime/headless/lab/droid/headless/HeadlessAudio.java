package lab.droid.headless;

import lab.droid.Audio;
import lab.droid.Droid;

/** Sound on the Linux bench: nothing is heard, but streams keep real time (so blocking writes pace the app as on a phone) and log what they would play. */
final class HeadlessAudio implements Audio {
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
                if (++writes == 3) Droid.log("audio: pcm peak " + Math.round(peak * 100) / 100f + " after " + writes + " writes");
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
            public int duration() { return -1; }
            public boolean playing() { return since >= 0; }
            public void setVolume(float v) {}
            public void setLooping(boolean on) { loop = on; }
            public void setSpeed(float s) {}
            public void onEnd(Runnable r) { end = r; }
            public void release() { since = -1; }
        };
    }
}
