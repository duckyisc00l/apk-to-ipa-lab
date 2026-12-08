package android.os;

public abstract class VibrationEffect implements Parcelable {
    public static final int DEFAULT_AMPLITUDE = -1, EFFECT_CLICK = 0, EFFECT_DOUBLE_CLICK = 1, EFFECT_TICK = 2, EFFECT_HEAVY_CLICK = 5;
    long lab$ms;
    static VibrationEffect of(long ms) { VibrationEffect e = new VibrationEffect() {}; e.lab$ms = ms; return e; }
    public static VibrationEffect createOneShot(long ms, int amplitude) { return of(ms); }
    public static VibrationEffect createWaveform(long[] timings, int repeat) { long t = 0; for (int i = 1; i < timings.length; i += 2) t += timings[i]; return of(t); }
    public static VibrationEffect createWaveform(long[] timings, int[] amps, int repeat) { return createWaveform(timings, repeat); }
    public static VibrationEffect createPredefined(int id) { return of(id == EFFECT_HEAVY_CLICK ? 40 : 15); }
    public static Composition startComposition() { return new Composition(); }
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel p, int f) { p.lab$put(this); }
    public static final class Composition { public Composition addPrimitive(int id) { return this; } public Composition addPrimitive(int id, float s) { return this; } public VibrationEffect compose() { return of(20); } }
}
