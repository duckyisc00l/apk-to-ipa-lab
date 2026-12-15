package android.media.audiofx;

import java.util.StringTokenizer;

/** Android's five-band equalizer with its usual presets: the levels are kept, read back and applied to the sound (see AudioEffect). */
public class Equalizer extends AudioEffect {
    public static final int PARAM_NUM_BANDS = 0, PARAM_LEVEL_RANGE = 1, PARAM_BAND_LEVEL = 2, PARAM_CENTER_FREQ = 3, PARAM_BAND_FREQ_RANGE = 4,
        PARAM_GET_BAND = 5, PARAM_CURRENT_PRESET = 6, PARAM_GET_NUM_OF_PRESETS = 7, PARAM_GET_PRESET_NAME = 8, PARAM_STRING_SIZE_MAX = 32;
    // Android's stock equalizer: centres 60 Hz .. 14 kHz (in milliHertz), levels -15 .. +15 dB (in millibels)
    private static final int[] CENTRES = { 60000, 230000, 910000, 3600000, 14000000 };
    private static final String[] PRESETS = { "Normal", "Classical", "Dance", "Flat", "Folk", "Heavy Metal", "Hip Hop", "Jazz", "Pop", "Rock" };
    private static final short[][] PRESET_LEVELS = {
        { 300, 0, 0, 0, 300 }, { 500, 300, -200, 400, 400 }, { 600, 0, 200, 400, 100 }, { 0, 0, 0, 0, 0 }, { 300, 0, 0, 200, -100 },
        { 400, 100, 900, 300, 0 }, { 500, 300, 0, 100, 300 }, { 400, 200, -200, 200, 500 }, { -100, 200, 500, 100, -200 }, { 500, 300, -100, 300, 500 } };
    private final short[] mLevels = new short[CENTRES.length];
    private short mPreset = -1;
    private OnParameterChangeListener mListener;

    public interface OnParameterChangeListener { void onParameterChange(Equalizer effect, int status, int param1, int param2, int value); }

    public static class Settings {
        public short curPreset, numBands; public short[] bandLevels;
        public Settings() { }
        public Settings(String s) {
            StringTokenizer t = new StringTokenizer(s, "=;");
            if (t.countTokens() < 5 || !"Equalizer".equals(t.nextToken())) throw new IllegalArgumentException("settings: " + s);
            try {
                if (!"curPreset".equals(t.nextToken())) throw new IllegalArgumentException("settings: " + s);
                curPreset = Short.parseShort(t.nextToken());
                if (!"numBands".equals(t.nextToken())) throw new IllegalArgumentException("settings: " + s);
                numBands = Short.parseShort(t.nextToken());
                bandLevels = new short[numBands];
                for (int i = 0; i < numBands; i++) { t.nextToken(); bandLevels[i] = Short.parseShort(t.nextToken()); }
            } catch (NumberFormatException e) { throw new IllegalArgumentException("settings: " + s); }
        }
        @Override public String toString() {
            StringBuilder b = new StringBuilder("Equalizer;curPreset=").append(curPreset).append(";numBands=").append(numBands);
            for (int i = 0; i < numBands; i++) b.append(";band").append(i + 1).append("Level=").append(bandLevels[i]);
            return b.toString();
        }
    }

    public Equalizer(int priority, int audioSession) { super(EFFECT_TYPE_EQUALIZER, "Equalizer", audioSession, lab.droid.AudioFx.EQ); }
    /** hand the band levels to the sound filters */
    private void push() { for (int i = 0; i < mLevels.length; i++) mFx.bandsDb[i] = mLevels[i] / 100f; fxChanged(); }
    public short getNumberOfBands() { check(); return (short) CENTRES.length; }
    public short[] getBandLevelRange() { check(); return new short[] { -1500, 1500 }; }
    public void setBandLevel(short band, short level) {
        check(); band(band); mLevels[band] = (short) Math.max(-1500, Math.min(1500, level)); mPreset = -1; push();
        if (mListener != null) mListener.onParameterChange(this, SUCCESS, PARAM_BAND_LEVEL, band, mLevels[band]);
    }
    public short getBandLevel(short band) { check(); band(band); return mLevels[band]; }
    public int getCenterFreq(short band) { check(); band(band); return CENTRES[band]; }
    public int[] getBandFreqRange(short band) {
        check(); band(band);
        int lo = band == 0 ? 0 : (int) Math.sqrt((double) CENTRES[band - 1] * CENTRES[band]);
        int hi = band == CENTRES.length - 1 ? 20000000 : (int) Math.sqrt((double) CENTRES[band] * CENTRES[band + 1]);
        return new int[] { lo, hi };
    }
    public short getBand(int frequency) {
        check(); for (short b = 0; b < CENTRES.length; b++) { int[] r = getBandFreqRange(b); if (frequency >= r[0] && frequency <= r[1]) return b; }
        return -1;
    }
    public short getCurrentPreset() { check(); return mPreset; }
    public void usePreset(short preset) {
        check(); if (preset < 0 || preset >= PRESETS.length) throw new IllegalArgumentException("usePreset() called with wrong preset: " + preset);
        System.arraycopy(PRESET_LEVELS[preset], 0, mLevels, 0, mLevels.length); mPreset = preset; push();
    }
    public short getNumberOfPresets() { check(); return (short) PRESETS.length; }
    public String getPresetName(short preset) { return preset >= 0 && preset < PRESETS.length ? PRESETS[preset] : ""; }
    public void setParameterListener(OnParameterChangeListener l) { mListener = l; }
    public Settings getProperties() {
        check(); Settings s = new Settings(); s.curPreset = mPreset; s.numBands = (short) mLevels.length; s.bandLevels = mLevels.clone(); return s;
    }
    public void setProperties(Settings s) {
        check(); if (s.numBands != mLevels.length || s.bandLevels == null || s.bandLevels.length != mLevels.length) throw new IllegalArgumentException("settings invalid band count: " + s.numBands);
        System.arraycopy(s.bandLevels, 0, mLevels, 0, mLevels.length); mPreset = s.curPreset; push();
    }
    private void band(short b) { if (b < 0 || b >= CENTRES.length) throw new IllegalArgumentException("invalid band: " + b); }
}
