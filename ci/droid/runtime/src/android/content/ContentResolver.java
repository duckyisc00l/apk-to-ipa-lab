package android.content;

import android.net.Uri;
import java.io.*;
import lab.droid.Droid;

/** Content URIs: file:// and the app's own files work; other providers are missing on iPhone. */
public class ContentResolver {
    public static final String SCHEME_CONTENT = "content", SCHEME_FILE = "file", SCHEME_ANDROID_RESOURCE = "android.resource";
    private static ContentResolver sInstance;
    public static ContentResolver lab$get() { if (sInstance == null) sInstance = new ContentResolver(); return sInstance; }
    public final InputStream openInputStream(Uri uri) throws FileNotFoundException {
        if ("file".equals(uri.getScheme())) return new FileInputStream(uri.getPath());
        Droid.missing("ContentResolver.openInputStream " + uri.getScheme() + "://" + uri.getAuthority());
        throw new FileNotFoundException("No content provider: " + uri);
    }
    public final OutputStream openOutputStream(Uri uri) throws FileNotFoundException { return openOutputStream(uri, "w"); }
    public final OutputStream openOutputStream(Uri uri, String mode) throws FileNotFoundException {
        if ("file".equals(uri.getScheme())) return new FileOutputStream(uri.getPath(), mode.contains("a"));
        Droid.missing("ContentResolver.openOutputStream " + uri.getScheme());
        throw new FileNotFoundException("No content provider: " + uri);
    }
    public final String getType(Uri uri) { return null; }
    public final android.database.Cursor query(Uri uri, String[] projection, String selection, String[] args, String sort) { Droid.missing("ContentResolver.query " + uri); return null; }
    public final Uri insert(Uri uri, ContentValues values) { Droid.missing("ContentResolver.insert " + uri); return null; }
    public final int update(Uri uri, ContentValues values, String where, String[] args) { return 0; }
    public final int delete(Uri uri, String where, String[] args) { return 0; }
    public final void notifyChange(Uri uri, android.database.ContentObserver observer) {}
    public final void registerContentObserver(Uri uri, boolean descendants, android.database.ContentObserver observer) {}
    public final void unregisterContentObserver(android.database.ContentObserver observer) {}
    public void takePersistableUriPermission(Uri uri, int flags) {}
}
