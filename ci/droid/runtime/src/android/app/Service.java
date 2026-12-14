package android.app;

import android.content.*;
import android.os.IBinder;

/** A service runs on the main thread inside the app while the app is open (iPhone has no background services). */
public abstract class Service extends ContextWrapper implements ComponentCallbacks2 {
    public static final int START_STICKY = 1, START_NOT_STICKY = 2, START_REDELIVER_INTENT = 3, START_STICKY_COMPATIBILITY = 0, START_FLAG_REDELIVERY = 1, START_FLAG_RETRY = 2;
    public static final int STOP_FOREGROUND_REMOVE = 1, STOP_FOREGROUND_DETACH = 2;
    public Service() { super(null); }
    public final void lab$attach(Application app) { attachBaseContext(app); }
    public final Application getApplication() { return lab.droid.Droid.app; }
    public void onCreate() {}
    @Deprecated public void onStart(Intent intent, int startId) {}
    public int onStartCommand(Intent intent, int flags, int startId) { onStart(intent, startId); return START_STICKY; }
    public void onDestroy() {}
    public void onConfigurationChanged(android.content.res.Configuration c) {}
    public void onLowMemory() {}
    public void onTrimMemory(int level) {}
    public abstract IBinder onBind(Intent intent);
    public boolean onUnbind(Intent intent) { return false; }
    public void onRebind(Intent intent) {}
    public void onTaskRemoved(Intent rootIntent) {}
    public final void stopSelf() { lab.droid.Services.stopSelf(this); }
    public final void stopSelf(int startId) { stopSelf(); }
    public final boolean stopSelfResult(int startId) { stopSelf(); return true; }
    public final void startForeground(int id, Notification n) { if (n != null) { n.flags |= Notification.FLAG_FOREGROUND_SERVICE; lab$fgId = id; NotificationManager.lab$record(null, id, n); } }
    public final void startForeground(int id, Notification n, int type) { startForeground(id, n); }
    public final void stopForeground(boolean remove) { if (remove) lab$fgRemove(); }
    private int lab$fgId = -1;
    private void lab$fgRemove() { if (lab$fgId >= 0) new NotificationManager().cancel(lab$fgId); lab$fgId = -1; }
    public static final int STOP_FOREGROUND_LEGACY = 0;
    public final void stopForeground(int flags) { if ((flags & STOP_FOREGROUND_REMOVE) != 0) lab$fgRemove(); }
}
