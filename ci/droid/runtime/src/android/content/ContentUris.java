package android.content;

import android.net.Uri;

/** Helpers for content:// URIs that end in a row id. */
public class ContentUris {
    public ContentUris() {}
    public static long parseId(Uri uri) { String last = uri.getLastPathSegment(); return last == null ? -1 : Long.parseLong(last); }
    public static Uri.Builder appendId(Uri.Builder builder, long id) { return builder.appendEncodedPath(String.valueOf(id)); }
    public static Uri withAppendedId(Uri contentUri, long id) { return appendId(contentUri.buildUpon(), id).build(); }
    public static Uri removeId(Uri contentUri) {
        String last = contentUri.getLastPathSegment();
        if (last == null) throw new IllegalArgumentException("No path segments to remove");
        Long.parseLong(last);
        java.util.List<String> segs = contentUri.getPathSegments();
        Uri.Builder b = contentUri.buildUpon().path(null);
        for (int i = 0; i < segs.size() - 1; i++) b.appendPath(segs.get(i));
        return b.build();
    }
}
