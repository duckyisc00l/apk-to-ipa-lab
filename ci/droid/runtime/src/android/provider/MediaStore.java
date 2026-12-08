package android.provider;

import android.net.Uri;

/**
 * MediaStore's contract: the content URIs and column names apps build their queries from. On Android these are filled
 * in by the framework; left to the auto-stubs they were null, and apps that read e.g. Images.Media.EXTERNAL_CONTENT_URI
 * in a static initialiser failed to start. The media provider itself (queries over the photo library) is not here.
 */
public final class MediaStore {
    public static final String AUTHORITY = "media";
    public static final Uri AUTHORITY_URI = Uri.parse("content://media");
    public static final String VOLUME_INTERNAL = "internal", VOLUME_EXTERNAL = "external", VOLUME_EXTERNAL_PRIMARY = "external_primary";
    public static final String ACTION_IMAGE_CAPTURE = "android.media.action.IMAGE_CAPTURE", ACTION_VIDEO_CAPTURE = "android.media.action.VIDEO_CAPTURE";
    public static final String ACTION_PICK_IMAGES = "android.provider.action.PICK_IMAGES", EXTRA_OUTPUT = "output", EXTRA_PICK_IMAGES_MAX = "android.provider.extra.PICK_IMAGES_MAX";
    public static final String INTENT_ACTION_MEDIA_SEARCH = "android.intent.action.MEDIA_SEARCH", EXTRA_MEDIA_TITLE = "android.intent.extra.title";
    public static final String UNKNOWN_STRING = "<unknown>";
    public static String getVersion(android.content.Context c) { return "1"; }
    public static String getVersion(android.content.Context c, String volume) { return "1"; }
    public static long getGeneration(android.content.Context c, String volume) { return 0; }
    public static java.util.Set<String> getExternalVolumeNames(android.content.Context c) { return java.util.Collections.singleton(VOLUME_EXTERNAL_PRIMARY); }
    public static int getPickImagesMaxLimit() { return 100; }
    public static Uri getMediaUri(android.content.Context c, Uri documentUri) { return documentUri; }
    public static Uri setRequireOriginal(Uri uri) { return uri; }
    public static Uri setIncludePending(Uri uri) { return uri; }
    public static boolean isCurrentSystemGallery(android.content.ContentResolver r, int uid, String pkg) { return false; }

    static Uri uri(String volume, String path) { return Uri.parse("content://media/" + volume + "/" + path); }

