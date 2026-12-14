package android.content;

import android.os.Bundle;
import java.util.*;

/** No device management on iPhone: no restrictions are ever set. */
public class RestrictionsManager {
    public static final String ACTION_PERMISSION_RESPONSE_RECEIVED = "android.content.action.PERMISSION_RESPONSE_RECEIVED", ACTION_REQUEST_PERMISSION = "android.content.action.REQUEST_PERMISSION",
        ACTION_REQUEST_LOCAL_APPROVAL = "android.content.action.REQUEST_LOCAL_APPROVAL";
    public Bundle getApplicationRestrictions() { return new Bundle(); }
    public List<Bundle> getApplicationRestrictionsPerAdmin() { return new ArrayList<Bundle>(); }
    public boolean hasRestrictionsProvider() { return false; }
    public List<RestrictionEntry> getManifestRestrictions(String packageName) { return new ArrayList<RestrictionEntry>(); }
    public void requestPermission(String requestType, String requestId, android.os.PersistableBundle request) {}
    public Intent createLocalApprovalIntent() { return null; }
    public static Bundle convertRestrictionsToBundle(List<RestrictionEntry> entries) { return new Bundle(); }
}
