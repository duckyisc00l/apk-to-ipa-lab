package android.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;

public class MediaDescription implements android.os.Parcelable {
    public static final long BT_FOLDER_TYPE_MIXED = 0, BT_FOLDER_TYPE_TITLES = 1, BT_FOLDER_TYPE_ALBUMS = 2, BT_FOLDER_TYPE_ARTISTS = 3, BT_FOLDER_TYPE_GENRES = 4, BT_FOLDER_TYPE_PLAYLISTS = 5, BT_FOLDER_TYPE_YEARS = 6;
    public static final String EXTRA_BT_FOLDER_TYPE = "android.media.extra.BT_FOLDER_TYPE";
    final String id; final CharSequence title, subtitle, description; final Bitmap icon; final Uri iconUri, mediaUri; final Bundle extras;
    MediaDescription(String id, CharSequence t, CharSequence s, CharSequence d, Bitmap i, Uri iu, Bundle e, Uri mu) { this.id = id; title = t; subtitle = s; description = d; icon = i; iconUri = iu; extras = e; mediaUri = mu; }
    public String getMediaId() { return id; }
    public CharSequence getTitle() { return title; }
    public CharSequence getSubtitle() { return subtitle; }
    public CharSequence getDescription() { return description; }
    public Bitmap getIconBitmap() { return icon; }
    public Uri getIconUri() { return iconUri; }
    public Bundle getExtras() { return extras; }
    public Uri getMediaUri() { return mediaUri; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel d, int f) { d.writeValue(this); }
    @Override public String toString() { return title + ", " + subtitle + ", " + description; }
    public static final Creator<MediaDescription> CREATOR = new Creator<MediaDescription>() { public MediaDescription createFromParcel(android.os.Parcel p) { return (MediaDescription) p.readValue(null); } public MediaDescription[] newArray(int n) { return new MediaDescription[n]; } };
    public static class Builder {
        private String id; private CharSequence t, s, d; private Bitmap i; private Uri iu, mu; private Bundle e;
        public Builder setMediaId(String v) { id = v; return this; }
        public Builder setTitle(CharSequence v) { t = v; return this; }
        public Builder setSubtitle(CharSequence v) { s = v; return this; }
        public Builder setDescription(CharSequence v) { d = v; return this; }
        public Builder setIconBitmap(Bitmap v) { i = v; return this; }
        public Builder setIconUri(Uri v) { iu = v; return this; }
        public Builder setExtras(Bundle v) { e = v; return this; }
        public Builder setMediaUri(Uri v) { mu = v; return this; }
        public MediaDescription build() { return new MediaDescription(id, t, s, d, i, iu, e, mu); }
    }
}
