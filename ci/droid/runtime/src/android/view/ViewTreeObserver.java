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
