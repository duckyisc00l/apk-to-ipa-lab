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
        public CharSequence coerceToStyledText(Context c) { return coerceToText(c); }
        public String coerceToHtmlText(Context c) { CharSequence t = coerceToText(c); return t == null ? null : android.text.TextUtils.htmlEncode(t.toString()); }
        public CharSequence coerceToText(Context c) { return mText != null ? mText : mUri != null ? mUri.toString() : ""; }
    }
    final CharSequence mLabel; final java.util.List<Item> mItems = new java.util.ArrayList<Item>(); final String[] mTypes;
    public ClipData(CharSequence label, String[] mimeTypes, Item item) { mLabel = label; mTypes = mimeTypes; if (item != null) mItems.add(item); }
    public ClipData(ClipDescription d, Item item) { this(d == null ? null : d.getLabel(), null, item); }
    public ClipData(ClipData other) { mLabel = other.mLabel; mTypes = other.mTypes; mItems.addAll(other.mItems); }
    public static ClipData newPlainText(CharSequence label, CharSequence text) { return new ClipData(label, new String[]{"text/plain"}, new Item(text)); }
    public static ClipData newHtmlText(CharSequence label, CharSequence text, String html) { return newPlainText(label, text); }
    public static ClipData newRawUri(CharSequence label, Uri uri) { return new ClipData(label, new String[]{"text/uri-list"}, new Item(uri)); }
    public static ClipData newUri(ContentResolver r, CharSequence label, Uri uri) { return newRawUri(label, uri); }
    public int getItemCount() { return mItems.size(); }
    public Item getItemAt(int i) { return mItems.get(i); }
    public ClipDescription getDescription() { return new ClipDescription(mLabel); }
    public void addItem(Item i) { mItems.add(i); }
    public void addItem(ContentResolver r, Item i) { mItems.add(i); }
}
