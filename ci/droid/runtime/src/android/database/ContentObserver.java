package android.database;

public abstract class ContentObserver {
    public ContentObserver(android.os.Handler h) {}
    public boolean deliverSelfNotifications() { return false; }
    public void onChange(boolean selfChange) {}
    public void onChange(boolean selfChange, android.net.Uri uri) { onChange(selfChange); }
    public final void dispatchChange(boolean selfChange, android.net.Uri uri) { onChange(selfChange, uri); }
}
