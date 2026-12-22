package android.content.pm;

public class ApplicationInfo extends PackageItemInfo {
    public static final int FLAG_DEBUGGABLE = 2, FLAG_SYSTEM = 1, FLAG_UPDATED_SYSTEM_APP = 128, FLAG_LARGE_HEAP = 0x100000, FLAG_EXTERNAL_STORAGE = 0x40000, FLAG_INSTALLED = 0x00800000, FLAG_HAS_CODE = 4, FLAG_ALLOW_BACKUP = 0x8000;
    public String dataDir, sourceDir, publicSourceDir, nativeLibraryDir, processName, className, taskAffinity, permission;
    /** the internal storage volume (StorageManager.UUID_DEFAULT); device-protected storage is the same folder here, as iPhone has one data folder per app */
    public java.util.UUID storageUuid = java.util.UUID.fromString("41217664-9172-527a-b3d5-edabb50a7d69");
    public String deviceProtectedDataDir, credentialProtectedDataDir;
    // Unity reads splitPublicSourceDirs over JNI (a missing field stops it from finding its data)
    public String[] splitSourceDirs, splitPublicSourceDirs, splitNames, resourceDirs, overlayPaths, sharedLibraryFiles;
    public String nativeLibraryRootDir, primaryCpuAbi = "arm64-v8a", seInfo, scanSourceDir, scanPublicSourceDir, appComponentFactory, zygotePreloadName, backupAgentName, manageSpaceActivityName, classLoaderName;
    public int largestWidthLimitDp, requiresSmallestWidthDp, descriptionRes, uiOptions, compileSdkVersion = 34, networkSecurityConfigRes;
    public String compileSdkVersionCodename;
    public int flags, targetSdkVersion = 34, minSdkVersion = 21, uid = 10000, theme, category = -1, compatibleWidthLimitDp;
    public boolean enabled = true;
    public boolean isProfileableByShell() { return false; }
}
