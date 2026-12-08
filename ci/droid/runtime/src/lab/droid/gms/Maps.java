package lab.droid.gms;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.os.*;
import android.view.View;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.*;
import lab.droid.*;

/**
 * Google Maps (play-services-maps) drawn with Apple Maps. The app's own Maps library loads
 * com.google.android.gms.maps.internal.CreatorImpl from "Play services" (here: the runtime) and talks to it through the
 * same AIDL interfaces as on Android (codes from microG's maps AIDL, Apache-2.0). Every map keeps its camera, markers and
 * shapes here; the platform's map (MapKit on iPhone, see Extras.MapSurface) mirrors them and reports taps and gestures.
 * No Google Maps API key or billing is needed. Street View, tile and ground overlays, custom JSON map styles and
 * custom info-window views have no MapKit counterpart here and are named in the run's notes.
 */
public final class Maps {
    private Maps() {}
    static final String I = "com.google.android.gms.maps.internal.", MI = "com.google.android.gms.maps.model.internal.";
    private static Handler sMain;
    static Handler main() { synchronized (Maps.class) { if (sMain == null) sMain = new Handler(Looper.getMainLooper()); return sMain; } }
    static boolean onMain() { return Looper.myLooper() == Looper.getMainLooper(); }

    // ---------------------------------------------------------------- IObjectWrapper
    /** our side of com.google.android.gms.dynamic.IObjectWrapper: one private field, which is how the app's
     *  ObjectWrapper.unwrap reads a wrapper it didn't make */
    static final class Wrap extends Binder {
        private final Object o;
        Wrap(Object o) { super("com.google.android.gms.dynamic.IObjectWrapper"); this.o = o; }
        Object get() { return o; }
    }
    static IBinder wrap(Object o) { return new Wrap(o); }
    /** the object inside the app's ObjectWrapper (or ours) */
    static Object unwrap(IBinder b) {
        if (b == null) return null;
        if (b instanceof Wrap) return ((Wrap) b).get();
        Field one = null; int n = 0;
        for (Field f : b.getClass().getDeclaredFields()) if (!f.isSynthetic() && !Modifier.isStatic(f.getModifiers())) { n++; one = f; }
        if (n != 1) { Droid.log("droid-gms: maps: can't unwrap " + b.getClass().getName()); return null; }
        try { one.setAccessible(true); return one.get(b); } catch (Exception e) { Droid.log("droid-gms: maps: unwrap failed: " + e); return null; }
    }

    // ---------------------------------------------------------------- parcels
    static double[] latLng(SafeParcel.R r) { return r == null ? null : new double[] { r.d(2, 0), r.d(3, 0) }; }
    static double[] readLatLng(Parcel d) { return latLng(SafeParcel.readIn(d)); }
    static void writeLatLng(SafeParcel.W w, double lat, double lng) { w.d(2, lat).d(3, lng); }
    /** a LatLng return value (or a nested one when id >= 0) */
    static void retLatLng(Parcel r, double lat, double lng) { r.writeNoException(); r.writeInt(1); SafeParcel.W w = new SafeParcel.W(r); writeLatLng(w, lat, lng); w.end(); }
    static List<double[]> readPoints(Parcel d) {
        int n = d.readInt(); if (n < 0) return null;
        List<double[]> out = new ArrayList<double[]>(n);
        for (int k = 0; k < n; k++) { double[] p = readLatLng(d); if (p != null) out.add(p); }
        return out;
    }
    static List<double[]> points(List<SafeParcel.R> l) {
        List<double[]> out = new ArrayList<double[]>();
        if (l != null) for (SafeParcel.R r : l) if (r != null) out.add(latLng(r));
        return out;
    }
    static void retPoints(Parcel r, List<double[]> pts) {
        r.writeNoException(); r.writeInt(pts.size());
        for (double[] p : pts) { r.writeInt(1); SafeParcel.W w = new SafeParcel.W(r); writeLatLng(w, p[0], p[1]); w.end(); }
    }
    static double[] flat(List<double[]> pts) { double[] a = new double[pts.size() * 2]; for (int k = 0; k < pts.size(); k++) { a[2 * k] = pts.get(k)[0]; a[2 * k + 1] = pts.get(k)[1]; } return a; }
    /** polygon holes: a list of lists of the app's LatLng objects */
    static double[][] holes(List<?> hs) {
        if (hs == null) return null;
        List<double[]> out = new ArrayList<double[]>();
        for (Object h : hs) {
            if (!(h instanceof List)) continue;
            List<double[]> pts = new ArrayList<double[]>();
            for (Object o : (List<?>) h) if (o instanceof Parcelable) { try { pts.add(latLng(SafeParcel.of((Parcelable) o))); } catch (RuntimeException e) { /* skip */ } }
            if (pts.size() >= 3) out.add(flat(pts));
        }
        return out.toArray(new double[0][]);
    }
    static Bundle inBundle(Parcel d) { return d.readInt() != 0 ? Bundle.CREATOR.createFromParcel(d) : null; }
    static void ret(Parcel r) { r.writeNoException(); }
    static void ret(Parcel r, int v) { r.writeNoException(); r.writeInt(v); }
    static void ret(Parcel r, boolean v) { r.writeNoException(); r.writeInt(v ? 1 : 0); }
    static void ret(Parcel r, float v) { r.writeNoException(); r.writeFloat(v); }
    static void ret(Parcel r, double v) { r.writeNoException(); r.writeDouble(v); }
    static void ret(Parcel r, String v) { r.writeNoException(); r.writeString(v); }
    static void ret(Parcel r, IBinder v) { r.writeNoException(); r.writeStrongBinder(v); }
    static boolean bool(Parcel d) { return d.readInt() != 0; }

    /** call one of the app's listeners: data starts with the interface token; returns the reply past its exception
     *  header, or null if the listener is missing or threw (logged; the app goes on) */
    static Parcel tell(IBinder cb, String iface, int code, Parcel data) {
        if (cb == null) return null;
        Parcel r = Parcel.obtain();
        try { cb.transact(code, data, r, 0); r.readException(); return r; }
        catch (Throwable t) { Droid.log("droid-gms: maps: the app's " + iface.substring(iface.lastIndexOf('.') + 1) + " failed: " + t); return null; }
    }
    static Parcel out(String iface) { Parcel p = Parcel.obtain(); p.writeInterfaceToken(iface); return p; }
    static void call0(IBinder cb, String iface) { if (cb != null) tell(cb, iface, 1, out(iface)); }

