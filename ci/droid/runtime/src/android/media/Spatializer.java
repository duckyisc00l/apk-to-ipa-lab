package android.media;

import java.util.concurrent.Executor;

/** Spatial audio as Android reports it: not available here, so players output plain stereo. */
public class Spatializer {
    public static final int SPATIALIZER_IMMERSIVE_LEVEL_OTHER = -1, SPATIALIZER_IMMERSIVE_LEVEL_NONE = 0, SPATIALIZER_IMMERSIVE_LEVEL_MULTICHANNEL = 1;
    public interface OnSpatializerStateChangedListener { void onSpatializerEnabledChanged(Spatializer s, boolean enabled); void onSpatializerAvailableChanged(Spatializer s, boolean available); }
    public interface OnHeadTrackerAvailableListener { void onHeadTrackerAvailableChanged(Spatializer s, boolean available); }
    Spatializer() {}
    public int getImmersiveAudioLevel() { return SPATIALIZER_IMMERSIVE_LEVEL_NONE; }
    public boolean isEnabled() { return false; }
    public boolean isAvailable() { return false; }
    public boolean isHeadTrackerAvailable() { return false; }
    public boolean canBeSpatialized(AudioAttributes attributes, AudioFormat format) { return false; }
    public void addOnSpatializerStateChangedListener(Executor e, OnSpatializerStateChangedListener l) {}
    public void removeOnSpatializerStateChangedListener(OnSpatializerStateChangedListener l) {}
    public void addOnHeadTrackerAvailableListener(Executor e, OnHeadTrackerAvailableListener l) {}
    public void removeOnHeadTrackerAvailableListener(OnHeadTrackerAvailableListener l) {}
}
