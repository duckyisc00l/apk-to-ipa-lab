package lab.droid.ios;

import java.io.File;
import lab.droid.Audio;
import lab.droid.Droid;
import org.robovm.apple.avfoundation.*;
import org.robovm.apple.coremedia.CMTime;
import org.robovm.apple.foundation.*;
import org.robovm.objc.block.VoidBlock1;
import org.robovm.rt.bro.ptr.FloatPtr;

/** Android sound on iPhone: AudioTrack PCM through AVAudioEngine, MediaPlayer through AVPlayer. */
final class IosAudio implements Audio {
    private static boolean session;
    static void session() {
        if (session) return;
        session = true;
        try { AVAudioSession s = AVAudioSession.getSharedInstance(); s.setCategory(AVAudioSessionCategory.Playback); s.setActive(true); }
        catch (Throwable t) { Droid.log("droid: audio session: " + t); }
    }

    public Pcm openPcm(int rate, int channels, int bufferFrames) { return new IPcm(rate, channels, bufferFrames); }
    public Player openPlayer(String src) { return new IPlayer(src); }

    static final class IPcm implements Pcm {
        final AVAudioEngine engine = new AVAudioEngine();
        final AVAudioPlayerNode node = new AVAudioPlayerNode();
        final AVAudioFormat fmt; final int ch, buf;
        final Object lock = new Object();
        long queued, done; int gen; boolean playing, released;
        IPcm(int rate, int channels, int bufferFrames) {
            session();
            ch = Math.max(1, channels); buf = Math.max(1024, bufferFrames);
            fmt = new AVAudioFormat(rate, ch);
            engine.attachNode(node);
            engine.connect(node, engine.getMainMixerNode(), fmt);
            engine.prepare();
        }
        public void play() {
            try { if (!engine.isRunning()) engine.start(); } catch (Throwable t) { Droid.log("droid: audio engine: " + t); return; }
            node.play();
            synchronized (lock) { playing = true; }
        }
        public void pause() { node.pause(); synchronized (lock) { playing = false; lock.notifyAll(); } }
        public void flush() {
            boolean was; synchronized (lock) { was = playing; gen++; queued = 0; lock.notifyAll(); }
            node.stop(); if (was) node.play();
        }
        public int write(float[] d, int frames) {
            if (released || frames <= 0) return 0;
            AVAudioPCMBuffer b = new AVAudioPCMBuffer(fmt, frames);
            FloatPtr.FloatPtrPtr pp = b.getFloatChannelData();
            float[] one = new float[frames];
            for (int c = 0; c < ch; c++) {
                for (int i = 0; i < frames; i++) one[i] = d[i * ch + c];
                pp.next(c).get().set(one, 0, frames);
            }
            b.setFrameLength(frames);
            final int n = frames; final int g;
            synchronized (lock) { queued += n; g = gen; }
            node.scheduleBuffer(b, new Runnable() { public void run() {
                synchronized (lock) { if (g == gen) queued -= n; done += n; lock.notifyAll(); }
            }});
            synchronized (lock) {
                while (!released && playing && queued > buf) { try { lock.wait(100); } catch (InterruptedException e) { break; } }
            }
            return frames;
        }
        public long framesPlayed() { synchronized (lock) { return done; } }
        public void setVolume(float v) { node.setVolume(v); }
        public void release() {
            synchronized (lock) { released = true; playing = false; lock.notifyAll(); }
            try { node.stop(); engine.stop(); } catch (Throwable t) {}
        }
    }

    static final class IPlayer implements Player {
        final AVPlayerItem item; final AVPlayer p; NSObject obs;
        Runnable end; boolean loop, playing, released; float speed = 1f;
        IPlayer(String src) {
            session();
            NSURL u = src.startsWith("http:") || src.startsWith("https:") || src.startsWith("file:") ? new NSURL(src) : new NSURL(new File(src));
            item = new AVPlayerItem(u);
            p = new AVPlayer(item);
            obs = NSNotificationCenter.getDefaultCenter().addObserver(AVPlayerItem.DidPlayToEndTimeNotification(), item, NSOperationQueue.getMainQueue(), new VoidBlock1<NSNotification>() {
                public void invoke(NSNotification n) {
                    if (released) return;
                    if (loop) { p.seekToTime(CMTime.create(0, 1000)); p.play(); return; }
                    playing = false;
                    if (end != null) try { end.run(); } catch (Throwable t) { Droid.report(t); }
                }
            });
        }
        public void prepare(final Runnable ready, final Failure failed) {
            final long until = System.currentTimeMillis() + 60000;
            Droid.be.post(new Runnable() { public void run() {
                if (released) return;
                AVPlayerItemStatus s = item.getStatus();
                if (s == AVPlayerItemStatus.ReadyToPlay) ready.run();
                else if (s == AVPlayerItemStatus.Failed) { NSError e = item.getError(); failed.failed(e == null ? "failed" : e.getLocalizedDescription()); }
                else if (System.currentTimeMillis() > until) failed.failed("timed out");
                else Droid.be.post(this, 100);
            }}, 50);
        }
        public void play() { p.play(); if (speed != 1f) p.setRate(speed); playing = true; }
        public void pause() { p.pause(); playing = false; }
        public void seek(int ms) { p.seekToTime(CMTime.create(ms / 1000.0, 1000)); }
        static int ms(CMTime t) { double s = t == null ? Double.NaN : t.getSeconds(); return Double.isNaN(s) || Double.isInfinite(s) ? -1 : (int) Math.round(s * 1000); }
        public int position() { return Math.max(0, ms(p.getCurrentTime())); }
        public int duration() { return ms(item.getDuration()); }
        public boolean playing() { return playing; }
        public void setVolume(float v) { p.setVolume(v); }
        public void setLooping(boolean on) { loop = on; }
        public void setSpeed(float s) { speed = s <= 0 ? 1f : s; if (playing) p.setRate(speed); }
        public void onEnd(Runnable r) { end = r; }
        public void release() {
            released = true; playing = false; p.pause();
            if (obs != null) { NSNotificationCenter.getDefaultCenter().removeObserver(obs); obs = null; }
        }
    }
}
