package android.view;

import java.util.*;
import lab.droid.Droid;

/** Layout listeners run after each layout pass; pre-draw listeners too (the runtime has no separate draw pass). */
public final class ViewTreeObserver {
    public interface OnGlobalLayoutListener { void onGlobalLayout(); }
    public interface OnPreDrawListener { boolean onPreDraw(); }
    public interface OnDrawListener { void onDraw(); }
    public interface OnGlobalFocusChangeListener { void onGlobalFocusChanged(View oldFocus, View newFocus); }
    public interface OnScrollChangedListener { void onScrollChanged(); }
    public interface OnTouchModeChangeListener { void onTouchModeChanged(boolean isInTouchMode); }
    public interface OnWindowAttachListener { void onWindowAttached(); void onWindowDetached(); }
    public interface OnWindowFocusChangeListener { void onWindowFocusChanged(boolean hasFocus); }
    private static final ViewTreeObserver sInstance = new ViewTreeObserver();
    /** As on Android, a view that isn't attached gets a floating observer of its own; it joins the window's on attach,
     *  so listeners of a view that never shows (an inflate that failed, a view built and dropped) never run. Once joined,
     *  the floating one forwards to the window's. A removal always reaches the window's too: there is one window observer
     *  here, so a listener a detached view takes off must not stay behind and run for the screens that follow. */
    private ViewTreeObserver mMerged;
    static ViewTreeObserver lab$get(View v) {
        if (v.lab$attached || v == Droid.screen) return sInstance;
        if (v.lab$vto == null) v.lab$vto = new ViewTreeObserver();
        return v.lab$vto;
    }
    static void lab$join(View v) {
        ViewTreeObserver f = v.lab$vto; if (f == null) return; v.lab$vto = null;
        sInstance.mLayout.addAll(f.mLayout); sInstance.mPreDraw.addAll(f.mPreDraw); sInstance.mDraw.addAll(f.mDraw);
        f.mLayout.clear(); f.mPreDraw.clear(); f.mDraw.clear(); f.mMerged = sInstance;
        if (!sInstance.mLayout.isEmpty() || !sInstance.mPreDraw.isEmpty()) Droid.requestLayout();
    }
    private ViewTreeObserver t() { return mMerged != null ? mMerged : this; }
    final List<OnGlobalLayoutListener> mLayout = new ArrayList<OnGlobalLayoutListener>();
    final List<OnPreDrawListener> mPreDraw = new ArrayList<OnPreDrawListener>();
    final List<OnDrawListener> mDraw = new ArrayList<OnDrawListener>();
    public boolean isAlive() { return true; }
    public void addOnGlobalLayoutListener(OnGlobalLayoutListener l) { t().mLayout.add(l); Droid.requestLayout(); }
    public void removeOnGlobalLayoutListener(OnGlobalLayoutListener l) { mLayout.remove(l); sInstance.mLayout.remove(l); }
    @Deprecated public void removeGlobalOnLayoutListener(OnGlobalLayoutListener l) { mLayout.remove(l); sInstance.mLayout.remove(l); }
    public void addOnPreDrawListener(OnPreDrawListener l) { t().mPreDraw.add(l); Droid.requestLayout(); }
    public void removeOnPreDrawListener(OnPreDrawListener l) { mPreDraw.remove(l); sInstance.mPreDraw.remove(l); }
    public void addOnDrawListener(OnDrawListener l) { t().mDraw.add(l); }
    public void removeOnDrawListener(OnDrawListener l) { mDraw.remove(l); sInstance.mDraw.remove(l); }
    public void addOnGlobalFocusChangeListener(OnGlobalFocusChangeListener l) {}
    public void removeOnGlobalFocusChangeListener(OnGlobalFocusChangeListener l) {}
    public void addOnScrollChangedListener(OnScrollChangedListener l) {}
    public void removeOnScrollChangedListener(OnScrollChangedListener l) {}
    public void addOnTouchModeChangeListener(OnTouchModeChangeListener l) {}
    public void removeOnTouchModeChangeListener(OnTouchModeChangeListener l) {}
    public void addOnWindowAttachListener(OnWindowAttachListener l) {}
    public void removeOnWindowAttachListener(OnWindowAttachListener l) {}
    public void addOnWindowFocusChangeListener(OnWindowFocusChangeListener l) {}
    public void removeOnWindowFocusChangeListener(OnWindowFocusChangeListener l) {}
    public final void dispatchOnGlobalLayout() {
        for (final Object o : new ArrayList<Object>(mLayout)) {
            if (!(o instanceof OnGlobalLayoutListener)) { Droid.missing("OnGlobalLayoutListener that isn't one: " + (o == null ? "null" : o.getClass().getName())); mLayout.remove(o); continue; }
            Droid.guard("onGlobalLayout", new Runnable() { public void run() { ((OnGlobalLayoutListener) o).onGlobalLayout(); } });
        }
    }
    public final boolean dispatchOnPreDraw() {
        boolean cancel = false;
        for (final Object o : new ArrayList<Object>(mPreDraw)) {
            if (!(o instanceof OnPreDrawListener)) { Droid.missing("OnPreDrawListener that isn't one: " + (o == null ? "null" : o.getClass().getName())); mPreDraw.remove(o); continue; }
            final boolean[] r = { true }; Droid.guard("onPreDraw", new Runnable() { public void run() { r[0] = ((OnPreDrawListener) o).onPreDraw(); } }); cancel |= !r[0];
        }
        for (final Object o : new ArrayList<Object>(mDraw)) if (o instanceof OnDrawListener) Droid.guard("onDraw", new Runnable() { public void run() { ((OnDrawListener) o).onDraw(); } });
        return cancel;
    }
    public final void dispatchOnDraw() {}
    /** the runtime calls this after every layout pass */
    public static void lab$afterLayout() { sInstance.dispatchOnGlobalLayout(); sInstance.dispatchOnPreDraw(); }
}
