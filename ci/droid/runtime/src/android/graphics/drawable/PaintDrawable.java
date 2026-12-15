package android.graphics.drawable;

import android.graphics.drawable.shapes.RoundRectShape;

/** A ShapeDrawable of one colour with optional rounded corners. */
public class PaintDrawable extends ShapeDrawable {
    public PaintDrawable() {}
    public PaintDrawable(int color) { getPaint().setColor(color); }
    public void setCornerRadius(float r) { float[] radii = null; if (r > 0) { radii = new float[8]; java.util.Arrays.fill(radii, r); } setCornerRadii(radii); }
    public void setCornerRadii(float[] radii) { setShape(radii == null ? null : new RoundRectShape(radii, null, null)); invalidateSelf(); }
}
