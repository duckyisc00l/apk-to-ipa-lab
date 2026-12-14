package android.provider;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import java.util.List;

/** Document addresses as Android builds them, so a document provider inside the app answers its own queries. */
public final class DocumentsContract {
    public static final String PROVIDER_INTERFACE = "android.content.action.DOCUMENTS_PROVIDER", EXTRA_INITIAL_URI = "android.provider.extra.INITIAL_URI",
        EXTRA_INFO = "info", EXTRA_ERROR = "error", EXTRA_LOADING = "loading", EXTRA_EXCLUDE_SELF = "android.provider.extra.EXCLUDE_SELF",
        EXTRA_ORIENTATION = "android.provider.extra.ORIENTATION", EXTRA_PROMPT = "android.provider.extra.PROMPT", QUERY_ARG_DISPLAY_NAME = "android:query-arg-display-name",
        QUERY_ARG_MIME_TYPES = "android:query-arg-mime-types", QUERY_ARG_LAST_MODIFIED_AFTER = "android:query-arg-last-modified-after", QUERY_ARG_FILE_SIZE_OVER = "android:query-arg-file-size-over",
        QUERY_ARG_EXCLUDE_MEDIA = "android:query-arg-exclude-media";
    private static final String ROOT = "root", DOCUMENT = "document", TREE = "tree", CHILDREN = "children", RECENT = "recent", SEARCH = "search";

