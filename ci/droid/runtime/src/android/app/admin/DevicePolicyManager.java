package android.app.admin;

import android.content.ComponentName;
import java.util.List;

/** iPhone apps cannot become device administrators, so no admin is ever active and admin-only calls do nothing. */
public class DevicePolicyManager {
    public static final String ACTION_ADD_DEVICE_ADMIN = "android.app.action.ADD_DEVICE_ADMIN", EXTRA_DEVICE_ADMIN = "android.app.extra.DEVICE_ADMIN",
        EXTRA_ADD_EXPLANATION = "android.app.extra.ADD_EXPLANATION", ACTION_SET_NEW_PASSWORD = "android.app.action.SET_NEW_PASSWORD",
        ACTION_DEVICE_POLICY_MANAGER_STATE_CHANGED = "android.app.action.DEVICE_POLICY_MANAGER_STATE_CHANGED";
    public static final int ENCRYPTION_STATUS_UNSUPPORTED = 0, ENCRYPTION_STATUS_INACTIVE = 1, ENCRYPTION_STATUS_ACTIVE = 3, ENCRYPTION_STATUS_ACTIVE_PER_USER = 5,
        PASSWORD_QUALITY_UNSPECIFIED = 0, PASSWORD_COMPLEXITY_NONE = 0, PASSWORD_COMPLEXITY_LOW = 65536, PASSWORD_COMPLEXITY_MEDIUM = 196608, PASSWORD_COMPLEXITY_HIGH = 327680,
        KEYGUARD_DISABLE_FEATURES_NONE = 0, FLAG_EVICT_CREDENTIAL_ENCRYPTION_KEY = 1;
    public boolean isAdminActive(ComponentName admin) { return false; }
    public List<ComponentName> getActiveAdmins() { return null; }
    public void removeActiveAdmin(ComponentName admin) {}
    public void lockNow() { lab.droid.Droid.missing("DevicePolicyManager.lockNow (an app cannot lock the iPhone)"); }
    public void lockNow(int flags) { lockNow(); }
    public boolean isDeviceOwnerApp(String pkg) { return false; }
    public boolean isProfileOwnerApp(String pkg) { return false; }
    public boolean isDeviceManaged() { return false; }
    public boolean isManagedProfile(ComponentName admin) { return false; }
    public boolean isOrganizationOwnedDeviceWithManagedProfile() { return false; }
    public int getStorageEncryptionStatus() { return ENCRYPTION_STATUS_ACTIVE_PER_USER; }
    public boolean getCameraDisabled(ComponentName admin) { return false; }
    public boolean getScreenCaptureDisabled(ComponentName admin) { return false; }
    public int getKeyguardDisabledFeatures(ComponentName admin) { return 0; }
    public int getPasswordComplexity() { return PASSWORD_COMPLEXITY_HIGH; }
    public boolean isActivePasswordSufficient() { return true; }
    public long getMaximumTimeToLock(ComponentName admin) { return 0; }
    public CharSequence getOrganizationName() { return null; }
    public boolean hasGrantedPolicy(ComponentName admin, int policy) { return false; }
    public android.os.Bundle getApplicationRestrictions(ComponentName admin, String pkg) { return new android.os.Bundle(); }
    public boolean isLockTaskPermitted(String pkg) { return false; }
}
