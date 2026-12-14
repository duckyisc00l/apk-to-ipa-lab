package android.content.pm;

import android.content.IntentSender;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * App installs. An iPhone app can't install other apps, so sessions are kept (store apps like F-Droid list and watch
 * them) and a commit reports that the install failed, which is what those apps show the user.
 */
public class PackageInstaller {
    public static final String ACTION_SESSION_DETAILS = "android.content.pm.action.SESSION_DETAILS",
        ACTION_SESSION_COMMITTED = "android.content.pm.action.SESSION_COMMITTED",
        ACTION_SESSION_UPDATED = "android.content.pm.action.SESSION_UPDATED",
        ACTION_CONFIRM_INSTALL = "android.content.pm.action.CONFIRM_INSTALL",
        EXTRA_SESSION_ID = "android.content.pm.extra.SESSION_ID", EXTRA_SESSION = "android.content.pm.extra.SESSION",
        EXTRA_STATUS = "android.content.pm.extra.STATUS", EXTRA_STATUS_MESSAGE = "android.content.pm.extra.STATUS_MESSAGE",
        EXTRA_PACKAGE_NAME = "android.content.pm.extra.PACKAGE_NAME", EXTRA_OTHER_PACKAGE_NAME = "android.content.pm.extra.OTHER_PACKAGE_NAME",
        EXTRA_STORAGE_PATH = "android.content.pm.extra.STORAGE_PATH", EXTRA_PRE_APPROVAL = "android.content.pm.extra.PRE_APPROVAL";
    public static final int STATUS_PENDING_USER_ACTION = -1, STATUS_SUCCESS = 0, STATUS_FAILURE = 1, STATUS_FAILURE_BLOCKED = 2,
        STATUS_FAILURE_ABORTED = 3, STATUS_FAILURE_INVALID = 4, STATUS_FAILURE_CONFLICT = 5, STATUS_FAILURE_STORAGE = 6,
        STATUS_FAILURE_INCOMPATIBLE = 7, STATUS_FAILURE_TIMEOUT = 8;

    private static final Map<Integer, SessionInfo> sSessions = new HashMap<Integer, SessionInfo>();
    private static final List<SessionCallback> sCallbacks = new ArrayList<SessionCallback>();
    private static int sNext = 1;

    public int createSession(SessionParams p) throws IOException {
        synchronized (sSessions) {
            SessionInfo i = new SessionInfo(); i.sessionId = sNext++; i.params = p; i.appPackageName = p.appPackageName;
            i.installerPackageName = lab.droid.Droid.res == null ? null : lab.droid.Droid.res.pkg;
            sSessions.put(i.sessionId, i);
            for (SessionCallback c : new ArrayList<SessionCallback>(sCallbacks)) c.onCreated(i.sessionId);
            return i.sessionId;
        }
    }
    public Session openSession(int id) throws IOException {
        SessionInfo i; synchronized (sSessions) { i = sSessions.get(id); }
        if (i == null) throw new SecurityException("No such session " + id);
        return new Session(i);
    }
    public void updateSessionAppIcon(int id, Bitmap b) {}
    public void updateSessionAppLabel(int id, CharSequence l) {}
    public void abandonSession(int id) { finish(id, false); }
    public SessionInfo getSessionInfo(int id) { synchronized (sSessions) { return sSessions.get(id); } }
    public List<SessionInfo> getAllSessions() { synchronized (sSessions) { return new ArrayList<SessionInfo>(sSessions.values()); } }
    public List<SessionInfo> getMySessions() { return getAllSessions(); }
    public List<SessionInfo> getStagedSessions() { return new ArrayList<SessionInfo>(); }
    public SessionInfo getActiveStagedSession() { return null; }
    public void uninstall(String pkg, IntentSender status) { lab.droid.Droid.missing("PackageInstaller.uninstall"); }
    public void uninstall(VersionedPackage pkg, IntentSender status) { lab.droid.Droid.missing("PackageInstaller.uninstall"); }
    public void installExistingPackage(String pkg, int reason, IntentSender status) {}
    public void registerSessionCallback(SessionCallback c) { synchronized (sSessions) { sCallbacks.add(c); } }
    public void registerSessionCallback(SessionCallback c, Handler h) { registerSessionCallback(c); }
    public void unregisterSessionCallback(SessionCallback c) { synchronized (sSessions) { sCallbacks.remove(c); } }

