package android.graphics.drawable.shapes;

import android.graphics.*;

public class ArcShape extends RectShape {
    private final float mStart, mSweep;
    public ArcShape(float start, float sweep) { mStart = start; mSweep = sweep; }
    public void draw(Canvas c, Paint p) { c.drawArc(rect(), mStart, mSweep, true, p); }
}
