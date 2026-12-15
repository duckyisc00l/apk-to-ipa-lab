package android.content;

import android.net.Uri;
import java.io.*;
import lab.droid.Droid;

/** Content URIs: file://, content:// of the app's own providers, and content://media (lab.droid.MediaProvider). Other apps' providers don't exist on iPhone. */
public class ContentResolver {
    public static final String SCHEME_CONTENT = "content", SCHEME_FILE = "file", SCHEME_ANDROID_RESOURCE = "android.resource";
    public static final String QUERY_ARG_SQL_SELECTION = "android:query-arg-sql-selection", QUERY_ARG_SQL_SELECTION_ARGS = "android:query-arg-sql-selection-args",
        QUERY_ARG_SQL_SORT_ORDER = "android:query-arg-sql-sort-order", QUERY_ARG_LIMIT = "android:query-arg-limit", QUERY_ARG_OFFSET = "android:query-arg-offset";
    public static final String CURSOR_ITEM_BASE_TYPE = "vnd.android.cursor.item", CURSOR_DIR_BASE_TYPE = "vnd.android.cursor.dir";
    private static final java.util.Map<String, ContentProvider> sProviders = java.util.Collections.synchronizedMap(new java.util.HashMap<String, ContentProvider>());
    /** the runtime registers each provider of the app's manifest under its authorities (";"-separated) */
    public static void lab$register(String authorities, ContentProvider p) { if (authorities != null) for (String a : authorities.split(";")) if (!a.trim().isEmpty()) sProviders.put(a.trim(), p); }
    private static ContentProvider provider(Uri uri) {
        if (uri == null || !SCHEME_CONTENT.equals(uri.getScheme())) return null;
        ContentProvider p = sProviders.get(uri.getAuthority());
        // Android's media index (photos, videos, music, files): the runtime's own, over the app's storage
        if (p == null && "media".equals(uri.getAuthority())) p = lab.droid.MediaProvider.get();
        return p;
    }
    public final ContentProviderClient acquireContentProviderClient(Uri uri) { ContentProvider p = provider(uri); return p == null ? null : new ContentProviderClient(p); }
    public final ContentProviderClient acquireContentProviderClient(String authority) { ContentProvider p = provider(Uri.parse("content://" + authority)); return p == null ? null : new ContentProviderClient(p); }
    public final ContentProviderClient acquireUnstableContentProviderClient(Uri uri) { return acquireContentProviderClient(uri); }
    public final ContentProviderClient acquireUnstableContentProviderClient(String authority) { return acquireContentProviderClient(authority); }
    private static ContentResolver sInstance;
    public static ContentResolver lab$get() { if (sInstance == null) sInstance = new ContentResolver(); return sInstance; }
    public final InputStream openInputStream(Uri uri) throws FileNotFoundException {
        if ("file".equals(uri.getScheme())) return new FileInputStream(uri.getPath());
        ContentProvider p = provider(uri);
        if (p != null) { android.os.ParcelFileDescriptor f = p.openFile(uri, "r"); if (f != null) return new FileInputStream(f.lab$file()); }
        Droid.missing("ContentResolver.openInputStream " + uri.getScheme() + "://" + uri.getAuthority());
        throw new FileNotFoundException("No content provider: " + uri);
    }
    public final OutputStream openOutputStream(Uri uri) throws FileNotFoundException { return openOutputStream(uri, "w"); }
    public final OutputStream openOutputStream(Uri uri, String mode) throws FileNotFoundException {
        if ("file".equals(uri.getScheme())) return new FileOutputStream(uri.getPath(), mode.contains("a"));
        ContentProvider p = provider(uri);
        if (p != null) { android.os.ParcelFileDescriptor f = p.openFile(uri, mode); if (f != null) return new FileOutputStream(f.lab$file(), mode.contains("a")); }
        Droid.missing("ContentResolver.openOutputStream " + uri.getScheme());
        throw new FileNotFoundException("No content provider: " + uri);
    }
    public final android.os.ParcelFileDescriptor openFileDescriptor(Uri uri, String mode) throws FileNotFoundException {
        if ("file".equals(uri.getScheme())) return android.os.ParcelFileDescriptor.open(new File(uri.getPath()), android.os.ParcelFileDescriptor.parseMode(mode));
        ContentProvider p = provider(uri); if (p != null) return p.openFile(uri, mode);
        throw new FileNotFoundException("No content provider: " + uri);
    }
    public final android.content.res.AssetFileDescriptor openAssetFileDescriptor(Uri uri, String mode) throws FileNotFoundException {
        if (SCHEME_ANDROID_RESOURCE.equals(uri.getScheme())) { Droid.missing("ContentResolver.openAssetFileDescriptor android.resource"); throw new FileNotFoundException(uri.toString()); }
        return new android.content.res.AssetFileDescriptor(openFileDescriptor(uri, mode), 0, -1);
    }
    public final android.content.res.AssetFileDescriptor openAssetFileDescriptor(Uri uri, String mode, android.os.CancellationSignal c) throws FileNotFoundException { return openAssetFileDescriptor(uri, mode); }
    public final android.content.res.AssetFileDescriptor openAssetFile(Uri uri, String mode, android.os.CancellationSignal c) throws FileNotFoundException { return openAssetFileDescriptor(uri, mode); }
    public final android.content.res.AssetFileDescriptor openTypedAssetFileDescriptor(Uri uri, String mimeType, android.os.Bundle opts) throws FileNotFoundException { return openAssetFileDescriptor(uri, "r"); }
    public final android.content.res.AssetFileDescriptor openTypedAssetFileDescriptor(Uri uri, String mimeType, android.os.Bundle opts, android.os.CancellationSignal c) throws FileNotFoundException { return openAssetFileDescriptor(uri, "r"); }
    public final android.os.ParcelFileDescriptor openFileDescriptor(Uri uri, String mode, android.os.CancellationSignal c) throws FileNotFoundException { return openFileDescriptor(uri, mode); }
    public final InputStream openTypedInputStream(Uri uri, String mimeType) throws FileNotFoundException { return openInputStream(uri); }
    public final String getType(Uri uri) { ContentProvider p = provider(uri); return p == null ? null : p.getType(uri); }
    /** Android's own data stores (contacts, call log, texts, calendar, user dictionary, downloads) exist on every phone, and apps
     *  expect a cursor from them, never null. On iPhone the app can't see that data, so they answer with no rows. */
    private static final java.util.Set<String> SYSTEM = new java.util.HashSet<String>(java.util.Arrays.asList(
        "com.android.contacts", "contacts", "call_log", "call_log_shadow", "sms", "mms", "mms-sms", "telephony", "icc",
        "user_dictionary", "com.android.calendar", "downloads", "com.android.externalstorage.documents", "settings",
        "com.android.blockednumber", "com.android.voicemail"));
    private static android.database.Cursor lab$noProvider(Uri uri, String[] projection) {
        if (uri != null && SCHEME_CONTENT.equals(uri.getScheme()) && SYSTEM.contains(uri.getAuthority()))
            return new android.database.MatrixCursor(projection != null ? projection : new String[] { "_id" });
        Droid.missing("ContentResolver.query " + (uri == null ? "null" : uri.getScheme() + "://" + uri.getAuthority())); return null;
    }
    public final android.database.Cursor query(Uri uri, String[] projection, String selection, String[] args, String sort) {
        ContentProvider p = provider(uri); if (p != null) return p.query(uri, projection, selection, args, sort);
        return lab$noProvider(uri, projection);
    }
    public final android.database.Cursor query(Uri uri, String[] projection, String selection, String[] args, String sort, android.os.CancellationSignal c) { return query(uri, projection, selection, args, sort); }
    public final android.database.Cursor query(Uri uri, String[] projection, android.os.Bundle queryArgs, android.os.CancellationSignal c) {
        ContentProvider p = provider(uri); if (p != null) return p.query(uri, projection, queryArgs, c);
        return lab$noProvider(uri, projection);
    }
    public final Uri insert(Uri uri, ContentValues values) { ContentProvider p = provider(uri); if (p != null) return p.insert(uri, values); Droid.missing("ContentResolver.insert " + uri.getAuthority()); return null; }
    public final int bulkInsert(Uri uri, ContentValues[] values) { ContentProvider p = provider(uri); return p == null ? 0 : p.bulkInsert(uri, values); }
    public final int update(Uri uri, ContentValues values, String where, String[] args) { ContentProvider p = provider(uri); return p == null ? 0 : p.update(uri, values, where, args); }
    public final int delete(Uri uri, String where, String[] args) { ContentProvider p = provider(uri); return p == null ? 0 : p.delete(uri, where, args); }
    public final android.os.Bundle call(Uri uri, String method, String arg, android.os.Bundle extras) { ContentProvider p = provider(uri); return p == null ? null : p.call(method, arg, extras); }
    /** as Android. Android's own stores (contacts and the others above) take the batch and keep nothing on iPhone:
     *  an insert gives no row, an update or delete touches none. An authority nobody provides is an error, as there. */
    public ContentProviderResult[] applyBatch(String authority, java.util.ArrayList<ContentProviderOperation> operations) throws android.os.RemoteException, OperationApplicationException {
        ContentProvider p = sProviders.get(authority);
        if (p != null) return p.applyBatch(authority, operations);
        if (!SYSTEM.contains(authority)) throw new IllegalArgumentException("Unknown authority " + authority);
        ContentProviderResult[] r = new ContentProviderResult[operations.size()];
        for (int i = 0; i < r.length; i++) { ContentProviderOperation o = operations.get(i); r[i] = o.isInsert() ? new ContentProviderResult((Uri) null) : o.isCall() ? new ContentProviderResult(new android.os.Bundle()) : new ContentProviderResult(0); }
        return r;
    }
    public final android.os.Bundle call(String authority, String method, String arg, android.os.Bundle extras) { ContentProvider p = sProviders.get(authority); return p == null ? null : p.call(method, arg, extras); }
    public void notifyChange(Uri uri, android.database.ContentObserver observer) { android.app.job.JobScheduler.lab$contentChanged(uri); }
    public void notifyChange(Uri uri, android.database.ContentObserver observer, boolean syncToNetwork) { notifyChange(uri, observer); }
    public void notifyChange(Uri uri, android.database.ContentObserver observer, int flags) { notifyChange(uri, observer); }
    public void notifyChange(java.util.Collection<Uri> uris, android.database.ContentObserver observer, int flags) { if (uris != null) for (Uri u : uris) notifyChange(u, observer); }
    public final void registerContentObserver(Uri uri, boolean descendants, android.database.ContentObserver observer) {}
    public final void unregisterContentObserver(android.database.ContentObserver observer) {}
    public void takePersistableUriPermission(Uri uri, int flags) {}
    public void releasePersistableUriPermission(Uri uri, int flags) {}
    public java.util.List<UriPermission> getPersistedUriPermissions() { return new java.util.ArrayList<UriPermission>(); }
    public java.util.List<UriPermission> getOutgoingPersistedUriPermissions() { return new java.util.ArrayList<UriPermission>(); }
}
