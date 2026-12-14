package android.hardware.biometrics;

/**
 * Face ID and Touch ID aren't wired to Android's biometric prompt yet, so this reports no biometric hardware: apps fall
 * back to their own PIN or password screens instead of waiting on a prompt that never comes.
 */
public class BiometricManager {
    public static final int BIOMETRIC_SUCCESS = 0, BIOMETRIC_ERROR_HW_UNAVAILABLE = 1, BIOMETRIC_ERROR_NONE_ENROLLED = 11,
            BIOMETRIC_ERROR_NO_HARDWARE = 12, BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED = 15;
    public interface Authenticators { int BIOMETRIC_STRONG = 0x000F, BIOMETRIC_WEAK = 0x00FF, DEVICE_CREDENTIAL = 1 << 15; }
    public static class Strings {
        public CharSequence getButtonLabel() { return "Use password"; }
        public CharSequence getPromptMessage() { return null; }
        public CharSequence getSettingName() { return "Face ID & Passcode"; }
    }
    public int canAuthenticate() { return BIOMETRIC_ERROR_NO_HARDWARE; }
    public int canAuthenticate(int authenticators) { return BIOMETRIC_ERROR_NO_HARDWARE; }
    public Strings getStrings(int authenticators) { return new Strings(); }
}
