package android.content.pm;

public final class ProviderInfo extends ComponentInfo {
    public String authority, readPermission, writePermission;
    public boolean grantUriPermissions, forceUriPermissions, multiprocess;
    public int initOrder, flags;
    public ProviderInfo() {}
    public ProviderInfo(ProviderInfo o) {
        name = o.name; packageName = o.packageName; metaData = o.metaData; applicationInfo = o.applicationInfo; processName = o.processName; enabled = o.enabled; exported = o.exported;
        authority = o.authority; readPermission = o.readPermission; writePermission = o.writePermission; grantUriPermissions = o.grantUriPermissions; initOrder = o.initOrder; flags = o.flags;
    }
}
