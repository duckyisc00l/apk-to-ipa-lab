package android.gesture;

import java.util.ArrayList;

/** One finger stroke of a gesture: its points as x,y pairs, with their times. */
public class GestureStroke {
    public final android.graphics.RectF boundingBox; public final float length; public final float[] points; final long[] timestamps;
    public GestureStroke(ArrayList<GesturePoint> pts) {
        int n = pts.size(); points = new float[n * 2]; timestamps = new long[n];
        android.graphics.RectF b = null; float len = 0;
        for (int i = 0; i < n; i++) {
            GesturePoint p = pts.get(i); points[i * 2] = p.x; points[i * 2 + 1] = p.y; timestamps[i] = p.timestamp;
            if (b == null) b = new android.graphics.RectF(p.x, p.y, p.x, p.y); else b.union(p.x, p.y);
            if (i > 0) len += (float) Math.hypot(p.x - points[i * 2 - 2], p.y - points[i * 2 - 1]);
        }
        boundingBox = b == null ? new android.graphics.RectF() : b; length = len;
    }
    public Object clone() { ArrayList<GesturePoint> l = new ArrayList<GesturePoint>(); for (int i = 0; i < timestamps.length; i++) l.add(new GesturePoint(points[i * 2], points[i * 2 + 1], timestamps[i])); return new GestureStroke(l); }
    public android.graphics.Path getPath() { android.graphics.Path p = new android.graphics.Path(); for (int i = 0; i < timestamps.length; i++) { if (i == 0) p.moveTo(points[0], points[1]); else p.lineTo(points[i * 2], points[i * 2 + 1]); } return p; }
    public void clearPath() {}
    public android.graphics.Path toPath(float w, float h, int samples) { return getPath(); }
    void write(java.io.DataOutputStream o) throws java.io.IOException { o.writeInt(timestamps.length); for (int i = 0; i < timestamps.length; i++) { o.writeFloat(points[i * 2]); o.writeFloat(points[i * 2 + 1]); o.writeLong(timestamps[i]); } }
    static GestureStroke read(java.io.DataInputStream in) throws java.io.IOException {
        int n = in.readInt(); ArrayList<GesturePoint> l = new ArrayList<GesturePoint>(n);
        for (int i = 0; i < n; i++) { float x = in.readFloat(), y = in.readFloat(); l.add(new GesturePoint(x, y, in.readLong())); }
        return new GestureStroke(l);
    }
}
