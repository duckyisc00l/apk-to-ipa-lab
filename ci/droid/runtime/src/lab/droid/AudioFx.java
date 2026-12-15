package lab.droid;

import java.util.ArrayList;
import java.util.List;

/**
 * Android's audio effects (android.media.audiofx) on the sound an app plays through AudioTrack (ExoPlayer, games, most
 * music players). An effect belongs to an audio session: the session of the player it was made for, or 0 for everything
 * the app plays (Android's "output mix"). Each AudioTrack keeps a Chain that turns the effects that are switched on for its
 * session into filters on its samples, before they reach the iPhone's sound system:
 * equalizer (five bands, Android's stock centres), bass boost (a low shelf up to +15 dB), virtualizer (a wider stereo
 * picture) and loudness enhancer (gain in millibels). A soft limiter keeps boosted sound from clipping.
 */
public final class AudioFx {
    private AudioFx() {}

    /** what one effect asks for; the audiofx classes fill it in and bump the version */
    public static final class Params {
        public final int session; public final int kind;
        public volatile boolean enabled;
        public final float[] bandsDb = new float[5];   // equalizer, dB per band
        public volatile float strength;                // bass boost / virtualizer, 0..1
        public volatile float gainDb;                  // loudness enhancer
        Params(int session, int kind) { this.session = session; this.kind = kind; }
    }
    public static final int EQ = 0, BASS = 1, VIRT = 2, LOUD = 3;
    public static final int[] EQ_CENTRES_HZ = { 60, 230, 910, 3600, 14000 };

    private static final List<Params> sActive = new ArrayList<Params>();
    private static volatile int sVersion;

    public static Params add(int session, int kind) { Params p = new Params(session, kind); synchronized (sActive) { sActive.add(p); } changed(); return p; }
    public static void remove(Params p) { synchronized (sActive) { sActive.remove(p); } changed(); }
    public static void changed() { sVersion++; }

    /** one AudioTrack's filters; call process() on each block of float samples (interleaved) before playing them */
    public static final class Chain {
        private int version = -1, rate, channels; private boolean any, limit;
        private float[][] coef = new float[0][];   // per biquad: b0 b1 b2 a1 a2
        private float[][] state = new float[0][];  // per biquad: per channel x1 x2 y1 y2
        private float side = 1f, mid = 1f, gain = 1f;

        public void process(float[] f, int frames, int ch, int sampleRate, int session) {
            if (sVersion != version || rate != sampleRate || channels != ch) setup(sampleRate, ch, session);
            if (!any) return;
            int n = frames * ch;
            for (int b = 0; b < coef.length; b++) {
                float[] c = coef[b], s = state[b];
                float b0 = c[0], b1 = c[1], b2 = c[2], a1 = c[3], a2 = c[4];
                for (int k = 0; k < ch; k++) {
                    int o = k * 4; float x1 = s[o], x2 = s[o + 1], y1 = s[o + 2], y2 = s[o + 3];
                    for (int i = k; i < n; i += ch) {
                        float x = f[i], y = b0 * x + b1 * x1 + b2 * x2 - a1 * y1 - a2 * y2;
                        x2 = x1; x1 = x; y2 = y1; y1 = y; f[i] = y;
                    }
                    // keep the filter from sitting on denormals in silence
                    if (Math.abs(y1) < 1e-20f) y1 = 0; if (Math.abs(y2) < 1e-20f) y2 = 0;
                    s[o] = x1; s[o + 1] = x2; s[o + 2] = y1; s[o + 3] = y2;
                }
            }
            if (ch == 2 && (side != 1f || mid != 1f)) {
                for (int i = 0; i + 1 < n; i += 2) { float m = (f[i] + f[i + 1]) * 0.5f * mid, d = (f[i] - f[i + 1]) * 0.5f * side; f[i] = m + d; f[i + 1] = m - d; }
            }
            if (gain != 1f) for (int i = 0; i < n; i++) f[i] *= gain;
            if (limit) for (int i = 0; i < n; i++) f[i] = soft(f[i]);
        }

        private void setup(int sampleRate, int ch, int session) {
            version = sVersion; rate = sampleRate; channels = Math.max(1, ch);
            List<float[]> bq = new ArrayList<float[]>();
            float sd = 1f, md = 1f, g = 1f; boolean boost = false;
            List<Params> mine = new ArrayList<Params>();
            synchronized (sActive) { for (Params p : sActive) if (p.enabled && (p.session == 0 || p.session == session)) mine.add(p); }
            for (Params p : mine) {
                switch (p.kind) {
                    case EQ:
                        for (int b = 0; b < EQ_CENTRES_HZ.length; b++) {
                            float db = p.bandsDb[b]; if (Math.abs(db) < 0.05f) continue;
                            bq.add(peak(Math.min(EQ_CENTRES_HZ[b], 0.45f * rate), 0.67f, db, rate)); if (db > 0) boost = true;
                        }
                        break;
                    case BASS:
                        if (p.strength > 0.001f) { bq.add(lowShelf(110, p.strength * 15f, rate)); boost = true; }
                        break;
                    case VIRT:
                        if (p.strength > 0.001f) { sd *= 1f + 1.2f * p.strength; md *= 1f - 0.15f * p.strength; boost = true; }
                        break;
                    case LOUD:
                        if (Math.abs(p.gainDb) > 0.01f) { g *= (float) Math.pow(10, p.gainDb / 20.0); if (p.gainDb > 0) boost = true; }
                        break;
                }
            }
            float[][] nc = bq.toArray(new float[0][]);
            // keep the running state of filters that are still there, so a slider move doesn't click
            float[][] ns = new float[nc.length][];
            for (int i = 0; i < nc.length; i++) ns[i] = i < state.length && state[i].length == channels * 4 ? state[i] : new float[channels * 4];
            coef = nc; state = ns; side = sd; mid = md; gain = g; limit = boost;
            any = nc.length > 0 || sd != 1f || md != 1f || g != 1f;
        }
    }

    /** a gentle limiter: untouched below 0.8, rounded off above so peaks never pass 1 */
    static float soft(float x) {
        float a = Math.abs(x); if (a <= 0.8f) return x;
        float y = 0.8f + 0.2f * (float) Math.tanh((a - 0.8f) / 0.2f);
        return x < 0 ? -y : y;
    }

    // RBJ audio-cookbook biquads, normalised so a0 = 1
    static float[] peak(double f0, double q, double db, int fs) {
        double A = Math.pow(10, db / 40), w = 2 * Math.PI * f0 / fs, al = Math.sin(w) / (2 * q), cw = Math.cos(w);
        double a0 = 1 + al / A;
        return new float[] { (float) ((1 + al * A) / a0), (float) (-2 * cw / a0), (float) ((1 - al * A) / a0), (float) (-2 * cw / a0), (float) ((1 - al / A) / a0) };
    }
    static float[] lowShelf(double f0, double db, int fs) {
        double A = Math.pow(10, db / 40), w = 2 * Math.PI * f0 / fs, cw = Math.cos(w), al = Math.sin(w) / 2 * Math.sqrt(2), sa = 2 * Math.sqrt(A) * al;
        double a0 = (A + 1) + (A - 1) * cw + sa;
        return new float[] {
            (float) (A * ((A + 1) - (A - 1) * cw + sa) / a0), (float) (2 * A * ((A - 1) - (A + 1) * cw) / a0), (float) (A * ((A + 1) - (A - 1) * cw - sa) / a0),
            (float) (-2 * ((A - 1) + (A + 1) * cw) / a0), (float) (((A + 1) + (A - 1) * cw - sa) / a0) };
    }
}
