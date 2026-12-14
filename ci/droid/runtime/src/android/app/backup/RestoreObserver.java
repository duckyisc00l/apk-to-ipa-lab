package android.app.backup;
public abstract class RestoreObserver {
    public void restoreStarting(int n) {}
    public void onUpdate(int n, String pkg) {}
    public void restoreFinished(int err) {}
}
