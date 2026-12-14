package lab.droid;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import java.io.*;
import java.util.*;

/**
 * content://media for the app: Android's media index over the app's own storage (Environment.getExternalStorageDirectory(),
 * the folders the Files app shows). Each query walks the folders, puts one row per file in an in-memory SQLite table
 * and runs the app's own selection, sort, limit and projection on it, so any SQL an app passes works as on Android.
 * Ids are stable (a hash of the file's path), so a content://media/.../<id> link saved by the app keeps working.
 * Inserts create the file (in Pictures, Movies, Music, Download or Documents, or the RELATIVE_PATH asked for), updates
 * rename or move it, deletes remove it.
 */
public final class MediaProvider extends ContentProvider {
    private static MediaProvider sInstance;
    public static synchronized MediaProvider get() { if (sInstance == null) sInstance = new MediaProvider(); return sInstance; }
    private static long generation = 1;
    public static String version() { return "lab-" + generation; }
    public static long generation() { return generation; }

    static final String[] COLS = { "_id", "_data", "_display_name", "title", "mime_type", "_size", "date_added", "date_modified", "datetaken",
        "width", "height", "orientation", "duration", "bucket_id", "bucket_display_name", "relative_path", "volume_name", "media_type", "parent",
        "format", "artist", "album", "album_artist", "album_id", "artist_id", "album_key", "artist_key", "title_key", "track", "year", "composer", "genre",
        "is_music", "is_podcast", "is_ringtone", "is_alarm", "is_notification", "is_audiobook", "is_recording", "is_pending", "is_trashed",
        "is_favorite", "is_download", "is_drm", "is_private", "isprivate", "owner_package_name", "document_id", "instance_id", "description",
        "latitude", "longitude", "mini_thumb_magic", "resolution", "generation_added", "generation_modified", "image_id", "video_id", "kind", "name" };
    static final Set<String> COLSET = new HashSet<String>(Arrays.asList(COLS));

    public boolean onCreate() { return true; }

    static File root() { return android.os.Environment.getExternalStorageDirectory(); }

    // ---- uri shape: /<volume>/<kind>[/<id>] ----
    static final class Q { String volume, kind; long id = -1; }
    static Q parse(Uri uri) {
        List<String> s = uri.getPathSegments(); Q q = new Q();
        if (s.isEmpty()) return q;
        q.volume = s.get(0);
        if (s.size() >= 2) {
            String a = s.get(1), b = s.size() >= 3 ? s.get(2) : null;
            if ("file".equals(a) || "downloads".equals(a)) { q.kind = a; if (b != null) q.id = num(b); }
            else if (("images".equals(a) || "video".equals(a) || "audio".equals(a)) && b != null) {
                q.kind = a + "/" + b;
                if (s.size() >= 4) {
                    long n = num(s.get(3));
                    if (s.size() == 4) q.id = n;
                    else if ("audio/artists".equals(q.kind) && "albums".equals(s.get(4))) { q.kind = "audio/artist-albums"; q.id = n; }
                    else if ("audio/genres".equals(q.kind) || "audio/playlists".equals(q.kind)) q.kind = "empty";
                }
            }
        }
        return q;
    }
    static long num(String s) { try { return Long.parseLong(s); } catch (Exception e) { return -2; } }
    static boolean internal(Q q) { return "internal".equals(q.volume); }