    // ---------------------------------------------------------------- ICreator
    /** what the app's Maps library loads by name (as com.google.android.gms.maps.internal.CreatorImpl) */
    public static class Creator extends Aidl {
        public Creator() { super(I + "ICreator"); Gms.flag("Google Maps drawn with Apple Maps (MapKit): no Google Maps API key or Maps billing needed"); }
        boolean call(int code, Parcel d, Parcel r) {
            switch (code) {
                case 1: d.readStrongBinder(); ret(r); return true;                                       // init
                case 6: d.readStrongBinder(); d.readInt(); ret(r); return true;                          // initV2
                case 2: ret(r, new FragmentDelegate(unwrap(d.readStrongBinder()))); return true;          // newMapFragmentDelegate
                case 3: { Object c = unwrap(d.readStrongBinder()); SafeParcel.R o = SafeParcel.readIn(d); ret(r, new ViewDelegate((Context) c, o)); return true; }
                case 4: ret(r, new CameraFactory()); return true;
                case 5: ret(r, new IconFactory()); return true;
                case 7: case 8: Gms.flag("Street View: not available on iPhone (Apple's Look Around has no equivalent here)"); return false;
                case 9: ret(r, 2); return true;                                                          // getRendererType: LATEST
                case 10: d.readStrongBinder(); d.readInt(); ret(r); return true;                         // logInitialization
                case 11: d.readStrongBinder(); ret(r); return true;                                      // init with the app's Context (LATEST renderer)
            }
            return false;
        }
    }

    // ---------------------------------------------------------------- MapView / MapFragment
    static final class ViewDelegate extends Aidl {
        final MapImpl map;
        ViewDelegate(Context c, SafeParcel.R options) { super(I + "IMapViewDelegate"); map = new MapImpl(c, options); }
        boolean call(int code, Parcel d, Parcel r) {
            switch (code) {
                case 1: ret(r, map); return true;
                case 2: map.onCreate(inBundle(d)); ret(r); return true;
                case 3: case 4: case 6: case 12: case 13: ret(r); return true;    // resume, pause, low memory, start, stop
                case 5: map.onDestroy(); ret(r); return true;
                case 7: { Bundle b = inBundle(d); map.save(b); r.writeNoException(); if (b != null) { r.writeInt(1); b.writeToParcel(r, 0); } else r.writeInt(0); return true; }
                case 8: ret(r, wrap(map.host)); return true;
                case 9: map.getMapAsync(d.readStrongBinder()); ret(r); return true;
                case 10: inBundle(d); ret(r); return true;
                case 11: ret(r); return true;
            }
            return false;
        }
    }
    static final class FragmentDelegate extends Aidl {
        Object activity; SafeParcel.R options; MapImpl map; final List<IBinder> waiting = new ArrayList<IBinder>();
        FragmentDelegate(Object activity) { super(I + "IMapFragmentDelegate"); this.activity = activity; }
        MapImpl map(Object ctx) {
            if (map == null) {
                Context c = ctx instanceof Context ? (Context) ctx : activity instanceof Context ? (Context) activity : null;
                if (c == null) return null;
                map = new MapImpl(c, options);
                for (IBinder cb : waiting) map.getMapAsync(cb);
                waiting.clear();
            }
            return map;
        }
        boolean call(int code, Parcel d, Parcel r) {
            switch (code) {
                case 1: { MapImpl m = map(null); r.writeNoException(); r.writeStrongBinder(m); return true; }
                case 2: { Object a = unwrap(d.readStrongBinder()); if (a != null) activity = a; SafeParcel.R o = SafeParcel.readIn(d); if (o != null) options = o; inBundle(d); ret(r); return true; }
                case 3: { Bundle b = inBundle(d); options = MapImpl.optionsFrom(b, options); if (map != null) map.onCreate(b); else pendingState = b; ret(r); return true; }
                case 4: {
                    Object inflater = unwrap(d.readStrongBinder()), container = unwrap(d.readStrongBinder()); inBundle(d);
                    Object ctx = container instanceof View ? ((View) container).getContext() : inflater instanceof android.view.LayoutInflater ? ((android.view.LayoutInflater) inflater).getContext() : activity;
                    MapImpl m = map(ctx);
                    if (m != null && pendingState != null) { m.onCreate(pendingState); pendingState = null; }
                    if (m != null) m.detachHost();
                    ret(r, m == null ? null : wrap(m.host)); return true;
                }
                case 5: case 6: case 7: case 9: case 15: case 16: ret(r); return true;  // resume, pause, destroyView, low memory, start, stop
                case 8: if (map != null) map.onDestroy(); ret(r); return true;
                case 10: { Bundle b = inBundle(d); if (map != null) map.save(b); r.writeNoException(); if (b != null) { r.writeInt(1); b.writeToParcel(r, 0); } else r.writeInt(0); return true; }
                case 11: ret(r, map != null && map.ready); return true;
                case 12: { IBinder cb = d.readStrongBinder(); if (map != null) map.getMapAsync(cb); else waiting.add(cb); ret(r); return true; }
                case 13: inBundle(d); ret(r); return true;
                case 14: ret(r); return true;
            }
            return false;
        }
        Bundle pendingState;
    }

    // ---------------------------------------------------------------- CameraUpdateFactory
    /** a CameraUpdate: one of the factory's moves, applied to the camera when the app moves or animates */
    static final class Cam {
        final int kind; double lat, lng, sLat, wLng, nLat, eLng; float zoom, tilt, bearing, x, y; int pad, w, h; boolean keepZoom = true;
        Cam(int kind) { this.kind = kind; }
    }
    static final class CameraFactory extends Aidl {
        CameraFactory() { super(I + "ICameraUpdateFactoryDelegate"); }
        boolean call(int code, Parcel d, Parcel r) {
            Cam c;
            switch (code) {
                case 1: c = new Cam(0); break;
                case 2: c = new Cam(1); break;
                case 3: c = new Cam(2); c.x = d.readFloat(); c.y = d.readFloat(); break;
                case 4: c = new Cam(3); c.zoom = d.readFloat(); break;
                case 5: c = new Cam(4); c.zoom = d.readFloat(); break;
                case 6: c = new Cam(5); c.zoom = d.readFloat(); c.x = d.readInt(); c.y = d.readInt(); break;
                case 7: { SafeParcel.R p = SafeParcel.readIn(d); c = new Cam(6); double[] t = latLng(p == null ? null : p.obj(2));
                    if (t != null) { c.lat = t[0]; c.lng = t[1]; } c.zoom = p == null ? 2 : p.fl(3, 2); c.tilt = p == null ? 0 : p.fl(4, 0); c.bearing = p == null ? 0 : p.fl(5, 0); break; }
                case 8: { double[] t = readLatLng(d); c = new Cam(7); if (t != null) { c.lat = t[0]; c.lng = t[1]; } break; }
                case 9: { double[] t = readLatLng(d); c = new Cam(8); if (t != null) { c.lat = t[0]; c.lng = t[1]; } c.zoom = d.readFloat(); break; }
                case 10: case 11: {
                    SafeParcel.R b = SafeParcel.readIn(d); c = new Cam(code == 10 ? 9 : 10);
                    double[] sw = latLng(b == null ? null : b.obj(2)), ne = latLng(b == null ? null : b.obj(3));
                    if (sw != null && ne != null) { c.sLat = sw[0]; c.wLng = sw[1]; c.nLat = ne[0]; c.eLng = ne[1]; }
                    if (code == 11) { c.w = d.readInt(); c.h = d.readInt(); }
                    c.pad = d.readInt(); break;
                }
                default: return false;
            }
            ret(r, wrap(c)); return true;
        }
    }

