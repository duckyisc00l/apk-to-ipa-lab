package lab.droid.ios;

import java.io.File;
import org.robovm.apple.coregraphics.CGSize;
import lab.droid.Audio;
import lab.droid.Droid;
import org.robovm.apple.avfoundation.*;
import org.robovm.apple.coremedia.CMTime;
import org.robovm.apple.foundation.*;
import org.robovm.objc.block.VoidBlock1;
import org.robovm.apple.coreaudio.AudioFormatFlags;
import org.robovm.apple.coreaudio.AudioStreamBasicDescription;
import org.robovm.apple.coreaudio.AudioStreamPacketDescription;
import org.robovm.objc.block.Block2;
import org.robovm.rt.VM;
import org.robovm.rt.bro.ptr.FloatPtr;
import org.robovm.rt.bro.ptr.MachineSizedSIntPtr;

/** Android sound on iPhone: AudioTrack PCM through AVAudioEngine, MediaPlayer through AVPlayer. */
final class IosAudio implements Audio {
    public int fileDuration(String path) {
        try {
            AVURLAsset a = new AVURLAsset(path.startsWith("file:") ? new NSURL(path) : new NSURL(new File(path)), null);
            return IPlayer.ms(a.getDuration());
        } catch (Throwable t) { return -1; }
    }
    private static volatile boolean session;
    private static final Object SESSION = new Object();
    /** Setting the audio session's category can take most of a second (714 ms on the Simulator, on the main thread in an
     *  app's onResume), so it is done on its own thread; a player that starts meanwhile plays under the default category. */
    static void session() {
        if (session) return;
        session = true;
        Thread t = new Thread(new Runnable() { public void run() {
            synchronized (SESSION) {
                if (recordSession) return;   // recording's category already covers playback
                long t0 = System.nanoTime();
                try { AVAudioSession s = AVAudioSession.getSharedInstance(); s.setCategory(AVAudioSessionCategory.Playback); s.setActive(true); }
                catch (Throwable t) { Droid.log("droid: audio session: " + t); }
                long ms = (System.nanoTime() - t0) / 1000000;
                if (ms > 100) Droid.log("perf: audio session ready in " + ms + " ms (off the main thread)");
            }
        }}, "lab-audio-session");
        t.setDaemon(true); t.start();
    }

    private static volatile boolean recordSession;
    /** recording needs play-and-record (sound still comes out of the speaker, not the earpiece); iPhone asks for the microphone on first use */
    static void recordSession() {
        if (recordSession) return;
        synchronized (SESSION) {
        if (recordSession) return;
        recordSession = true; session = true;
        try { AVAudioSession s = AVAudioSession.getSharedInstance(); s.setCategory(AVAudioSessionCategory.PlayAndRecord, AVAudioSessionCategoryOptions.DefaultToSpeaker.set(AVAudioSessionCategoryOptions.AllowBluetooth)); s.setActive(true); }
        catch (Throwable t) { Droid.log("droid: record session: " + t); }
        }
    }
    public Mic openMic(int rate, int channels) { return new IMic(rate, channels); }
    private ISpeech speech;
    public synchronized Speech speech() { if (speech == null) speech = new ISpeech(); return speech; }

    public Recorder openRecorder(String path, int rate, int channels, int bitRate) { return new IRecorder(path, rate, channels, bitRate); }

    public Pcm openPcm(int rate, int channels, int bufferFrames) { return new IPcm(rate, channels, bufferFrames); }
    public Player openPlayer(String src) { return new IPlayer(src); }
    public Decoder openDecoder(String mime, int rate, int channels, byte[] csd) {
        try {
            if ("audio/mpeg".equals(mime)) return new IDecoder(mime, org.robovm.apple.coreaudio.AudioFormat.MPEGLayer3, 0, 1152, rate, channels, null);
            if ("audio/mp4a-latm".equals(mime)) {
                int obj = csd != null && csd.length > 0 ? (csd[0] & 0xff) >> 3 : 2;
                return new IDecoder(mime, org.robovm.apple.coreaudio.AudioFormat.MPEG4AAC, obj == 0 || obj == 31 ? 2 : obj, 1024, rate, channels, csd);
            }
        } catch (Throwable t) { Droid.log("droid: decoder " + mime + ": " + t); }
        return null;
    }

