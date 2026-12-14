package android.graphics.drawable;

import android.content.res.ColorStateList;
import lab.droid.Bg;

/** Ripples show their content (the touch ripple itself isn't animated). */
public class RippleDrawable extends LayerDrawable {
    public static final int RADIUS_AUTO = -1;
    static final int MASK_ID = 0x0102002e; // android.R.id.mask
    private Drawable mMask; private ColorStateList mColor; private int mRadius = RADIUS_AUTO;
    public RippleDrawable(ColorStateList color, Drawable content, Drawable mask) { super(content == null ? new Drawable[0] : new Drawable[]{ content }); mColor = color; mMask = mask; }
    public void setColor(ColorStateList c) { mColor = c; }
    public ColorStateList lab$color() { return mColor; }
    public void setRadius(int r) { mRadius = r; }
    public int getRadius() { return mRadius; }
    /** the mask only shapes the ripple, so it is kept apart from the layers that draw (as Android: found by android.R.id.mask) */
    public void lab$setMask(Drawable m) { mMask = m; }
    @Override public Drawable findDrawableByLayerId(int id) { if (id == MASK_ID) return mMask; return super.findDrawableByLayerId(id); }
}
