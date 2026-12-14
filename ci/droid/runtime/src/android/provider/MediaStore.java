package android.provider;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import java.io.*;
import java.util.*;

/**
 * Android's media index (content://media). On iPhone it is served by lab.droid.MediaProvider: the photos, videos,
 * music and files in the app's own storage (the folders the Files app shows), indexed on demand, so galleries,
 * music players and file managers see real files and can add, rename and delete them.
 * Members this file leaves out are filled in from android.jar at build time (they log droid-missing when used).
 */
public final class MediaStore {
    public static final String AUTHORITY = "media";
    public static final String INTENT_ACTION_MEDIA_SEARCH = "android.intent.action.MEDIA_SEARCH", EXTRA_MEDIA_TITLE = "android.intent.extra.title";
    public static final Uri AUTHORITY_URI = Uri.parse("content://" + AUTHORITY);
    public static final String VOLUME_EXTERNAL = "external", VOLUME_EXTERNAL_PRIMARY = "external_primary", VOLUME_INTERNAL = "internal";
    public static final String UNKNOWN_STRING = "<unknown>", MEDIA_IGNORE_FILENAME = ".nomedia", MEDIA_SCANNER_VOLUME = "volume";
    public static final String ACTION_IMAGE_CAPTURE = "android.media.action.IMAGE_CAPTURE", ACTION_VIDEO_CAPTURE = "android.media.action.VIDEO_CAPTURE",
        ACTION_PICK_IMAGES = "android.provider.action.PICK_IMAGES", ACTION_REVIEW = "android.provider.action.REVIEW",
        INTENT_ACTION_MUSIC_PLAYER = "android.intent.action.MUSIC_PLAYER", INTENT_ACTION_STILL_IMAGE_CAMERA = "android.media.action.STILL_IMAGE_CAMERA",
        INTENT_ACTION_VIDEO_CAMERA = "android.media.action.VIDEO_CAMERA";
    public static final String EXTRA_OUTPUT = "output", EXTRA_PICK_IMAGES_MAX = "android.provider.extra.PICK_IMAGES_MAX",
        EXTRA_DURATION_LIMIT = "android.intent.extra.durationLimit", EXTRA_SIZE_LIMIT = "android.intent.extra.sizeLimit",
        EXTRA_VIDEO_QUALITY = "android.intent.extra.videoQuality";
    public static final String QUERY_ARG_MATCH_PENDING = "android:query-arg-match-pending", QUERY_ARG_MATCH_TRASHED = "android:query-arg-match-trashed",
        QUERY_ARG_MATCH_FAVORITE = "android:query-arg-match-favorite";
    public static final int MATCH_DEFAULT = 0, MATCH_INCLUDE = 1, MATCH_EXCLUDE = 2, MATCH_ONLY = 3;

    private MediaStore() {}

    public static Uri getMediaScannerUri() { return Uri.parse("content://media/none/media_scanner"); }
    public static String getVersion(Context c) { return lab.droid.MediaProvider.version(); }
    public static String getVersion(Context c, String volume) { return getVersion(c); }
    public static long getGeneration(Context c, String volume) { return lab.droid.MediaProvider.generation(); }
    public static Set<String> getExternalVolumeNames(Context c) { return Collections.singleton(VOLUME_EXTERNAL_PRIMARY); }
    public static Set<String> getRecentExternalVolumeNames(Context c) { return getExternalVolumeNames(c); }
    public static String getVolumeName(Uri uri) {
        List<String> s = uri.getPathSegments();
        if (!AUTHORITY.equals(uri.getAuthority()) || s.isEmpty()) throw new IllegalArgumentException("Missing volume name: " + uri);
        return s.get(0);
    }
    /** the app has every right over its own media here, as an Android app granted "manage media" does */
    public static boolean canManageMedia(Context c) { return true; }
    public static boolean isCurrentSystemGallery(android.content.ContentResolver r, int uid, String pkg) { return false; }
    public static Uri setRequireOriginal(Uri uri) { return uri.buildUpon().appendQueryParameter("requireOriginal", "1").build(); }
    public static Uri setIncludePending(Uri uri) { return uri.buildUpon().appendQueryParameter("includePending", "1").build(); }
    public static boolean getIncludePending(Uri uri) { return "1".equals(uri.getQueryParameter("includePending")); }
    public static boolean getRequireOriginal(Uri uri) { return "1".equals(uri.getQueryParameter("requireOriginal")); }
    public static Uri getDocumentUri(Context c, Uri mediaUri) { return mediaUri; }
    public static Uri getMediaUri(Context c, Uri documentUri) { return documentUri; }
    public static int getPickImagesMaxLimit() { return 100; }
    public static android.content.res.AssetFileDescriptor openAssetFileDescriptor(ContentResolver r, Uri uri, String mode, android.os.CancellationSignal c) throws FileNotFoundException {
        return new android.content.res.AssetFileDescriptor(r.openFileDescriptor(uri, mode), 0, -1);
    }
    public static android.os.ParcelFileDescriptor openFileDescriptor(ContentResolver r, Uri uri, String mode, android.os.CancellationSignal c) throws FileNotFoundException { return r.openFileDescriptor(uri, mode); }

