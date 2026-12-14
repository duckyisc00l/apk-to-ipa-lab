package android.app;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;

/** A live wallpaper's details. iPhone has no live wallpapers, so WallpaperManager never returns one. */
public final class WallpaperInfo implements android.os.Parcelable {
    private final ResolveInfo mService;
    public WallpaperInfo(Context context, ResolveInfo service) { mService = service; }
    public String getPackageName() { return mService != null && mService.serviceInfo != null ? mService.serviceInfo.packageName : null; }
    public String getServiceName() { return mService != null && mService.serviceInfo != null ? mService.serviceInfo.name : null; }
    public ComponentName getComponent() { String p = getPackageName(), n = getServiceName(); return p == null || n == null ? null : new ComponentName(p, n); }
    public android.content.pm.ServiceInfo getServiceInfo() { return mService == null ? null : mService.serviceInfo; }
    public CharSequence loadLabel(PackageManager pm) { return getServiceName(); }
    public Drawable loadIcon(PackageManager pm) { return null; }
    public Drawable loadThumbnail(PackageManager pm) { return null; }
    public CharSequence loadAuthor(PackageManager pm) { return null; }
    public CharSequence loadDescription(PackageManager pm) { return null; }
    public String getSettingsActivity() { return null; }
    public boolean getShowMetadataInPreview() { return false; }
    public boolean supportsMultipleDisplays() { return false; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int flags) { p.lab$put(this); }
    public static final Creator<WallpaperInfo> CREATOR = new Creator<WallpaperInfo>() {
        public WallpaperInfo createFromParcel(android.os.Parcel p) { Object o = p.lab$take(); return o instanceof WallpaperInfo ? (WallpaperInfo) o : null; }
        public WallpaperInfo[] newArray(int n) { return new WallpaperInfo[n]; }
    };
}