    // ---- the files ----
    static String ext(String n) { int d = n.lastIndexOf('.'); return d < 0 ? "" : n.substring(d + 1).toLowerCase(Locale.ROOT); }
    static final Map<String, String> MIME = new HashMap<String, String>();
    static {
        String[][] m = { {"jpg","image/jpeg"},{"jpeg","image/jpeg"},{"png","image/png"},{"gif","image/gif"},{"webp","image/webp"},{"heic","image/heic"},{"heif","image/heif"},
            {"bmp","image/bmp"},{"dng","image/x-adobe-dng"},{"svg","image/svg+xml"},{"avif","image/avif"},
            {"mp4","video/mp4"},{"m4v","video/x-m4v"},{"mov","video/quicktime"},{"3gp","video/3gpp"},{"mkv","video/x-matroska"},{"webm","video/webm"},{"avi","video/avi"},
            {"mp3","audio/mpeg"},{"m4a","audio/mp4"},{"aac","audio/aac"},{"wav","audio/x-wav"},{"flac","audio/flac"},{"ogg","audio/ogg"},{"oga","audio/ogg"},
            {"opus","audio/ogg"},{"mid","audio/midi"},{"midi","audio/midi"},{"amr","audio/amr"},{"m3u","audio/x-mpegurl"},{"pls","audio/x-scpls"},
            {"txt","text/plain"},{"md","text/markdown"},{"html","text/html"},{"htm","text/html"},{"csv","text/csv"},{"xml","text/xml"},{"json","application/json"},
            {"pdf","application/pdf"},{"zip","application/zip"},{"apk","application/vnd.android.package-archive"},{"epub","application/epub+zip"},
            {"doc","application/msword"},{"docx","application/vnd.openxmlformats-officedocument.wordprocessingml.document"},
            {"xls","application/vnd.ms-excel"},{"xlsx","application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"},
            {"ppt","application/vnd.ms-powerpoint"},{"pptx","application/vnd.openxmlformats-officedocument.presentationml.presentation"},
            {"srt","application/x-subrip"},{"vtt","text/vtt"},{"odt","application/vnd.oasis.opendocument.text"} };
        for (String[] e : m) MIME.put(e[0], e[1]);
    }
    public static String mime(String name) { String t = MIME.get(ext(name)); return t == null ? "application/octet-stream" : t; }
    static int mediaType(String mime, boolean dir) {
        if (dir) return 0;
        if (mime.startsWith("image/")) return 1;
        if (mime.equals("audio/x-mpegurl") || mime.equals("audio/x-scpls")) return 4;
        if (mime.startsWith("audio/")) return 2;
        if (mime.startsWith("video/")) return 3;
        if (mime.equals("application/x-subrip") || mime.equals("text/vtt")) return 5;
        if (mime.startsWith("text/") || mime.startsWith("application/pdf") || mime.contains("document") || mime.contains("msword") || mime.contains("ms-")) return 6;
        return 0;
    }
    /** a stable 53-bit id from the path inside the storage root (FNV-1a) */
    public static long idOf(File f) {
        String rel = rel(f); long h = 0xcbf29ce484222325L;
        for (int i = 0; i < rel.length(); i++) { h ^= rel.charAt(i); h *= 0x100000001b3L; }
        h &= 0x1FFFFFFFFFFFFFL; return h == 0 ? 1 : h;
    }
    static String rel(File f) {
        String r = root().getAbsolutePath(), p = f.getAbsolutePath();
        return p.startsWith(r) ? p.substring(r.length()).replaceAll("^/+", "") : p;
    }
    static final Map<Long, File> byId = new HashMap<Long, File>();
    static final Map<String, int[]> dims = new HashMap<String, int[]>();   // path -> {lastModified hash, w, h}