    // ---------------------------------------------------------------- BitmapDescriptorFactory
    /** a BitmapDescriptor: the standard pin in a hue, or a picture resolved when the marker is drawn */
    static final class Icon {
        final int kind; final float hue; final Object src;
        Icon(int kind, float hue, Object src) { this.kind = kind; this.hue = hue; this.src = src; }
        private Bitmap bmp; private boolean tried;
        Bitmap bitmap(Context c) {
            if (tried) return bmp; tried = true;
            try {
                switch (kind) {
                    case 1: bmp = BitmapFactory.decodeResource(c.getResources(), (Integer) src); break;
                    case 2: { InputStream in = c.getAssets().open((String) src); try { bmp = BitmapFactory.decodeStream(in); } finally { in.close(); } break; }
                    case 3: bmp = BitmapFactory.decodeFile(new java.io.File(c.getFilesDir(), (String) src).getPath()); break;
                    case 6: bmp = (Bitmap) src; break;
                    case 7: bmp = BitmapFactory.decodeFile((String) src); break;
                }
            } catch (Exception e) { Droid.log("droid-gms: maps: marker picture " + src + " couldn't be read: " + e); }
            return bmp;
        }
        int color() { return MapMath.hue(hue); }
    }
    static final class IconFactory extends Aidl {
        IconFactory() { super(MI + "IBitmapDescriptorFactoryDelegate"); }
        boolean call(int code, Parcel d, Parcel r) {
            Icon i;
            switch (code) {
                case 1: i = new Icon(1, 0, d.readInt()); break;
                case 2: i = new Icon(2, 0, d.readString()); break;
                case 3: i = new Icon(3, 0, d.readString()); break;
                case 4: i = new Icon(4, 0, null); break;
                case 5: i = new Icon(5, d.readFloat(), null); break;
                case 6: i = new Icon(6, 0, d.readInt() != 0 ? Bitmap.CREATOR.createFromParcel(d) : null); break;
                case 7: i = new Icon(7, 0, d.readString()); break;
                default: return false;
            }
            ret(r, wrap(i)); return true;
        }
    }

    // ---------------------------------------------------------------- the map
    static final class MapImpl extends Aidl implements Extras.MapSink {
        final Context ctx; final Host host; Extras.MapSurface ns;
        double lat, lng, zoom = 2, tilt, bearing;
        int type = 1; boolean traffic, indoor = true, myLoc, buildings = true, liteMode;
        float minPref = -1, maxPref = -1; double[] boundsPref;
        final int[] pad = new int[4];
        boolean ready, loaded, destroyed;
        final List<IBinder> waiting = new ArrayList<IBinder>();
        final Map<Integer, Shape> shapes = new LinkedHashMap<Integer, Shape>();
        int nextId;
        // listeners (the app's binders)
        IBinder onClick, onLongClick, onMarkerClick, onMarkerDrag, onInfoClick, onCameraChange, onMoveStarted, onMove, onMoveCanceled, onIdle, onLoaded,
                onPolylineClick, onPolygonClick, onCircleClick, onMyLocationButton, onMyLocationClick, onMyLocationChange;
        // camera movement
        boolean moving; int moveReason; IBinder animCb; int animToken;
        final Ui ui = new Ui(); final Proj proj = new Proj();

        MapImpl(Context c, SafeParcel.R o) {
            super(I + "IGoogleMapDelegate");
            ctx = c; host = new Host(c);
            applyOptions(o);
        }
        void applyOptions(SafeParcel.R o) {
            if (o == null) return;
            type = o.i(4, type);
            double[] t = latLng(o.has(5) && o.obj(5) != null ? o.obj(5).obj(2) : null);
            if (t != null) { SafeParcel.R cp = o.obj(5); lat = t[0]; lng = t[1]; zoom = cp.fl(3, 2); tilt = cp.fl(4, 0); bearing = cp.fl(5, 0); }
            int v;
            if ((v = o.i(6, -1)) >= 0) ui.zoomControls = v == 1;
            if ((v = o.i(7, -1)) >= 0) ui.compass = v == 1;
            if ((v = o.i(8, -1)) >= 0) ui.scroll = v == 1;
            if ((v = o.i(9, -1)) >= 0) ui.zoom = v == 1;
            if ((v = o.i(10, -1)) >= 0) ui.tilt = v == 1;
            if ((v = o.i(11, -1)) >= 0) ui.rotate = v == 1;
            if ((v = o.i(12, -1)) >= 0) liteMode = v == 1;
            if ((v = o.i(14, -1)) >= 0) ui.toolbar = v == 1;
            if (o.has(16)) minPref = o.fl(16, -1);
            if (o.has(17)) maxPref = o.fl(17, -1);
            if (liteMode) { ui.scroll = ui.zoom = ui.tilt = ui.rotate = false; }
        }
        /** a fragment's options travel in its arguments bundle as "MapOptions" */
        static SafeParcel.R optionsFrom(Bundle b, SafeParcel.R def) {
            if (b == null) return def;
            try { Object o = b.get("MapOptions"); if (o instanceof Parcelable) return SafeParcel.of((Parcelable) o); } catch (RuntimeException e) { /* not ours */ }
            return def;
        }
        void onCreate(Bundle b) {
            SafeParcel.R o = optionsFrom(b, null); if (o != null) applyOptions(o);
            double[] c = b == null ? null : b.getDoubleArray("lab.maps.camera");
            if (c != null && c.length == 5) { lat = c[0]; lng = c[1]; zoom = c[2]; tilt = c[3]; bearing = c[4]; pushCamera(0); }
        }
        void save(Bundle b) { if (b == null) return; if (moving) readNative(); b.putDoubleArray("lab.maps.camera", new double[] { lat, lng, zoom, tilt, bearing }); }
        void onDestroy() { destroyed = true; release(); }
        void detachHost() { if (host.getParent() instanceof android.view.ViewGroup) ((android.view.ViewGroup) host.getParent()).removeView(host); }
        void release() { if (ns != null) { Extras.MapSurface s = ns; ns = null; s.release(); } }

