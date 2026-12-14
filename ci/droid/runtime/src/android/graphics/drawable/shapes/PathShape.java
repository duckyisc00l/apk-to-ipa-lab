package android.graphics.drawable.shapes;

import android.graphics.*;

public class PathShape extends Shape {
    private final Path mPath; private final float mSW, mSH;
    public PathShape(Path p, float stdWidth, float stdHeight) { mPath = p; mSW = stdWidth; mSH = stdHeight; }
    public void draw(Canvas c, Paint p) { c.save(); c.scale(getWidth() / mSW, getHeight() / mSH); c.drawPath(mPath, p); c.restore(); }
}
