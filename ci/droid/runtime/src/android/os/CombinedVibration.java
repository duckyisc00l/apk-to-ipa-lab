package android.os;
public class CombinedVibration {
    final VibrationEffect lab$e;
    private CombinedVibration(VibrationEffect e) { lab$e = e; }
    public static CombinedVibration createParallel(VibrationEffect e) { return new CombinedVibration(e); }
}