    /** compressed packets to 16-bit PCM with AVAudioConverter (AudioToolbox's MP3 and AAC decoders) */
    static final class IDecoder implements Decoder {
        final String mime; final org.robovm.apple.coreaudio.AudioFormat id; final int flags, fpp, rate, ch; byte[] cookie;
        AVAudioFormat in, out; AVAudioConverter conv; boolean logged, retried;
        IDecoder(String mime, org.robovm.apple.coreaudio.AudioFormat id, int flags, int fpp, int rate, int channels, byte[] cookie) {
            this.mime = mime; this.id = id; this.flags = flags; this.fpp = fpp; this.rate = rate > 0 ? rate : 44100; this.ch = Math.max(1, Math.min(2, channels)); this.cookie = cookie;
            open();
        }
        void open() {
            AudioStreamBasicDescription d = new AudioStreamBasicDescription(rate, id, new AudioFormatFlags(flags), 0, fpp, 0, ch, 0);
            in = new AVAudioFormat(d);
            out = new AVAudioFormat(AVAudioCommonFormat.PCMFormatInt16, rate, ch, true);
            conv = new AVAudioConverter(in, out);
            if (cookie != null && cookie.length > 0) conv.setMagicCookie(new NSData(cookie));
        }
        public short[] decode(byte[] p, int off, int len) {
            short[] r = run(p, off, len);
            if (r == null && !retried && cookie != null) { retried = true; cookie = null; open(); r = run(p, off, len); }   // some streams decode better without the config as a cookie
            return r == null ? new short[0] : r;
        }
        private short[] run(byte[] p, int off, int len) {
            final AVAudioCompressedBuffer cb = new AVAudioCompressedBuffer(in, 1, len);
            VM.newDirectByteBuffer(cb.getDataPointer(), len).put(p, off, len);
            AudioStreamPacketDescription pd = cb.getPacketDescriptions();
            pd.setStartOffset(0); pd.setVariableFramesInPacket(0); pd.setDataByteSize(len);
            cb.setPacketCount(1); cb.setByteLength(len);
            final boolean[] given = { false };
            Block2<Integer, MachineSizedSIntPtr, AVAudioBuffer> feed = new Block2<Integer, MachineSizedSIntPtr, AVAudioBuffer>() {
                public AVAudioBuffer invoke(Integer n, MachineSizedSIntPtr st) {
                    if (given[0]) { st.set(AVAudioConverterInputStatus.NoDataNow.value()); return null; }
                    given[0] = true; st.set(AVAudioConverterInputStatus.HaveData.value()); return cb;
                }
            };
            short[] acc = new short[0];
            for (int round = 0; round < 8; round++) {
                AVAudioPCMBuffer ob = new AVAudioPCMBuffer(out, 8192);
                AVAudioConverterOutputStatus st;
                try { st = conv.convert(ob, feed); }
                catch (Throwable t) { if (!logged) Droid.log("droid: " + mime + " decode: " + t); return null; }
                int n = ob.getFrameLength();
                if (n > 0) {
                    short[] got = new short[n * ch];
                    ob.getInt16ChannelData().get().get(got, 0, got.length);
                    short[] all = new short[acc.length + got.length];
                    System.arraycopy(acc, 0, all, 0, acc.length); System.arraycopy(got, 0, all, acc.length, got.length); acc = all;
                }
                if (st == AVAudioConverterOutputStatus.Error) { if (!logged) Droid.log("droid: " + mime + " decode error"); return acc.length > 0 ? acc : null; }
                if (st != AVAudioConverterOutputStatus.HaveData || n < 8192) break;
            }
            if (!logged && acc.length > 0) { logged = true; Droid.log("droid: decoding " + mime + " " + rate + " Hz x" + ch + " on iOS"); }
            return acc;
        }
        public int sampleRate() { return rate; }
        public int channels() { return ch; }
        public void reset() { conv.reset(); }
        public void release() {}
    }

