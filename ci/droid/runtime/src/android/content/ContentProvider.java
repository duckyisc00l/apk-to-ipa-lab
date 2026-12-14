package android.content;

import android.content.pm.ProviderInfo;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import java.io.FileNotFoundException;

/** A content provider of the app itself: created at launch, before Application.onCreate (as on Android), reached through content:// URIs. */
public abstract class ContentProvider implements ComponentCallbacks2 {
    private Context mContext; private String mAuthority, mReadPermission, mWritePermission; private boolean mExported;
    public ContentProvider() {}
    public final Context getContext() { return mContext; }
    public final Context requireContext() { if (mContext == null) throw new IllegalStateException("Cannot find context from the provider."); return mContext; }
    public void attachInfo(Context context, ProviderInfo info) {
        if (mContext != null) return;
        mContext = context;
        if (info != null) { mAuthority = info.authority; mReadPermission = info.readPermission; mWritePermission = info.writePermission; mExported = info.exported; }
        onCreate();
    }
    public final String getCallingPackage() { return mContext == null ? null : mContext.getPackageName(); }
    public final String getCallingAttributionTag() { return null; }
    public final String getReadPermission() { return mReadPermission; }
    public final String getWritePermission() { return mWritePermission; }
    protected final void setReadPermission(String p) { mReadPermission = p; }
    protected final void setWritePermission(String p) { mWritePermission = p; }
    protected final void setAuthorities(String a) { mAuthority = a; }
    public final String lab$authority() { return mAuthority; }

    public abstract boolean onCreate();
    public abstract Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder);
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder, CancellationSignal c) { return query(uri, projection, selection, selectionArgs, sortOrder); }
    public Cursor query(Uri uri, String[] projection, Bundle queryArgs, CancellationSignal c) {
        String sel = queryArgs == null ? null : queryArgs.getString(ContentResolver.QUERY_ARG_SQL_SELECTION);
        String[] args = queryArgs == null ? null : queryArgs.getStringArray(ContentResolver.QUERY_ARG_SQL_SELECTION_ARGS);
        String sort = queryArgs == null ? null : queryArgs.getString(ContentResolver.QUERY_ARG_SQL_SORT_ORDER);
        return query(uri, projection, sel, args, sort, c);
    }
    public abstract String getType(Uri uri);
    public abstract Uri insert(Uri uri, ContentValues values);
    public Uri insert(Uri uri, ContentValues values, Bundle extras) { return insert(uri, values); }
    public abstract int delete(Uri uri, String selection, String[] selectionArgs);
    public int delete(Uri uri, Bundle extras) { return delete(uri, extras == null ? null : extras.getString(ContentResolver.QUERY_ARG_SQL_SELECTION), extras == null ? null : extras.getStringArray(ContentResolver.QUERY_ARG_SQL_SELECTION_ARGS)); }
    public abstract int update(Uri uri, ContentValues values, String selection, String[] selectionArgs);
    public int update(Uri uri, ContentValues values, Bundle extras) { return update(uri, values, extras == null ? null : extras.getString(ContentResolver.QUERY_ARG_SQL_SELECTION), extras == null ? null : extras.getStringArray(ContentResolver.QUERY_ARG_SQL_SELECTION_ARGS)); }
    public int bulkInsert(Uri uri, ContentValues[] values) { int n = 0; for (ContentValues v : values) if (insert(uri, v) != null) n++; return n; }
    public ParcelFileDescriptor openFile(Uri uri, String mode) throws FileNotFoundException { throw new FileNotFoundException("No files supported by provider at " + uri); }
    public ParcelFileDescriptor openFile(Uri uri, String mode, CancellationSignal c) throws FileNotFoundException { return openFile(uri, mode); }
    public AssetFileDescriptor openAssetFile(Uri uri, String mode) throws FileNotFoundException { ParcelFileDescriptor f = openFile(uri, mode); return f == null ? null : new AssetFileDescriptor(f, 0, -1); }
    public AssetFileDescriptor openAssetFile(Uri uri, String mode, CancellationSignal c) throws FileNotFoundException { return openAssetFile(uri, mode); }
    public AssetFileDescriptor openTypedAssetFile(Uri uri, String mimeTypeFilter, Bundle opts) throws FileNotFoundException { return openAssetFile(uri, "r"); }
    public String[] getStreamTypes(Uri uri, String filter) { return null; }
    public Bundle call(String method, String arg, Bundle extras) { return null; }
    public Bundle call(String authority, String method, String arg, Bundle extras) { return call(method, arg, extras); }
    /** as Android: each operation in turn against this provider, later ones able to use earlier results */
    public ContentProviderResult[] applyBatch(java.util.ArrayList<ContentProviderOperation> operations) throws OperationApplicationException {
        ContentProviderResult[] r = new ContentProviderResult[operations.size()];
        for (int i = 0; i < r.length; i++) r[i] = operations.get(i).apply(this, r, i);
        return r;
    }
    public ContentProviderResult[] applyBatch(String authority, java.util.ArrayList<ContentProviderOperation> operations) throws OperationApplicationException { return applyBatch(operations); }
    public void shutdown() {}
    public void onConfigurationChanged(android.content.res.Configuration c) {}
    public void onLowMemory() {}
    public void onTrimMemory(int level) {}
    public Uri canonicalize(Uri url) { return null; }
    public Uri uncanonicalize(Uri url) { return url; }
    public boolean refresh(Uri uri, Bundle extras, CancellationSignal c) { return false; }
    public boolean isTemporary() { return false; }
    public final ParcelFileDescriptor openFileHelper(Uri uri, String mode) throws FileNotFoundException {
        Cursor c = query(uri, new String[] { "_data" }, null, null, null);
        String path = null;
        try { if (c != null && c.moveToFirst()) path = c.getString(0); } finally { if (c != null) c.close(); }
        if (path == null) throw new FileNotFoundException("Column _data not found.");
        return ParcelFileDescriptor.open(new java.io.File(path), ParcelFileDescriptor.parseMode(mode));
    }
}
