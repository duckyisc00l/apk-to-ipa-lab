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
    static ViewTreeObserver lab$get(View v) { return sInstance; }
    final List<OnGlobalLayoutListener> mLayout = new ArrayList<OnGlobalLayoutListener>();
    final List<OnPreDrawListener> mPreDraw = new ArrayList<OnPreDrawListener>();
    final List<OnDrawListener> mDraw = new ArrayList<OnDrawListener>();
    public boolean isAlive() { return true; }
    public void addOnGlobalLayoutListener(OnGlobalLayoutListener l) { mLayout.add(l); Droid.requestLayout(); }
    public void removeOnGlobalLayoutListener(OnGlobalLayoutListener l) { mLayout.remove(l); }
    @Deprecated public void removeGlobalOnLayoutListener(OnGlobalLayoutListener l) { mLayout.remove(l); }
    public void addOnPreDrawListener(OnPreDrawListener l) { mPreDraw.add(l); Droid.requestLayout(); }
    public void removeOnPreDrawListener(OnPreDrawListener l) { mPreDraw.remove(l); }
    public void addOnDrawListener(OnDrawListener l) { mDraw.add(l); }
    public void removeOnDrawListener(OnDrawListener l) { mDraw.remove(l); }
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
    public final void dispatchOnGlobalLayout() { for (final OnGlobalLayoutListener l : new ArrayList<OnGlobalLayoutListener>(mLayout)) Droid.guard("onGlobalLayout", new Runnable() { public void run() { l.onGlobalLayout(); } }); }
    public final boolean dispatchOnPreDraw() {
        boolean cancel = false;
        for (final OnPreDrawListener l : new ArrayList<OnPreDrawListener>(mPreDraw)) { final boolean[] r = { true }; Droid.guard("onPreDraw", new Runnable() { public void run() { r[0] = l.onPreDraw(); } }); cancel |= !r[0]; }
        for (final OnDrawListener l : new ArrayList<OnDrawListener>(mDraw)) Droid.guard("onDraw", new Runnable() { public void run() { l.onDraw(); } });
        return cancel;
    }
    public final void dispatchOnDraw() {}
    /** the runtime calls this after every layout pass */
    public static void lab$afterLayout() { sInstance.dispatchOnGlobalLayout(); sInstance.dispatchOnPreDraw(); }
}
