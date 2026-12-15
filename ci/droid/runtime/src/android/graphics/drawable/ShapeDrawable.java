package android.graphics.drawable;

import android.graphics.*;
import android.graphics.drawable.shapes.*;
import lab.droid.Bg;

public class ShapeDrawable extends Drawable {
    private Shape mShape;
    private final Paint mPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private int mW = -1, mH = -1;
    private ShaderFactory mShaderFactory;
    /** makes the paint's shader for the drawable's size (a gradient that spans the bounds) */
    public static abstract class ShaderFactory { public abstract Shader resize(int width, int height); }
    public void setShaderFactory(ShaderFactory f) { mShaderFactory = f; invalidateSelf(); }
    public ShaderFactory getShaderFactory() { return mShaderFactory; }
    public ShapeDrawable() {}
    public ShapeDrawable(Shape s) { mShape = s; }
    public Shape getShape() { return mShape; }
    public void setShape(Shape s) { mShape = s; invalidateSelf(); }
    public Paint getPaint() { return mPaint; }
    public void setIntrinsicWidth(int w) { mW = w; }
    public void setIntrinsicHeight(int h) { mH = h; }
    public int getIntrinsicWidth() { return mW; }
    public int getIntrinsicHeight() { return mH; }
    public void setPadding(int l, int t, int r, int b) {}
    public void setPadding(Rect p) {}
    public void draw(Canvas c) {
        Rect b = getBounds();
        if (mShaderFactory != null && b.width() > 0 && b.height() > 0) mPaint.setShader(mShaderFactory.resize(b.width(), b.height()));
        if (mShape == null) { c.drawRect(b, mPaint); return; }
        mShape.resize(b.width(), b.height()); c.save(); c.translate(b.left, b.top); mShape.draw(c, mPaint); c.restore();
    }
    public void setAlpha(int a) { mPaint.setAlpha(a); lab$alpha(a); }
    public void setColorFilter(ColorFilter cf) { mPaint.setColorFilter(cf); }
    public int getOpacity() { return PixelFormat.TRANSLUCENT; }
    @Override public Bg lab$bg() {
        // a gradient or an outline other than a box, oval or rounded box: only draw() knows it
        if (mShaderFactory != null || mPaint.getShader() != null || mShape instanceof PathShape || mShape instanceof ArcShape) return null;
        Bg g = new Bg(lab$tint != 0 ? lab$tint : mPaint.getColor());
        if (mShape instanceof OvalShape) g.oval = true;
        if (mShape instanceof RoundRectShape) g.radius = ((RoundRectShape) mShape).lab$radius();
        if (mPaint.getStyle() == Paint.Style.STROKE) { g.strokeColor = g.color; g.strokeWidth = Math.max(1, mPaint.getStrokeWidth()); g.color = 0; }
        return g;
    }
}