    public static final class Document {
        public static final String COLUMN_DOCUMENT_ID = "document_id", COLUMN_MIME_TYPE = "mime_type", COLUMN_DISPLAY_NAME = "_display_name", COLUMN_SUMMARY = "summary",
            COLUMN_LAST_MODIFIED = "last_modified", COLUMN_ICON = "icon", COLUMN_FLAGS = "flags", COLUMN_SIZE = "_size", MIME_TYPE_DIR = "vnd.android.document/directory";
        public static final int FLAG_SUPPORTS_THUMBNAIL = 1, FLAG_SUPPORTS_WRITE = 2, FLAG_SUPPORTS_DELETE = 4, FLAG_DIR_SUPPORTS_CREATE = 8, FLAG_DIR_PREFERS_GRID = 16,
            FLAG_DIR_PREFERS_LAST_MODIFIED = 32, FLAG_SUPPORTS_RENAME = 64, FLAG_SUPPORTS_COPY = 128, FLAG_SUPPORTS_MOVE = 256, FLAG_VIRTUAL_DOCUMENT = 512,
            FLAG_SUPPORTS_REMOVE = 1024, FLAG_SUPPORTS_SETTINGS = 2048, FLAG_WEB_LINKABLE = 4096, FLAG_PARTIAL = 8192, FLAG_SUPPORTS_METADATA = 16384, FLAG_DIR_BLOCKS_OPEN_DOCUMENT_TREE = 32768;
        private Document() {}
    }
    public static final class Root {
        public static final String COLUMN_ROOT_ID = "root_id", COLUMN_FLAGS = "flags", COLUMN_ICON = "icon", COLUMN_TITLE = "title", COLUMN_SUMMARY = "summary",
            COLUMN_DOCUMENT_ID = "document_id", COLUMN_AVAILABLE_BYTES = "available_bytes", COLUMN_CAPACITY_BYTES = "capacity_bytes", COLUMN_MIME_TYPES = "mime_types",
            COLUMN_QUERY_ARGS = "query_args", MIME_TYPE_ITEM = "vnd.android.document/root";
        public static final int FLAG_LOCAL_ONLY = 2, FLAG_SUPPORTS_CREATE = 1, FLAG_SUPPORTS_RECENTS = 4, FLAG_SUPPORTS_SEARCH = 8, FLAG_SUPPORTS_IS_CHILD = 16, FLAG_SUPPORTS_EJECT = 32, FLAG_EMPTY = 65536;
        private Root() {}
    }
    public static final class Path {
        private final String mRoot; private final List<String> mPath;
        public Path(String rootId, List<String> path) { mRoot = rootId; mPath = path; }
        public String getRootId() { return mRoot; }
        public List<String> getPath() { return mPath; }
    }
    private DocumentsContract() {}
    private static Uri.Builder base(String authority) { return new Uri.Builder().scheme(ContentResolver.SCHEME_CONTENT).authority(authority); }
    public static Uri buildRootsUri(String authority) { return base(authority).appendPath(ROOT).build(); }
    public static Uri buildRootUri(String authority, String rootId) { return base(authority).appendPath(ROOT).appendPath(rootId).build(); }
    public static Uri buildRecentDocumentsUri(String authority, String rootId) { return base(authority).appendPath(ROOT).appendPath(rootId).appendPath(RECENT).build(); }
    public static Uri buildSearchDocumentsUri(String authority, String rootId, String query) { return base(authority).appendPath(ROOT).appendPath(rootId).appendPath(SEARCH).appendQueryParameter("query", query).build(); }
    public static Uri buildDocumentUri(String authority, String documentId) { return base(authority).appendPath(DOCUMENT).appendPath(documentId).build(); }
    public static Uri buildTreeDocumentUri(String authority, String documentId) { return base(authority).appendPath(TREE).appendPath(documentId).build(); }
    public static Uri buildDocumentUriUsingTree(Uri tree, String documentId) { return base(tree.getAuthority()).appendPath(TREE).appendPath(getTreeDocumentId(tree)).appendPath(DOCUMENT).appendPath(documentId).build(); }
    public static Uri buildChildDocumentsUri(String authority, String parentId) { return base(authority).appendPath(DOCUMENT).appendPath(parentId).appendPath(CHILDREN).build(); }
    public static Uri buildChildDocumentsUriUsingTree(Uri tree, String parentId) { return base(tree.getAuthority()).appendPath(TREE).appendPath(getTreeDocumentId(tree)).appendPath(DOCUMENT).appendPath(parentId).appendPath(CHILDREN).build(); }
    public static boolean isDocumentUri(Context c, Uri u) { if (u == null) return false; List<String> p = u.getPathSegments(); return (p.size() == 2 && DOCUMENT.equals(p.get(0))) || (p.size() == 4 && TREE.equals(p.get(0)) && DOCUMENT.equals(p.get(2))); }
    public static boolean isTreeUri(Uri u) { List<String> p = u == null ? null : u.getPathSegments(); return p != null && p.size() >= 2 && TREE.equals(p.get(0)); }
    public static boolean isRootUri(Context c, Uri u) { List<String> p = u == null ? null : u.getPathSegments(); return p != null && p.size() == 2 && ROOT.equals(p.get(0)); }
    public static boolean isRootsUri(Context c, Uri u) { List<String> p = u == null ? null : u.getPathSegments(); return p != null && p.size() == 1 && ROOT.equals(p.get(0)); }
    public static String getRootId(Uri u) { List<String> p = u.getPathSegments(); if (p.size() >= 2 && ROOT.equals(p.get(0))) return p.get(1); throw new IllegalArgumentException("Invalid URI: " + u); }
    public static String getDocumentId(Uri u) {
        List<String> p = u.getPathSegments();
        if (p.size() >= 2 && DOCUMENT.equals(p.get(0))) return p.get(1);
        if (p.size() >= 4 && TREE.equals(p.get(0)) && DOCUMENT.equals(p.get(2))) return p.get(3);
        throw new IllegalArgumentException("Invalid URI: " + u);
    }
    public static String getTreeDocumentId(Uri u) { List<String> p = u.getPathSegments(); if (p.size() >= 2 && TREE.equals(p.get(0))) return p.get(1); throw new IllegalArgumentException("Invalid URI: " + u); }
    public static String getSearchDocumentsQuery(Uri u) { return u.getQueryParameter("query"); }
    public static Uri createDocument(ContentResolver r, Uri parent, String mimeType, String displayName) throws java.io.FileNotFoundException {
        Bundle in = new Bundle(); in.putParcelable("uri", parent); in.putString(Document.COLUMN_MIME_TYPE, mimeType); in.putString(Document.COLUMN_DISPLAY_NAME, displayName);
        Bundle out = r.call(parent, "android:createDocument", null, in); return out == null ? null : (Uri) out.getParcelable("uri");
    }
    public static Uri renameDocument(ContentResolver r, Uri doc, String displayName) throws java.io.FileNotFoundException {
        Bundle in = new Bundle(); in.putParcelable("uri", doc); in.putString(Document.COLUMN_DISPLAY_NAME, displayName);
        Bundle out = r.call(doc, "android:renameDocument", null, in); Uri u = out == null ? null : (Uri) out.getParcelable("uri"); return u != null ? u : doc;
    }
    public static boolean deleteDocument(ContentResolver r, Uri doc) throws java.io.FileNotFoundException { Bundle in = new Bundle(); in.putParcelable("uri", doc); return r.call(doc, "android:deleteDocument", null, in) != null; }
}
