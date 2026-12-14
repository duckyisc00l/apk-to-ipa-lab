package android.media;

public final class AudioProfile {
    AudioProfile() {}
    public int getFormat() { return AudioFormat.ENCODING_PCM_16BIT; }
    public int[] getChannelMasks() { return new int[] { AudioFormat.CHANNEL_OUT_STEREO }; }
    public int[] getChannelIndexMasks() { return new int[0]; }
    public int[] getSampleRates() { return new int[] { 44100, 48000 }; }
    public int getEncapsulationType() { return 0; }
}
