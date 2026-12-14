package android.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.*;
import lab.droid.Bg;

/** A shape: rectangle (with rounded corners) or oval, solid colour, stroke. Gradients show their middle colour. */
public class GradientDrawable extends Drawable {
    public static final int RECTANGLE = 0, OVAL = 1, LINE = 2, RING = 3, LINEAR_GRADIENT = 0, RADIAL_GRADIENT = 1, SWEEP_GRADIENT = 2;
    public enum Orientation { TOP_BOTTOM, TR_BL, RIGHT_LEFT, BR_TL, BOTTOM_TOP, BL_TR, LEFT_RIGHT, TL_BR }
    private int mShape = RECTANGLE, mColor, mStrokeColor, mWidth = -1, mHeight = -1;
    private ColorStateList mColorList;
    private float mRadius, mStrokeWidth;
    private float[] mRadii;
    private int[] mColors;
    private Orientation mOrientation = Orientation.TOP_BOTTOM;
    public GradientDrawable() {}
    public GradientDrawable(Orientation o, int[] colors) { mOrientation = o; setColors(colors); }
    public void setShape(int s) { mShape = s; invalidateSelf(); }
    public int getShape() { return mShape; }
    public void setColor(int c) { mColor = c; mColorList = null; mColors = null; invalidateSelf(); }
    public void setColor(ColorStateList c) { mColorList = c; mColor = c == null ? 0 : c.getColorForState(getState(), c.getDefaultColor()); invalidateSelf(); }
    public ColorStateList getColor() { return mColorList != null ? mColorList : ColorStateList.valueOf(mColor); }
    public void setColors(int[] colors) { mColors = colors; if (colors != null && colors.length > 0) mColor = LinearGradientMid.mid(colors); invalidateSelf(); }
    public void setColors(int[] colors, float[] offsets) { setColors(colors); }
    public int[] getColors() { return mColors; }
    public void setOrientation(Orientation o) { mOrientation = o; }
    public Orientation getOrientation() { return mOrientation; }
    public void setGradientType(int t) {}
    public int getGradientType() { return LINEAR_GRADIENT; }
    public void setGradientRadius(float r) {}
    public void setGradientCenter(float x, float y) {}
    public void setUseLevel(boolean u) {}
    public void setCornerRadius(float r) { mRadius = r; mRadii = null; invalidateSelf(); }
    public float getCornerRadius() { return mRadius; }
    public void setCornerRadii(float[] r) { mRadii = r; if (r != null && r.length > 0) { float m = 0; for (float x : r) m = Math.max(m, x); mRadius = m; } invalidateSelf(); }
    public float[] getCornerRadii() { return mRadii; }
    public void setStroke(int width, int color) { mStrokeWidth = width; mStrokeColor = color; invalidateSelf(); }
    public void setStroke(int width, ColorStateList c) { setStroke(width, c == null ? 0 : c.getDefaultColor()); }
    public void setStroke(int width, int color, float dashW, float dashGap) { setStroke(width, color); }
    public void setStroke(int width, ColorStateList c, float dashW, float dashGap) { setStroke(width, c); }
    public void setSize(int w, int h) { mWidth = w; mHeight = h; }
    public void setDither(boolean d) {}
    public void setInnerRadius(int r) {}
    public void setThickness(int t) {}
    public int getIntrinsicWidth() { return mWidth; }
    public int getIntrinsicHeight() { return mHeight; }
    @Override protected boolean onStateChange(int[] s) { if (mColorList != null) { int c = mColorList.getColorForState(s, mColor); if (c != mColor) { mColor = c; return true; } } return false; }
    @Override public boolean isStateful() { return mColorList != null && mColorList.isStateful(); }
    private final Paint mPaint = new Paint(Paint.ANTI_ALIAS_FLAG); private final RectF mRectF = new RectF();   // reused every frame
    public void draw(Canvas c) {
        Rect b = getBounds(); Paint p = mPaint; RectF r = mRectF;
        int col = lab$tint != 0 ? lab$tint : mColor;
        if ((col >>> 24) != 0) { p.setStyle(Paint.Style.FILL); p.setColor(col); r.set(b); if (mShape == OVAL) c.drawOval(r, p); else c.drawRoundRect(r, mRadius, mRadius, p); }
        if (mStrokeWidth > 0) { p.setStyle(Paint.Style.STROKE); p.setStrokeWidth(mStrokeWidth); p.setColor(mStrokeColor); r.set(b); r.inset(mStrokeWidth / 2, mStrokeWidth / 2); if (mShape == OVAL) c.drawOval(r, p); else if (mShape == LINE) c.drawLine(b.left, b.centerY(), b.right, b.centerY(), p); else c.drawRoundRect(r, mRadius, mRadius, p); }
    }
    public void setAlpha(int a) { mColor = (mColor & 0xFFFFFF) | ((((mColor >>> 24) * a) / 255) << 24); lab$alpha(a); }
    public void setColorFilter(ColorFilter cf) {}
    public int getOpacity() { return PixelFormat.TRANSLUCENT; }
    @Override public Bg lab$bg() {
        Bg g = new Bg(lab$tint != 0 ? lab$tint : mColor);
        if (mShape == LINE) { g.color = mStrokeColor; return g; }
        g.radius = mRadius; g.strokeWidth = mStrokeWidth; g.strokeColor = mStrokeColor; g.oval = mShape == OVAL;
        return g;
    }
    static final class LinearGradientMid { static int mid(int[] c) { return c.length % 2 == 1 ? c[c.length / 2] : c[c.length / 2 - 1]; } }
}