        // ---- the view the app puts on screen; the platform's map lives inside it ----
        final class Host extends View {
            Host(Context c) { super(c); }
            @Override protected void onAttachedToWindow() { super.onAttachedToWindow(); post(new Runnable() { public void run() { attach(); } }); }
            @Override protected void onSizeChanged(int w, int h, int ow, int oh) { super.onSizeChanged(w, h, ow, oh); if (ns == null) attach(); else pushCamera(0); }
            @Override protected void onDetachedFromWindow() { release(); super.onDetachedFromWindow(); }
        }
        float density() { return ctx.getResources().getDisplayMetrics().density; }
        void attach() {
            if (ns != null || destroyed || !host.isAttachedToWindow() || host.getWidth() <= 0 || host.getHeight() <= 0) return;
            Extras x = Gms.ex();
            ns = x == null ? null : x.map(host, this);
            if (ns == null) Gms.flag("maps: this platform has no map to draw on (the app's map stays blank)");
            else {
                pushSettings();
                pushCamera(0);
                for (Shape s : shapes.values()) s.show();
                ns.info(-1, onInfoClick != null);
            }
            becomeReady();
        }
        void becomeReady() {
            if (ready || destroyed) return;
            ready = true;
            final List<IBinder> cbs = new ArrayList<IBinder>(waiting); waiting.clear();
            for (IBinder cb : cbs) mapReady(cb);
            if (ns == null) mapLoaded();
        }
        void mapReady(final IBinder cb) {
            main().post(new Runnable() { public void run() {
                Parcel p = out(I + "IOnMapReadyCallback"); p.writeStrongBinder(MapImpl.this); tell(cb, I + "IOnMapReadyCallback", 1, p);
            } });
        }
        void getMapAsync(IBinder cb) {
            if (cb == null) return;
            if (ready) { mapReady(cb); return; }
            waiting.add(cb);
            // a map that is never put on screen still becomes ready (its projection then uses the view's own size)
            main().postDelayed(new Runnable() { public void run() { if (!ready && ns == null) becomeReady(); } }, 1000);
        }
        void mapLoaded() {
            if (loaded) return; loaded = true;
            final IBinder cb = onLoaded; onLoaded = null;
            if (cb != null) main().post(new Runnable() { public void run() { call0(cb, I + "IOnMapLoadedCallback"); } });
        }

        // ---- settings to the platform's map ----
        void pushSettings() {
            if (ns == null) return;
            ns.type(type);
            ns.gestures(ui.scroll, ui.zoom, ui.rotate, ui.tilt);
            ns.options(ui.compass, myLoc, traffic, buildings, true);
            ns.zoomRange(minZoom(), maxZoom());
        }
        float minZoom() { return minPref >= 0 ? Math.max(2, minPref) : 2; }
        float maxZoom() { return maxPref >= 0 ? Math.min(21, maxPref) : 21; }

        // ---- the camera; (lat, lng) is the target, at the middle of the area inside the padding ----
        float cx() { return (host.getWidth() + pad[0] - pad[2]) / 2f; }
        float cy() { return (host.getHeight() + pad[1] - pad[3]) / 2f; }
        /** send the camera to the platform's map (its middle is the view's middle, so padding moves it) */
        void pushCamera(int ms) {
            if (ns == null || !onMain()) return;
            double[] c = new double[2];
            MapMath.fromScreen(host.getWidth() / 2f, host.getHeight() / 2f, lat, lng, zoom, bearing, cx(), cy(), density(), c);
            ns.camera(c[0], c[1], zoom, tilt, bearing, ms);
        }
        /** read the camera back after the person moved the map */
        void readNative() {
            if (ns == null || !onMain()) return;
            double[] c = new double[5]; ns.camera(c);
            zoom = c[2]; tilt = c[3]; bearing = c[4];
            double[] t = new double[2];
            MapMath.fromScreen(cx(), cy(), c[0], c[1], zoom, bearing, host.getWidth() / 2f, host.getHeight() / 2f, density(), t);
            lat = t[0]; lng = t[1];
        }
        void startMove(int reason) {
            moveReason = reason;
            if (moving) return;
            moving = true;
            if (onMoveStarted != null) { Parcel p = out(I + "IOnCameraMoveStartedListener"); p.writeInt(reason); tell(onMoveStarted, I + "IOnCameraMoveStartedListener", 1, p); }
        }
        void finishMove() {
            moving = false;
            if (onMove != null) call0(onMove, I + "IOnCameraMoveListener");
            if (onCameraChange != null) { Parcel p = out(I + "IOnCameraChangeListener"); p.writeInt(1); writeCamera(p); tell(onCameraChange, I + "IOnCameraChangeListener", 1, p); }
            IBinder cb = animCb; animCb = null;
            if (cb != null) tell(cb, I + "ICancelableCallback", 1, out(I + "ICancelableCallback"));
            if (onIdle != null) call0(onIdle, I + "IOnCameraIdleListener");
        }
        void cancelMove() {
            animToken++;
            IBinder cb = animCb; animCb = null;
            if (cb != null) tell(cb, I + "ICancelableCallback", 2, out(I + "ICancelableCallback"));
            if (moving && onMoveCanceled != null) call0(onMoveCanceled, I + "IOnCameraMoveCanceledListener");
        }
        /** move the camera for the app (reason 3) or for the map's own behaviour (reason 2) */
        void moveTo(double[] cam, int ms, int reason, IBinder cb) {
            cancelMove();
            if (cam == null) { if (cb != null) tell(cb, I + "ICancelableCallback", 2, out(I + "ICancelableCallback")); return; }
            lat = Math.max(-MapMath.MAX_LAT, Math.min(MapMath.MAX_LAT, cam[0])); lng = MapMath.wrap(cam[1]);
            zoom = Math.max(minZoom(), Math.min(maxZoom(), cam[2]));
            tilt = Math.max(0, Math.min(zoom < 10 ? 30 + (zoom - 2) * 15 / 8 : zoom < 14 ? 45 + (zoom - 10) * 22.5 / 4 : 67.5, cam[3]));
            bearing = ((cam[4] % 360) + 360) % 360;
            if (boundsPref != null) { lat = Math.max(boundsPref[0], Math.min(boundsPref[2], lat)); if (boundsPref[1] <= boundsPref[3]) lng = Math.max(boundsPref[1], Math.min(boundsPref[3], lng)); }
            animCb = cb;
            startMove(reason);
            pushCamera(ms);
            final int token = animToken;
            main().postDelayed(new Runnable() { public void run() { if (token == animToken && moving) finishMove(); } }, Math.max(0, ms));
        }
        double[] apply(Cam c) {
            if (c == null) return null;
            double[] now = { lat, lng, zoom, tilt, bearing };
            float d = density();
            switch (c.kind) {
                case 0: now[2] += 1; break;
                case 1: now[2] -= 1; break;
                case 2: { double[] t = new double[2]; MapMath.fromScreen(cx() + c.x, cy() + c.y, lat, lng, zoom, bearing, cx(), cy(), d, t); now[0] = t[0]; now[1] = t[1]; break; }
                case 3: now[2] = c.zoom; break;
                case 4: now[2] += c.zoom; break;
                case 5: {
                    double[] p = new double[2]; MapMath.fromScreen(c.x, c.y, lat, lng, zoom, bearing, cx(), cy(), d, p);
                    double z2 = Math.max(minZoom(), Math.min(maxZoom(), zoom + c.zoom)); double[] t = new double[2];
                    MapMath.fromScreen(2 * cx() - c.x, 2 * cy() - c.y, p[0], p[1], z2, bearing, cx(), cy(), d, t);
                    now[0] = t[0]; now[1] = t[1]; now[2] = z2; break;
                }
                case 6: now[0] = c.lat; now[1] = c.lng; now[2] = c.zoom; now[3] = c.tilt; now[4] = c.bearing; break;
                case 7: now[0] = c.lat; now[1] = c.lng; break;
                case 8: now[0] = c.lat; now[1] = c.lng; now[2] = c.zoom; break;
                case 9: case 10: {
                    int w = c.kind == 10 ? c.w : host.getWidth() - pad[0] - pad[2], h = c.kind == 10 ? c.h : host.getHeight() - pad[1] - pad[3];
                    if (c.kind == 9 && (host.getWidth() <= 0 || host.getHeight() <= 0))
                        throw new IllegalStateException("Error using newLatLngBounds(LatLngBounds, int): Map size can't be 0. Most likely, layout has not yet occured for the map view.  Either wait until layout has occurred or use newLatLngBounds(LatLngBounds, int, int, int) which allows you to specify the map's dimensions.");
                    double[] f = MapMath.fit(c.sLat, c.wLng, c.nLat, c.eLng, Math.max(1, w - 2 * c.pad) / d, Math.max(1, h - 2 * c.pad) / d);
                    now[0] = f[0]; now[1] = f[1]; now[2] = f[2]; now[3] = 0; now[4] = 0; break;
                }
            }
            return now;
        }
        void writeCamera(Parcel p) {
            SafeParcel.W w = new SafeParcel.W(p);
            SafeParcel.W t = w.obj(2); writeLatLng(t, lat, lng); t.end();
            w.fl(3, (float) zoom).fl(4, (float) tilt).fl(5, (float) bearing).end();
        }

