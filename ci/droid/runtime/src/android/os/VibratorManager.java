package android.os;

/** One vibrator, the phone's own. */
public class VibratorManager {
    private final Vibrator mV = new Vibrator();
    public Vibrator getDefaultVibrator() { return mV; }
    public Vibrator getVibrator(int id) { return mV; }
    public int[] getVibratorIds() { return new int[] { 0 }; }
    public void vibrate(CombinedVibration v) { mV.vibrate(v == null ? null : v.lab$e); }
    public void vibrate(CombinedVibration v, VibrationAttributes a) { vibrate(v); }
    public void cancel() { mV.cancel(); }
}