    public interface MediaColumns extends BaseColumns {
        String DATA = "_data", SIZE = "_size", DISPLAY_NAME = "_display_name", TITLE = "title", DATE_ADDED = "date_added", DATE_MODIFIED = "date_modified",
            DATE_TAKEN = "datetaken", MIME_TYPE = "mime_type", WIDTH = "width", HEIGHT = "height", ORIENTATION = "orientation", DURATION = "duration",
            BUCKET_ID = "bucket_id", BUCKET_DISPLAY_NAME = "bucket_display_name", RELATIVE_PATH = "relative_path", VOLUME_NAME = "volume_name",
            IS_PENDING = "is_pending", IS_TRASHED = "is_trashed", IS_FAVORITE = "is_favorite", IS_DOWNLOAD = "is_download", IS_DRM = "is_drm",
            OWNER_PACKAGE_NAME = "owner_package_name", DOCUMENT_ID = "document_id", INSTANCE_ID = "instance_id", ORIGINAL_DOCUMENT_ID = "original_document_id",
            ALBUM = "album", ARTIST = "artist", ALBUM_ARTIST = "album_artist", AUTHOR = "author", COMPOSER = "composer", GENRE = "genre", YEAR = "year",
            CD_TRACK_NUMBER = "cd_track_number", DISC_NUMBER = "disc_number", NUM_TRACKS = "num_tracks", COMPILATION = "compilation", WRITER = "writer",
            RESOLUTION = "resolution", BITRATE = "bitrate", CAPTURE_FRAMERATE = "capture_framerate", DATE_EXPIRES = "date_expires",
            GENERATION_ADDED = "generation_added", GENERATION_MODIFIED = "generation_modified", XMP = "xmp";
    }

    public static final class Files {
        public interface FileColumns extends MediaColumns {
            String MEDIA_TYPE = "media_type", MIME_TYPE = "mime_type", PARENT = "parent";
            int MEDIA_TYPE_NONE = 0, MEDIA_TYPE_IMAGE = 1, MEDIA_TYPE_AUDIO = 2, MEDIA_TYPE_VIDEO = 3, MEDIA_TYPE_PLAYLIST = 4, MEDIA_TYPE_SUBTITLE = 5, MEDIA_TYPE_DOCUMENT = 6;
        }
        public static Uri getContentUri(String volume) { return Uri.parse("content://media/" + volume + "/file"); }
        public static Uri getContentUri(String volume, long id) { return Uri.parse("content://media/" + volume + "/file/" + id); }
    }

