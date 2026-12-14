package android.graphics.drawable;

import android.graphics.*;
import android.content.res.ColorStateList;
import lab.droid.Bg;

/**
 * A vector drawable. The build turns each &lt;vector&gt; into a picture, so this draws that picture
 * (tint, alpha and colour filter pass through). AppCompat looks for this class by name to check
 * that the app's vector support is set up. It is a BitmapDrawable too, holding that picture: code that casts a
 * drawable resource to BitmapDrawable (Compose's painterResource for any non-XML path, Glide, many apps' own
 * helpers) gets the picture instead of a ClassCastException.
 */
public class VectorDrawable extends BitmapDrawable {
    private final Drawable mImage;
    public VectorDrawable() { this(null); }
    public VectorDrawable(Drawable image) { super(null, image instanceof BitmapDrawable ? ((BitmapDrawable) image).getBitmap() : null); mImage = image; if (image != null) image.setCallback(null); }
    public Drawable lab$image() { return mImage; }
    public void draw(Canvas c) { if (mImage != null) { mImage.setBounds(getBounds()); mImage.draw(c); } }
    public void setAlpha(int a) { if (mImage != null) mImage.setAlpha(a); lab$alpha(a); }
    public int getAlpha() { return mImage == null ? 255 : mImage.getAlpha(); }
    public void setColorFilter(ColorFilter cf) { if (mImage != null) mImage.setColorFilter(cf); lab$filterTint(cf); }
    @Override public void setTint(int t) { super.setTint(t); if (mImage != null) mImage.setTint(t); }
    @Override public void setTintList(ColorStateList t) { super.setTintList(t); if (mImage != null) mImage.setTintList(t); }
    public int getOpacity() { return PixelFormat.TRANSLUCENT; }
    public int getIntrinsicWidth() { return mImage == null ? -1 : mImage.getIntrinsicWidth(); }
    public int getIntrinsicHeight() { return mImage == null ? -1 : mImage.getIntrinsicHeight(); }
    public void setAutoMirrored(boolean m) {}
    public boolean isAutoMirrored() { return false; }
    public float getPixelSize() { return 1; }
    @Override public Drawable mutate() { return this; }
    @Override public Bg lab$bg() { return mImage == null ? null : mImage.lab$bg(); }
}
