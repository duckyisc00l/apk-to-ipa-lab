package android.content;

import android.database.Cursor;
import android.net.Uri;

/** A handle on one of the app's own providers. */
public class ContentProviderClient implements AutoCloseable {
    private final ContentProvider mProvider;
    ContentProviderClient(ContentProvider p) { mProvider = p; }
    public ContentProvider getLocalContentProvider() { return mProvider; }
    public Cursor query(Uri uri, String[] projection, String selection, String[] args, String sort) { return mProvider.query(uri, projection, selection, args, sort); }
    public Cursor query(Uri uri, String[] projection, String selection, String[] args, String sort, android.os.CancellationSignal c) { return mProvider.query(uri, projection, selection, args, sort, c); }
    public String getType(Uri uri) { return mProvider.getType(uri); }
    public Uri insert(Uri uri, ContentValues v) { return mProvider.insert(uri, v); }
    public int bulkInsert(Uri uri, ContentValues[] v) { return mProvider.bulkInsert(uri, v); }
    public int update(Uri uri, ContentValues v, String where, String[] args) { return mProvider.update(uri, v, where, args); }
    public int delete(Uri uri, String where, String[] args) { return mProvider.delete(uri, where, args); }
    public android.os.ParcelFileDescriptor openFile(Uri uri, String mode) throws java.io.FileNotFoundException { return mProvider.openFile(uri, mode); }
    public android.os.Bundle call(String method, String arg, android.os.Bundle extras) { return mProvider.call(method, arg, extras); }
    public ContentProviderResult[] applyBatch(java.util.ArrayList<ContentProviderOperation> ops) throws OperationApplicationException { return mProvider.applyBatch(ops); }
    public ContentProviderResult[] applyBatch(String authority, java.util.ArrayList<ContentProviderOperation> ops) throws OperationApplicationException { return mProvider.applyBatch(authority, ops); }
    public boolean release() { return true; }
    @Deprecated public boolean releaseReference() { return true; }
    public void close() {}
}