    public static final class Images {
        public interface ImageColumns extends MediaColumns {
            String DESCRIPTION = "description", PICASA_ID = "picasa_id", IS_PRIVATE = "isprivate", LATITUDE = "latitude", LONGITUDE = "longitude",
                MINI_THUMB_MAGIC = "mini_thumb_magic", EXPOSURE_TIME = "exposure_time", F_NUMBER = "f_number", ISO = "iso", SCENE_CAPTURE_TYPE = "scene_capture_type";
        }
        public static final class Media implements ImageColumns {
            public static final Uri INTERNAL_CONTENT_URI = getContentUri(VOLUME_INTERNAL), EXTERNAL_CONTENT_URI = getContentUri(VOLUME_EXTERNAL);
            public static final String CONTENT_TYPE = "vnd.android.cursor.dir/image", DEFAULT_SORT_ORDER = "bucket_display_name";
            public static Uri getContentUri(String volume) { return Uri.parse("content://media/" + volume + "/images/media"); }
            public static Uri getContentUri(String volume, long id) { return Uri.parse("content://media/" + volume + "/images/media/" + id); }
            public static Cursor query(ContentResolver r, Uri uri, String[] projection) { return r.query(uri, projection, null, null, DEFAULT_SORT_ORDER); }
            public static Cursor query(ContentResolver r, Uri uri, String[] projection, String where, String orderBy) { return r.query(uri, projection, where, null, orderBy == null ? DEFAULT_SORT_ORDER : orderBy); }
            public static Cursor query(ContentResolver r, Uri uri, String[] projection, String selection, String[] args, String orderBy) { return r.query(uri, projection, selection, args, orderBy == null ? DEFAULT_SORT_ORDER : orderBy); }
            public static Bitmap getBitmap(ContentResolver r, Uri uri) throws IOException {
                InputStream in = r.openInputStream(uri);
                try { return BitmapFactory.decodeStream(in); } finally { in.close(); }
            }
            public static String insertImage(ContentResolver r, String path, String name, String description) throws FileNotFoundException {
                Bitmap b = BitmapFactory.decodeFile(path); if (b == null) throw new FileNotFoundException(path);
                return insertImage(r, b, name, description);
            }
            public static String insertImage(ContentResolver r, Bitmap b, String title, String description) {
                ContentValues v = new ContentValues();
                v.put(DISPLAY_NAME, (title == null ? "image_" + System.currentTimeMillis() : title) + ".jpg");
                v.put(MIME_TYPE, "image/jpeg"); v.put(DESCRIPTION, description);
                Uri u = r.insert(EXTERNAL_CONTENT_URI, v); if (u == null) return null;
                try { OutputStream o = r.openOutputStream(u); try { b.compress(Bitmap.CompressFormat.JPEG, 90, o); } finally { o.close(); } }
                catch (IOException e) { r.delete(u, null, null); return null; }
                return u.toString();
            }
        }
        public static class Thumbnails implements BaseColumns {
            public static final Uri INTERNAL_CONTENT_URI = getContentUri(VOLUME_INTERNAL), EXTERNAL_CONTENT_URI = getContentUri(VOLUME_EXTERNAL);
            public static final String DATA = "_data", IMAGE_ID = "image_id", KIND = "kind", WIDTH = "width", HEIGHT = "height", THUMB_DATA = "thumb_data", DEFAULT_SORT_ORDER = "image_id ASC";
            public static final int MINI_KIND = 1, FULL_SCREEN_KIND = 2, MICRO_KIND = 3;
            public static Uri getContentUri(String volume) { return Uri.parse("content://media/" + volume + "/images/thumbnails"); }
            public static Bitmap getThumbnail(ContentResolver r, long id, int kind, BitmapFactory.Options o) { return lab.droid.MediaProvider.thumbnail(id, kind == MICRO_KIND ? 96 : 512); }
            public static Bitmap getThumbnail(ContentResolver r, long id, long groupId, int kind, BitmapFactory.Options o) { return getThumbnail(r, id, kind, o); }
            public static void cancelThumbnailRequest(ContentResolver r, long id) {}
            public static void cancelThumbnailRequest(ContentResolver r, long id, long groupId) {}
            public static Cursor queryMiniThumbnails(ContentResolver r, Uri uri, int kind, String[] projection) { return r.query(uri, projection, null, null, DEFAULT_SORT_ORDER); }
            public static Cursor queryMiniThumbnail(ContentResolver r, long id, int kind, String[] projection) { return r.query(EXTERNAL_CONTENT_URI, projection, IMAGE_ID + " = " + id, null, null); }
        }
    }