    public interface MediaColumns {
        String _ID = "_id", _COUNT = "_count", DATA = "_data", SIZE = "_size", DISPLAY_NAME = "_display_name", TITLE = "title", DATE_ADDED = "date_added",
            DATE_MODIFIED = "date_modified", DATE_TAKEN = "datetaken", MIME_TYPE = "mime_type", WIDTH = "width", HEIGHT = "height", ORIENTATION = "orientation",
            DURATION = "duration", RELATIVE_PATH = "relative_path", BUCKET_ID = "bucket_id", BUCKET_DISPLAY_NAME = "bucket_display_name", IS_PENDING = "is_pending",
            IS_FAVORITE = "is_favorite", IS_TRASHED = "is_trashed", VOLUME_NAME = "volume_name", OWNER_PACKAGE_NAME = "owner_package_name", DOCUMENT_ID = "document_id",
            ARTIST = "artist", ALBUM = "album";
    }
    public static final class Files {
        public static Uri getContentUri(String volume) { return uri(volume, "file"); }
        public static Uri getContentUri(String volume, long id) { return Uri.parse(getContentUri(volume) + "/" + id); }
        public interface FileColumns extends MediaColumns {
            String MEDIA_TYPE = "media_type", PARENT = "parent", MIME_TYPE = "mime_type";
            int MEDIA_TYPE_NONE = 0, MEDIA_TYPE_IMAGE = 1, MEDIA_TYPE_AUDIO = 2, MEDIA_TYPE_VIDEO = 3, MEDIA_TYPE_PLAYLIST = 4, MEDIA_TYPE_SUBTITLE = 5, MEDIA_TYPE_DOCUMENT = 6;
        }
    }
    public static final class Downloads implements MediaColumns {
        public static final Uri EXTERNAL_CONTENT_URI = uri(VOLUME_EXTERNAL, "downloads"), INTERNAL_CONTENT_URI = uri(VOLUME_INTERNAL, "downloads");
        public static final String CONTENT_TYPE = "vnd.android.cursor.dir/download", DOWNLOAD_URI = "download_uri";
        public static Uri getContentUri(String volume) { return uri(volume, "downloads"); }
        public static Uri getContentUri(String volume, long id) { return Uri.parse(getContentUri(volume) + "/" + id); }
    }
    public static final class Images {
        public interface ImageColumns extends MediaColumns { String DESCRIPTION = "description", PICASA_ID = "picasa_id", IS_PRIVATE = "isprivate", LATITUDE = "latitude", LONGITUDE = "longitude", MINI_THUMB_MAGIC = "mini_thumb_magic", EXPOSURE_TIME = "exposure_time", F_NUMBER = "f_number", ISO = "iso"; }
        public static final class Media implements ImageColumns {
            public static final Uri EXTERNAL_CONTENT_URI = uri(VOLUME_EXTERNAL, "images/media"), INTERNAL_CONTENT_URI = uri(VOLUME_INTERNAL, "images/media");
            public static final String CONTENT_TYPE = "vnd.android.cursor.dir/image", DEFAULT_SORT_ORDER = "bucket_display_name";
            public static Uri getContentUri(String volume) { return uri(volume, "images/media"); }
            public static Uri getContentUri(String volume, long id) { return Uri.parse(getContentUri(volume) + "/" + id); }
            public static android.graphics.Bitmap getBitmap(android.content.ContentResolver cr, Uri url) throws java.io.IOException {
                java.io.InputStream in = cr.openInputStream(url);
                try { return android.graphics.BitmapFactory.decodeStream(in); } finally { if (in != null) in.close(); }
            }
            public static String insertImage(android.content.ContentResolver cr, String path, String name, String description) { return null; }
            public static String insertImage(android.content.ContentResolver cr, android.graphics.Bitmap source, String title, String description) { return null; }
        }
        public static class Thumbnails {
            public static final Uri EXTERNAL_CONTENT_URI = uri(VOLUME_EXTERNAL, "images/thumbnails"), INTERNAL_CONTENT_URI = uri(VOLUME_INTERNAL, "images/thumbnails");
            public static final int MINI_KIND = 1, FULL_SCREEN_KIND = 2, MICRO_KIND = 3;
            public static final String _ID = "_id", DATA = "_data", IMAGE_ID = "image_id", KIND = "kind", WIDTH = "width", HEIGHT = "height";
            public static Uri getContentUri(String volume) { return uri(volume, "images/thumbnails"); }
            public static android.graphics.Bitmap getThumbnail(android.content.ContentResolver cr, long id, int kind, android.graphics.BitmapFactory.Options o) { return null; }
        }
    }
    public static final class Video {
        public interface VideoColumns extends MediaColumns { String DESCRIPTION = "description", RESOLUTION = "resolution", LATITUDE = "latitude", LONGITUDE = "longitude", CATEGORY = "category", TAGS = "tags", LANGUAGE = "language", BOOKMARK = "bookmark"; }
        public static final class Media implements VideoColumns {
            public static final Uri EXTERNAL_CONTENT_URI = uri(VOLUME_EXTERNAL, "video/media"), INTERNAL_CONTENT_URI = uri(VOLUME_INTERNAL, "video/media");
            public static final String CONTENT_TYPE = "vnd.android.cursor.dir/video", DEFAULT_SORT_ORDER = "title";
            public static Uri getContentUri(String volume) { return uri(volume, "video/media"); }
            public static Uri getContentUri(String volume, long id) { return Uri.parse(getContentUri(volume) + "/" + id); }
        }
        public static class Thumbnails {
            public static final Uri EXTERNAL_CONTENT_URI = uri(VOLUME_EXTERNAL, "video/thumbnails"), INTERNAL_CONTENT_URI = uri(VOLUME_INTERNAL, "video/thumbnails");
            public static final int MINI_KIND = 1, FULL_SCREEN_KIND = 2, MICRO_KIND = 3;
            public static Uri getContentUri(String volume) { return uri(volume, "video/thumbnails"); }
            public static android.graphics.Bitmap getThumbnail(android.content.ContentResolver cr, long id, int kind, android.graphics.BitmapFactory.Options o) { return null; }
        }
    }
    public static final class Audio {
        public interface AudioColumns extends MediaColumns { String ARTIST_ID = "artist_id", ALBUM_ID = "album_id", TRACK = "track", YEAR = "year", IS_MUSIC = "is_music", IS_PODCAST = "is_podcast", IS_RINGTONE = "is_ringtone", IS_ALARM = "is_alarm", IS_NOTIFICATION = "is_notification", COMPOSER = "composer", GENRE = "genre", ALBUM_ARTIST = "album_artist"; }
        public static final class Media implements AudioColumns {
            public static final Uri EXTERNAL_CONTENT_URI = uri(VOLUME_EXTERNAL, "audio/media"), INTERNAL_CONTENT_URI = uri(VOLUME_INTERNAL, "audio/media");
            public static final String CONTENT_TYPE = "vnd.android.cursor.dir/audio", DEFAULT_SORT_ORDER = "title_key", RECORD_SOUND_ACTION = "android.provider.MediaStore.RECORD_SOUND", EXTRA_MAX_BYTES = "android.provider.MediaStore.extra.MAX_BYTES";
            public static Uri getContentUri(String volume) { return uri(volume, "audio/media"); }
            public static Uri getContentUri(String volume, long id) { return Uri.parse(getContentUri(volume) + "/" + id); }
            public static Uri getContentUriForPath(String path) { return EXTERNAL_CONTENT_URI; }
        }
        public static final class Albums {
            public static final Uri EXTERNAL_CONTENT_URI = uri(VOLUME_EXTERNAL, "audio/albums"), INTERNAL_CONTENT_URI = uri(VOLUME_INTERNAL, "audio/albums");
            public static Uri getContentUri(String volume) { return uri(volume, "audio/albums"); }
        }
        public static final class Artists {
            public static final Uri EXTERNAL_CONTENT_URI = uri(VOLUME_EXTERNAL, "audio/artists"), INTERNAL_CONTENT_URI = uri(VOLUME_INTERNAL, "audio/artists");
            public static Uri getContentUri(String volume) { return uri(volume, "audio/artists"); }
        }
        public static final class Genres {
            public static final Uri EXTERNAL_CONTENT_URI = uri(VOLUME_EXTERNAL, "audio/genres"), INTERNAL_CONTENT_URI = uri(VOLUME_INTERNAL, "audio/genres");
            public static Uri getContentUri(String volume) { return uri(volume, "audio/genres"); }
        }
        public static final class Playlists {
            public static final Uri EXTERNAL_CONTENT_URI = uri(VOLUME_EXTERNAL, "audio/playlists"), INTERNAL_CONTENT_URI = uri(VOLUME_INTERNAL, "audio/playlists");
            public static Uri getContentUri(String volume) { return uri(volume, "audio/playlists"); }
        }
    }
}
