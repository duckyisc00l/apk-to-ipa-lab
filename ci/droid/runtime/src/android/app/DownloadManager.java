package android.app;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.*;

/** Android's download service, run inside the app: each download is fetched on its own thread and the app hears ACTION_DOWNLOAD_COMPLETE. */
public class DownloadManager {
    public static final String ACTION_DOWNLOAD_COMPLETE = "android.intent.action.DOWNLOAD_COMPLETE", ACTION_NOTIFICATION_CLICKED = "android.intent.action.DOWNLOAD_NOTIFICATION_CLICKED",
        ACTION_VIEW_DOWNLOADS = "android.intent.action.VIEW_DOWNLOADS", EXTRA_DOWNLOAD_ID = "extra_download_id", EXTRA_NOTIFICATION_CLICK_DOWNLOAD_IDS = "extra_click_download_ids",
        COLUMN_ID = "_id", COLUMN_TITLE = "title", COLUMN_DESCRIPTION = "description", COLUMN_URI = "uri", COLUMN_MEDIA_TYPE = "media_type", COLUMN_TOTAL_SIZE_BYTES = "total_size",
        COLUMN_LOCAL_URI = "local_uri", COLUMN_LOCAL_FILENAME = "local_filename", COLUMN_STATUS = "status", COLUMN_REASON = "reason", COLUMN_BYTES_DOWNLOADED_SO_FAR = "bytes_so_far",
        COLUMN_LAST_MODIFIED_TIMESTAMP = "last_modified_timestamp", COLUMN_MEDIAPROVIDER_URI = "mediaprovider_uri";
    public static final int STATUS_PENDING = 1, STATUS_RUNNING = 2, STATUS_PAUSED = 4, STATUS_SUCCESSFUL = 8, STATUS_FAILED = 16,
        ERROR_UNKNOWN = 1000, ERROR_FILE_ERROR = 1001, ERROR_UNHANDLED_HTTP_CODE = 1002, ERROR_HTTP_DATA_ERROR = 1004, ERROR_TOO_MANY_REDIRECTS = 1005, ERROR_INSUFFICIENT_SPACE = 1006,
        ERROR_DEVICE_NOT_FOUND = 1007, ERROR_CANNOT_RESUME = 1008, ERROR_FILE_ALREADY_EXISTS = 1009, PAUSED_WAITING_TO_RETRY = 1, PAUSED_WAITING_FOR_NETWORK = 2, PAUSED_QUEUED_FOR_WIFI = 3, PAUSED_UNKNOWN = 4;
    private static final String[] COLUMNS = { COLUMN_ID, COLUMN_TITLE, COLUMN_DESCRIPTION, COLUMN_URI, COLUMN_MEDIA_TYPE, COLUMN_TOTAL_SIZE_BYTES, COLUMN_LOCAL_URI, COLUMN_LOCAL_FILENAME,
        COLUMN_STATUS, COLUMN_REASON, COLUMN_BYTES_DOWNLOADED_SO_FAR, COLUMN_LAST_MODIFIED_TIMESTAMP, COLUMN_MEDIAPROVIDER_URI };

    public static class Request {
        public static final int NETWORK_MOBILE = 1, NETWORK_WIFI = 2, VISIBILITY_VISIBLE = 0, VISIBILITY_VISIBLE_NOTIFY_COMPLETED = 1, VISIBILITY_HIDDEN = 2, VISIBILITY_VISIBLE_NOTIFY_ONLY_COMPLETION = 3;
        final Uri mUri; Uri mDest; CharSequence mTitle, mDescription; String mMime; final Map<String, String> mHeaders = new LinkedHashMap<String, String>();
        public Request(Uri uri) { if (uri == null || !("http".equals(uri.getScheme()) || "https".equals(uri.getScheme()))) throw new IllegalArgumentException("Can only download HTTP/HTTPS URIs: " + uri); mUri = uri; }
        public Request setDestinationUri(Uri u) { mDest = u; return this; }
        public Request setDestinationInExternalFilesDir(Context c, String dirType, String subPath) { mDest = Uri.fromFile(new File(c.getExternalFilesDir(dirType), subPath)); return this; }
        public Request setDestinationInExternalPublicDir(String dirType, String subPath) { mDest = Uri.fromFile(new File(lab.droid.Droid.app.getExternalFilesDir(dirType), subPath)); return this; }
        public Request addRequestHeader(String header, String value) { mHeaders.put(header, value); return this; }
        public Request setTitle(CharSequence t) { mTitle = t; return this; }
        public Request setDescription(CharSequence d) { mDescription = d; return this; }
        public Request setMimeType(String m) { mMime = m; return this; }
        public Request setNotificationVisibility(int v) { return this; }
        public Request setShowRunningNotification(boolean b) { return this; }
        public Request setAllowedNetworkTypes(int flags) { return this; }
        public Request setAllowedOverRoaming(boolean b) { return this; }
        public Request setAllowedOverMetered(boolean b) { return this; }
        public Request setRequiresCharging(boolean b) { return this; }
        public Request setRequiresDeviceIdle(boolean b) { return this; }
        public Request setVisibleInDownloadsUi(boolean b) { return this; }
        public void allowScanningByMediaScanner() {}
    }
    public static class Query {
        long[] mIds; int mStatus;
        public Query setFilterById(long... ids) { mIds = ids; return this; }
        public Query setFilterByStatus(int flags) { mStatus = flags; return this; }
    }

    private static final class Job { long id; Request req; File file; volatile int status = STATUS_PENDING, reason; volatile long total = -1, done; volatile long modified = System.currentTimeMillis(); volatile boolean removed; String mime; }
    private static final Map<Long, Job> sJobs = new LinkedHashMap<Long, Job>();
    private static long sNext = 1;

