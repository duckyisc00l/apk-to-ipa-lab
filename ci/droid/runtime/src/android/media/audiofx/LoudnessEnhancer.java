package android.media.audiofx;

/** Android's loudness enhancer: its gain is kept, read back and applied to the sound (see AudioEffect). */
public class LoudnessEnhancer extends AudioEffect {
    public static final int PARAM_TARGET_GAIN_MB = 0;
    private float mGain;
    public LoudnessEnhancer(int audioSession) { super(EFFECT_TYPE_LOUDNESS_ENHANCER, "Loudness Enhancer", audioSession, lab.droid.AudioFx.LOUD); }
    public void setTargetGain(int gainmB) { check(); mGain = gainmB; mFx.gainDb = gainmB / 100f; fxChanged(); }
    public float getTargetGain() { check(); return mGain; }
}