    static void walk(File d, boolean media, List<File> out, int depth) {
        File[] l = d.listFiles(); if (l == null || depth > 24) return;
        if (media) for (File f : l) if (f.getName().equals(".nomedia")) return;
        for (File f : l) {
            if (f.getName().startsWith(".")) continue;
            out.add(f);
            if (f.isDirectory()) walk(f, media, out, depth + 1);
        }
    }
    static boolean kindTakes(String kind, int type, boolean dir) {
        if (kind == null) return false;
        if (kind.equals("file")) return true;
        if (dir) return false;
        if (kind.equals("images/media") || kind.equals("images/thumbnails")) return type == 1;
        if (kind.equals("video/media") || kind.equals("video/thumbnails")) return type == 3;
        if (kind.equals("audio/media") || kind.equals("audio/albums") || kind.equals("audio/artists") || kind.equals("audio/artist-albums")) return type == 2;
        return false;
    }
    static int[] imageSize(File f) {
        String k = f.getAbsolutePath(); int stamp = (int) (f.lastModified() ^ f.length());
        int[] d = dims.get(k); if (d != null && d[0] == stamp) return d;
        int w = 0, h = 0;
        try { BitmapFactory.Options o = new BitmapFactory.Options(); o.inJustDecodeBounds = true; BitmapFactory.decodeFile(k, o); w = Math.max(0, o.outWidth); h = Math.max(0, o.outHeight); } catch (Throwable ignored) {}
        d = new int[] { stamp, w, h }; dims.put(k, d); return d;
    }
    static String artOf(File f, int i) {   // "Artist - Title.mp3" or "Artist/Album/Track.mp3"
        String n = f.getName(); int dot = n.lastIndexOf('.'); if (dot > 0) n = n.substring(0, dot);
        if (i == 0) { int dash = n.indexOf(" - "); if (dash > 0) return n.substring(0, dash).trim(); File p = f.getParentFile() == null ? null : f.getParentFile().getParentFile(); return p != null && !p.equals(root()) && !p.getName().equals("Music") ? p.getName() : android.provider.MediaStore.UNKNOWN_STRING; }
        if (i == 1) { File p = f.getParentFile(); return p != null && !p.equals(root()) ? p.getName() : android.provider.MediaStore.UNKNOWN_STRING; }
        int dash = n.indexOf(" - "); return dash > 0 ? n.substring(dash + 3).trim() : n;
    }
    static Object[] row(File f, String volume) {
        boolean dir = f.isDirectory(); String name = f.getName(), mime = dir ? null : mime(name);
        int type = mediaType(mime == null ? "" : mime, dir);
        long id = idOf(f); byId.put(id, f);
        File parent = f.getParentFile();
        String rp = parent == null ? "" : rel(parent); if (!rp.isEmpty()) rp += "/";
        long mod = f.lastModified() / 1000;
        int w = 0, h = 0; if (type == 1) { int[] d = imageSize(f); w = d[1]; h = d[2]; }
        String title = name; int dot = name.lastIndexOf('.'); if (dot > 0 && !dir) title = name.substring(0, dot);
        String artist = null, album = null; long albumId = 0, artistId = 0;
        if (type == 2) { artist = artOf(f, 0); album = artOf(f, 1); title = artOf(f, 2); albumId = (album + "\u0000" + artist).hashCode() & 0x7fffffffL; artistId = artist.hashCode() & 0x7fffffffL; }
        Map<String, Object> v = new HashMap<String, Object>();
        v.put("_id", id); v.put("_data", f.getAbsolutePath()); v.put("_display_name", name); v.put("title", title); v.put("mime_type", mime);
        v.put("_size", dir ? 0L : f.length()); v.put("date_added", mod); v.put("date_modified", mod); v.put("datetaken", f.lastModified());
        v.put("width", w); v.put("height", h); v.put("orientation", 0); v.put("duration", 0);
        v.put("bucket_id", parent == null ? 0 : (long) (parent.getAbsolutePath().toLowerCase(Locale.ROOT).hashCode()));
        v.put("bucket_display_name", parent == null || parent.equals(root()) ? null : parent.getName());
        v.put("relative_path", rp); v.put("volume_name", volume == null ? "external_primary" : volume); v.put("media_type", type);
        v.put("parent", parent == null || parent.equals(root()) ? 0L : idOf(parent)); v.put("format", dir ? 0x3001 : 0x3000);
        v.put("artist", artist); v.put("album", album); v.put("album_artist", artist); v.put("album_id", albumId); v.put("artist_id", artistId);
        v.put("album_key", android.provider.MediaStore.Audio.keyFor(album)); v.put("artist_key", android.provider.MediaStore.Audio.keyFor(artist));
        v.put("title_key", android.provider.MediaStore.Audio.keyFor(title)); v.put("track", 0); v.put("year", null);
        v.put("is_music", type == 2 ? 1 : 0); v.put("is_podcast", 0); v.put("is_ringtone", 0); v.put("is_alarm", 0); v.put("is_notification", 0);
        v.put("is_audiobook", 0); v.put("is_recording", 0); v.put("is_pending", 0); v.put("is_trashed", 0); v.put("is_favorite", 0);
        v.put("is_download", rp.startsWith("Download/") ? 1 : 0); v.put("is_drm", 0); v.put("is_private", 0); v.put("isprivate", 0);
        v.put("owner_package_name", Droid.res == null ? null : Droid.res.pkg);
        v.put("resolution", type == 1 && w > 0 ? w + "×" + h : null); v.put("generation_added", generation); v.put("generation_modified", generation);
        v.put("image_id", type == 1 ? id : null); v.put("video_id", type == 3 ? id : null); v.put("kind", 1); v.put("name", name);
        Object[] r = new Object[COLS.length]; for (int i = 0; i < COLS.length; i++) r[i] = v.get(COLS[i]); return r;
    }

