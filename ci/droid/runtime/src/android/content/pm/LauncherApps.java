package android.content.pm;

/** Launchers on Android list every installed app; an iPhone app can only see itself, so it lists its own launcher activity. */
public class LauncherApps {
    public static final String ACTION_CONFIRM_PIN_SHORTCUT = "android.content.pm.action.CONFIRM_PIN_SHORTCUT", ACTION_CONFIRM_PIN_APPWIDGET = "android.content.pm.action.CONFIRM_PIN_APPWIDGET",
            EXTRA_PIN_ITEM_REQUEST = "android.content.pm.extra.PIN_ITEM_REQUEST";
    public static abstract class Callback {
        public abstract void onPackageRemoved(String pkg, android.os.UserHandle user);
        public abstract void onPackageAdded(String pkg, android.os.UserHandle user);
        public abstract void onPackageChanged(String pkg, android.os.UserHandle user);
        public abstract void onPackagesAvailable(String[] pkgs, android.os.UserHandle user, boolean replacing);
        public abstract void onPackagesUnavailable(String[] pkgs, android.os.UserHandle user, boolean replacing);
        public void onPackagesSuspended(String[] pkgs, android.os.UserHandle user) {}
        public void onPackagesUnsuspended(String[] pkgs, android.os.UserHandle user) {}
        public void onShortcutsChanged(String pkg, java.util.List<ShortcutInfo> shortcuts, android.os.UserHandle user) {}
    }
    public static class ShortcutQuery {
        public static final int FLAG_MATCH_DYNAMIC = 1, FLAG_MATCH_PINNED = 2, FLAG_MATCH_MANIFEST = 8, FLAG_MATCH_CACHED = 16;
        public ShortcutQuery setChangedSince(long t) { return this; }
        public ShortcutQuery setPackage(String p) { return this; }
        public ShortcutQuery setShortcutIds(java.util.List<String> ids) { return this; }
        public ShortcutQuery setActivity(android.content.ComponentName c) { return this; }
        public ShortcutQuery setQueryFlags(int f) { return this; }
    }
    public java.util.List<LauncherActivityInfo> getActivityList(String pkg, android.os.UserHandle user) {
        java.util.List<LauncherActivityInfo> r = new java.util.ArrayList<LauncherActivityInfo>();
        android.content.Context c = lab.droid.Droid.app;
        if (c == null || (pkg != null && !pkg.equals(c.getPackageName()))) return r;
        android.content.Intent i = c.getPackageManager().getLaunchIntentForPackage(c.getPackageName());
        if (i != null && i.getComponent() != null) r.add(new LauncherActivityInfo(c, i.getComponent()));
        return r;
    }
    public LauncherActivityInfo resolveActivity(android.content.Intent intent, android.os.UserHandle user) {
        java.util.List<LauncherActivityInfo> l = getActivityList(null, user);
        return l.isEmpty() ? null : l.get(0);
    }
    public java.util.List<android.os.UserHandle> getProfiles() { return java.util.Collections.singletonList(android.os.Process.myUserHandle()); }
    public boolean isPackageEnabled(String pkg, android.os.UserHandle user) { android.content.Context c = lab.droid.Droid.app; return c != null && c.getPackageName().equals(pkg); }
    public boolean isActivityEnabled(android.content.ComponentName c, android.os.UserHandle user) { return isPackageEnabled(c.getPackageName(), user); }
    public ApplicationInfo getApplicationInfo(String pkg, int flags, android.os.UserHandle user) throws PackageManager.NameNotFoundException {
        return lab.droid.Droid.app.getPackageManager().getApplicationInfo(pkg, flags);
    }
    public void startMainActivity(android.content.ComponentName c, android.os.UserHandle user, android.graphics.Rect bounds, android.os.Bundle opts) {
        android.content.Intent i = new android.content.Intent(android.content.Intent.ACTION_MAIN).setComponent(c).addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK);
        lab.droid.Droid.app.startActivity(i);
    }
    public void startAppDetailsActivity(android.content.ComponentName c, android.os.UserHandle user, android.graphics.Rect bounds, android.os.Bundle opts) {
        lab.droid.Droid.app.startActivity(new android.content.Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS).addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK));
    }
    public boolean hasShortcutHostPermission() { return false; }
    public java.util.List<ShortcutInfo> getShortcuts(ShortcutQuery q, android.os.UserHandle user) { return new java.util.ArrayList<ShortcutInfo>(); }
    public void registerCallback(Callback cb) {}
    public void registerCallback(Callback cb, android.os.Handler h) {}
    public void unregisterCallback(Callback cb) {}
}
