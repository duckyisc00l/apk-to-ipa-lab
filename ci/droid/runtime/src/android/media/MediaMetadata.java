package android.media;

import android.graphics.Bitmap;
import java.util.*;

public final class MediaMetadata implements android.os.Parcelable {
    public static final String METADATA_KEY_TITLE = "android.media.metadata.TITLE", METADATA_KEY_ARTIST = "android.media.metadata.ARTIST",
        METADATA_KEY_DURATION = "android.media.metadata.DURATION", METADATA_KEY_ALBUM = "android.media.metadata.ALBUM", METADATA_KEY_AUTHOR = "android.media.metadata.AUTHOR",
        METADATA_KEY_WRITER = "android.media.metadata.WRITER", METADATA_KEY_COMPOSER = "android.media.metadata.COMPOSER", METADATA_KEY_COMPILATION = "android.media.metadata.COMPILATION",
        METADATA_KEY_DATE = "android.media.metadata.DATE", METADATA_KEY_YEAR = "android.media.metadata.YEAR", METADATA_KEY_GENRE = "android.media.metadata.GENRE",
        METADATA_KEY_TRACK_NUMBER = "android.media.metadata.TRACK_NUMBER", METADATA_KEY_NUM_TRACKS = "android.media.metadata.NUM_TRACKS", METADATA_KEY_DISC_NUMBER = "android.media.metadata.DISC_NUMBER",
        METADATA_KEY_ALBUM_ARTIST = "android.media.metadata.ALBUM_ARTIST", METADATA_KEY_ART = "android.media.metadata.ART", METADATA_KEY_ART_URI = "android.media.metadata.ART_URI",
        METADATA_KEY_ALBUM_ART = "android.media.metadata.ALBUM_ART", METADATA_KEY_ALBUM_ART_URI = "android.media.metadata.ALBUM_ART_URI", METADATA_KEY_USER_RATING = "android.media.metadata.USER_RATING",
        METADATA_KEY_RATING = "android.media.metadata.RATING", METADATA_KEY_DISPLAY_TITLE = "android.media.metadata.DISPLAY_TITLE", METADATA_KEY_DISPLAY_SUBTITLE = "android.media.metadata.DISPLAY_SUBTITLE",
        METADATA_KEY_DISPLAY_DESCRIPTION = "android.media.metadata.DISPLAY_DESCRIPTION", METADATA_KEY_DISPLAY_ICON = "android.media.metadata.DISPLAY_ICON",
        METADATA_KEY_DISPLAY_ICON_URI = "android.media.metadata.DISPLAY_ICON_URI", METADATA_KEY_MEDIA_ID = "android.media.metadata.MEDIA_ID",
        METADATA_KEY_MEDIA_URI = "android.media.metadata.MEDIA_URI", METADATA_KEY_BT_FOLDER_TYPE = "android.media.metadata.BT_FOLDER_TYPE";
    final Map<String, Object> m;
    MediaMetadata(Map<String, Object> m) { this.m = m; }
    public boolean containsKey(String k) { return m.containsKey(k); }
    public CharSequence getText(String k) { Object v = m.get(k); return v instanceof CharSequence ? (CharSequence) v : null; }
    public String getString(String k) { CharSequence t = getText(k); return t == null ? null : t.toString(); }
    public long getLong(String k) { Object v = m.get(k); return v instanceof Number ? ((Number) v).longValue() : 0; }
    public Rating getRating(String k) { Object v = m.get(k); return v instanceof Rating ? (Rating) v : null; }
    public Bitmap getBitmap(String k) { Object v = m.get(k); return v instanceof Bitmap ? (Bitmap) v : null; }
    public int getBitmapDimensionLimit() { return Integer.MAX_VALUE; }
    public int size() { return m.size(); }
    public Set<String> keySet() { return Collections.unmodifiableSet(m.keySet()); }
    public MediaDescription getDescription() {
        CharSequence t = getText(METADATA_KEY_DISPLAY_TITLE), s = getText(METADATA_KEY_DISPLAY_SUBTITLE), d = getText(METADATA_KEY_DISPLAY_DESCRIPTION);
        if (t == null) { t = getText(METADATA_KEY_TITLE); s = getText(METADATA_KEY_ARTIST); d = getText(METADATA_KEY_ALBUM); }
        Bitmap i = getBitmap(METADATA_KEY_DISPLAY_ICON); if (i == null) i = getBitmap(METADATA_KEY_ART); if (i == null) i = getBitmap(METADATA_KEY_ALBUM_ART);
        String iu = getString(METADATA_KEY_DISPLAY_ICON_URI), mu = getString(METADATA_KEY_MEDIA_URI);
        return new MediaDescription(getString(METADATA_KEY_MEDIA_ID), t, s, d, i, iu == null ? null : android.net.Uri.parse(iu), null, mu == null ? null : android.net.Uri.parse(mu));
    }
    public int describeContents() { return 0; }
    /** parcelled as Android does, as one Bundle of its keys: androidx's MediaMetadataCompat turns itself into this class
     *  (and back) by writing its own Bundle to a Parcel and reading it with the other's CREATOR */
    public void writeToParcel(android.os.Parcel d, int f) { android.os.Bundle b = new android.os.Bundle(); for (Map.Entry<String, Object> e : m.entrySet()) b.lab$putAny(e.getKey(), e.getValue()); d.writeBundle(b); }
    @Override public boolean equals(Object o) { return o instanceof MediaMetadata && ((MediaMetadata) o).m.equals(m); }
    @Override public int hashCode() { return m.hashCode(); }
    public static final Creator<MediaMetadata> CREATOR = new Creator<MediaMetadata>() { public MediaMetadata createFromParcel(android.os.Parcel p) { android.os.Bundle b = p.readBundle(); Map<String, Object> m = new LinkedHashMap<String, Object>(); if (b != null) for (String k : b.keySet()) m.put(k, b.get(k)); return new MediaMetadata(m); } public MediaMetadata[] newArray(int n) { return new MediaMetadata[n]; } };
    public static final class Builder {
        private final Map<String, Object> m = new LinkedHashMap<String, Object>();
        public Builder() {}
        public Builder(MediaMetadata o) { m.putAll(o.m); }
        public Builder putText(String k, CharSequence v) { m.put(k, v); return this; }
        public Builder putString(String k, String v) { m.put(k, v); return this; }
        public Builder putLong(String k, long v) { m.put(k, v); return this; }
        public Builder putRating(String k, Rating v) { m.put(k, v); return this; }
        public Builder putBitmap(String k, Bitmap v) { m.put(k, v); return this; }
        public MediaMetadata build() { return new MediaMetadata(new LinkedHashMap<String, Object>(m)); }
    }
}
