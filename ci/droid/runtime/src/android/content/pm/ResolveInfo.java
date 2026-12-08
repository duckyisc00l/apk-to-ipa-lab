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
    public android.graphics.drawable.Drawable loadIcon(PackageManager pm) { return new android.graphics.drawable.ColorDrawable(0); }
}
