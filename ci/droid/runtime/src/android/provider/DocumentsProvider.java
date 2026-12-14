package android.provider;

import android.content.*;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import java.io.FileNotFoundException;
import java.util.List;

/** Routes document addresses to the provider's own methods, as Android's document picker would. */
public abstract class DocumentsProvider extends ContentProvider {
    public abstract Cursor queryRoots(String[] projection) throws FileNotFoundException;
    public abstract Cursor queryDocument(String documentId, String[] projection) throws FileNotFoundException;
    public abstract Cursor queryChildDocuments(String parentDocumentId, String[] projection, String sortOrder) throws FileNotFoundException;
    public Cursor queryChildDocuments(String parentDocumentId, String[] projection, Bundle queryArgs) throws FileNotFoundException { return queryChildDocuments(parentDocumentId, projection, queryArgs == null ? null : queryArgs.getString(ContentResolver.QUERY_ARG_SQL_SORT_ORDER)); }
    public Cursor queryRecentDocuments(String rootId, String[] projection) throws FileNotFoundException { throw new UnsupportedOperationException("Recent not supported"); }
    public Cursor queryRecentDocuments(String rootId, String[] projection, Bundle queryArgs, CancellationSignal s) throws FileNotFoundException { return queryRecentDocuments(rootId, projection); }
    public Cursor querySearchDocuments(String rootId, String query, String[] projection) throws FileNotFoundException { throw new UnsupportedOperationException("Search not supported"); }
    public Cursor querySearchDocuments(String rootId, String[] projection, Bundle queryArgs) throws FileNotFoundException { return querySearchDocuments(rootId, queryArgs == null ? null : queryArgs.getString(DocumentsContract.QUERY_ARG_DISPLAY_NAME), projection); }
    public abstract ParcelFileDescriptor openDocument(String documentId, String mode, CancellationSignal signal) throws FileNotFoundException;
    public AssetFileDescriptor openDocumentThumbnail(String documentId, Point sizeHint, CancellationSignal signal) throws FileNotFoundException { throw new UnsupportedOperationException("Thumbnails not supported"); }
    public AssetFileDescriptor openTypedDocument(String documentId, String mimeTypeFilter, Bundle opts, CancellationSignal signal) throws FileNotFoundException { throw new FileNotFoundException("The requested MIME type is not supported."); }
    public String createDocument(String parentDocumentId, String mimeType, String displayName) throws FileNotFoundException { throw new UnsupportedOperationException("Create not supported"); }
    public String renameDocument(String documentId, String displayName) throws FileNotFoundException { throw new UnsupportedOperationException("Rename not supported"); }
    public void deleteDocument(String documentId) throws FileNotFoundException { throw new UnsupportedOperationException("Delete not supported"); }
    public String copyDocument(String sourceDocumentId, String targetParentDocumentId) throws FileNotFoundException { throw new UnsupportedOperationException("Copy not supported"); }
    public String moveDocument(String sourceDocumentId, String sourceParentDocumentId, String targetParentDocumentId) throws FileNotFoundException { throw new UnsupportedOperationException("Move not supported"); }
    public void removeDocument(String documentId, String parentDocumentId) throws FileNotFoundException { throw new UnsupportedOperationException("Remove not supported"); }
    public boolean isChildDocument(String parentDocumentId, String documentId) { return false; }
    public DocumentsContract.Path findDocumentPath(String parentDocumentId, String childDocumentId) throws FileNotFoundException { throw new UnsupportedOperationException("findDocumentPath not supported"); }
    public String getDocumentType(String documentId) throws FileNotFoundException {
        Cursor c = queryDocument(documentId, null);
        try { if (c != null && c.moveToFirst()) { int i = c.getColumnIndex(DocumentsContract.Document.COLUMN_MIME_TYPE); return i < 0 ? null : c.getString(i); } return null; }
        finally { if (c != null) c.close(); }
    }
    public String[] getDocumentStreamTypes(String documentId, String mimeTypeFilter) { return null; }
    public Bundle getDocumentMetadata(String documentId) throws FileNotFoundException { throw new UnsupportedOperationException("Metadata not supported"); }
    public void ejectRoot(String rootId) { throw new UnsupportedOperationException("Eject not supported"); }
    public final void revokeDocumentPermission(String documentId) {}
    @Override public boolean onCreate() { return true; }

