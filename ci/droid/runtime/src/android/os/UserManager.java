package android.os;

import java.util.*;

/** One user, the owner, never restricted, always unlocked (an iPhone has one person per app install). */
public class UserManager {
    public static final String DISALLOW_INSTALL_APPS = "no_install_apps", DISALLOW_INSTALL_UNKNOWN_SOURCES = "no_install_unknown_sources", DISALLOW_SHARE_LOCATION = "no_share_location",
        DISALLOW_CONFIG_WIFI = "no_config_wifi", DISALLOW_MODIFY_ACCOUNTS = "no_modify_accounts", DISALLOW_DEBUGGING_FEATURES = "no_debugging_features", DISALLOW_OUTGOING_CALLS = "no_outgoing_calls", DISALLOW_SMS = "no_sms";
    public static boolean supportsMultipleUsers() { return false; }
    public boolean isUserUnlocked() { return true; }
    public boolean isUserUnlocked(UserHandle user) { return true; }
    public boolean isSystemUser() { return true; }
    public boolean isAdminUser() { return true; }
    public boolean isDemoUser() { return false; }
    public boolean isManagedProfile() { return false; }
    public boolean isProfile() { return false; }
    public boolean isUserAGoat() { return false; }
    public boolean isQuietModeEnabled(UserHandle user) { return false; }
    public boolean isUserRunning(UserHandle user) { return true; }
    public boolean isUserForeground() { return true; }
    public String getUserName() { return "Owner"; }
    public int getUserCount() { return 1; }
    public long getSerialNumberForUser(UserHandle user) { return 0; }
    public UserHandle getUserForSerialNumber(long serial) { return serial == 0 ? android.os.Process.myUserHandle() : null; }
    public List<UserHandle> getUserProfiles() { return Collections.singletonList(android.os.Process.myUserHandle()); }
    public Bundle getUserRestrictions() { return new Bundle(); }
    public Bundle getUserRestrictions(UserHandle user) { return new Bundle(); }
    public boolean hasUserRestriction(String key) { return false; }
    public Bundle getApplicationRestrictions(String pkg) { return new Bundle(); }
    public long getUserCreationTime(UserHandle user) { return 0; }
}
