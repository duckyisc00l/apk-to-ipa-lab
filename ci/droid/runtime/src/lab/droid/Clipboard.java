package lab.droid;

public final class Clipboard {
    public static String get() { return Droid.be.clipboard(); }
    public static void set(String s) { Droid.be.setClipboard(s); }
}