    public long enqueue(Request r) {
        final Job j = new Job();
        synchronized (sJobs) { j.id = sNext++; j.req = r; sJobs.put(j.id, j); }
        j.file = r.mDest != null && "file".equals(r.mDest.getScheme()) ? new File(r.mDest.getPath())
            : new File(lab.droid.Droid.app.getExternalFilesDir("Download"), name(r.mUri));
        j.mime = r.mMime;
        Thread t = new Thread(new Runnable() { public void run() { fetch(j); } }, "DownloadManager-" + j.id);
        t.setDaemon(true); t.start();
        return j.id;
    }
    private static String name(Uri u) { String s = u.getLastPathSegment(); return s == null || s.isEmpty() ? "download" : s; }
    private static void fetch(final Job j) {
        j.status = STATUS_RUNNING;
        try {
            URL url = new URL(j.req.mUri.toString());
            HttpURLConnection c = null;
            for (int hops = 0; ; hops++) {
                if (hops > 7) { fail(j, ERROR_TOO_MANY_REDIRECTS); return; }
                c = (HttpURLConnection) url.openConnection(); c.setInstanceFollowRedirects(false);
                for (Map.Entry<String, String> h : j.req.mHeaders.entrySet()) c.setRequestProperty(h.getKey(), h.getValue());
                int code = c.getResponseCode();
                if (code >= 300 && code < 400 && c.getHeaderField("Location") != null) { url = new URL(url, c.getHeaderField("Location")); c.disconnect(); continue; }
                if (code < 200 || code >= 300) { fail(j, code >= 400 ? code : ERROR_UNHANDLED_HTTP_CODE); return; }
                break;
            }
            j.total = c.getContentLength();
            if (j.mime == null) j.mime = c.getContentType();
            File parent = j.file.getParentFile(); if (parent != null) parent.mkdirs();
            InputStream in = c.getInputStream(); OutputStream out = new FileOutputStream(j.file);
            try { byte[] b = new byte[65536]; int n; while ((n = in.read(b)) > 0) { if (j.removed) break; out.write(b, 0, n); j.done += n; j.modified = System.currentTimeMillis(); } }
            finally { out.close(); in.close(); c.disconnect(); }
            if (j.removed) { j.file.delete(); return; }
            j.status = STATUS_SUCCESSFUL; j.modified = System.currentTimeMillis();
        } catch (IOException e) { lab.droid.Droid.log("DownloadManager: " + e); fail(j, ERROR_HTTP_DATA_ERROR); return; }
        complete(j);
    }
    private static void fail(Job j, int reason) { j.status = STATUS_FAILED; j.reason = reason; complete(j); }
    private static void complete(final Job j) {
        if (j.removed) return;
        lab.droid.Droid.be.post(new Runnable() { public void run() {
            Intent i = new Intent(ACTION_DOWNLOAD_COMPLETE).putExtra(EXTRA_DOWNLOAD_ID, j.id);
            i.setPackage(lab.droid.Droid.app.getPackageName());
            lab.droid.Droid.app.sendBroadcast(i);
        } }, 0);
    }
    private static Job job(long id) { synchronized (sJobs) { return sJobs.get(id); } }

    public Cursor query(Query q) {
        MatrixCursor c = new MatrixCursor(COLUMNS);
        List<Job> js; synchronized (sJobs) { js = new ArrayList<Job>(sJobs.values()); }
        for (Job j : js) {
            if (q != null && q.mIds != null) { boolean hit = false; for (long id : q.mIds) if (id == j.id) hit = true; if (!hit) continue; }
            if (q != null && q.mStatus != 0 && (q.mStatus & j.status) == 0) continue;
            boolean ok = j.status == STATUS_SUCCESSFUL;
            c.addRow(new Object[] { j.id, j.req.mTitle == null ? name(j.req.mUri) : j.req.mTitle.toString(), j.req.mDescription == null ? "" : j.req.mDescription.toString(), j.req.mUri.toString(), j.mime,
                j.total, ok ? Uri.fromFile(j.file).toString() : null, ok ? j.file.getAbsolutePath() : null, j.status, j.reason, j.done, j.modified, null });
        }
        return c;
    }
    public int remove(long... ids) { int n = 0; for (long id : ids) { Job j; synchronized (sJobs) { j = sJobs.remove(id); } if (j != null) { j.removed = true; if (j.status == STATUS_SUCCESSFUL) j.file.delete(); n++; } } return n; }
    public Uri getUriForDownloadedFile(long id) { Job j = job(id); return j != null && j.status == STATUS_SUCCESSFUL ? Uri.fromFile(j.file) : null; }
    public String getMimeTypeForDownloadedFile(long id) { Job j = job(id); return j == null ? null : j.mime; }
    public ParcelFileDescriptor openDownloadedFile(long id) throws FileNotFoundException {
        Job j = job(id); if (j == null || j.status != STATUS_SUCCESSFUL) throw new FileNotFoundException("No file for download " + id);
        return ParcelFileDescriptor.open(j.file, ParcelFileDescriptor.MODE_READ_ONLY);
    }
    public static Long getMaxBytesOverMobile(Context c) { return null; }
    public static Long getRecommendedMaxBytesOverMobile(Context c) { return null; }
    public long addCompletedDownload(String title, String description, boolean isMediaScannerScannable, String mimeType, String path, long length, boolean showNotification) {
        Job j = new Job(); synchronized (sJobs) { j.id = sNext++; sJobs.put(j.id, j); }
        j.req = new Request(Uri.parse("https://localhost/")).setTitle(title).setDescription(description); j.file = new File(path); j.mime = mimeType; j.total = length; j.done = length; j.status = STATUS_SUCCESSFUL;
        return j.id;
    }
}
