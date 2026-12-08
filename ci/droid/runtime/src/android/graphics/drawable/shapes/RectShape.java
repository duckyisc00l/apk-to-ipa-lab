package android.graphics.drawable.shapes;

import android.graphics.*;

public class RectShape extends Shape {
    protected final RectF rect() { return new RectF(0, 0, getWidth(), getHeight()); }
    public void draw(Canvas c, Paint p) { c.drawRect(rect(), p); }
}