    static void finish(int id, boolean ok) {
        synchronized (sSessions) { if (sSessions.remove(id) == null) return; }
        for (SessionCallback c : new ArrayList<SessionCallback>(sCallbacks)) c.onFinished(id, ok);
    }

    public static abstract class SessionCallback {
        public abstract void onCreated(int sessionId);
        public abstract void onBadgingChanged(int sessionId);
        public abstract void onActiveChanged(int sessionId, boolean active);
        public abstract void onProgressChanged(int sessionId, float progress);
        public abstract void onFinished(int sessionId, boolean success);
    }

    public static class Session implements java.io.Closeable {
        private final SessionInfo info;
        Session(SessionInfo i) { info = i; }
        public void setStagingProgress(float p) { info.progress = p; for (SessionCallback c : new ArrayList<SessionCallback>(sCallbacks)) c.onProgressChanged(info.sessionId, p); }
        public OutputStream openWrite(String name, long offset, long length) throws IOException { return new ByteArrayOutputStream() { public void write(byte[] b, int o, int n) { info.size += n; } public void write(int b) { info.size++; } }; }
        public void fsync(OutputStream out) throws IOException {}
        public InputStream openRead(String name) throws IOException { throw new IOException("no file " + name); }
        public String[] getNames() throws IOException { return new String[0]; }
        public void removeSplit(String name) throws IOException {}
        public void commit(IntentSender status) {
            lab.droid.Droid.missing("PackageInstaller.Session.commit (an iPhone app can't install apps)");
            if (status != null) {
                android.content.Intent r = new android.content.Intent();
                r.putExtra(EXTRA_SESSION_ID, info.sessionId); r.putExtra(EXTRA_STATUS, STATUS_FAILURE_INCOMPATIBLE);
                r.putExtra(EXTRA_STATUS_MESSAGE, "Installing apps isn't possible on iPhone"); r.putExtra(EXTRA_PACKAGE_NAME, info.appPackageName);
                try { status.sendIntent(null, 0, r, null, null); } catch (Throwable t) {}
            }
            finish(info.sessionId, false);
        }
        public void abandon() { finish(info.sessionId, false); }
        public void close() {}
        public boolean isMultiPackage() { return false; }
        public boolean isStaged() { return false; }
        public int getParentSessionId() { return SessionInfo.INVALID_ID; }
        public int[] getChildSessionIds() { return new int[0]; }
        public void addChildSessionId(int id) {}
        public void removeChildSessionId(int id) {}
        public void requestUserPreapproval(PreapprovalDetails d, IntentSender status) {}
    }

    public static class SessionParams implements android.os.Parcelable {
        public static final int MODE_INVALID = -1, MODE_FULL_INSTALL = 1, MODE_INHERIT_EXISTING = 2;
        public static final int USER_ACTION_UNSPECIFIED = 0, USER_ACTION_REQUIRED = 1, USER_ACTION_NOT_REQUIRED = 2;
        public static final java.util.Set<String> RESTRICTED_PERMISSIONS_ALL = new java.util.HashSet<String>();
        final int mode; String appPackageName; long size = -1; CharSequence label; Bitmap icon; Uri originatingUri, referrerUri; int installLocation, reason, userAction;
        public SessionParams(int mode) { this.mode = mode; }
        public void setAppPackageName(String p) { appPackageName = p; }
        public void setSize(long s) { size = s; }
        public void setAppLabel(CharSequence l) { label = l; }
        public void setAppIcon(Bitmap b) { icon = b; }
        public void setOriginatingUri(Uri u) { originatingUri = u; }
        public void setOriginatingUid(int uid) {}
        public void setReferrerUri(Uri u) { referrerUri = u; }
        public void setInstallLocation(int l) { installLocation = l; }
        public void setInstallReason(int r) { reason = r; }
        public void setRequireUserAction(int a) { userAction = a; }
        public void setInstallScenario(int s) {}
        public void setInstallerPackageName(String p) {}
        public void setPackageSource(int s) {}
        public void setMultiPackage() {}
        public void setStaged() {}
        public void setEnableRollback(boolean b) {}
        public void setDontKillApp(boolean b) {}
        public void setRequestUpdateOwnership(boolean b) {}
        public void setApplicationEnabledSettingPersistent() {}
        public void setWhitelistedRestrictedPermissions(java.util.Set<String> s) {}
        public void setAutoRevokePermissionsMode(boolean b) {}
        public void setKeepApplicationEnabledSetting() {}
        public void setInstallFlagAllowTest() {}
        public int describeContents() { return 0; }
        public void writeToParcel(android.os.Parcel p, int flags) {}
    }

