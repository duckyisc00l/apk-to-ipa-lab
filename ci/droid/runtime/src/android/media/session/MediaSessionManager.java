package android.media.session;

import java.util.*;

public final class MediaSessionManager {
    public static final class RemoteUserInfo {
        private final String pkg; private final int pid, uid;
        public RemoteUserInfo(String pkg, int pid, int uid) { this.pkg = pkg; this.pid = pid; this.uid = uid; }
        public String getPackageName() { return pkg; }
        public int getPid() { return pid; }
        public int getUid() { return uid; }
        @Override public boolean equals(Object o) { return o instanceof RemoteUserInfo && ((RemoteUserInfo) o).pkg.equals(pkg) && ((RemoteUserInfo) o).uid == uid; }
        @Override public int hashCode() { return pkg.hashCode() * 31 + uid; }
    }
    public interface OnActiveSessionsChangedListener { void onActiveSessionsChanged(List<MediaController> controllers); }
    /** other apps' sessions aren't visible here */
    public List<MediaController> getActiveSessions(android.content.ComponentName notificationListener) { return new ArrayList<MediaController>(); }
    public void addOnActiveSessionsChangedListener(OnActiveSessionsChangedListener l, android.content.ComponentName c) {}
    public void addOnActiveSessionsChangedListener(OnActiveSessionsChangedListener l, android.content.ComponentName c, android.os.Handler h) {}
    public void removeOnActiveSessionsChangedListener(OnActiveSessionsChangedListener l) {}
    public boolean isTrustedForMediaControl(RemoteUserInfo u) { return false; }
}
