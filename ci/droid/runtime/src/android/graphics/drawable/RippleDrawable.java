package android.graphics.drawable;

import android.content.res.ColorStateList;
import lab.droid.Bg;

/** Ripples show their content (the touch ripple itself isn't animated). */
public class RippleDrawable extends LayerDrawable {
    public static final int RADIUS_AUTO = -1;
    public RippleDrawable(ColorStateList color, Drawable content, Drawable mask) { super(content == null ? new Drawable[0] : new Drawable[]{ content }); }
    public void setColor(ColorStateList c) {}
    public void setRadius(int r) {}
    public int getRadius() { return RADIUS_AUTO; }
}
