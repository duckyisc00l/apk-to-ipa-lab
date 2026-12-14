package android.view;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/** Drawables painted on top of a view's own content (ripples, badges, transition snapshots). */
public class ViewOverlay {
    final View host;
    final ArrayList<Drawable> drawables = new ArrayList<Drawable>();
    ViewOverlay(View host) { this.host = host; }
    public void add(Drawable d) { if (d != null && !drawables.contains(d)) { drawables.add(d); host.invalidate(); } }
    public void remove(Drawable d) { if (drawables.remove(d)) host.invalidate(); }
    public void clear() { drawables.clear(); host.invalidate(); }
    void lab$draw(Canvas c) { for (int i = 0; i < drawables.size(); i++) { try { drawables.get(i).draw(c); } catch (RuntimeException e) { } } }
}
