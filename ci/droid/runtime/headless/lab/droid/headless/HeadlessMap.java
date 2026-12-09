package lab.droid.headless;

import java.util.*;
import lab.droid.*;

/** the test bench's map: no tiles, just the camera and the shapes, with Web Mercator points, so the app's map code runs */
final class HeadlessMap implements Extras.MapSurface {
    final HeadlessBackend be; final android.view.View owner; final Extras.MapSink sink;
    double lat, lng, zoom = 2, tilt, bearing; boolean released;
    final Map<Integer, String> shapes = new TreeMap<Integer, String>();

    HeadlessMap(HeadlessBackend be, android.view.View owner, Extras.MapSink sink) {
        this.be = be; this.owner = owner; this.sink = sink;
        be.post(new Runnable() { public void run() { if (!released) { sink.loaded(); Droid.log("droid-headless: map tiles loaded (" + owner.getWidth() + "x" + owner.getHeight() + ")"); } } }, 200);
    }
    public void camera(double la, double ln, double z, double t, double b, int ms) { lat = la; lng = ln; zoom = z; tilt = t; bearing = b; }
    public void camera(double[] out) { out[0] = lat; out[1] = lng; out[2] = zoom; out[3] = tilt; out[4] = bearing; }
    public void type(int t) {}
    public void gestures(boolean scroll, boolean zoom, boolean rotate, boolean tilt) {}
    public void options(boolean compass, boolean myLocation, boolean traffic, boolean buildings, boolean poi) {}
    public void zoomRange(double min, double max) {}
    public void marker(int id, double la, double ln, String title, String snippet, int color, Object icon, float u, float v, float a, float r, boolean vis, boolean drag, float z) {
        shapes.put(id, "marker " + title + " at " + la + "," + ln + (vis ? "" : " (hidden)"));
    }
    public void line(int id, double[] p, int color, float w, boolean g, boolean vis, float z) { shapes.put(id, "line of " + p.length / 2 + " points"); }
    public void polygon(int id, double[] p, double[][] holes, int s, int f, float w, boolean g, boolean vis, float z) { shapes.put(id, "polygon of " + p.length / 2 + " points, " + (holes == null ? 0 : holes.length) + " holes"); }
    public void circle(int id, double la, double ln, double r, int s, int f, float w, boolean vis, float z) { shapes.put(id, "circle r=" + r + " m"); }
    public void remove(int id) { shapes.remove(id); }
    public void info(int id, boolean show) {}
    public boolean toScreen(double la, double ln, float[] out) {
        MapMath.toScreen(la, ln, lat, lng, zoom, bearing, owner.getWidth() / 2f, owner.getHeight() / 2f, be.density(), out); return true;
    }
    public boolean fromScreen(float x, float y, double[] out) {
        MapMath.fromScreen(x, y, lat, lng, zoom, bearing, owner.getWidth() / 2f, owner.getHeight() / 2f, be.density(), out); return true;
    }
    public void release() { released = true; }
}
