package android.transition;

import android.graphics.Path;

public abstract class PathMotion {
    public PathMotion() {}
    public PathMotion(android.content.Context c, android.util.AttributeSet a) {}
    public abstract Path getPath(float startX, float startY, float endX, float endY);
    static final PathMotion STRAIGHT = new PathMotion() {
        public Path getPath(float x0, float y0, float x1, float y1) { Path p = new Path(); p.moveTo(x0, y0); p.lineTo(x1, y1); return p; }
    };
}
