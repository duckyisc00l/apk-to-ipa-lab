package android.content.pm;

public final class InstallSourceInfo {
    public String getInstallingPackageName() { return null; }
    public String getInitiatingPackageName() { return null; }
    public String getOriginatingPackageName() { return null; }
    public String getUpdateOwnerPackageName() { return null; }
    public SigningInfo getInstallingPackageSigningInfo() { return null; }
    public static final int PACKAGE_SOURCE_UNSPECIFIED = 0, PACKAGE_SOURCE_OTHER = 1, PACKAGE_SOURCE_STORE = 2;
    /** installed from the App Store or TestFlight on iPhone */
    public int getPackageSource() { return PACKAGE_SOURCE_STORE; }
}
