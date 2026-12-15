package android.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;

/** content handed to a view (a paste, a drop, a keyboard image) with where it came from */
public final class ContentInfo {
    public static final int SOURCE_APP = 0, SOURCE_CLIPBOARD = 1, SOURCE_INPUT_METHOD = 2, SOURCE_DRAG_AND_DROP = 3, SOURCE_AUTOFILL = 4, SOURCE_PROCESS_TEXT = 5;
    public static final int FLAG_CONVERT_TO_PLAIN_TEXT = 1;
    final ClipData mClip; final int mSource, mFlags; final Uri mLink; final Bundle mExtras;
    ContentInfo(Builder b) { mClip = b.mClip; mSource = b.mSource; mFlags = b.mFlags; mLink = b.mLink; mExtras = b.mExtras; }
    public ClipData getClip() { return mClip; }
    public int getSource() { return mSource; }
    public int getFlags() { return mFlags; }
    public Uri getLinkUri() { return mLink; }
    public Bundle getExtras() { return mExtras; }
    @Override public String toString() { return "ContentInfo{clip=" + mClip + ", source=" + mSource + ", flags=" + mFlags + "}"; }
    public static final class Builder {
        ClipData mClip; int mSource, mFlags; Uri mLink; Bundle mExtras;
        public Builder(ContentInfo o) { mClip = o.mClip; mSource = o.mSource; mFlags = o.mFlags; mLink = o.mLink; mExtras = o.mExtras; }
        public Builder(ClipData clip, int source) { mClip = clip; mSource = source; }
        public Builder setClip(ClipData c) { mClip = c; return this; }
        public Builder setSource(int s) { mSource = s; return this; }
        public Builder setFlags(int f) { mFlags = f; return this; }
        public Builder setLinkUri(Uri u) { mLink = u; return this; }
        public Builder setExtras(Bundle e) { mExtras = e; return this; }
        public ContentInfo build() { return new ContentInfo(this); }
    }
}