    public static final class Video {
        public static final String DEFAULT_SORT_ORDER = "_display_name";
        public interface VideoColumns extends MediaColumns {
            String DESCRIPTION = "description", IS_PRIVATE = "isprivate", TAGS = "tags", CATEGORY = "category", LANGUAGE = "language",
                LATITUDE = "latitude", LONGITUDE = "longitude", MINI_THUMB_MAGIC = "mini_thumb_magic", BOOKMARK = "bookmark",
                COLOR_STANDARD = "color_standard", COLOR_TRANSFER = "color_transfer", COLOR_RANGE = "color_range";
        }
        public static final class Media implements VideoColumns {
            public static final Uri INTERNAL_CONTENT_URI = getContentUri(VOLUME_INTERNAL), EXTERNAL_CONTENT_URI = getContentUri(VOLUME_EXTERNAL);
            public static final String CONTENT_TYPE = "vnd.android.cursor.dir/video", DEFAULT_SORT_ORDER = "title";
            public static Uri getContentUri(String volume) { return Uri.parse("content://media/" + volume + "/video/media"); }
            public static Uri getContentUri(String volume, long id) { return Uri.parse("content://media/" + volume + "/video/media/" + id); }
        }
        public static class Thumbnails implements BaseColumns {
            public static final Uri INTERNAL_CONTENT_URI = getContentUri(VOLUME_INTERNAL), EXTERNAL_CONTENT_URI = getContentUri(VOLUME_EXTERNAL);
            public static final String DATA = "_data", VIDEO_ID = "video_id", KIND = "kind", WIDTH = "width", HEIGHT = "height", DEFAULT_SORT_ORDER = "video_id ASC";
            public static final int MINI_KIND = 1, FULL_SCREEN_KIND = 2, MICRO_KIND = 3;
            public static Uri getContentUri(String volume) { return Uri.parse("content://media/" + volume + "/video/thumbnails"); }
            public static Bitmap getThumbnail(ContentResolver r, long id, int kind, BitmapFactory.Options o) { return null; }
            public static Bitmap getThumbnail(ContentResolver r, long id, long groupId, int kind, BitmapFactory.Options o) { return null; }
            public static void cancelThumbnailRequest(ContentResolver r, long id) {}
            public static void cancelThumbnailRequest(ContentResolver r, long id, long groupId) {}
        }
        public static Cursor query(ContentResolver r, Uri uri, String[] projection) { return r.query(uri, projection, null, null, DEFAULT_SORT_ORDER); }
    }