        // ---- what the person does (from the platform's map) ----
        public void tapped(double la, double ln, boolean longPress) {
            IBinder l = longPress ? onLongClick : onClick; if (l == null) return;
            double[] t = new double[2]; t[0] = la; t[1] = ln;
            String iface = I + (longPress ? "IOnMapLongClickListener" : "IOnMapClickListener");
            Parcel p = out(iface); p.writeInt(1); SafeParcel.W w = new SafeParcel.W(p); writeLatLng(w, t[0], t[1]); w.end();
            tell(l, iface, 1, p);
        }
        public void markerTapped(int id) {
            Shape s = shapes.get(id);
            if (!(s instanceof Marker)) { clickShape(s); return; }
            Marker m = (Marker) s; boolean taken = false;
            if (onMarkerClick != null) {
                Parcel p = out(I + "IOnMarkerClickListener"); p.writeStrongBinder(m);
                Parcel r = tell(onMarkerClick, I + "IOnMarkerClickListener", 1, p);
                taken = r != null && r.readInt() != 0;
            }
            if (taken) { m.info = false; if (ns != null) ns.info(id, false); return; }
            // Google's default: centre on the marker and show its info window
            m.info = m.title != null || m.snippet != null;
            if (ns != null) ns.info(id, m.info);
            moveTo(new double[] { m.lat, m.lng, zoom, tilt, bearing }, 300, 2, null);
        }
        void clickShape(Shape s) {
            if (s == null || !s.clickable) return;
            IBinder l = s instanceof Polyline ? onPolylineClick : s instanceof Polygon ? onPolygonClick : onCircleClick;
            String iface = I + (s instanceof Polyline ? "IOnPolylineClickListener" : s instanceof Polygon ? "IOnPolygonClickListener" : "IOnCircleClickListener");
            if (l != null) { Parcel p = out(iface); p.writeStrongBinder(s); tell(l, iface, 1, p); }
        }
        public void markerDragged(int id, int phase, double la, double ln) {
            Shape s = shapes.get(id); if (!(s instanceof Marker)) return;
            Marker m = (Marker) s; m.lat = la; m.lng = ln;
            if (onMarkerDrag != null) { Parcel p = out(I + "IOnMarkerDragListener"); p.writeStrongBinder(m); tell(onMarkerDrag, I + "IOnMarkerDragListener", phase + 1, p); }
        }
        public void infoTapped(int id) {
            Shape s = shapes.get(id);
            if (s != null && onInfoClick != null) { Parcel p = out(I + "IOnInfoWindowClickListener"); p.writeStrongBinder(s); tell(onInfoClick, I + "IOnInfoWindowClickListener", 1, p); }
        }
        public void cameraStarted(boolean gesture) { if (gesture) { cancelMove(); readNative(); startMove(1); } }
        public void cameraMoved() { if (moving && moveReason == 1) readNative(); if (moving && onMove != null) call0(onMove, I + "IOnCameraMoveListener"); }
        public void cameraIdle() { if (moving && moveReason == 1) { readNative(); finishMove(); } }
        public void loaded() { mapLoaded(); }

