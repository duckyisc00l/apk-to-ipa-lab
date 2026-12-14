package android.graphics.drawable;

import android.graphics.*;

/** As Android's: a recorded Picture drawn at the bounds' top-left, clipped to them (SVG libraries hand these out). */
public class PictureDrawable extends Drawable {
    private Picture mPicture;
    public PictureDrawable(Picture picture) { mPicture = picture; }
    public Picture getPicture() { return mPicture; }
    public void setPicture(Picture picture) { mPicture = picture; invalidateSelf(); }
    public void draw(Canvas c) {
        if (mPicture == null) return;
        Rect b = getBounds();
        c.save(); c.clipRect(b); c.translate(b.left, b.top); c.drawPicture(mPicture); c.restore();
    }
    public int getIntrinsicWidth() { return mPicture != null ? mPicture.getWidth() : -1; }
    public int getIntrinsicHeight() { return mPicture != null ? mPicture.getHeight() : -1; }
    public int getOpacity() { return PixelFormat.TRANSLUCENT; }
    public void setAlpha(int a) { lab$alpha(a); }
    public void setColorFilter(ColorFilter cf) {}
}