    public static class SessionInfo implements android.os.Parcelable {
        public static final int INVALID_ID = -1, STAGED_SESSION_NO_ERROR = 0, STAGED_SESSION_VERIFICATION_FAILED = 1,
            STAGED_SESSION_ACTIVATION_FAILED = 2, STAGED_SESSION_UNKNOWN = 3, STAGED_SESSION_CONFLICT = 4;
        int sessionId = INVALID_ID; SessionParams params; String appPackageName, installerPackageName; float progress; long size;
        public int getSessionId() { return sessionId; }
        public String getInstallerPackageName() { return installerPackageName; }
        public String getInstallerAttributionTag() { return null; }
        public float getProgress() { return progress; }
        public boolean isActive() { return true; }
        public boolean isSealed() { return false; }
        public boolean isStaged() { return false; }
        public boolean isMultiPackage() { return false; }
        public boolean isCommitted() { return false; }
        public boolean isStagedSessionApplied() { return false; }
        public boolean isStagedSessionReady() { return false; }
        public boolean isStagedSessionFailed() { return false; }
        public int getStagedSessionErrorCode() { return STAGED_SESSION_NO_ERROR; }
        public String getStagedSessionErrorMessage() { return ""; }
        public int getParentSessionId() { return INVALID_ID; }
        public int[] getChildSessionIds() { return new int[0]; }
        public String getAppPackageName() { return appPackageName; }
        public Bitmap getAppIcon() { return params == null ? null : params.icon; }
        public CharSequence getAppLabel() { return params == null ? null : params.label; }
        public long getSize() { return params == null ? -1 : params.size; }
        public int getMode() { return params == null ? SessionParams.MODE_INVALID : params.mode; }
        public int getInstallLocation() { return params == null ? 0 : params.installLocation; }
        public int getInstallReason() { return params == null ? 0 : params.reason; }
        public int getRequireUserAction() { return params == null ? 0 : params.userAction; }
        public Uri getOriginatingUri() { return params == null ? null : params.originatingUri; }
        public int getOriginatingUid() { return -1; }
        public Uri getReferrerUri() { return params == null ? null : params.referrerUri; }
        public long getCreatedMillis() { return 0; }
        public long getUpdatedMillis() { return 0; }
        public android.os.UserHandle getUser() { return android.os.Process.myUserHandle(); }
        public android.content.Intent createDetailsIntent() { return null; }
        public int describeContents() { return 0; }
        public void writeToParcel(android.os.Parcel p, int flags) {}
    }

    public static final class PreapprovalDetails implements android.os.Parcelable {
        public int describeContents() { return 0; }
        public void writeToParcel(android.os.Parcel p, int flags) {}
        public static final class Builder {
            public Builder() {}
            public Builder setIcon(Bitmap b) { return this; }
            public Builder setLabel(CharSequence l) { return this; }
            public Builder setLocale(java.util.Locale l) { return this; }
            public Builder setPackageName(String p) { return this; }
            public PreapprovalDetails build() { return new PreapprovalDetails(); }
        }
    }
}
