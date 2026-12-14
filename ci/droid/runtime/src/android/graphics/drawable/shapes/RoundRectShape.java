package android.graphics.drawable.shapes;

import android.graphics.*;

public class RoundRectShape extends RectShape {
    private final float[] mOuter;
    public RoundRectShape(float[] outerRadii, RectF inset, float[] innerRadii) { mOuter = outerRadii; }
    public float lab$radius() { return mOuter == null || mOuter.length == 0 ? 0 : mOuter[0]; }
    public void draw(Canvas c, Paint p) { c.drawRoundRect(rect(), lab$radius(), lab$radius(), p); }
}
