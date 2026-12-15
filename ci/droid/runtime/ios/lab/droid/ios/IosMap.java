package lab.droid.ios;

import java.util.*;
import lab.droid.*;
import org.robovm.apple.coregraphics.*;
import org.robovm.apple.corelocation.CLLocationCoordinate2D;
import org.robovm.apple.foundation.*;
import org.robovm.apple.mapkit.*;
import org.robovm.apple.uikit.*;

/**
 * A Google Maps view drawn by Apple Maps: one MKMapView inside the Android view, mirroring the camera, markers and
 * shapes that lab.droid.gms.Maps keeps, and passing taps, drags and camera gestures back. Google's zoom levels are turned
 * into MapKit camera distances with a factor measured once per view height, so the map matches the scale the app asked for.
 */
final class IosMap implements Extras.MapSurface {
    final IosBackend be; final Extras.MapSink sink; final MKMapView map; final float d;
    private final Delegate delegate = new Delegate();
    private final Map<Integer, Pin> pins = new HashMap<Integer, Pin>();
    private final Map<Integer, MKOverlay> overlays = new HashMap<Integer, MKOverlay>();
    private final Map<MKOverlay, Style> styles = new HashMap<MKOverlay, Style>();
    private int quiet, selecting; private boolean infoButtons, gesture;
    private double k, kHeight;   // MapKit camera distance = k * metres per point * view height in points

    static final class Pin extends MKPointAnnotation {
        int id, color; UIImage img; Object bitmap; float u = 0.5f, v = 1, alpha = 1, rot, z; boolean drag, shown;
    }
    static final class Style { int stroke, fill; float width; Style(int s, int f, float w) { stroke = s; fill = f; width = w; } }

    IosMap(IosBackend be, android.view.View owner, Extras.MapSink sink) {
        this.be = be; this.sink = sink; this.d = be.density();
        INode n = (INode) owner.nv();
        map = new MKMapView(n.real().getBounds());
        map.setAutoresizingMask(UIViewAutoresizing.with(UIViewAutoresizing.FlexibleWidth, UIViewAutoresizing.FlexibleHeight));
        map.setDelegate(delegate);
        map.setShowsScale(false);
        n.real().addSubview(map);
        // a tap that isn't on a marker is the map's click; a double tap stays MapKit's zoom
        final UITapGestureRecognizer twice = new UITapGestureRecognizer(new UIGestureRecognizer.OnGestureListener() { public void onGesture(UIGestureRecognizer g) {} });
        twice.setNumberOfTapsRequired(2);
        UITapGestureRecognizer once = new UITapGestureRecognizer(new UIGestureRecognizer.OnGestureListener() {
            public void onGesture(UIGestureRecognizer g) { if (g.getState() == UIGestureRecognizerState.Ended) tap(g, false); }
        });
        once.requireGestureRecognizerToFail(twice);
        UILongPressGestureRecognizer hold = new UILongPressGestureRecognizer(new UIGestureRecognizer.OnGestureListener() {
            public void onGesture(UIGestureRecognizer g) { if (g.getState() == UIGestureRecognizerState.Began) tap(g, true); }
        });
        UIGestureRecognizerDelegateAdapter along = new UIGestureRecognizerDelegateAdapter() {
            @Override public boolean shouldRecognizeSimultaneously(UIGestureRecognizer a, UIGestureRecognizer b) { return true; }
            @Override public boolean shouldReceiveTouch(UIGestureRecognizer g, UITouch t) {
                for (UIView v = t.getView(); v != null && v != map; v = v.getSuperview()) if (v instanceof MKAnnotationView) return false;
                return true;
            }
        };
        for (UIGestureRecognizer g : new UIGestureRecognizer[] { twice, once, hold }) { g.setCancelsTouchesInView(false); g.setDelegate(along); map.addGestureRecognizer(g); }
        keep = new Object[] { twice, once, hold, along };
    }
    private final Object[] keep;

    private void tap(UIGestureRecognizer g, boolean longPress) {
        CLLocationCoordinate2D c = map.convertPointToCoordinateFromView(g.getLocationInView(map), map);
        sink.tapped(c.getLatitude(), c.getLongitude(), longPress);
    }
    private static UIColor color(int argb) {
        return new UIColor(((argb >> 16) & 255) / 255.0, ((argb >> 8) & 255) / 255.0, (argb & 255) / 255.0, ((argb >>> 24) & 255) / 255.0);
    }
    private static CLLocationCoordinate2D[] coords(double[] p) {
        CLLocationCoordinate2D[] c = new CLLocationCoordinate2D[p.length / 2];
        for (int i = 0; i < c.length; i++) c[i] = new CLLocationCoordinate2D(p[2 * i], p[2 * i + 1]);
        return c;
    }