    // ---- query: rows into in-memory SQLite, then the app's SQL ----
    private SQLiteDatabase db;
    private synchronized SQLiteDatabase db() {
        if (db == null) {
            db = SQLiteDatabase.create(null);
            StringBuilder sb = new StringBuilder("CREATE TABLE m (");
            for (int i = 0; i < COLS.length; i++) sb.append(i == 0 ? "" : ", ").append(COLS[i]).append(i == 0 ? " INTEGER PRIMARY KEY" : "");
            db.execSQL(sb.append(")").toString());
        }
        return db;
    }
    static final java.util.regex.Pattern IDENT = java.util.regex.Pattern.compile("[A-Za-z_][A-Za-z0-9_]*");

    @Override public Cursor query(Uri uri, String[] projection, Bundle a, CancellationSignal c) {
        String sel = a == null ? null : a.getString(android.content.ContentResolver.QUERY_ARG_SQL_SELECTION);
        String[] args = a == null ? null : a.getStringArray(android.content.ContentResolver.QUERY_ARG_SQL_SELECTION_ARGS);
        String sort = a == null ? null : a.getString(android.content.ContentResolver.QUERY_ARG_SQL_SORT_ORDER);
        if (sort == null && a != null) {
            String[] cols = a.getStringArray("android:query-arg-sort-columns");
            if (cols != null && cols.length > 0) { StringBuilder s = new StringBuilder(); for (String col : cols) s.append(s.length() == 0 ? "" : ", ").append(col); sort = s + (a.getInt("android:query-arg-sort-direction", 0) == 1 ? " DESC" : ""); }
        }
        int limit = a == null ? -1 : a.getInt(android.content.ContentResolver.QUERY_ARG_LIMIT, -1), offset = a == null ? 0 : a.getInt(android.content.ContentResolver.QUERY_ARG_OFFSET, 0);
        return run(uri, projection, sel, args, sort, limit, offset);
    }
    @Override public Cursor query(Uri uri, String[] projection, String selection, String[] args, String sort) {
        String lim = uri.getQueryParameter("limit");
        int limit = -1; if (lim != null) try { limit = Integer.parseInt(lim.trim()); } catch (Exception ignored) {}
        return run(uri, projection, selection, args, sort, limit, 0);
    }
    synchronized Cursor run(Uri uri, String[] projection, String selection, String[] args, String sort, int limit, int offset) {
        Q q = parse(uri);
        if (projection == null) projection = COLS;
        String[] outCols = new String[projection.length];
        for (int i = 0; i < projection.length; i++) { String p = projection[i].trim(); int as = p.toLowerCase(Locale.ROOT).lastIndexOf(" as "); outCols[i] = as > 0 ? p.substring(as + 4).trim() : p; }
        if (q.kind == null || internal(q) || "empty".equals(q.kind)) return new MatrixCursor(outCols);
        // album and artist lists are grouped from the music
        if (q.kind.equals("audio/albums") || q.kind.equals("audio/artist-albums")) return grouped(q, "album_id", "album_id AS _id, album_id, album, artist, artist_id, album_key, artist_key, COUNT(*) AS numsongs, COUNT(*) AS numsongs_by_artist, NULL AS minyear, NULL AS maxyear, NULL AS album_art",
            q.kind.equals("audio/artist-albums") ? "artist_id = " + q.id : null, projection, selection, args, sort, limit, offset);
        if (q.kind.equals("audio/artists")) return grouped(q, "artist_id", "artist_id AS _id, artist, artist_key, COUNT(DISTINCT album_id) AS number_of_albums, COUNT(*) AS number_of_tracks",
            null, projection, selection, args, sort, limit, offset);
        long t0 = System.nanoTime();
        SQLiteDatabase d = fill(q);
        String where = q.id >= 0 ? "_id = " + q.id : null;
        if (selection != null && !selection.trim().isEmpty()) where = where == null ? "(" + selection + ")" : where + " AND (" + selection + ")";
        Cursor cur = select(d, "m", projection, where, args, sort, limit, offset, outCols);
        if (Droid.perf) Droid.log("perf: media query " + q.kind + " " + cur.getCount() + " rows in " + (System.nanoTime() - t0) / 1000000 + " ms");
        return cur;
    }
    private Cursor grouped(Q q, String key, String cols, String extra, String[] projection, String selection, String[] args, String sort, int limit, int offset) {
        Q all = new Q(); all.volume = q.volume; all.kind = "audio/media";
        SQLiteDatabase d = fill(all);
        d.execSQL("DROP TABLE IF EXISTS g");
        d.execSQL("CREATE TEMP TABLE g AS SELECT " + cols + " FROM m" + (extra == null ? "" : " WHERE " + extra) + " GROUP BY " + key);
        String[] outCols = new String[projection.length]; for (int i = 0; i < projection.length; i++) outCols[i] = projection[i];
        String where = q.id >= 0 && extra == null ? "_id = " + q.id : null;
        if (selection != null && !selection.trim().isEmpty()) where = where == null ? "(" + selection + ")" : where + " AND (" + selection + ")";
        return select(d, "g", projection == COLS ? null : projection, where, args, sort, limit, offset, outCols);
    }
    private Cursor select(SQLiteDatabase d, String table, String[] projection, String where, String[] args, String sort, int limit, int offset, String[] outCols) {
        StringBuilder sql = new StringBuilder("SELECT ");
        if (projection == null) sql.append("*");
        else for (int i = 0; i < projection.length; i++) {
            String p = projection[i].trim();
            // a column Android has and this index doesn't: NULL, as an empty column, rather than an SQL error
            if (table.equals("m") && IDENT.matcher(p).matches() && !COLSET.contains(p)) p = "NULL AS " + p;
            sql.append(i == 0 ? "" : ", ").append(p);
        }
        sql.append(" FROM ").append(table);
        if (where != null) sql.append(" WHERE ").append(where);
        if (sort != null && !sort.trim().isEmpty()) sql.append(" ORDER BY ").append(sort);
        if (limit >= 0) sql.append(" LIMIT ").append(limit).append(" OFFSET ").append(Math.max(0, offset));
        Cursor c;
        try { c = d.rawQuery(sql.toString(), args); }
        catch (RuntimeException e) { Droid.log("droid: media query failed: " + e.getMessage() + " in " + sql); throw e; }
        try {   // a copy: the table is refilled on the next query
            String[] names = projection == null ? c.getColumnNames() : outCols;
            MatrixCursor m = new MatrixCursor(names, Math.max(1, c.getCount()));
            int n = c.getColumnCount();
            while (c.moveToNext()) {
                Object[] r = new Object[names.length];
                for (int i = 0; i < n && i < r.length; i++) {
                    switch (c.getType(i)) {
                        case Cursor.FIELD_TYPE_INTEGER: r[i] = c.getLong(i); break;
                        case Cursor.FIELD_TYPE_FLOAT: r[i] = c.getDouble(i); break;
                        case Cursor.FIELD_TYPE_BLOB: r[i] = c.getBlob(i); break;
                        case Cursor.FIELD_TYPE_NULL: r[i] = null; break;
                        default: r[i] = c.getString(i);
                    }
                }
                m.addRow(r);
            }
            return m;
        } finally { c.close(); }
    }
    private SQLiteDatabase fill(Q q) {
        SQLiteDatabase d = db();
        List<File> files = new ArrayList<File>();
        boolean media = !q.kind.equals("file") && !q.kind.equals("downloads");
        File base = q.kind.equals("downloads") ? new File(root(), "Download") : root();
        walk(base, media, files, 0);
        d.beginTransaction();
        try {
            d.execSQL("DELETE FROM m");
            StringBuilder ins = new StringBuilder("INSERT OR REPLACE INTO m VALUES (");
            for (int i = 0; i < COLS.length; i++) ins.append(i == 0 ? "?" : ",?");
            String sql = ins.append(")").toString();
            for (File f : files) {
                boolean dir = f.isDirectory();
                int type = dir ? 0 : mediaType(mime(f.getName()), false);
                if (!q.kind.equals("downloads") && !kindTakes(q.kind, type, dir)) continue;
                if (q.kind.equals("downloads") && dir) continue;
                d.execSQL(sql, row(f, q.volume));
            }
            d.setTransactionSuccessful();
        } finally { d.endTransaction(); }
        return d;
    }

