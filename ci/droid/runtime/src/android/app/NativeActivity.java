package android.app;

import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import java.io.File;
import lab.droid.Droid;

/**
 * An activity written in C or C++ (games built on android_native_app_glue, older Unity, raylib, Defold...). The app's
 * translated library gets ANativeActivity_onCreate as on Android, a window (a GPU layer over a full-screen view) and an
 * input queue fed with this view's touches and keys. The native half lives in the lx shim (lx_activity.c).
 */
public class NativeActivity extends Activity implements SurfaceHolder.Callback2 {
    public static final String META_DATA_LIB_NAME = "android.app.lib_name";
    public static final String META_DATA_FUNC_NAME = "android.app.func_name";
    private long mHandle;
    private SurfaceView mView;

    // events for nativeEvent (match lx_activity.c)
    private static final int START = 1, RESUME = 2, PAUSE = 3, STOP = 4, DESTROY = 5, FOCUS = 6, LOW_MEMORY = 7, CONFIG = 8,
        WINDOW = 10, RESIZED = 11, REDRAW = 12, WINDOW_GONE = 13, QUEUE = 20, QUEUE_GONE = 21;
    private static native long nativeCreate(Object activity, String lib, String func, String internal, String external, int sdk, Object assets);
    private static native void nativeEvent(long h, int what, long arg);
    private static native void nativeMotion(long h, int action, int index, int count, int[] ids, float[] xy, long timeNs, long downNs);
    private static native void nativeKey(long h, int action, int code, int meta, int repeat, long timeNs);

    private void event(int what, long arg) { if (mHandle != 0) nativeEvent(mHandle, what, arg); }

    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        String lib = "main", func = "ANativeActivity_onCreate";
        try {
            ActivityInfo ai = getPackageManager().getActivityInfo(getComponentName(), PackageManager.GET_META_DATA);
            if (ai != null && ai.metaData != null) {
                String l = ai.metaData.getString(META_DATA_LIB_NAME), f = ai.metaData.getString(META_DATA_FUNC_NAME);
                if (l != null) lib = l;
                if (f != null) func = f;
            }
        } catch (Throwable t) { /* defaults */ }
        mView = new SurfaceView(this) {
            @Override public boolean onTouchEvent(MotionEvent e) { motion(e); return true; }
        };
        mView.setFocusable(true); mView.setFocusableInTouchMode(true);
        mView.getHolder().addCallback(this);
        setContentView(mView);
        mView.requestFocus();
        lab.natives.Lx.start();
        File ext = getExternalFilesDir(null);
        try { mHandle = nativeCreate(this, lib, func, getFilesDir().getPath(), ext == null ? null : ext.getPath(), android.os.Build.VERSION.SDK_INT, getAssets()); }
        catch (UnsatisfiedLinkError e) { mHandle = 0; }
        if (mHandle == 0) { Droid.missing("NativeActivity: " + func + " in lib" + lib + ".so (the app's native code isn't in this build)"); return; }
        // the input queue is handed over after onResume, as on Android (when the window attaches): the glue waits for its
        // game thread to take each change, and a game thread may wait for the activity's own onCreate to finish first
        // (Unreal 5: "thread waiting for configrules to be set", which GameActivity sets after super.onCreate)
    }
    private boolean mQueueSent;
    @Override protected void onStart() { super.onStart(); event(START, 0); }
    @Override protected void onResume() { super.onResume(); event(RESUME, 0); if (!mQueueSent && mHandle != 0) { mQueueSent = true; event(QUEUE, 0); } }
    @Override protected void onPause() { event(PAUSE, 0); super.onPause(); }
    @Override protected void onStop() { event(STOP, 0); super.onStop(); }
    @Override protected void onDestroy() { if (mQueueSent) event(QUEUE_GONE, 0); event(DESTROY, 0); mHandle = 0; super.onDestroy(); }
    @Override public void onWindowFocusChanged(boolean focus) { super.onWindowFocusChanged(focus); event(FOCUS, focus ? 1 : 0); }
    @Override public void onLowMemory() { super.onLowMemory(); event(LOW_MEMORY, 0); }
    @Override public void onConfigurationChanged(Configuration c) { super.onConfigurationChanged(c); event(CONFIG, 0); }

    public void surfaceCreated(SurfaceHolder h) { long layer = h.getSurface().lab$nativeLayer(); if (layer != 0) event(WINDOW, layer); }
    public void surfaceChanged(SurfaceHolder h, int format, int w, int hh) { event(RESIZED, 0); }
    public void surfaceRedrawNeeded(SurfaceHolder h) { event(REDRAW, 0); }
    public void surfaceDestroyed(SurfaceHolder h) { event(WINDOW_GONE, 0); }

    // Android hands every touch on the window to the native code's input queue, whatever views the activity shows. Unreal's
    // activity puts views of its own in place of this one's (Dec 23: it drew, and no tap arrived), so what it shows passes
    // on the touches that none of its own controls take
    @Override public void setContentView(View v) { super.setContentView(v); queueTouches(v); }
    @Override public void setContentView(View v, android.view.ViewGroup.LayoutParams p) { super.setContentView(v, p); queueTouches(v); }
    @Override public void setContentView(int layout) {
        super.setContentView(layout); View c = findViewById(0x01020002);   // android.R.id.content
        if (c instanceof android.view.ViewGroup && ((android.view.ViewGroup) c).getChildCount() > 0) queueTouches(((android.view.ViewGroup) c).getChildAt(0));
    }
    private void queueTouches(View v) {
        if (v == null || v == mView) return;
        v.setOnTouchListener(new View.OnTouchListener() { public boolean onTouch(View w, MotionEvent e) { motion(e); return mHandle != 0; } });
    }
    private void motion(MotionEvent e) {
        if (mHandle == 0) return;
        int n = e.getPointerCount(); int[] ids = new int[n]; float[] xy = new float[n * 2];
        for (int i = 0; i < n; i++) { ids[i] = e.getPointerId(i); xy[2 * i] = e.getX(i); xy[2 * i + 1] = e.getY(i); }
        nativeMotion(mHandle, e.getActionMasked(), e.getActionIndex(), n, ids, xy, e.getEventTime() * 1000000L, e.getDownTime() * 1000000L);
    }
    @Override public boolean dispatchKeyEvent(KeyEvent e) {
        if (mHandle == 0) return super.dispatchKeyEvent(e);
        nativeKey(mHandle, e.getAction(), e.getKeyCode(), e.getMetaState(), e.getRepeatCount(), e.getEventTime() * 1000000L);
        return true;
    }
    /** for native code that asks (ANativeActivity_finish goes through the shim) */
    public void setWindowFlags(int add, int clear) {}
    public void setWindowFormat(int format) {}
    public void showIme(int mode) {}
    public void hideIme(int mode) {}
}