    /** the microphone through AVAudioEngine's input: its own rate and channels, turned into the app's in a 2-second ring */
    static final class IMic implements Mic {
        final int rate, ch; final float[] ring; final Object lock = new Object();
        int head, count; boolean running, released; double inRate, pos; AVAudioEngine engine;
        IMic(int rate, int channels) { this.rate = rate > 0 ? rate : 44100; ch = Math.max(1, channels); ring = new float[this.rate * 2 * ch]; }
        public boolean start() {
            if (released) return false;
            if (running) return true;
            recordSession();
            try {
                engine = new AVAudioEngine();
                AVAudioInputNode in = engine.getInputNode();
                AVAudioFormat f = in.getOutputFormatForBus(0);
                if (f == null || f.getChannelCount() == 0 || f.getSampleRate() <= 0) { Droid.log("droid: no microphone"); return false; }
                inRate = f.getSampleRate(); pos = 0;
                final int inCh = f.getChannelCount();
                in.installTapOnBus(0, 1024, f, new org.robovm.objc.block.VoidBlock2<AVAudioPCMBuffer, AVAudioTime>() {
                    public void invoke(AVAudioPCMBuffer b, AVAudioTime t) { push(b, inCh); }
                });
                engine.prepare();
                engine.start();
                synchronized (lock) { running = true; head = count = 0; }
                return true;
            } catch (Throwable t) { Droid.log("droid: microphone: " + t); return false; }
        }
        void push(AVAudioPCMBuffer b, int inCh) {
            int n = b.getFrameLength(); if (n <= 0) return;
            FloatPtr.FloatPtrPtr pp = b.getFloatChannelData(); if (pp == null) return;
            float[][] d = new float[inCh][];
            for (int c = 0; c < inCh; c++) d[c] = pp.next(c).get().toFloatArray(n);
            double step = inRate / rate;
            synchronized (lock) {
                if (!running) return;
                int cap = ring.length / ch;
                while (pos < n) {
                    int i = (int) pos; double fr = pos - i;
                    int w = (head + count) % cap;
                    for (int c = 0; c < ch; c++) {
                        float[] src = d[Math.min(c, inCh - 1)];
                        float a = src[i], z = i + 1 < n ? src[i + 1] : a;
                        ring[w * ch + c] = (float) (a + (z - a) * fr);
                    }
                    if (count < cap) count++; else head = (head + 1) % cap;   // a slow reader loses the oldest sound, as on Android
                    pos += step;
                }
                pos -= n;
                lock.notifyAll();
            }
        }
        public int read(float[] out, int frames, boolean blocking) {
            synchronized (lock) {
                while (blocking && running && count == 0) { try { lock.wait(20); } catch (InterruptedException e) { return 0; } }
                int n = Math.min(frames, count), cap = ring.length / ch;
                for (int k = 0; k < n; k++) { System.arraycopy(ring, head * ch, out, k * ch, ch); head = (head + 1) % cap; }
                count -= n;
                return n;
            }
        }
        public void stop() {
            synchronized (lock) { running = false; lock.notifyAll(); }
            try { if (engine != null) { engine.getInputNode().removeTapOnBus(0); engine.stop(); } } catch (Throwable t) {}
            engine = null;
        }
        public void release() { stop(); released = true; }
    }

    /** MediaRecorder's sound through AVAudioRecorder: AAC at the app's rate, channels and bit rate */
    /** TextToSpeech through AVSpeechSynthesizer; Android's rate and pitch (1 = normal) map onto Apple's scales */
    static final class ISpeech extends AVSpeechSynthesizerDelegateAdapter implements Speech {
        final AVSpeechSynthesizer syn = new AVSpeechSynthesizer();
        final java.util.Map<AVSpeechUtterance, Object[]> pending = new java.util.HashMap<AVSpeechUtterance, Object[]>();
        ISpeech() { syn.setDelegate(this); }
        public void speak(final String text, final String lang, final float rate, final float pitch, final float volume, final String id, final Events ev) {
            IosAv.main(new Runnable() { public void run() {
                session();
                AVSpeechUtterance u = new AVSpeechUtterance(text == null ? "" : text);
                if (lang != null) { AVSpeechSynthesisVoice v = new AVSpeechSynthesisVoice(lang); if (v.getLanguage() != null) u.setVoice(v); }
                float def = AVSpeechUtterance.getDefaultSpeechRate(), lo = AVSpeechUtterance.getMinimumSpeechRate(), hi = AVSpeechUtterance.getMaximumSpeechRate();
                float r = rate <= 0 ? def : rate >= 1 ? def + (hi - def) * Math.min(1f, (rate - 1) / 3f) : lo + (def - lo) * rate;
                u.setRate(r);
                u.setPitchMultiplier(Math.max(0.5f, Math.min(2f, pitch <= 0 ? 1 : pitch)));
                u.setVolume(Math.max(0, Math.min(1, volume)));
                synchronized (pending) { pending.put(u, new Object[] { id, ev }); }
                syn.enqueueSpeakUtterance(u);
            } });
        }
        private Object[] take(AVSpeechUtterance u, boolean keep) { synchronized (pending) { return keep ? pending.get(u) : pending.remove(u); } }
        public void didStartSpeechUtterance(AVSpeechSynthesizer s, AVSpeechUtterance u) { Object[] o = take(u, true); if (o != null) ((Events) o[1]).started((String) o[0]); }
        public void didFinishSpeechUtterance(AVSpeechSynthesizer s, AVSpeechUtterance u) { Object[] o = take(u, false); if (o != null) ((Events) o[1]).done((String) o[0]); }
        public void didCancelSpeechUtterance(AVSpeechSynthesizer s, AVSpeechUtterance u) { Object[] o = take(u, false); if (o != null) ((Events) o[1]).stopped((String) o[0]); }
        public void stop() { IosAv.main(new Runnable() { public void run() { syn.stopSpeaking(AVSpeechBoundary.Immediate); } }); }
        public boolean speaking() { return syn.isSpeaking(); }
        public String[] languages() {
            java.util.Set<String> l = new java.util.TreeSet<String>();
            try { for (AVSpeechSynthesisVoice v : AVSpeechSynthesisVoice.getSpeechVoices()) l.add(v.getLanguage()); } catch (Throwable t) {}
            return l.toArray(new String[0]);
        }
    }

