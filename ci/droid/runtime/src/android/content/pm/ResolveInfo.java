package android.content.pm;

public class ResolveInfo {
    public ActivityInfo activityInfo = new ActivityInfo();
    public ServiceInfo serviceInfo;
    public ProviderInfo providerInfo;
    public String resolvePackageName;
    public android.content.IntentFilter filter;
    public int priority, match;
    public boolean isDefault;
    public CharSequence loadLabel(PackageManager pm) { return "iPhone"; }
    public android.graphics.drawable.Drawable loadIcon(PackageManager pm) { return activityInfo != null ? activityInfo.loadIcon(pm) : new android.graphics.drawable.ColorDrawable(0); }
    public int getIconResource() { return activityInfo != null && activityInfo.icon != 0 ? activityInfo.icon : activityInfo != null && activityInfo.applicationInfo != null ? activityInfo.applicationInfo.icon : 0; }
}
