package android.database;
public class ContentObservable extends Observable<ContentObserver> {
    @Override public void registerObserver(ContentObserver o) { super.registerObserver(o); }
    public void dispatchChange(boolean selfChange, android.net.Uri uri) {
        synchronized (mObservers) { for (ContentObserver o : mObservers) if (!selfChange || o.deliverSelfNotifications()) o.dispatchChange(selfChange, uri); }
    }
    @Deprecated public void dispatchChange(boolean selfChange) { dispatchChange(selfChange, null); }
    @Deprecated public void notifyChange(boolean selfChange) { synchronized (mObservers) { for (ContentObserver o : mObservers) o.onChange(selfChange, null); } }
}
