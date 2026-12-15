package android.graphics;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Path.getPathIterator() (API 34). This runtime keeps a path's curves as short lines, so the segments are the path's
 * moves, lines and closes: the same outline, drawn the same, but with no quad, conic or cubic verbs.
 * As Android, a line's points are its start and end, and every segment carries an 8-float array.
 */
public class PathIterator implements Iterator<PathIterator.Segment> {
    public static final int VERB_MOVE = 0, VERB_LINE = 1, VERB_QUAD = 2, VERB_CONIC = 3, VERB_CUBIC = 4, VERB_CLOSE = 5, VERB_DONE = 6;

    public static class Segment {
        private final int mVerb; private final float[] mPoints; private final float mWeight;
        Segment(int verb, float[] points, float weight) { mVerb = verb; mPoints = points; mWeight = weight; }
        public int getVerb() { return mVerb; }
        public float[] getPoints() { return mPoints; }
        public float getConicWeight() { return mWeight; }
    }

    private final List<float[]> mSegs = new ArrayList<float[]>();   // {verb, x0, y0, x1, y1}
    private int mAt;

    PathIterator(Path p) {
        for (Path.Sub s : p.subs) {
            if (s.n == 0) continue;
            float sx = s.xy[0], sy = s.xy[1];
            mSegs.add(new float[] { VERB_MOVE, sx, sy, 0, 0 });
            for (int i = 1; i < s.n; i++) mSegs.add(new float[] { VERB_LINE, s.xy[i * 2 - 2], s.xy[i * 2 - 1], s.xy[i * 2], s.xy[i * 2 + 1] });
            if (s.closed) mSegs.add(new float[] { VERB_CLOSE, s.xy[s.n * 2 - 2], s.xy[s.n * 2 - 1], sx, sy });
        }
    }
    PathIterator() { }

    public boolean hasNext() { return mAt < mSegs.size(); }
    public int peek() { return mAt < mSegs.size() ? (int) mSegs.get(mAt)[0] : VERB_DONE; }
    public int next(float[] points, int offset) {
        if (points.length < offset + 8) throw new ArrayIndexOutOfBoundsException("The points array must contain at least 8 floats after the offset");
        if (mAt >= mSegs.size()) return VERB_DONE;
        float[] s = mSegs.get(mAt++);
        int verb = (int) s[0];
        points[offset] = s[1]; points[offset + 1] = s[2];
        if (verb != VERB_MOVE) { points[offset + 2] = s[3]; points[offset + 3] = s[4]; }
        return verb;
    }
    public Segment next() {
        if (mAt >= mSegs.size()) throw new NoSuchElementException();
        float[] pts = new float[8];
        int verb = next(pts, 0);
        return new Segment(verb, pts, 0f);
    }
    public void remove() { throw new UnsupportedOperationException(); }
}