        // ---- IGoogleMapDelegate (code = AIDL number + 1) ----
        boolean call(int code, Parcel d, Parcel r) {
            switch (code) {
                case 1: if (moving && moveReason == 1) readNative(); r.writeNoException(); r.writeInt(1); writeCamera(r); return true;
                case 2: ret(r, maxZoom()); return true;
                case 3: ret(r, minZoom()); return true;
                case 4: moveTo(apply((Cam) unwrap(d.readStrongBinder())), 0, 3, null); ret(r); return true;
                case 5: moveTo(apply((Cam) unwrap(d.readStrongBinder())), 400, 3, null); ret(r); return true;
                case 6: { Cam c = (Cam) unwrap(d.readStrongBinder()); moveTo(apply(c), 400, 3, d.readStrongBinder()); ret(r); return true; }
                case 7: { Cam c = (Cam) unwrap(d.readStrongBinder()); int ms = d.readInt(); moveTo(apply(c), ms, 3, d.readStrongBinder()); ret(r); return true; }
                case 8: if (moving && moveReason != 1) { readNative(); cancelMove(); moving = false; pushCamera(0); if (onIdle != null) call0(onIdle, I + "IOnCameraIdleListener"); } ret(r); return true;
                case 9: ret(r, add(new Polyline(SafeParcel.readIn(d)))); return true;
                case 10: ret(r, add(new Polygon(SafeParcel.readIn(d)))); return true;
                case 11: ret(r, add(new Marker(SafeParcel.readIn(d)))); return true;
                case 12: Gms.flag("maps: ground overlays (pictures laid on the map) aren't drawn on Apple Maps yet"); return false;
                case 13: Gms.flag("maps: tile overlays (the app's own map tiles) aren't drawn on Apple Maps yet"); return false;
                case 14: for (Integer id : new ArrayList<Integer>(shapes.keySet())) shapes.get(id).remove(); ret(r); return true;
                case 15: ret(r, type); return true;
                case 16: type = d.readInt(); if (type == 3) Gms.flag("maps: terrain map type shown as Apple's standard map"); if (ns != null) ns.type(type); ret(r); return true;
                case 17: ret(r, traffic); return true;
                case 18: traffic = bool(d); pushSettings(); ret(r); return true;
                case 19: ret(r, indoor); return true;
                case 20: indoor = bool(d); ret(r, true); return true;
                case 21: ret(r, myLoc); return true;
                case 22: {
                    boolean on = bool(d);
                    if (on && ctx.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != PackageManager.PERMISSION_GRANTED
                        && ctx.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != PackageManager.PERMISSION_GRANTED) {
                        r.writeException(new SecurityException("my location requires permission ACCESS_FINE_LOCATION or ACCESS_COARSE_LOCATION")); return true;
                    }
                    myLoc = on; pushSettings(); ret(r); return true;
                }
                case 23: {
                    double[] l = myLoc && Gms.ex() != null ? Gms.ex().lastLocation() : null;
                    r.writeNoException();
                    if (l == null) { r.writeInt(0); return true; }
                    android.location.Location loc = new android.location.Location("fused");
                    loc.setLatitude(l[0]); loc.setLongitude(l[1]); loc.setAltitude(l[2]); loc.setAccuracy((float) l[3]);
                    if (l[4] >= 0) loc.setSpeed((float) l[4]); if (l[5] >= 0) loc.setBearing((float) l[5]); loc.setTime((long) l[7]);
                    r.writeInt(1); loc.writeToParcel(r, 0); return true;
                }
                case 24: d.readStrongBinder(); Gms.flag("maps: custom location sources are ignored (Apple Maps shows iPhone's own location)"); ret(r); return true;
                case 25: ret(r, ui); return true;
                case 26: ret(r, proj); return true;
                case 27: onCameraChange = d.readStrongBinder(); ret(r); return true;
                case 28: onClick = d.readStrongBinder(); ret(r); return true;
                case 29: onLongClick = d.readStrongBinder(); ret(r); return true;
                case 30: onMarkerClick = d.readStrongBinder(); ret(r); return true;
                case 31: onMarkerDrag = d.readStrongBinder(); ret(r); return true;
                case 32: onInfoClick = d.readStrongBinder(); if (ns != null) ns.info(-1, onInfoClick != null); ret(r); return true;
                case 33: if (d.readStrongBinder() != null) Gms.flag("maps: custom info windows show as Apple's standard callout (title and snippet)"); ret(r); return true;
                case 35: ret(r, add(new Circle(SafeParcel.readIn(d)))); return true;
                case 36: onMyLocationChange = d.readStrongBinder(); ret(r); return true;
                case 37: onMyLocationButton = d.readStrongBinder(); ret(r); return true;
                case 38: case 71: Gms.flag("maps: map snapshots aren't available on Apple Maps here"); return false;
                case 39: for (int k = 0; k < 4; k++) pad[k] = d.readInt(); pushCamera(0); ret(r); return true;
                case 40: ret(r, buildings); return true;
                case 41: buildings = bool(d); pushSettings(); ret(r); return true;
                case 42: { IBinder cb = d.readStrongBinder(); if (loaded) { if (cb != null) call0(cb, I + "IOnMapLoadedCallback"); } else onLoaded = cb; ret(r); return true; }
                case 51: bool(d); ret(r); return true;                     // watermark
                case 54: onCreate(inBundle(d)); ret(r); return true;
                case 55: case 56: case 58: case 101: case 102: case 82: ret(r); return true;  // resume, pause, low memory, start, stop, exit ambient
                case 57: onDestroy(); ret(r); return true;
                case 59: ret(r, false); return true;
                case 60: { Bundle b = inBundle(d); save(b); r.writeNoException(); if (b != null) { r.writeInt(1); b.writeToParcel(r, 0); } else r.writeInt(0); return true; }
                case 61: { String s = d.readString(); host.setContentDescription(s); ret(r); return true; }
                case 81: inBundle(d); ret(r); return true;
                case 83: case 84: case 86: d.readStrongBinder(); ret(r); return true;  // ground overlay click, info long click, info close
                case 85: onPolygonClick = d.readStrongBinder(); ret(r); return true;
                case 87: onPolylineClick = d.readStrongBinder(); ret(r); return true;
                case 89: onCircleClick = d.readStrongBinder(); ret(r); return true;
                case 91: SafeParcel.readIn(d); Gms.flag("maps: custom JSON map styles aren't applied (Apple Maps has its own look)"); ret(r, false); return true;
                case 92: minPref = d.readFloat(); pushSettings(); ret(r); return true;
                case 93: maxPref = d.readFloat(); pushSettings(); ret(r); return true;
                case 94: minPref = maxPref = -1; pushSettings(); ret(r); return true;
                case 95: {
                    SafeParcel.R b = SafeParcel.readIn(d);
                    double[] sw = latLng(b == null ? null : b.obj(2)), ne = latLng(b == null ? null : b.obj(3));
                    boundsPref = sw == null || ne == null ? null : new double[] { sw[0], sw[1], ne[0], ne[1] }; ret(r); return true;
                }
                case 96: onMoveStarted = d.readStrongBinder(); ret(r); return true;
                case 97: onMove = d.readStrongBinder(); ret(r); return true;
                case 98: onMoveCanceled = d.readStrongBinder(); ret(r); return true;
                case 99: onIdle = d.readStrongBinder(); ret(r); return true;
                case 107: onMyLocationClick = d.readStrongBinder(); ret(r); return true;
            }
            return false;
        }

        // ---- markers and shapes ----
        Shape add(Shape s) { shapes.put(s.id, s); s.show(); return s; }

