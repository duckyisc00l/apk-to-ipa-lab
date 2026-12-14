package android.app;

public class KeyguardManager {
    public boolean isKeyguardLocked() { return false; }
    public boolean inKeyguardRestrictedInputMode() { return false; }
    public boolean isKeyguardSecure() { return true; }
    public boolean isDeviceLocked() { return false; }
    public boolean isDeviceSecure() { return true; }
    public android.content.Intent createConfirmDeviceCredentialIntent(CharSequence t, CharSequence d) { return null; }
}
