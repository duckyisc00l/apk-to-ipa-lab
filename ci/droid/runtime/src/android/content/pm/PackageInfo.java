package android.content.pm;

public class PackageInfo {
    public static final android.os.Parcelable.Creator<PackageInfo> CREATOR = new android.os.Parcel.lab$Ref<PackageInfo>(PackageInfo.class);
    public String packageName, versionName, sharedUserId;
    public int versionCode, baseRevisionCode;
    public long firstInstallTime, lastUpdateTime;
    public ApplicationInfo applicationInfo;
    public ActivityInfo[] activities;
    public String[] requestedPermissions;
    public Signature[] signatures;
    public SigningInfo signingInfo = new SigningInfo();
    public long getLongVersionCode() { return versionCode; }
    public void setLongVersionCode(long v) { versionCode = (int) v; }
}
