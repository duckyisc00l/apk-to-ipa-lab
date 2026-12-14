package android.app.role;

import android.content.Intent;

/** iPhone has no default SMS, dialer or home-screen roles to take, so roles are reported as not available. */
public final class RoleManager {
    public static final String ROLE_SMS = "android.app.role.SMS", ROLE_DIALER = "android.app.role.DIALER", ROLE_HOME = "android.app.role.HOME", ROLE_BROWSER = "android.app.role.BROWSER",
        ROLE_ASSISTANT = "android.app.role.ASSISTANT", ROLE_CALL_SCREENING = "android.app.role.CALL_SCREENING", ROLE_CALL_REDIRECTION = "android.app.role.CALL_REDIRECTION",
        ROLE_EMERGENCY = "android.app.role.EMERGENCY", ROLE_NOTES = "android.app.role.NOTES", ROLE_SYSTEM_GALLERY = "android.app.role.SYSTEM_GALLERY";
    public boolean isRoleAvailable(String role) { return false; }
    public boolean isRoleHeld(String role) { return false; }
    public Intent createRequestRoleIntent(String role) { return new Intent("android.app.role.action.REQUEST_ROLE").putExtra("android.app.role.extra.ROLE_NAME", role); }
}
