package android.content;

import android.net.Uri;

public class ClipData {
    public static class Item {
        final CharSequence mText; final Uri mUri;
        public Item(CharSequence text) { mText = text; mUri = null; }
        public Item(Uri uri) { mText = null; mUri = uri; }
        public Item(CharSequence text, Intent i, Uri uri) { mText = text; mUri = uri; }
        public CharSequence getText() { return mText; }
        public Uri getUri() { return mUri; }
        public Intent getIntent() { return null; }
        public CharSequence coerceToText(Context c) { return mText != null ? mText : mUri != null ? mUri.toString() : ""; }
    }
    final CharSequence mLabel; final Item mItem;
    public ClipData(CharSequence label, String[] mimeTypes, Item item) { mLabel = label; mItem = item; }
    public static ClipData newPlainText(CharSequence label, CharSequence text) { return new ClipData(label, new String[]{"text/plain"}, new Item(text)); }
    public static ClipData newHtmlText(CharSequence label, CharSequence text, String html) { return newPlainText(label, text); }
    public static ClipData newRawUri(CharSequence label, Uri uri) { return new ClipData(label, new String[]{"text/uri-list"}, new Item(uri)); }
    public static ClipData newUri(ContentResolver r, CharSequence label, Uri uri) { return newRawUri(label, uri); }
    public int getItemCount() { return mItem == null ? 0 : 1; }
    public Item getItemAt(int i) { return mItem; }
    public ClipDescription getDescription() { return new ClipDescription(mLabel); }
    public void addItem(Item i) {}
}