    // ---- camera ----
    private double heightPt() { return map.getBounds().getHeight(); }
    /** measure how MapKit's camera distance relates to scale, by fitting a known region once for this view height */
    private double k() {
        double h = heightPt();
        if (k > 0 && h == kHeight) return k;
        if (h <= 0) return 0;
        double w = map.getBounds().getWidth(), z = 12;
        MKMapCamera c = map.getCamera();
        MKMapCamera back = new MKMapCamera(c.getCenterCoordinate(), c.getCenterCoordinateDistance(), c.getPitch(), c.getHeading());
        double lat = Math.max(-60, Math.min(60, c.getCenterCoordinate().getLatitude())), lng = c.getCenterCoordinate().getLongitude();
        double y = MapMath.wy(lat, z), n = MapMath.lat(y - h / 2, z), s = MapMath.lat(y + h / 2, z);
        quiet++;
        try {
            map.setRegion(new MKCoordinateRegion(new CLLocationCoordinate2D(lat, lng), new MKCoordinateSpan(n - s, w / MapMath.world(z) * 360)), false);
            MKMapCamera got = map.getCamera();
            double mpp = MapMath.metersPerDp(got.getCenterCoordinate().getLatitude(), z);
            k = got.getCenterCoordinateDistance() / (mpp * h); kHeight = h;
            map.setCamera(back, false);
        } finally { quiet--; }
        return k;
    }
    public void camera(double lat, double lng, double zoom, double tilt, double bearing, int ms) {
        double kk = k(); if (kk <= 0) return;
        final MKMapCamera c = new MKMapCamera(new CLLocationCoordinate2D(lat, lng), kk * MapMath.metersPerDp(lat, zoom) * heightPt(), tilt, bearing);
        if (ms <= 0) map.setCamera(c, false);
        else UIView.animate(ms / 1000.0, 0, UIViewAnimationOptions.with(UIViewAnimationOptions.CurveEaseInOut, UIViewAnimationOptions.AllowUserInteraction),
            new Runnable() { public void run() { map.setCamera(c, false); } }, null);
    }
    public void camera(double[] out) {
        MKMapCamera c = map.getCamera(); CLLocationCoordinate2D cc = map.getCenterCoordinate();
        out[0] = cc.getLatitude(); out[1] = cc.getLongitude();
        double kk = k(), h = heightPt();
        out[2] = kk <= 0 || h <= 0 ? 2 : MapMath.zoomFor(out[0], c.getCenterCoordinateDistance() / (kk * h));
        out[3] = c.getPitch(); out[4] = c.getHeading();
    }
    public void type(int t) { map.setMapType(t == 2 ? MKMapType.Satellite : t == 4 ? MKMapType.Hybrid : t == 0 ? MKMapType.MutedStandard : MKMapType.Standard); }
    public void gestures(boolean scroll, boolean zoom, boolean rotate, boolean tilt) {
        map.setScrollEnabled(scroll); map.setZoomEnabled(zoom); map.setRotateEnabled(rotate); map.setPitchEnabled(tilt);
    }
    public void options(boolean compass, boolean myLocation, boolean traffic, boolean buildings, boolean poi) {
        map.setShowsCompass(compass); map.setShowsUserLocation(myLocation); map.setShowsTraffic(traffic); map.setShowsBuildings(buildings);
    }
    public void zoomRange(double min, double max) {
        if (min <= 2 && max >= 21) return;
        double kk = k(), h = heightPt(), lat = map.getCenterCoordinate().getLatitude(); if (kk <= 0) return;
        map.setCameraZoomRange(new MKMapCameraZoomRange(kk * MapMath.metersPerDp(lat, max) * h, kk * MapMath.metersPerDp(lat, min) * h), false);
    }