    // ---- files by id ----
    synchronized File file(Uri uri) {
        Q q = parse(uri); if (q.id < 0) return null;
        File f = byId.get(q.id);
        if (f == null || !f.exists()) {   // not seen this run: find it
            List<File> all = new ArrayList<File>(); walk(root(), false, all, 0);
            for (File x : all) if (idOf(x) == q.id) { byId.put(q.id, x); return x; }
            return null;
        }
        return f;
    }
    @Override public ParcelFileDescriptor openFile(Uri uri, String mode) throws FileNotFoundException {
        File f = file(uri); if (f == null) throw new FileNotFoundException("No media for " + uri);
        return ParcelFileDescriptor.open(f, ParcelFileDescriptor.parseMode(mode));
    }
    @Override public String getType(Uri uri) {
        Q q = parse(uri);
        if (q.id < 0) return q.kind == null ? null : q.kind.startsWith("images") ? "vnd.android.cursor.dir/image" : q.kind.startsWith("video") ? "vnd.android.cursor.dir/video" : q.kind.startsWith("audio") ? "vnd.android.cursor.dir/audio" : "vnd.android.cursor.dir/file";
        File f = file(uri); return f == null || f.isDirectory() ? null : mime(f.getName());
    }
    static String defaultDir(String kind, String mime) {
        if ("downloads".equals(kind)) return "Download";
        if (kind != null && kind.startsWith("images")) return "Pictures";
        if (kind != null && kind.startsWith("video")) return "Movies";
        if (kind != null && kind.startsWith("audio")) return "Music";
        int t = mediaType(mime == null ? "" : mime, false);
        return t == 1 ? "Pictures" : t == 3 ? "Movies" : t == 2 ? "Music" : "Documents";
    }
    @Override public synchronized Uri insert(Uri uri, ContentValues v) {
        Q q = parse(uri); if (q.kind == null || internal(q)) return null;
        String name = v == null ? null : v.getAsString("_display_name");
        String path = v == null ? null : v.getAsString("_data");
        String mime = v == null ? null : v.getAsString("mime_type");
        File f;
        if (path != null && path.startsWith("/")) f = new File(path);
        else {
            String rp = v == null ? null : v.getAsString("relative_path");
            if (rp == null || rp.trim().isEmpty()) rp = defaultDir(q.kind, mime);
            if (name == null) name = (v != null && v.getAsString("title") != null ? v.getAsString("title") : "file_" + System.currentTimeMillis());
            if (ext(name).isEmpty() && mime != null) for (Map.Entry<String, String> e : MIME.entrySet()) if (e.getValue().equals(mime)) { name += "." + e.getKey(); break; }
            File dir = new File(root(), rp.replaceAll("^/+", "")); dir.mkdirs();
            f = new File(dir, name);
            for (int i = 1; f.exists(); i++) { int dot = name.lastIndexOf('.'); f = new File(dir, dot > 0 ? name.substring(0, dot) + " (" + i + ")" + name.substring(dot) : name + " (" + i + ")"); }
        }
        boolean isDir = "file".equals(q.kind) && v != null && Integer.valueOf(0x3001).equals(v.getAsInteger("format"));
        try { if (isDir) f.mkdirs(); else { f.getParentFile().mkdirs(); if (!f.exists()) new FileOutputStream(f).close(); } } catch (IOException e) { Droid.log("droid: media insert failed: " + e); return null; }
        long id = idOf(f); byId.put(id, f); generation++;
        String k = q.kind.equals("file") || q.kind.equals("downloads") ? q.kind : q.kind.substring(0, q.kind.indexOf('/')) + "/media";
        return Uri.parse("content://media/" + q.volume + "/" + k + "/" + id);
    }
    @Override public synchronized int update(Uri uri, ContentValues v, String selection, String[] args) {
        if (v == null) return 0;
        List<File> targets = targets(uri, selection, args);
        int n = 0;
        for (File f : targets) {
            String name = v.getAsString("_display_name"), rp = v.getAsString("relative_path"), data = v.getAsString("_data");
            File to = data != null && data.startsWith("/") ? new File(data) : new File(rp == null ? f.getParentFile() : new File(root(), rp.replaceAll("^/+", "")), name == null ? f.getName() : name);
            if (!to.equals(f)) { to.getParentFile().mkdirs(); if (!f.renameTo(to)) continue; byId.put(idOf(to), to); }
            if (v.containsKey("date_modified")) { Long m = v.getAsLong("date_modified"); if (m != null) to.setLastModified(m * 1000); }
            n++;
        }
        if (n > 0) generation++;
        return n;
    }
    @Override public synchronized int delete(Uri uri, String selection, String[] args) {
        int n = 0;
        for (File f : targets(uri, selection, args)) if (deleteTree(f)) { byId.remove(idOf(f)); n++; }
        if (n > 0) generation++;
        return n;
    }
    static boolean deleteTree(File f) { File[] l = f.listFiles(); if (l != null) for (File c : l) deleteTree(c); return f.delete(); }
    private List<File> targets(Uri uri, String selection, String[] args) {
        List<File> out = new ArrayList<File>();
        Q q = parse(uri);
        if (q.id >= 0 && (selection == null || selection.trim().isEmpty())) { File f = file(uri); if (f != null) out.add(f); return out; }
        Cursor c = run(uri, new String[] { "_data" }, selection, args, null, -1, 0);
        try { while (c.moveToNext()) { String p = c.getString(0); if (p != null) out.add(new File(p)); } } finally { c.close(); }
        return out;
    }

    /** a small picture of an image, for MediaStore.Images.Thumbnails.getThumbnail */
    public static Bitmap thumbnail(long id, int size) {
        File f = get().file(Uri.parse("content://media/external/images/media/" + id)); if (f == null) return null;
        BitmapFactory.Options o = new BitmapFactory.Options(); o.inJustDecodeBounds = true; BitmapFactory.decodeFile(f.getPath(), o);
        int s = 1; while (o.outWidth / (s * 2) >= size && o.outHeight / (s * 2) >= size) s *= 2;
        BitmapFactory.Options d = new BitmapFactory.Options(); d.inSampleSize = s; return BitmapFactory.decodeFile(f.getPath(), d);
    }
}