    public static final class Audio {
        public interface AudioColumns extends MediaColumns {
            String TITLE_KEY = "title_key", BOOKMARK = "bookmark", ARTIST_ID = "artist_id", ARTIST_KEY = "artist_key", ALBUM_ID = "album_id",
                ALBUM_KEY = "album_key", TRACK = "track", YEAR = "year", IS_MUSIC = "is_music", IS_PODCAST = "is_podcast", IS_RINGTONE = "is_ringtone",
                IS_ALARM = "is_alarm", IS_NOTIFICATION = "is_notification", IS_AUDIOBOOK = "is_audiobook", IS_RECORDING = "is_recording",
                GENRE = "genre", GENRE_ID = "genre_id", GENRE_KEY = "genre_key", TITLE_RESOURCE_URI = "title_resource_uri";
        }
        public static String keyFor(String name) { return name == null ? null : name.trim().toLowerCase(Locale.ROOT); }
        public static final class Media implements AudioColumns {
            public static final Uri INTERNAL_CONTENT_URI = getContentUri(VOLUME_INTERNAL), EXTERNAL_CONTENT_URI = getContentUri(VOLUME_EXTERNAL);
            public static final String CONTENT_TYPE = "vnd.android.cursor.dir/audio", ENTRY_CONTENT_TYPE = "vnd.android.cursor.item/audio",
                DEFAULT_SORT_ORDER = "title_key", EXTRA_MAX_BYTES = "android.provider.MediaStore.extra.MAX_BYTES", RECORD_SOUND_ACTION = "android.provider.MediaStore.RECORD_SOUND";
            public static Uri getContentUri(String volume) { return Uri.parse("content://media/" + volume + "/audio/media"); }
            public static Uri getContentUri(String volume, long id) { return Uri.parse("content://media/" + volume + "/audio/media/" + id); }
            public static Uri getContentUriForPath(String path) { return EXTERNAL_CONTENT_URI; }
        }
        public interface AlbumColumns {
            String ALBUM_ID = "album_id", ALBUM = "album", ARTIST = "artist", ARTIST_ID = "artist_id", ARTIST_KEY = "artist_key", NUMBER_OF_SONGS = "numsongs",
                NUMBER_OF_SONGS_FOR_ARTIST = "numsongs_by_artist", FIRST_YEAR = "minyear", LAST_YEAR = "maxyear", ALBUM_KEY = "album_key", ALBUM_ART = "album_art";
        }
        public static final class Albums implements BaseColumns, AlbumColumns {
            public static final Uri INTERNAL_CONTENT_URI = getContentUri(VOLUME_INTERNAL), EXTERNAL_CONTENT_URI = getContentUri(VOLUME_EXTERNAL);
            public static final String CONTENT_TYPE = "vnd.android.cursor.dir/albums", ENTRY_CONTENT_TYPE = "vnd.android.cursor.item/album", DEFAULT_SORT_ORDER = "album_key";
            public static Uri getContentUri(String volume) { return Uri.parse("content://media/" + volume + "/audio/albums"); }
        }
        public interface ArtistColumns { String ARTIST = "artist", ARTIST_KEY = "artist_key", NUMBER_OF_ALBUMS = "number_of_albums", NUMBER_OF_TRACKS = "number_of_tracks"; }
        public static final class Artists implements BaseColumns, ArtistColumns {
            public static final Uri INTERNAL_CONTENT_URI = getContentUri(VOLUME_INTERNAL), EXTERNAL_CONTENT_URI = getContentUri(VOLUME_EXTERNAL);
            public static final String CONTENT_TYPE = "vnd.android.cursor.dir/artists", ENTRY_CONTENT_TYPE = "vnd.android.cursor.item/artist", DEFAULT_SORT_ORDER = "artist_key";
            public static Uri getContentUri(String volume) { return Uri.parse("content://media/" + volume + "/audio/artists"); }
            public static final class Albums implements AlbumColumns {
                public static Uri getContentUri(String volume, long artistId) { return Uri.parse("content://media/" + volume + "/audio/artists/" + artistId + "/albums"); }
            }
        }
        public interface GenresColumns { String NAME = "name"; }
        public static final class Genres implements BaseColumns, GenresColumns {
            public static final Uri INTERNAL_CONTENT_URI = getContentUri(VOLUME_INTERNAL), EXTERNAL_CONTENT_URI = getContentUri(VOLUME_EXTERNAL);
            public static final String CONTENT_TYPE = "vnd.android.cursor.dir/genre", ENTRY_CONTENT_TYPE = "vnd.android.cursor.item/genre", DEFAULT_SORT_ORDER = "name";
            public static Uri getContentUri(String volume) { return Uri.parse("content://media/" + volume + "/audio/genres"); }
            public static Uri getContentUriForAudioId(String volume, int audioId) { return Uri.parse("content://media/" + volume + "/audio/media/" + audioId + "/genres"); }
            public static final class Members implements AudioColumns {
                public static final String AUDIO_ID = "audio_id", GENRE_ID = "genre_id", DEFAULT_SORT_ORDER = "title_key", CONTENT_DIRECTORY = "members";
                public static Uri getContentUri(String volume, long genreId) { return Uri.parse("content://media/" + volume + "/audio/genres/" + genreId + "/members"); }
            }
        }
        public interface PlaylistsColumns { String NAME = "name", DATA = "_data", DATE_ADDED = "date_added", DATE_MODIFIED = "date_modified"; }
        public static final class Playlists implements BaseColumns, PlaylistsColumns {
            public static final Uri INTERNAL_CONTENT_URI = getContentUri(VOLUME_INTERNAL), EXTERNAL_CONTENT_URI = getContentUri(VOLUME_EXTERNAL);
            public static final String CONTENT_TYPE = "vnd.android.cursor.dir/playlist", ENTRY_CONTENT_TYPE = "vnd.android.cursor.item/playlist", DEFAULT_SORT_ORDER = "name";
            public static Uri getContentUri(String volume) { return Uri.parse("content://media/" + volume + "/audio/playlists"); }
            public static final class Members implements AudioColumns {
                public static final String _ID = "_id", AUDIO_ID = "audio_id", PLAYLIST_ID = "playlist_id", PLAY_ORDER = "play_order", DEFAULT_SORT_ORDER = "play_order", CONTENT_DIRECTORY = "members";
                public static Uri getContentUri(String volume, long playlistId) { return Uri.parse("content://media/" + volume + "/audio/playlists/" + playlistId + "/members"); }
                public static boolean moveItem(ContentResolver r, long playlistId, int from, int to) { return false; }
            }
        }
    }

    public interface DownloadColumns extends MediaColumns { String DOWNLOAD_URI = "download_uri", REFERER_URI = "referer_uri"; }
    public static final class Downloads implements DownloadColumns {
        public static final Uri INTERNAL_CONTENT_URI = getContentUri(VOLUME_INTERNAL), EXTERNAL_CONTENT_URI = getContentUri(VOLUME_EXTERNAL);
        public static final String CONTENT_TYPE = "vnd.android.cursor.dir/download", DOWNLOAD_URI = "download_uri";
        public static Uri getContentUri(String volume) { return Uri.parse("content://media/" + volume + "/downloads"); }
        public static Uri getContentUri(String volume, long id) { return Uri.parse("content://media/" + volume + "/downloads/" + id); }
    }
}
