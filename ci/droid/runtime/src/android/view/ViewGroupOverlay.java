package android.view;

import lab.droid.Droid;

/** Views shown over a group for a moment (transitions); here they are simply kept and released. */
public class ViewGroupOverlay extends ViewOverlay {
    final java.util.ArrayList<View> views = new java.util.ArrayList<View>();
    ViewGroupOverlay(ViewGroup host) { super(host); }
    /** as Android: a view moved into the overlay leaves its parent first (transitions move a disappearing view here
     *  and later put it back; left in its old parent, that addView threw "already has a parent") */
    public void add(View v) {
        if (v == null) throw new IllegalArgumentException("view must be non-null");
        if (v.getParent() instanceof ViewGroup) { ViewGroup p = (ViewGroup) v.getParent(); try { p.removeView(v); } catch (RuntimeException e) { Droid.log("droid-crash: overlay move: " + e); } }
        if (!views.contains(v)) views.add(v);
    }
    public void remove(View v) { views.remove(v); }
    @Override public void clear() { views.clear(); super.clear(); }
}