    // ---- markers ----
    public void marker(int id, double lat, double lng, String title, String snippet, int color, Object icon, float u, float v,
                       float alpha, float rot, boolean visible, boolean drag, float z) {
        Pin p = pins.get(id);
        if (p == null) { p = new Pin(); p.id = id; pins.put(id, p); }
        p.setCoordinate(new CLLocationCoordinate2D(lat, lng));
        p.setTitle(title); p.setSubtitle(snippet);
        p.color = color; p.u = u; p.v = v; p.alpha = alpha; p.rot = rot; p.drag = drag; p.z = z;
        if (icon != p.bitmap) { p.bitmap = icon; p.img = icon instanceof android.graphics.Bitmap ? image((android.graphics.Bitmap) icon) : null; }
        if (!visible) { if (p.shown) { map.removeAnnotation(p); p.shown = false; } return; }
        if (!p.shown) { map.addAnnotation(p); p.shown = true; return; }
        MKAnnotationView view = map.getView(p);
        if (view != null && (view instanceof MKMarkerAnnotationView) == (p.img == null)) style(view, p);
        else { map.removeAnnotation(p); map.addAnnotation(p); }
    }
    private UIImage image(android.graphics.Bitmap b) {
        int w = b.getWidth(), h = b.getHeight(); if (w <= 0 || h <= 0) return null;
        UIGraphics.beginImageContext(new CGSize(w, h), false, 1);
        UIImage img;
        try { b.lab$draw(new CgCanvas(UIGraphics.getCurrentContext(), 1), 0, 0, w, h, 255); img = UIGraphics.getImageFromCurrentImageContext(); }
        finally { UIGraphics.endImageContext(); }
        return img == null || img.getCGImage() == null ? null : new UIImage(img.getCGImage(), d, UIImageOrientation.Up);
    }
    private void style(MKAnnotationView view, Pin p) {
        if (view instanceof MKMarkerAnnotationView) ((MKMarkerAnnotationView) view).setMarkerTintColor(color(p.color));
        else if (p.img != null) {
            view.setImage(p.img);
            CGSize s = p.img.getSize();
            view.setCenterOffset(new CGPoint((0.5 - p.u) * s.getWidth(), (0.5 - p.v) * s.getHeight()));
        }
        view.setCanShowCallout(p.getTitle() != null);
        view.setDraggable(p.drag);
        view.setAlpha(p.alpha);
        view.setTransform(p.rot == 0 ? CGAffineTransform.Identity() : CGAffineTransform.createRotation(Math.toRadians(p.rot)));
        view.setZPriority(Math.max(0, Math.min(1000, 500 + p.z)));
        view.setRightCalloutAccessoryView(infoButtons && p.getTitle() != null ? new UIButton(UIButtonType.DetailDisclosure) : null);
    }
    public void info(int id, boolean show) {
        if (id < 0) { infoButtons = show; for (Pin p : pins.values()) { MKAnnotationView v = p.shown ? map.getView(p) : null; if (v != null) style(v, p); } return; }
        Pin p = pins.get(id); if (p == null || !p.shown) return;
        selecting++;
        try { if (show) map.selectAnnotation(p, true); else map.deselectAnnotation(p, true); } finally { selecting--; }
    }

    // ---- lines and shapes ----
    private void put(int id, MKOverlay o, Style s, boolean visible) {
        MKOverlay old = overlays.remove(id);
        if (old != null) { map.removeOverlay(old); styles.remove(old); }
        if (!visible || o == null) return;
        overlays.put(id, o); styles.put(o, s);
        map.addOverlay(o, MKOverlayLevel.AboveLabels);
    }
    public void line(int id, double[] pts, int color, float w, boolean geodesic, boolean visible, float z) {
        put(id, pts.length < 4 ? null : geodesic ? new MKGeodesicPolyline(coords(pts)) : new MKPolyline(coords(pts)), new Style(color, 0, w), visible);
    }
    public void polygon(int id, double[] pts, double[][] holes, int stroke, int fill, float w, boolean geodesic, boolean visible, float z) {
        MKPolygon g = null;
        if (pts.length >= 6) {
            if (holes == null || holes.length == 0) g = new MKPolygon(coords(pts));
            else {
                List<MKPolygon> in = new ArrayList<MKPolygon>();
                for (double[] h : holes) in.add(new MKPolygon(coords(h)));
                g = new MKPolygon(coords(pts), new NSArray<MKPolygon>(in));
            }
        }
        put(id, g, new Style(stroke, fill, w), visible);
    }
    public void circle(int id, double lat, double lng, double radius, int stroke, int fill, float w, boolean visible, float z) {
        put(id, new MKCircle(new CLLocationCoordinate2D(lat, lng), radius), new Style(stroke, fill, w), visible);
    }
    public void remove(int id) {
        Pin p = pins.remove(id);
        if (p != null && p.shown) map.removeAnnotation(p);
        put(id, null, null, false);
    }

