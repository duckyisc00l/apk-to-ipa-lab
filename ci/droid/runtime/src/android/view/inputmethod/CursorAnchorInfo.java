package android.view.inputmethod;

import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/** Where the text cursor and the characters around it sit on screen, which an editor reports to the keyboard. */
public final class CursorAnchorInfo implements android.os.Parcelable {
    public static final int FLAG_HAS_VISIBLE_REGION = 1, FLAG_HAS_INVISIBLE_REGION = 2, FLAG_IS_RTL = 4;
    private final int mSelStart, mSelEnd, mComposingStart, mMarkerFlags;
    private final CharSequence mComposing;
    private final float mMarkerH, mMarkerTop, mMarkerBaseline, mMarkerBottom;
    private final Matrix mMatrix;
    private final android.util.SparseArray<float[]> mChars;
    private final EditorBoundsInfo mEditorBounds;
    private final List<RectF> mLines;
    private CursorAnchorInfo(Builder b) {
        mSelStart = b.selStart; mSelEnd = b.selEnd; mComposingStart = b.composingStart; mComposing = b.composing;
        mMarkerH = b.mh; mMarkerTop = b.mt; mMarkerBaseline = b.mb; mMarkerBottom = b.mbo; mMarkerFlags = b.mflags;
        mMatrix = new Matrix(b.matrix); mChars = b.chars.clone(); mEditorBounds = b.editor; mLines = new ArrayList<RectF>(b.lines);
    }
    public int getSelectionStart() { return mSelStart; }
    public int getSelectionEnd() { return mSelEnd; }
    public int getComposingTextStart() { return mComposingStart; }
    public CharSequence getComposingText() { return mComposing; }
    public float getInsertionMarkerHorizontal() { return mMarkerH; }
    public float getInsertionMarkerTop() { return mMarkerTop; }
    public float getInsertionMarkerBaseline() { return mMarkerBaseline; }
    public float getInsertionMarkerBottom() { return mMarkerBottom; }
    public int getInsertionMarkerFlags() { return mMarkerFlags; }
    public Matrix getMatrix() { return new Matrix(mMatrix); }
    public RectF getCharacterBounds(int index) { float[] f = mChars.get(index); return f == null ? null : new RectF(f[0], f[1], f[2], f[3]); }
    public int getCharacterBoundsFlags(int index) { float[] f = mChars.get(index); return f == null ? 0 : (int) f[4]; }
    public EditorBoundsInfo getEditorBoundsInfo() { return mEditorBounds; }
    public List<RectF> getVisibleLineBounds() { return new ArrayList<RectF>(mLines); }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int flags) {}

    public static final class Builder {
        int selStart = -1, selEnd = -1, composingStart = -1, mflags;
        CharSequence composing;
        float mh = Float.NaN, mt = Float.NaN, mb = Float.NaN, mbo = Float.NaN;
        final Matrix matrix = new Matrix();
        android.util.SparseArray<float[]> chars = new android.util.SparseArray<float[]>();
        EditorBoundsInfo editor;
        final List<RectF> lines = new ArrayList<RectF>();
        public Builder() {}
        public Builder setSelectionRange(int start, int end) { selStart = start; selEnd = end; return this; }
        public Builder setComposingText(int start, CharSequence text) { composingStart = start; composing = text; return this; }
        public Builder setInsertionMarkerLocation(float h, float top, float baseline, float bottom, int flags) { mh = h; mt = top; mb = baseline; mbo = bottom; mflags = flags; return this; }
        public Builder addCharacterBounds(int index, float l, float t, float r, float b, int flags) { chars.put(index, new float[] { l, t, r, b, flags }); return this; }
        public Builder setMatrix(Matrix m) { matrix.set(m == null ? new Matrix() : m); return this; }
        public Builder setEditorBoundsInfo(EditorBoundsInfo info) { editor = info; return this; }
        public Builder addVisibleLineBounds(float l, float t, float r, float b) { lines.add(new RectF(l, t, r, b)); return this; }
        public Builder clearVisibleLineBounds() { lines.clear(); return this; }
        public Builder setTextAppearanceInfo(Object info) { return this; }
        public CursorAnchorInfo build() { return new CursorAnchorInfo(this); }
        public void reset() { selStart = selEnd = composingStart = -1; composing = null; mh = mt = mb = mbo = Float.NaN; mflags = 0; matrix.reset(); chars = new android.util.SparseArray<float[]>(); editor = null; lines.clear(); }
    }
}
