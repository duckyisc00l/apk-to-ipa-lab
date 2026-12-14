package android.view;

/** Views shown over a group for a moment (transitions); here they are simply kept and released. */
public class ViewGroupOverlay extends ViewOverlay {
    final java.util.ArrayList<View> views = new java.util.ArrayList<View>();
    ViewGroupOverlay(ViewGroup host) { super(host); }
    public void add(View v) { if (v != null && !views.contains(v)) views.add(v); }
    public void remove(View v) { views.remove(v); }
    @Override public void clear() { views.clear(); super.clear(); }
}
