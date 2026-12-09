package android.os;

import lab.droid.Droid;

public class Vibrator {
    public boolean hasVibrator() { return true; }
    public boolean hasAmplitudeControl() { return false; }
    public void vibrate(long ms) { Droid.be.vibrate(ms); }
    public void vibrate(long[] pattern, int repeat) { long t = 0; for (int i = 1; i < pattern.length; i += 2) t += pattern[i]; Droid.be.vibrate(t); }
    public void vibrate(VibrationEffect e) { Droid.be.vibrate(e == null ? 0 : e.lab$ms); }
    public void vibrate(VibrationEffect e, android.media.AudioAttributes a) { vibrate(e); }
    public void vibrate(long ms, android.media.AudioAttributes a) { vibrate(ms); }
    public void cancel() {}
}