    // ---- points ----
    public boolean toScreen(double lat, double lng, float[] out) {
        if (map.getBounds().getWidth() <= 0) return false;
        CGPoint p = map.convertCoordinateToPointToView(new CLLocationCoordinate2D(lat, lng), map);
        out[0] = (float) (p.getX() * d); out[1] = (float) (p.getY() * d); return true;
    }
    public boolean fromScreen(float x, float y, double[] out) {
        if (map.getBounds().getWidth() <= 0) return false;
        CLLocationCoordinate2D c = map.convertPointToCoordinateFromView(new CGPoint(x / d, y / d), map);
        out[0] = c.getLatitude(); out[1] = c.getLongitude(); return true;
    }
    public void release() {
        map.setDelegate(null);
        map.removeFromSuperview();
        pins.clear(); overlays.clear(); styles.clear();
    }

    /** is the person's finger moving the map (MapKit's own pan, pinch or rotate)? */
    private boolean fingers() {
        for (UIView v : map.getSubviews()) {
            NSArray<UIGestureRecognizer> gs = v.getGestureRecognizers();
            if (gs == null) continue;
            for (UIGestureRecognizer g : gs) { UIGestureRecognizerState s = g.getState(); if (s == UIGestureRecognizerState.Began || s == UIGestureRecognizerState.Changed) return true; }
        }
        return false;
    }

    final class Delegate extends MKMapViewDelegateAdapter {
        @Override public MKAnnotationView getAnnotationView(MKMapView m, MKAnnotation a) {
            if (!(a instanceof Pin)) return null;   // the person's own location keeps Apple's blue dot
            Pin p = (Pin) a;
            String kind = p.img == null ? "pin" : "img";
            MKAnnotationView v = m.dequeueReusableAnnotationView(kind);
            if (v == null) v = p.img == null ? new MKMarkerAnnotationView(a, kind) : new MKAnnotationView(a, kind);
            else v.setAnnotation(a);
            style(v, p);
            return v;
        }
        @Override public MKOverlayRenderer getOverlayRenderer(MKMapView m, MKOverlay o) {
            Style s = styles.get(o);
            MKOverlayPathRenderer r = o instanceof MKPolyline ? new MKPolylineRenderer((MKPolyline) o) : o instanceof MKPolygon ? new MKPolygonRenderer((MKPolygon) o)
                : o instanceof MKCircle ? new MKCircleRenderer((MKCircle) o) : new MKOverlayPathRenderer(o);
            if (s != null) {
                r.setStrokeColor(color(s.stroke)); r.setLineWidth(s.width / d);
                if (!(o instanceof MKPolyline)) r.setFillColor(color(s.fill));
                r.setLineJoin(CGLineJoin.Round); r.setLineCap(CGLineCap.Round);
            }
            return r;
        }
        @Override public void didSelectAnnotationView(MKMapView m, MKAnnotationView v) {
            if (selecting == 0 && v.getAnnotation() instanceof Pin) sink.markerTapped(((Pin) v.getAnnotation()).id);
        }
        @Override public void calloutAccessoryControlTapped(MKMapView m, MKAnnotationView v, UIControl c) {
            if (v.getAnnotation() instanceof Pin) sink.infoTapped(((Pin) v.getAnnotation()).id);
        }
        @Override public void didChangeDragState(MKMapView m, MKAnnotationView v, MKAnnotationViewDragState now, MKAnnotationViewDragState was) {
            if (!(v.getAnnotation() instanceof Pin)) return;
            Pin p = (Pin) v.getAnnotation(); CLLocationCoordinate2D c = p.getCoordinate();
            if (now == MKAnnotationViewDragState.Starting) sink.markerDragged(p.id, 0, c.getLatitude(), c.getLongitude());
            else if (now == MKAnnotationViewDragState.Ending || now == MKAnnotationViewDragState.Canceling) {
                v.setDragState(MKAnnotationViewDragState.None, true);
                sink.markerDragged(p.id, 2, c.getLatitude(), c.getLongitude());
            }
        }
        @Override public void willChangeRegion(MKMapView m, boolean animated) {
            if (quiet > 0) return;
            gesture = fingers();
            sink.cameraStarted(gesture);
        }
        @Override public void mapViewDidChangeVisibleRegion(MKMapView m) { if (quiet == 0) sink.cameraMoved(); }
        @Override public void didChangeRegion(MKMapView m, boolean animated) { if (quiet == 0) { sink.cameraIdle(); gesture = false; } }
        @Override public void didFinishLoadingMap(MKMapView m) { sink.loaded(); }
        @Override public void didFinishRenderingMap(MKMapView m, boolean fully) { if (fully) sink.loaded(); }
    }
}
