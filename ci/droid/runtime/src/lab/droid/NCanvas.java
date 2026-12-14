package lab.droid;

/** Drawing calls for android.graphics.Canvas, valid during one onDraw. Coordinates in pixels. */
public interface NCanvas {
    void save();
    void restore();
    void translate(float dx, float dy);
    void scale(float sx, float sy);
    void rotate(float degrees);
    /** multiply the current transform by [a c tx; b d ty] */
    void concat(float a, float b, float c, float d, float tx, float ty);
    /** draw with this opacity until restore() (saveLayerAlpha) */
    void setAlpha(float a);
    void clipRect(float l, float t, float r, float b);
    /** style: 0 fill, 1 stroke, 2 fill and stroke */
    void rect(float l, float t, float r, float b, float radius, int argb, int style, float strokeWidth);
    void oval(float l, float t, float r, float b, int argb, int style, float strokeWidth);
    void line(float x1, float y1, float x2, float y2, int argb, float width, boolean round);
    void path(float[] xy, int n, boolean close, int argb, int style, float strokeWidth);
    void arc(float l, float t, float r, float b, float start, float sweep, boolean center, int argb, int style, float strokeWidth);
    /** x, y is the baseline start, like Android; align 0 left, 1 center, 2 right */
    void text(String s, float x, float y, float sizePx, boolean bold, int argb, int align);
    float textWidth(String s, float sizePx, boolean bold);
    void image(String path, float l, float t, float r, float b, int alpha);
    /** the image's shape filled with one colour (Android's tint / SRC_IN colour filter); backends may cache the result */
    void tinted(String path, float l, float t, float r, float b, int argb);
    void fill(int argb);
}