        abstract class Shape extends Aidl {
            final int id = nextId++; IBinder tag; boolean visible = true, clickable; float z;
            Shape(String iface) { super(iface); }
            abstract String prefix();
            abstract void draw(Extras.MapSurface s);
            void show() { if (ns != null && onMain()) draw(ns); }
            void remove() { shapes.remove(id); if (ns != null) ns.remove(id); }
            /** the calls every shape shares: remove, getId, equalsRemote, hashCodeRemote, setTag, getTag */
            boolean common(int what, Parcel d, Parcel r) {
                switch (what) {
                    case 0: remove(); ret(r); return true;
                    case 1: ret(r, prefix() + id); return true;
                    case 2: ret(r, d.readStrongBinder() == this); return true;
                    case 3: ret(r, id); return true;
                    case 4: tag = d.readStrongBinder(); ret(r); return true;
                    case 5: ret(r, tag); return true;
                }
                return false;
            }
        }
        final class Marker extends Shape {
            double lat, lng; String title, snippet; Icon icon; float au = 0.5f, av = 1f, alpha = 1, rotation; boolean draggable, flat, info;
            Marker(SafeParcel.R o) {
                super(MI + "IMarkerDelegate");
                if (o == null) return;
                double[] p = latLng(o.obj(2)); if (p != null) { lat = p[0]; lng = p[1]; }
                title = o.s(3); snippet = o.s(4);
                Object ic = o.has(5) ? unwrap(o.binder(5)) : null; if (ic instanceof Icon) icon = (Icon) ic;
                au = o.fl(6, 0.5f); av = o.fl(7, 1f); draggable = o.b(8, false); visible = o.b(9, true); flat = o.b(10, false);
                rotation = o.fl(11, 0); alpha = o.fl(14, 1); z = o.fl(15, 0);
            }
            String prefix() { return "m"; }
            void draw(Extras.MapSurface s) {
                Bitmap b = icon == null ? null : icon.bitmap(ctx);
                s.marker(id, lat, lng, title, snippet, icon != null && b == null ? icon.color() : MapMath.hue(0), b, au, av, alpha, rotation, visible, draggable, z);
                if (info) s.info(id, true);
            }
            boolean call(int code, Parcel d, Parcel r) {
                switch (code) {
                    case 1: return common(0, d, r);
                    case 2: return common(1, d, r);
                    case 3: { double[] p = readLatLng(d); if (p != null) { lat = p[0]; lng = p[1]; show(); } ret(r); return true; }
                    case 4: retLatLng(r, lat, lng); return true;
                    case 5: title = d.readString(); show(); ret(r); return true;
                    case 6: ret(r, title); return true;
                    case 7: snippet = d.readString(); show(); ret(r); return true;
                    case 8: ret(r, snippet); return true;
                    case 9: draggable = bool(d); show(); ret(r); return true;
                    case 10: ret(r, draggable); return true;
                    case 11: info = true; if (ns != null) ns.info(id, true); ret(r); return true;
                    case 12: info = false; if (ns != null) ns.info(id, false); ret(r); return true;
                    case 13: ret(r, info); return true;
                    case 14: visible = bool(d); show(); ret(r); return true;
                    case 15: ret(r, visible); return true;
                    case 16: return common(2, d, r);
                    case 17: return common(3, d, r);
                    case 18: { Object ic = unwrap(d.readStrongBinder()); icon = ic instanceof Icon ? (Icon) ic : null; show(); ret(r); return true; }
                    case 19: au = d.readFloat(); av = d.readFloat(); show(); ret(r); return true;
                    case 20: flat = bool(d); ret(r); return true;
                    case 21: ret(r, flat); return true;
                    case 22: rotation = d.readFloat(); show(); ret(r); return true;
                    case 23: ret(r, rotation); return true;
                    case 24: d.readFloat(); d.readFloat(); ret(r); return true;
                    case 25: alpha = d.readFloat(); show(); ret(r); return true;
                    case 26: ret(r, alpha); return true;
                    case 27: z = d.readFloat(); show(); ret(r); return true;
                    case 28: ret(r, z); return true;
                    case 29: return common(4, d, r);
                    case 30: return common(5, d, r);
                }
                return false;
            }
        }
        final class Polyline extends Shape {
            List<double[]> pts = new ArrayList<double[]>(); float width = 10; int color = 0xFF000000; boolean geodesic;
            Polyline(SafeParcel.R o) {
                super(MI + "IPolylineDelegate");
                if (o == null) return;
                pts = points(o.objs(2)); width = o.fl(3, 10); color = o.i(4, 0xFF000000); z = o.fl(5, 0); visible = o.b(6, true); geodesic = o.b(7, false); clickable = o.b(8, false);
                if (o.has(12) && o.objs(12) != null && !o.objs(12).isEmpty()) Gms.flag("maps: dashed line patterns drawn as solid lines");
            }
            String prefix() { return "pl"; }
            void draw(Extras.MapSurface s) { s.line(id, flat(pts), color, width, geodesic, visible, z); }
            boolean call(int code, Parcel d, Parcel r) {
                switch (code) {
                    case 1: return common(0, d, r);
                    case 2: return common(1, d, r);
                    case 3: { List<double[]> p = readPoints(d); if (p != null) pts = p; show(); ret(r); return true; }
                    case 4: retPoints(r, pts); return true;
                    case 5: width = d.readFloat(); show(); ret(r); return true;
                    case 6: ret(r, width); return true;
                    case 7: color = d.readInt(); show(); ret(r); return true;
                    case 8: ret(r, color); return true;
                    case 9: z = d.readFloat(); show(); ret(r); return true;
                    case 10: ret(r, z); return true;
                    case 11: visible = bool(d); show(); ret(r); return true;
                    case 12: ret(r, visible); return true;
                    case 13: geodesic = bool(d); show(); ret(r); return true;
                    case 14: ret(r, geodesic); return true;
                    case 15: return common(2, d, r);
                    case 16: return common(3, d, r);
                    case 17: clickable = bool(d); ret(r); return true;
                    case 18: ret(r, clickable); return true;
                    case 19: case 21: SafeParcel.readIn(d); ret(r); return true;                // caps: drawn round
                    case 20: case 22: r.writeNoException(); r.writeInt(0); return true;
                    case 23: d.readInt(); ret(r); return true;
                    case 24: ret(r, 0); return true;
                    case 25: if (d.readInt() > 0) Gms.flag("maps: dashed line patterns drawn as solid lines"); ret(r); return true;
                    case 26: r.writeNoException(); r.writeInt(-1); return true;
                    case 27: return common(4, d, r);
                    case 28: return common(5, d, r);
                }
                return false;
            }
        }
        final class Polygon extends Shape {
            List<double[]> pts = new ArrayList<double[]>(); List<?> holes; float width = 10; int stroke = 0xFF000000, fill; boolean geodesic;
            Polygon(SafeParcel.R o) {
                super(MI + "IPolygonDelegate");
                if (o == null) return;
                pts = points(o.objs(2));
                try { holes = o.list(3, ctx.getClassLoader()); } catch (RuntimeException e) { Gms.flag("maps: polygon holes couldn't be read (" + e + ")"); }
                width = o.fl(4, 10); stroke = o.i(5, 0xFF000000); fill = o.i(6, 0); z = o.fl(7, 0); visible = o.b(8, true); geodesic = o.b(9, false); clickable = o.b(10, false);
            }
            String prefix() { return "pg"; }
            void draw(Extras.MapSurface s) { s.polygon(id, flat(pts), holes(holes), stroke, fill, width, geodesic, visible, z); }
            boolean call(int code, Parcel d, Parcel r) {
                switch (code) {
                    case 1: return common(0, d, r);
                    case 2: return common(1, d, r);
                    case 3: { List<double[]> p = readPoints(d); if (p != null) pts = p; show(); ret(r); return true; }
                    case 4: retPoints(r, pts); return true;
                    case 5: holes = d.readArrayList(ctx.getClassLoader()); show(); ret(r); return true;
                    case 6: r.writeNoException(); r.writeList(holes == null ? new ArrayList<Object>() : holes); return true;
                    case 7: width = d.readFloat(); show(); ret(r); return true;
                    case 8: ret(r, width); return true;
                    case 9: stroke = d.readInt(); show(); ret(r); return true;
                    case 10: ret(r, stroke); return true;
                    case 11: fill = d.readInt(); show(); ret(r); return true;
                    case 12: ret(r, fill); return true;
                    case 13: z = d.readFloat(); show(); ret(r); return true;
                    case 14: ret(r, z); return true;
                    case 15: visible = bool(d); show(); ret(r); return true;
                    case 16: ret(r, visible); return true;
                    case 17: geodesic = bool(d); show(); ret(r); return true;
                    case 18: ret(r, geodesic); return true;
                    case 19: return common(2, d, r);
                    case 20: return common(3, d, r);
                    case 21: clickable = bool(d); ret(r); return true;
                    case 22: ret(r, clickable); return true;
                    case 23: d.readInt(); ret(r); return true;
                    case 24: ret(r, 0); return true;
                    case 25: if (d.readInt() > 0) Gms.flag("maps: dashed line patterns drawn as solid lines"); ret(r); return true;
                    case 26: r.writeNoException(); r.writeInt(-1); return true;
                    case 27: return common(4, d, r);
                    case 28: return common(5, d, r);
                }
                return false;
            }
        }
        final class Circle extends Shape {
            double lat, lng, radius; float width = 10; int stroke = 0xFF000000, fill;
            Circle(SafeParcel.R o) {
                super(MI + "ICircleDelegate");
                if (o == null) return;
                double[] c = latLng(o.obj(2)); if (c != null) { lat = c[0]; lng = c[1]; }
                radius = o.d(3, 0); width = o.fl(4, 10); stroke = o.i(5, 0xFF000000); fill = o.i(6, 0); z = o.fl(7, 0); visible = o.b(8, true); clickable = o.b(9, false);
            }
            String prefix() { return "ci"; }
            void draw(Extras.MapSurface s) { s.circle(id, lat, lng, radius, stroke, fill, width, visible, z); }
            boolean call(int code, Parcel d, Parcel r) {
                switch (code) {
                    case 1: return common(0, d, r);
                    case 2: return common(1, d, r);
                    case 3: { double[] p = readLatLng(d); if (p != null) { lat = p[0]; lng = p[1]; show(); } ret(r); return true; }
                    case 4: retLatLng(r, lat, lng); return true;
                    case 5: radius = d.readDouble(); show(); ret(r); return true;
                    case 6: ret(r, radius); return true;
                    case 7: width = d.readFloat(); show(); ret(r); return true;
                    case 8: ret(r, width); return true;
                    case 9: stroke = d.readInt(); show(); ret(r); return true;
                    case 10: ret(r, stroke); return true;
                    case 11: fill = d.readInt(); show(); ret(r); return true;
                    case 12: ret(r, fill); return true;
                    case 13: z = d.readFloat(); show(); ret(r); return true;
                    case 14: ret(r, z); return true;
                    case 15: visible = bool(d); show(); ret(r); return true;
                    case 16: ret(r, visible); return true;
                    case 17: return common(2, d, r);
                    case 18: return common(3, d, r);
                    case 19: clickable = bool(d); ret(r); return true;
                    case 20: ret(r, clickable); return true;
                    case 21: if (d.readInt() > 0) Gms.flag("maps: dashed line patterns drawn as solid lines"); ret(r); return true;
                    case 22: r.writeNoException(); r.writeInt(-1); return true;
                    case 23: return common(4, d, r);
                    case 24: return common(5, d, r);
                }
                return false;
            }
        }

