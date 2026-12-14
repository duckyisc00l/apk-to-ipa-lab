package android.content.pm;

public class LauncherActivityInfo {
    private final android.content.Context mCtx; private final android.content.ComponentName mName;
    LauncherActivityInfo(android.content.Context c, android.content.ComponentName n) { mCtx = c; mName = n; }
    public android.content.ComponentName getComponentName() { return mName; }
    public android.os.UserHandle getUser() { return android.os.Process.myUserHandle(); }
    public CharSequence getLabel() { return mCtx.getApplicationInfo().loadLabel(mCtx.getPackageManager()); }
    public android.graphics.drawable.Drawable getIcon(int density) { return mCtx.getApplicationInfo().loadIcon(mCtx.getPackageManager()); }
    public android.graphics.drawable.Drawable getBadgedIcon(int density) { return getIcon(density); }
    public ApplicationInfo getApplicationInfo() { return mCtx.getApplicationInfo(); }
    public ActivityInfo getActivityInfo() { ActivityInfo a = new ActivityInfo(); a.name = mName.getClassName(); a.packageName = mName.getPackageName(); a.applicationInfo = mCtx.getApplicationInfo(); return a; }
    public long getFirstInstallTime() { return 0; }
    public String getName() { return mName.getClassName(); }
    public int getIconResource() { return mCtx.getApplicationInfo().icon; }
}
