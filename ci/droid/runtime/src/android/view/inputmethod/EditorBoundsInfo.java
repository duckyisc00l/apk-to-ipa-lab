package android.view.inputmethod;

import android.graphics.RectF;

/** The editor's own bounds, and where handwriting is taken, as reported to the keyboard. */
public final class EditorBoundsInfo implements android.os.Parcelable {
    private final RectF mEditor, mHandwriting;
    private EditorBoundsInfo(RectF e, RectF h) { mEditor = e; mHandwriting = h; }
    public RectF getEditorBounds() { return mEditor == null ? null : new RectF(mEditor); }
    public RectF getHandwritingBounds() { return mHandwriting == null ? null : new RectF(mHandwriting); }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int flags) {}
    public static final class Builder {
        private RectF e, h;
        public Builder() {}
        public Builder setEditorBounds(RectF r) { e = r == null ? null : new RectF(r); return this; }
        public Builder setHandwritingBounds(RectF r) { h = r == null ? null : new RectF(r); return this; }
        public EditorBoundsInfo build() { return new EditorBoundsInfo(e, h); }
    }
}
