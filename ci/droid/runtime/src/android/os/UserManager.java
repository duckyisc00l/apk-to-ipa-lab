package android.os;

import java.util.*;

/** One person, always unlocked: an iPhone app runs for the one user signed in to the phone. */
public class UserManager {
    public static final String DISALLOW_MODIFY_ACCOUNTS = "no_modify_accounts", DISALLOW_CONFIG_WIFI = "no_config_wifi",
            DISALLOW_INSTALL_APPS = "no_install_apps", DISALLOW_SHARE_LOCATION = "no_share_location";
    public static boolean supportsMultipleUsers() { return false; }
    public boolean isUserUnlocked() { return true; }
    public boolean isUserUnlocked(UserHandle u) { return true; }
    public boolean isUserRunning(UserHandle u) { return true; }
    public boolean isSystemUser() { return true; }
    public boolean isUserAGoat() { return false; }
    public boolean isDemoUser() { return false; }
    public boolean isManagedProfile() { return false; }
    public boolean isProfile() { return false; }
    public boolean isQuietModeEnabled(UserHandle u) { return false; }
    public boolean isUserForeground() { return true; }
    public int getUserCount() { return 1; }
    public String getUserName() { return ""; }
    public long getSerialNumberForUser(UserHandle u) { return 0; }
    public UserHandle getUserForSerialNumber(long n) { return n == 0 ? UserHandle.lab$me() : null; }
    public List<UserHandle> getUserProfiles() { return Collections.singletonList(UserHandle.lab$me()); }
    public Bundle getUserRestrictions() { return new Bundle(); }
    public Bundle getUserRestrictions(UserHandle u) { return new Bundle(); }
    public boolean hasUserRestriction(String r) { return false; }
    public Bundle getApplicationRestrictions(String pkg) { return new Bundle(); }
}
