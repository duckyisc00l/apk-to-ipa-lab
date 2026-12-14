package android.os;

import lab.droid.Droid;

public class Vibrator {
    public boolean hasVibrator() { return true; }
    public boolean hasAmplitudeControl() { return false; }
    public static final int VIBRATION_EFFECT_SUPPORT_UNKNOWN = 0, VIBRATION_EFFECT_SUPPORT_YES = 1, VIBRATION_EFFECT_SUPPORT_NO = 2;
    public boolean areAllPrimitivesSupported(int... primitives) { return false; }
    public boolean[] arePrimitivesSupported(int... primitives) { return new boolean[primitives.length]; }
    public int[] getPrimitiveDurations(int... primitives) { return new int[primitives.length]; }
    public int[] areEffectsSupported(int... effects) { return new int[effects.length]; }
    public int areAllEffectsSupported(int... effects) { return VIBRATION_EFFECT_SUPPORT_UNKNOWN; }
    public int getId() { return 0; }
    public float getResonantFrequency() { return Float.NaN; }
    public float getQFactor() { return Float.NaN; }
    public void vibrate(long ms) { Droid.be.vibrate(ms); }
    public void vibrate(long[] pattern, int repeat) { long t = 0; for (int i = 1; i < pattern.length; i += 2) t += pattern[i]; Droid.be.vibrate(t); }
    public void vibrate(VibrationEffect e) { Droid.be.vibrate(e == null ? 0 : e.lab$ms); }
    public void vibrate(VibrationEffect e, android.media.AudioAttributes a) { vibrate(e); }
    public void vibrate(long ms, android.media.AudioAttributes a) { vibrate(ms); }
    public void cancel() {}
}
