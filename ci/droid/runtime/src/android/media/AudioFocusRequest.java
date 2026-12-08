package android.media;

public final class AudioFocusRequest {
    final AudioManager.OnAudioFocusChangeListener mListener; final int mGain;
    AudioFocusRequest(int gain, AudioManager.OnAudioFocusChangeListener l) { mGain = gain; mListener = l; }
    public int getFocusGain() { return mGain; }
    public AudioAttributes getAudioAttributes() { return new AudioAttributes(); }
    public boolean willPauseWhenDucked() { return false; }
    public boolean acceptsDelayedFocusGain() { return false; }
    public static final class Builder {
        private int mGain; private AudioManager.OnAudioFocusChangeListener mL;
        public Builder(int gain) { mGain = gain; }
        public Builder(AudioFocusRequest r) { mGain = r.mGain; mL = r.mListener; }
        public Builder setFocusGain(int g) { mGain = g; return this; }
        public Builder setOnAudioFocusChangeListener(AudioManager.OnAudioFocusChangeListener l) { mL = l; return this; }
        public Builder setOnAudioFocusChangeListener(AudioManager.OnAudioFocusChangeListener l, android.os.Handler h) { mL = l; return this; }
        public Builder setAudioAttributes(AudioAttributes a) { return this; }
        public Builder setWillPauseWhenDucked(boolean b) { return this; }
        public Builder setAcceptsDelayedFocusGain(boolean b) { return this; }
        public Builder setForceDucking(boolean b) { return this; }
        public AudioFocusRequest build() { return new AudioFocusRequest(mGain, mL); }
    }
}
