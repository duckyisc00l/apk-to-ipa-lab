package android.app;

public class KeyguardManager {
    public boolean isKeyguardLocked() { return false; }
    public boolean isKeyguardSecure() { return true; }
    public boolean isDeviceLocked() { return false; }
    public boolean isDeviceSecure() { return true; }
    @Deprecated public boolean inKeyguardRestrictedInputMode() { return false; }
    public void requestDismissKeyguard(Activity a, KeyguardDismissCallback cb) { if (cb != null) cb.onDismissSucceeded(); }
    public static abstract class KeyguardDismissCallback { public void onDismissError() {} public void onDismissSucceeded() {} public void onDismissCancelled() {} }
    public android.content.Intent createConfirmDeviceCredentialIntent(CharSequence t, CharSequence d) { return null; }
}