    static final class IRecorder implements Recorder {
        final AVAudioRecorder r;
        IRecorder(String path, int rate, int channels, int bitRate) {
            recordSession();
            AVAudioSettings s = new AVAudioSettings().setFormat(org.robovm.apple.coreaudio.AudioFormat.MPEG4AAC)
                .setSampleRate(rate >= 8000 ? rate : 44100).setNumberOfChannels(Math.max(1, Math.min(2, channels)));
            if (bitRate > 0) s.setEncoderSettings(new AVAudioEncoderSettings().setBitRate(bitRate));
            try { r = new AVAudioRecorder(new NSURL(new File(path)), s); }
            catch (NSErrorException e) { throw new RuntimeException(e.getError() == null ? "recorder failed" : e.getError().getLocalizedDescription()); }
            r.setMeteringEnabled(true);
            r.prepareToRecord();
        }
        public boolean start() { return r.record(); }
        public void pause() { r.pause(); }
        public void resume() { r.record(); }
        public void stop() { r.stop(); }
        public int maxAmplitude() {
            if (!r.isRecording()) return 0;
            r.updateMeters();
            double v = Math.pow(10, r.getPeakPowerForChannel(0) / 20.0);
            return (int) Math.max(0, Math.min(32767, v * 32767));
        }
        public void release() { if (r.isRecording()) r.stop(); }
    }

    static final class IPcm implements Pcm {
        final AVAudioEngine engine = new AVAudioEngine();
        final AVAudioPlayerNode node = new AVAudioPlayerNode();
        final AVAudioFormat fmt; final int ch, buf;
        final Object lock = new Object();
        long queued, done; int gen; boolean playing, released;
        long written, base, last;   // frames written in all; frames played before the player was last stopped; last position given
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
            boolean was; long at = framesPlayed();
            synchronized (lock) { was = playing; gen++; queued = 0; lock.notifyAll(); }
            node.stop();   // the player's own clock starts again from 0
            synchronized (lock) { base = at; written = at; last = at; }
            if (was) node.play();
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
            synchronized (lock) { queued += n; written += n; g = gen; }
            node.scheduleBuffer(b, new Runnable() { public void run() {
                synchronized (lock) { if (g == gen) queued -= n; done += n; lock.notifyAll(); }
            }});
            synchronized (lock) {
                while (!released && playing && queued > buf) { try { lock.wait(100); } catch (InterruptedException e) { break; } }
            }
            return frames;
        }
        public int space() { synchronized (lock) { return (int) Math.max(0, buf - queued); } }
        /** where playback is, from the player's own clock (smooth, to the sample), so video kept in step with it isn't
         *  judged late; counting finished buffers instead moved in jumps of a whole buffer */
        public long framesPlayed() {
            long p = -1;
            try {
                AVAudioTime nt = node.getLastRenderTime();
                AVAudioTime pt = nt == null ? null : node.convertNodeTimeToPlayerTime(nt);
                if (pt != null && pt.isSampleTimeValid() && pt.getSampleTime() >= 0) p = pt.getSampleTime();
            } catch (Throwable t) {}
            synchronized (lock) {
                if (p < 0) return last;
                p = Math.min(base + p, written);
                if (p > last) last = p;
                return last;
            }
        }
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
        private AVPlayerLayer layer; private IosAv.ISink sink;
        public void setVideo(final lab.droid.Av.Sink s) {
            IosAv.main(new Runnable() { public void run() {
                if (sink == s) return;
                if (sink != null && layer != null) sink.remove(layer);
                sink = (IosAv.ISink) s;
                if (sink == null) return;
                if (layer == null) { layer = new AVPlayerLayer(p); layer.setVideoGravity(AVLayerVideoGravity.ResizeAspect); }
                sink.put(layer);
                int[] z = videoSize(); if (z != null) sink.setContentSize(z[0], z[1]);
            } });
        }
        public int[] videoSize() {
            try {
                CGSize z = item.getPresentationSize();
                int w = (int) Math.round(z.getWidth()), h = (int) Math.round(z.getHeight());
                return w > 0 && h > 0 ? new int[] { w, h } : null;
            } catch (Throwable t) { return null; }
        }
        public void release() {
            if (sink != null && layer != null) { final IosAv.ISink s = sink; final AVPlayerLayer l = layer; IosAv.main(new Runnable() { public void run() { l.setPlayer(null); s.remove(l); } }); }
            sink = null;
            released = true; playing = false; p.pause();
            if (obs != null) { NSNotificationCenter.getDefaultCenter().removeObserver(obs); obs = null; }
        }
    }
}
