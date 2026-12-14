package lab.extcheck;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.net.Uri;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.android.billingclient.api.*;
import com.google.android.gms.maps.*;
import com.google.android.gms.maps.model.*;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.cloudmessaging.Rpc;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.location.*;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.*;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/**
 * Ext Check: an ordinary Android app built with Google's real libraries (Play services location and sign-in, Firebase
 * Cloud Messaging, Play Billing, Install Referrer) plus OpenGL ES and links to other apps. Every check runs by itself
 * and writes one line: PASS (it worked), INFO (an answer that depends on the device), FAIL (it broke). On iPhone the
 * runtime answers these libraries with Apple's services.
 */
public class MainActivity extends Activity {
    static MainActivity sMe;
    static final Handler main = new Handler(Looper.getMainLooper());
    static final Set<String> sDone = new HashSet<String>();
    LinearLayout list;
    FusedLocationProviderClient fused;
    GoogleSignInClient signIn;
    BillingClient billing;
    LocationCallback updates;

    /** one line per check (the first answer wins) */
    static void report(final String name, final boolean ok, final String detail) { line(ok ? "PASS" : "FAIL", name, detail); }
    static void info(String name, String detail) { line("INFO", name, detail); }
    static void line(final String kind, final String name, final String detail) {
        synchronized (sDone) { if (!sDone.add(name)) return; }
        Log.i("ExtCheck", kind + " " + name + ": " + detail);
        main.post(new Runnable() { public void run() {
            if (sMe == null) return;
            TextView t = new TextView(sMe); t.setText(kind + " " + name + ": " + detail); t.setTextSize(13); t.setPadding(24, 6, 24, 6);
            t.setTextColor(kind.equals("FAIL") ? 0xFFB00020 : kind.equals("PASS") ? 0xFF1B5E20 : 0xFF444444);
            sMe.list.addView(t);
        }});
    }
    static String err(Exception e) { return e == null ? "no answer" : e.getClass().getSimpleName() + (e instanceof ApiException ? " " + ((ApiException) e).getStatusCode() : "") + " " + e.getMessage(); }

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        sMe = this;
        LinearLayout root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        TextView title = new TextView(this); title.setText("Ext Check: Play services, push, billing, GL, links"); title.setTextSize(18); title.setPadding(24, 48, 24, 12);
        root.addView(title);
        GLSurfaceView gl = new GLSurfaceView(this);
        gl.setEGLContextClientVersion(2);
        gl.setRenderer(new Triangle());
        root.addView(gl, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 220));
        mapView = new MapView(this, new GoogleMapOptions().mapType(GoogleMap.MAP_TYPE_NORMAL));
        mapView.onCreate(b);
        root.addView(mapView, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 420));
        ScrollView sv = new ScrollView(this); list = new LinearLayout(this); list.setOrientation(LinearLayout.VERTICAL); sv.addView(list);
        root.addView(sv, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 0, 1));
        setContentView(root);

        check("Firebase start", 0, new Runnable() { public void run() {
            if (FirebaseApp.getApps(MainActivity.this).isEmpty())   // no google-services.json here: the options an app's Firebase project would give
                FirebaseApp.initializeApp(MainActivity.this, new FirebaseOptions.Builder().setApplicationId("1:1234567890:android:0123456789abcdef")
                        .setApiKey("AIzaSyLabCheck-not-a-real-key-000000000").setProjectId("labcheck-demo").setGcmSenderId("1234567890").build());
        }});
        check("Play services available", 0, new Runnable() { public void run() { availability(); } });
        check("location permission", 200, new Runnable() { public void run() { requestPermissions(new String[] { Manifest.permission.ACCESS_FINE_LOCATION }, 1); } });
        check("push register", 400, new Runnable() { public void run() { push(); } });
        check("install referrer", 600, new Runnable() { public void run() { referrer(); } });
        check("open link", 20000, new Runnable() { public void run() { links(); } });   // last: on iPhone the link leaves the app for Safari
        check("sign in", 1500, new Runnable() { public void run() { signIn(); } });
        check("geocoder", 1700, new Runnable() { public void run() { geocoder(); } });
        check("map ready", 2500, new Runnable() { public void run() { map(); } });
        check("review flow", 2000, new Runnable() { public void run() { review(); } });
        check("billing connect", 6000, new Runnable() { public void run() { billing(); } });
        main.postDelayed(new Runnable() { public void run() { line("DONE", "all checks", "finished (anything missing above never answered)"); } }, 26000);
    }
    MapView mapView;
    @Override protected void onResume() { super.onResume(); if (mapView != null) mapView.onResume(); }
    @Override protected void onPause() { if (mapView != null) mapView.onPause(); super.onPause(); }
    @Override protected void onDestroy() { if (mapView != null) mapView.onDestroy(); super.onDestroy(); }

    // ---- Play in-app review (Apple's rating prompt on iPhone) ----
    void review() {
        final com.google.android.play.core.review.ReviewManager rm = com.google.android.play.core.review.ReviewManagerFactory.create(this);
        rm.requestReviewFlow().addOnCompleteListener(new com.google.android.gms.tasks.OnCompleteListener<com.google.android.play.core.review.ReviewInfo>() {
            public void onComplete(com.google.android.gms.tasks.Task<com.google.android.play.core.review.ReviewInfo> t) {
                if (!t.isSuccessful()) { report("review flow", false, "request failed: " + t.getException()); return; }
                rm.launchReviewFlow(MainActivity.this, t.getResult()).addOnCompleteListener(new com.google.android.gms.tasks.OnCompleteListener<Void>() {
                    public void onComplete(com.google.android.gms.tasks.Task<Void> d) { report("review flow", d.isSuccessful(), d.isSuccessful() ? "rating prompt shown and closed" : "launch failed: " + d.getException()); }
                });
            }
        });
    }

    // ---- Google Maps (MapKit on iPhone) ----
    void map() {
        mapView.getMapAsync(new OnMapReadyCallback() { public void onMapReady(final GoogleMap m) {
            report("map ready", m != null, "map type " + m.getMapType());
            final LatLng bigBen = new LatLng(51.5007, -0.1246);
            m.moveCamera(CameraUpdateFactory.newLatLngZoom(bigBen, 15f));
            CameraPosition c = m.getCameraPosition();
            report("map camera", c != null && Math.abs(c.target.latitude - 51.5007) < 0.01 && Math.abs(c.zoom - 15f) < 1.5f, c == null ? "null" : c.target.latitude + "," + c.target.longitude + " zoom " + c.zoom);
            Marker mk = m.addMarker(new MarkerOptions().position(bigBen).title("Big Ben").snippet("Westminster").icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE)));
            report("map marker", mk != null && "Big Ben".equals(mk.getTitle()) && Math.abs(mk.getPosition().longitude + 0.1246) < 1e-6, mk == null ? "null" : mk.getTitle() + " at " + mk.getPosition());
            Polyline pl = m.addPolyline(new PolylineOptions().add(bigBen, new LatLng(51.5033, -0.1196)).width(8f).color(0xff2266cc));
            Circle ci = m.addCircle(new CircleOptions().center(bigBen).radius(120).strokeColor(0xffcc2222));
            Polygon pg = m.addPolygon(new PolygonOptions().add(bigBen, new LatLng(51.501, -0.12), new LatLng(51.499, -0.123)).fillColor(0x3300aa00));
            report("map shapes", pl != null && pl.getPoints().size() == 2 && ci != null && ci.getRadius() == 120 && pg != null, "line, circle, polygon");
            m.getUiSettings().setZoomControlsEnabled(true);
            m.setOnMarkerClickListener(new GoogleMap.OnMarkerClickListener() { public boolean onMarkerClick(Marker k) { return false; } });
            m.setOnMapClickListener(new GoogleMap.OnMapClickListener() { public void onMapClick(LatLng l) {} });
            android.graphics.Point pt = m.getProjection().toScreenLocation(bigBen);
            LatLng back = m.getProjection().fromScreenLocation(pt);
            report("map projection", back != null && Math.abs(back.latitude - 51.5007) < 0.01, "screen " + pt.x + "," + pt.y + " -> " + back);
            m.animateCamera(CameraUpdateFactory.zoomTo(16f), 300, new GoogleMap.CancelableCallback() {
                public void onFinish() { report("map animate", true, "zoom " + m.getCameraPosition().zoom); }
                public void onCancel() { report("map animate", false, "cancelled"); }
            });
        }});
    }

    /** run one check later; if it throws, that check fails and the others still run */
    void check(final String name, long delay, final Runnable r) {
        main.postDelayed(new Runnable() { public void run() {
            try { r.run(); } catch (Throwable t) { Log.e("ExtCheck", name, t); report(name, false, "crashed: " + t); }
        }}, delay);
    }

    // ---- Play services present (the client-side check every Google library makes first) ----
    void availability() {
        int r = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(this);
        report("Play services available", r == ConnectionResult.SUCCESS, "code " + r);
    }

    // ---- fused location ----
    @Override public void onRequestPermissionsResult(int code, String[] perms, int[] res) {
        boolean ok = res.length > 0 && res[0] == 0;
        report("location permission", ok, ok ? "granted" : "refused");
        if (ok) check("location current", 0, new Runnable() { public void run() { location(); } });
    }
    void location() {
        fused = LocationServices.getFusedLocationProviderClient(this);
        fused.getLastLocation().addOnCompleteListener(new OnCompleteListener<Location>() { public void onComplete(Task<Location> t) {
            if (!t.isSuccessful()) report("location last", false, err(t.getException()));
            else info("location last", t.getResult() == null ? "none yet" : fmt(t.getResult()));
        }});
        fused.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null).addOnCompleteListener(new OnCompleteListener<Location>() { public void onComplete(Task<Location> t) {
            report("location current", t.isSuccessful() && t.getResult() != null, t.isSuccessful() ? (t.getResult() == null ? "null" : fmt(t.getResult())) : err(t.getException()));
        }});
        LocationRequest req = new LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 1000).setMinUpdateIntervalMillis(500).build();
        updates = new LocationCallback() {
            int n;
            @Override public void onLocationResult(LocationResult r) {
                if (++n == 2) { report("location updates", true, n + " fixes, last " + fmt(r.getLastLocation())); fused.removeLocationUpdates(this); }
            }
            @Override public void onLocationAvailability(LocationAvailability a) { info("location availability", String.valueOf(a.isLocationAvailable())); }
        };
        fused.requestLocationUpdates(req, updates, Looper.getMainLooper()).addOnFailureListener(new com.google.android.gms.tasks.OnFailureListener() {
            public void onFailure(Exception e) { report("location updates", false, err(e)); }
        });
        LocationServices.getSettingsClient(this).checkLocationSettings(new LocationSettingsRequest.Builder().addLocationRequest(req).build())
            .addOnCompleteListener(new OnCompleteListener<LocationSettingsResponse>() { public void onComplete(Task<LocationSettingsResponse> t) {
                report("location settings", t.isSuccessful() || t.getException() instanceof com.google.android.gms.common.api.ResolvableApiException,
                        t.isSuccessful() ? "location on" : err(t.getException()));
            }});
    }
    static String fmt(Location l) { return l == null ? "null" : String.format(Locale.US, "%.4f,%.4f ±%.0fm", l.getLatitude(), l.getLongitude(), l.getAccuracy()); }

    void geocoder() {
        new Thread() { public void run() {
            try {
                List<Address> a = new Geocoder(MainActivity.this, Locale.UK).getFromLocationName("10 Downing Street, London", 1);
                info("geocoder", a == null || a.isEmpty() ? "no match" : a.get(0).getLocality() + " " + String.format(Locale.US, "%.3f,%.3f", a.get(0).getLatitude(), a.get(0).getLongitude()));
            } catch (Exception e) { info("geocoder", err(e)); }
        }}.start();
    }

    // ---- push: the registration Firebase makes with Play services, then a message ----
    void push() {
        Bundle b = new Bundle(); b.putString("sender", "1234567890"); b.putString("subtype", "1234567890"); b.putString("scope", "*");
        new Rpc(this).send(b).addOnCompleteListener(new OnCompleteListener<Bundle>() { public void onComplete(Task<Bundle> t) {
            String tok = t.isSuccessful() && t.getResult() != null ? t.getResult().getString("registration_id") : null;
            report("push register", tok != null, tok != null ? "token " + tok.length() + " characters" : t.isSuccessful() ? "answer " + t.getResult() : err(t.getException()));
        }});
        FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new OnCompleteListener<String>() { public void onComplete(Task<String> t) {
            info("Firebase getToken", t.isSuccessful() ? "token " + t.getResult().length() + " characters" : "failed cleanly (needs a real Firebase project): " + err(t.getException()));
        }});
    }

    // ---- install referrer ----
    void referrer() {
        final InstallReferrerClient c = InstallReferrerClient.newBuilder(this).build();
        c.startConnection(new InstallReferrerStateListener() {
            public void onInstallReferrerSetupFinished(int code) {
                try { report("install referrer", code == InstallReferrerClient.InstallReferrerResponse.OK, code == 0 ? c.getInstallReferrer().getInstallReferrer() : "code " + code); }
                catch (Exception e) { report("install referrer", false, err(e)); }
                c.endConnection();
            }
            public void onInstallReferrerServiceDisconnected() { }
        });
    }

    // ---- links to other apps ----
    void links() {
        try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://example.org/"))); report("open link", true, "handed to another app"); }
        catch (Exception e) { report("open link", false, err(e)); }
        try {
            Intent s = new Intent(Intent.ACTION_SEND); s.setType("text/plain"); s.putExtra(Intent.EXTRA_TEXT, "Hello from Ext Check");
            startActivity(Intent.createChooser(s, "Share")); report("share sheet", true, "shown");
        } catch (Exception e) { report("share sheet", false, err(e)); }
        Uri in = getIntent() == null ? null : getIntent().getData();
        info("opened by link", in == null ? "no (launcher)" : in.toString());
    }

    // ---- Google sign-in ----
    void signIn() {
        GoogleSignInOptions o = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestEmail()
                .requestIdToken("1234567890-labcheck.apps.googleusercontent.com").build();
        signIn = GoogleSignIn.getClient(this, o);
        startActivityForResult(signIn.getSignInIntent(), 9001);
    }
    @Override protected void onActivityResult(int request, int result, Intent data) {
        super.onActivityResult(request, result, data);
        if (request != 9001) return;
        final Intent d = data;
        check("sign in", 0, new Runnable() { public void run() { signedIn(d); } });
    }
    void signedIn(Intent data) {
        try {
            GoogleSignInAccount a = GoogleSignIn.getSignedInAccountFromIntent(data).getResult(ApiException.class);
            report("sign in", a != null && a.getId() != null, "id " + a.getId() + ", email " + a.getEmail() + ", name " + a.getDisplayName() + ", token " + (a.getIdToken() == null ? "none" : a.getIdToken().length() + " chars"));
            report("last signed in", GoogleSignIn.getLastSignedInAccount(this) != null, "kept by the app");
        } catch (ApiException e) { report("sign in", false, err(e)); }
        signIn.silentSignIn().addOnCompleteListener(new OnCompleteListener<GoogleSignInAccount>() { public void onComplete(Task<GoogleSignInAccount> t) {
            report("silent sign in", t.isSuccessful(), t.isSuccessful() ? "id " + t.getResult().getId() : err(t.getException()));

        }});
    }

    // ---- Play Billing ----
    void billing() {
        billing = BillingClient.newBuilder(this).setListener(new PurchasesUpdatedListener() {
            public void onPurchasesUpdated(BillingResult r, List<Purchase> ps) {
                if (r.getResponseCode() != BillingClient.BillingResponseCode.OK || ps == null || ps.isEmpty()) { report("billing buy", false, "code " + r.getResponseCode() + " " + r.getDebugMessage()); return; }
                Purchase p = ps.get(0);
                report("billing buy", p.getPurchaseState() == Purchase.PurchaseState.PURCHASED, p.getProducts() + " token " + p.getPurchaseToken() + " state " + p.getPurchaseState());
                billing.consumeAsync(ConsumeParams.newBuilder().setPurchaseToken(p.getPurchaseToken()).build(), new ConsumeResponseListener() {
                    public void onConsumeResponse(BillingResult r2, String tok) {
                        report("billing consume", r2.getResponseCode() == 0, "code " + r2.getResponseCode());
                        billing.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType(BillingClient.ProductType.INAPP).build(), new PurchasesResponseListener() {
                            public void onQueryPurchasesResponse(BillingResult r3, List<Purchase> owned) {
                                report("billing owned after consume", r3.getResponseCode() == 0 && owned.isEmpty(), "code " + r3.getResponseCode() + ", " + owned.size() + " owned");
                            }
                        });
                    }
                });
            }
        }).enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build()).build();
        billing.startConnection(new BillingClientStateListener() {
            public void onBillingSetupFinished(BillingResult r) {
                report("billing connect", r.getResponseCode() == 0, "code " + r.getResponseCode() + " " + r.getDebugMessage());
                if (r.getResponseCode() != 0) return;
                query(BillingClient.ProductType.SUBS, "lab.premium.month");
                query(BillingClient.ProductType.INAPP, "lab.coins");
            }
            public void onBillingServiceDisconnected() { info("billing", "disconnected"); }
        });
    }
    void query(final String type, String id) {
        billing.queryProductDetailsAsync(QueryProductDetailsParams.newBuilder().setProductList(Arrays.asList(
                QueryProductDetailsParams.Product.newBuilder().setProductId(id).setProductType(type).build())).build(),
            new ProductDetailsResponseListener() { public void onProductDetailsResponse(BillingResult r, List<ProductDetails> ds) {
                boolean ok = r.getResponseCode() == 0 && ds != null && !ds.isEmpty();
                if (!ok) { report("billing products " + type, false, "code " + r.getResponseCode() + " " + r.getDebugMessage()); return; }
                final ProductDetails d = ds.get(0);
                String price = type.equals("subs") ? d.getSubscriptionOfferDetails().get(0).getPricingPhases().getPricingPhaseList().get(0).getFormattedPrice()
                        : d.getOneTimePurchaseOfferDetails().getFormattedPrice();
                report("billing products " + type, true, d.getProductId() + " " + d.getName() + " " + price);
                if (type.equals("inapp")) main.post(new Runnable() { public void run() {
                    BillingResult br = billing.launchBillingFlow(MainActivity.this, BillingFlowParams.newBuilder().setProductDetailsParamsList(Arrays.asList(
                            BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(d).build())).build());
                    if (br.getResponseCode() != 0) report("billing buy", false, "launch code " + br.getResponseCode() + " " + br.getDebugMessage());
                }});
            }});
    }

    // ---- OpenGL ES 2: one coloured triangle ----
    static final class Triangle implements GLSurfaceView.Renderer {
        int prog; boolean said;
        public void onSurfaceCreated(GL10 g, EGLConfig c) {
            int vs = shader(GLES20.GL_VERTEX_SHADER, "attribute vec2 p; void main(){ gl_Position = vec4(p, 0.0, 1.0); }");
            int fs = shader(GLES20.GL_FRAGMENT_SHADER, "precision mediump float; void main(){ gl_FragColor = vec4(0.1, 0.6, 0.3, 1.0); }");
            prog = GLES20.glCreateProgram(); GLES20.glAttachShader(prog, vs); GLES20.glAttachShader(prog, fs); GLES20.glLinkProgram(prog);
            int[] ok = new int[1]; GLES20.glGetProgramiv(prog, GLES20.GL_LINK_STATUS, ok, 0);
            if (ok[0] == 0) report("GL shaders", false, GLES20.glGetProgramInfoLog(prog)); else report("GL shaders", true, "linked");
        }
        static int shader(int type, String src) { int s = GLES20.glCreateShader(type); GLES20.glShaderSource(s, src); GLES20.glCompileShader(s); return s; }
        public void onSurfaceChanged(GL10 g, int w, int h) { GLES20.glViewport(0, 0, w, h); }
        final java.nio.FloatBuffer v = java.nio.ByteBuffer.allocateDirect(24).order(java.nio.ByteOrder.nativeOrder()).asFloatBuffer();
        // frame timing: from the first frame, 8 s of whatever the screen allows, told by a timer so it's reported even if
        // drawing stops (an alert over the app, the app sent to Safari); pauses of over a second are counted, not hidden
        volatile long first, last, worst, drawNs; volatile int frames, pauses;
        void timing() {
            long secs = 8;
            try { Thread.sleep(secs * 1000); } catch (InterruptedException e) { return; }
            int n = frames;
            line("INFO", "GL frame rate", String.format(java.util.Locale.ROOT, "%.0f fps over %d s (%d frames), slowest frame %.1f ms%s",
                n / (double) secs, secs, n, worst / 1e6, pauses == 0 ? "" : ", drawing stopped " + pauses + " times (app not in front)"));
            // the bridge's own cost: CPU time spent in onDrawFrame's ~506 GL calls (the GPU work runs later, at the swap)
            if (n > 0) line("INFO", "GL call cost", String.format(java.util.Locale.ROOT, "%.2f ms per frame for 506 GL calls (%.1f us a call)", drawNs / 1e6 / n, drawNs / 1e3 / n / 506));
        }
        public void onDrawFrame(GL10 g) {
            long now = System.nanoTime();
            if (first == 0) {
                first = now;
                // the bridge alone: a call the driver answers from its own state, so what's left is the trip from Java to it
                long b0 = System.nanoTime(); boolean on = false;
                for (int i = 0; i < 10000; i++) on ^= GLES20.glIsEnabled(GLES20.GL_BLEND);
                line("INFO", "GL bridge cost", String.format(java.util.Locale.ROOT, "%.0f ns a call (10,000 glIsEnabled calls%s)", (System.nanoTime() - b0) / 10000.0, on ? "" : ""));
                Thread t = new Thread() { public void run() { timing(); } }; t.setDaemon(true); t.start();
                now = System.nanoTime();
            } else if (now - first <= 8_000_000_000L) {
                long gap = now - last;
                if (gap > 1_000_000_000L) pauses++; else worst = Math.max(worst, gap);
                frames++;
            }
            last = now;
            GLES20.glClearColor(0.95f, 0.95f, 0.9f, 1f); GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
            v.position(0); v.put(-0.6f).put(-0.6f).put(0.6f).put(-0.6f).put(0f).put(0.7f).position(0);
            GLES20.glUseProgram(prog);
            int p = GLES20.glGetAttribLocation(prog, "p");
            GLES20.glEnableVertexAttribArray(p);
            for (int i = 0; i < 250; i++) { GLES20.glVertexAttribPointer(p, 2, GLES20.GL_FLOAT, false, 0, v); GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 3); }
            if (now - first <= 8_000_000_000L && frames > 0) drawNs += System.nanoTime() - now;
            if (!said) { said = true; int e = GLES20.glGetError(); report("GL frame", e == 0, GLES20.glGetString(GLES20.GL_VERSION) + (e == 0 ? "" : " error " + e)); }
        }
    }
}