    @Override public final Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        try {
            List<String> p = uri.getPathSegments();
            if (p.isEmpty()) return null;
            if ("root".equals(p.get(0))) {
                if (p.size() == 1) return queryRoots(projection);
                if (p.size() >= 3 && "recent".equals(p.get(2))) return queryRecentDocuments(p.get(1), projection);
                if (p.size() >= 3 && "search".equals(p.get(2))) return querySearchDocuments(p.get(1), uri.getQueryParameter("query"), projection);
                return queryRoots(projection);
            }
            boolean children = "children".equals(p.get(p.size() - 1));
            String id = DocumentsContract.isTreeUri(uri) && p.size() == 2 ? DocumentsContract.getTreeDocumentId(uri) : DocumentsContract.getDocumentId(uri);
            return children ? queryChildDocuments(id, projection, sortOrder) : queryDocument(id, projection);
        } catch (FileNotFoundException e) { lab.droid.Droid.log("DocumentsProvider query: " + e); return null; }
    }
    @Override public final String getType(Uri uri) {
        try { List<String> p = uri.getPathSegments(); if (!p.isEmpty() && "root".equals(p.get(0))) return DocumentsContract.Root.MIME_TYPE_ITEM; return getDocumentType(DocumentsContract.getDocumentId(uri)); }
        catch (Exception e) { return null; }
    }
    @Override public final Uri insert(Uri uri, ContentValues values) { throw new UnsupportedOperationException("Insert not supported"); }
    @Override public final int delete(Uri uri, String selection, String[] selectionArgs) { throw new UnsupportedOperationException("Delete not supported"); }
    @Override public final int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) { throw new UnsupportedOperationException("Update not supported"); }
    @Override public final ParcelFileDescriptor openFile(Uri uri, String mode) throws FileNotFoundException { return openDocument(DocumentsContract.getDocumentId(uri), mode, null); }
    @Override public final ParcelFileDescriptor openFile(Uri uri, String mode, CancellationSignal s) throws FileNotFoundException { return openDocument(DocumentsContract.getDocumentId(uri), mode, s); }
    @Override public Bundle call(String method, String arg, Bundle extras) {
        try {
            Uri uri = extras == null ? null : (Uri) extras.getParcelable("uri");
            if (uri == null) return super.call(method, arg, extras);
            String id = DocumentsContract.getDocumentId(uri);
            Bundle out = new Bundle();
            if ("android:createDocument".equals(method)) {
                String nid = createDocument(id, extras.getString(DocumentsContract.Document.COLUMN_MIME_TYPE), extras.getString(DocumentsContract.Document.COLUMN_DISPLAY_NAME));
                out.putParcelable("uri", DocumentsContract.isTreeUri(uri) ? DocumentsContract.buildDocumentUriUsingTree(uri, nid) : DocumentsContract.buildDocumentUri(uri.getAuthority(), nid));
            } else if ("android:renameDocument".equals(method)) {
                String nid = renameDocument(id, extras.getString(DocumentsContract.Document.COLUMN_DISPLAY_NAME));
                if (nid != null) out.putParcelable("uri", DocumentsContract.isTreeUri(uri) ? DocumentsContract.buildDocumentUriUsingTree(uri, nid) : DocumentsContract.buildDocumentUri(uri.getAuthority(), nid));
            } else if ("android:deleteDocument".equals(method)) deleteDocument(id);
            else return super.call(method, arg, extras);
            return out;
        } catch (FileNotFoundException e) { lab.droid.Droid.log("DocumentsProvider call: " + e); return null; }
    }
}
