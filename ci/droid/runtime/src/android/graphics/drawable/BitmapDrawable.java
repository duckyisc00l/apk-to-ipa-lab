package android.graphics.drawable;

import android.content.res.Resources;
import android.graphics.*;
import lab.droid.Bg;

public class BitmapDrawable extends Drawable {
    private Bitmap mBitmap;
    private int mGravity = Gravity.FILL;
    private Shader.TileMode mTileX, mTileY;
    private final Paint mPaint = new Paint(Paint.FILTER_BITMAP_FLAG);
    @Deprecated public BitmapDrawable() {}
    @Deprecated public BitmapDrawable(Bitmap b) { mBitmap = b; }
    public BitmapDrawable(Resources res, Bitmap b) { mBitmap = b; }
    public BitmapDrawable(Resources res, String path) { this(res, BitmapFactory.decodeFile(path)); }
    public BitmapDrawable(Resources res, java.io.InputStream is) { this(res, BitmapFactory.decodeStream(is)); }
    @Deprecated public BitmapDrawable(String path) { this(null, path); }
    public final Bitmap getBitmap() { return mBitmap; }
    public final Paint getPaint() { return mPaint; }
    public void setGravity(int g) { mGravity = g; }
    public int getGravity() { return mGravity; }
    public void setTileModeX(Shader.TileMode m) { mTileX = m; }
    public void setTileModeY(Shader.TileMode m) { mTileY = m; }
    public void setTileModeXY(Shader.TileMode x, Shader.TileMode y) { mTileX = x; mTileY = y; }
    public void setAntiAlias(boolean a) {}
    public void setTargetDensity(int d) {}
    public void setTargetDensity(Canvas c) {}
    public void setTargetDensity(android.util.DisplayMetrics m) {}
    public void setMipMap(boolean m) {}
    public int getIntrinsicWidth() { return mBitmap == null ? -1 : mBitmap.getWidth(); }
    public int getIntrinsicHeight() { return mBitmap == null ? -1 : mBitmap.getHeight(); }
    private Paint mTinted; private int mTintedFor;
    public void draw(Canvas c) {
        if (mBitmap == null) return;
        Paint p = mPaint;
        if (lab$tint != 0 && mPaint.getColorFilter() == null) {   // setTint without a colour filter: draw through a cached SRC_IN paint
            if (mTinted == null || mTintedFor != lab$tint) { mTinted = new Paint(mPaint); mTinted.setColorFilter(new PorterDuffColorFilter(lab$tint, PorterDuff.Mode.SRC_IN)); mTintedFor = lab$tint; }
            mTinted.setAlpha(mPaint.getAlpha()); p = mTinted;
        }
        c.drawBitmap(mBitmap, null, getBounds(), p);
    }
    public void setAlpha(int a) { mPaint.setAlpha(a); lab$alpha(a); }
    public int getAlpha() { return mPaint.getAlpha(); }
    public void setColorFilter(ColorFilter cf) { if (mPaint.getColorFilter() != cf) { mPaint.setColorFilter(cf); invalidateSelf(); } }
    public int getOpacity() { return PixelFormat.TRANSLUCENT; }
    @Override public Bg lab$bg() {
        if (mBitmap == null || mBitmap.lab$path() == null) return null;
        Bg g = new Bg(); g.image = mBitmap.lab$path(); int f = mPaint.lab$tint(); g.tint = f != 0 ? f : lab$tint; return g;   // a colour filter wins over the tint, as on Android
    }
    static final class Gravity { static final int FILL = 119; }
}
