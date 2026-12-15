package android.media.audiofx;

/** Android's loudness enhancer: its gain is kept and read back (see AudioEffect). */
public class LoudnessEnhancer extends AudioEffect {
    public static final int PARAM_TARGET_GAIN_MB = 0;
    private float mGain;
    public LoudnessEnhancer(int audioSession) { super(EFFECT_TYPE_LOUDNESS_ENHANCER, "Loudness Enhancer"); }
    public void setTargetGain(int gainmB) { check(); mGain = gainmB; }
    public float getTargetGain() { check(); return mGain; }
}
