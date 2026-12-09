package lab.droid;

public final class KeepAwake {
    public static void set(boolean on) { if (Droid.be != null) Droid.be.keepAwake(on); }
}
