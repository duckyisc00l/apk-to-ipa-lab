package android.media.audiofx;

/** Android's virtualizer: its strength (0..1000) is kept, read back and applied to the sound (see AudioEffect). */
public class Virtualizer extends AudioEffect {
    public static final int PARAM_STRENGTH_SUPPORTED = 0, PARAM_STRENGTH = 1;
    private short mStrength;
    public static class Settings {
        public short strength;
        public Settings() { }
        public Settings(String s) { int i = s.lastIndexOf('='); if (!s.startsWith("Virtualizer") || i < 0) throw new IllegalArgumentException("settings: " + s); strength = Short.parseShort(s.substring(i + 1)); }
        @Override public String toString() { return "Virtualizer;strength=" + strength; }
    }
    public interface OnParameterChangeListener { void onParameterChange(Virtualizer effect, int status, int param, short value); }
    public Virtualizer(int priority, int audioSession) { super(EFFECT_TYPE_VIRTUALIZER, "Virtualizer", audioSession, lab.droid.AudioFx.VIRT); }
    public boolean getStrengthSupported() { check(); return true; }
    public void setStrength(short strength) { check(); mStrength = (short) Math.max(0, Math.min(1000, strength)); mFx.strength = mStrength / 1000f; fxChanged(); }
    public short getRoundedStrength() { check(); return mStrength; }
    public void setParameterListener(OnParameterChangeListener l) { }
    public Settings getProperties() { check(); Settings s = new Settings(); s.strength = mStrength; return s; }
    public void setProperties(Settings s) { check(); setStrength(s.strength); }
}