        // ---- UiSettings ----
        final class Ui extends Aidl {
            boolean zoomControls, compass = true, myLocationButton = true, scroll = true, zoom = true, tilt = true, rotate = true, indoorPicker = true, toolbar = true, scrollDuring = true;
            Ui() { super(I + "IUiSettingsDelegate"); }
            boolean call(int code, Parcel d, Parcel r) {
                switch (code) {
                    case 1: zoomControls = bool(d); if (zoomControls) Gms.flag("maps: zoom buttons: iPhone maps zoom with a pinch or a double tap (Apple Maps has no zoom buttons)"); ret(r); return true;
                    case 2: compass = bool(d); pushSettings(); ret(r); return true;
                    case 3: myLocationButton = bool(d); ret(r); return true;
                    case 4: scroll = bool(d); pushSettings(); ret(r); return true;
                    case 5: zoom = bool(d); pushSettings(); ret(r); return true;
                    case 6: tilt = bool(d); pushSettings(); ret(r); return true;
                    case 7: rotate = bool(d); pushSettings(); ret(r); return true;
                    case 8: scroll = zoom = tilt = rotate = bool(d); pushSettings(); ret(r); return true;
                    case 9: ret(r, zoomControls); return true;
                    case 10: ret(r, compass); return true;
                    case 11: ret(r, myLocationButton); return true;
                    case 12: ret(r, scroll); return true;
                    case 13: ret(r, zoom); return true;
                    case 14: ret(r, tilt); return true;
                    case 15: ret(r, rotate); return true;
                    case 16: indoorPicker = bool(d); ret(r); return true;
                    case 17: ret(r, indoorPicker); return true;
                    case 18: toolbar = bool(d); ret(r); return true;
                    case 19: ret(r, toolbar); return true;
                    case 20: scrollDuring = bool(d); ret(r); return true;
                    case 21: ret(r, scrollDuring); return true;
                }
                return false;
            }
        }

        // ---- Projection ----
        final class Proj extends Aidl {
            Proj() { super(I + "IProjectionDelegate"); }
            void toScreen(double la, double ln, float[] out) {
                if (ns != null && onMain() && ns.toScreen(la, ln, out)) return;
                MapMath.toScreen(la, ln, lat, lng, zoom, bearing, cx(), cy(), density(), out);
            }
            void fromScreen(float x, float y, double[] out) {
                if (ns != null && onMain() && ns.fromScreen(x, y, out)) return;
                MapMath.fromScreen(x, y, lat, lng, zoom, bearing, cx(), cy(), density(), out);
            }
            boolean call(int code, Parcel d, Parcel r) {
                switch (code) {
                    case 1: {
                        Object p = unwrap(d.readStrongBinder()); double[] t = new double[2];
                        if (p instanceof Point) fromScreen(((Point) p).x, ((Point) p).y, t);
                        retLatLng(r, t[0], t[1]); return true;
                    }
                    case 2: {
                        double[] p = readLatLng(d); float[] s = new float[2];
                        if (p != null) toScreen(p[0], p[1], s);
                        ret(r, wrap(new Point(Math.round(s[0]), Math.round(s[1])))); return true;
                    }
                    case 3: {
                        int w = host.getWidth(), h = host.getHeight();
                        double[][] c = new double[4][2];
                        fromScreen(0, h, c[0]); fromScreen(w, h, c[1]); fromScreen(0, 0, c[2]); fromScreen(w, 0, c[3]);
                        double s = 90, n = -90, west = 180, east = -180;
                        for (double[] q : c) { s = Math.min(s, q[0]); n = Math.max(n, q[0]); west = Math.min(west, q[1]); east = Math.max(east, q[1]); }
                        r.writeNoException(); r.writeInt(1);
                        SafeParcel.W v = new SafeParcel.W(r);
                        for (int k = 0; k < 4; k++) { SafeParcel.W o = v.obj(2 + k); writeLatLng(o, c[k][0], c[k][1]); o.end(); }
                        SafeParcel.W b = v.obj(6);
                        SafeParcel.W sw = b.obj(2); writeLatLng(sw, s, west); sw.end();
                        SafeParcel.W ne = b.obj(3); writeLatLng(ne, n, east); ne.end();
                        b.end(); v.end(); return true;
                    }
                }
                return false;
            }
        }
    }
}
