package android.transition;

import android.graphics.Path;

/** a curved path between two points (drawn as a quadratic curve through the corner that keeps the arc gentle) */
public class ArcMotion extends PathMotion {
    float mMinH = 0, mMinV = 0, mMax = 70;
    public ArcMotion() {}
    public ArcMotion(android.content.Context c, android.util.AttributeSet a) {}
    public void setMinimumHorizontalAngle(float a) { mMinH = a; } public float getMinimumHorizontalAngle() { return mMinH; }
    public void setMinimumVerticalAngle(float a) { mMinV = a; } public float getMinimumVerticalAngle() { return mMinV; }
    public void setMaximumAngle(float a) { mMax = a; } public float getMaximumAngle() { return mMax; }
    @Override public Path getPath(float x0, float y0, float x1, float y1) {
        Path p = new Path(); p.moveTo(x0, y0);
        if (y0 > y1) p.quadTo(x1, y0, x1, y1); else p.quadTo(x0, y1, x1, y1);
        return p;
    }
}
