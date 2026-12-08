package android.database.sqlite;
public abstract class SQLiteClosable implements java.io.Closeable {
    private int mRefs = 1;
    protected abstract void onAllReferencesReleased();
    public void acquireReference() { synchronized (this) { if (mRefs <= 0) throw new IllegalStateException("attempt to re-open an already-closed object: " + this); mRefs++; } }
    public void releaseReference() { boolean last; synchronized (this) { last = --mRefs == 0; } if (last) onAllReferencesReleased(); }
    @Deprecated public void onAllReferencesReleasedFromContainer() { onAllReferencesReleased(); }
    @Deprecated public void releaseReferenceFromContainer() { releaseReference(); }
    public void close() { releaseReference(); }
}
