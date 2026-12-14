package android.view;

import android.graphics.Rect;
import java.util.ArrayList;

/** Finds the next focusable view in a direction (keyboard and D-pad navigation), by position like Android's. */
public class FocusFinder {
    private static final FocusFinder INSTANCE = new FocusFinder();
    public static FocusFinder getInstance() { return INSTANCE; }
    private FocusFinder() {}
    public final View findNextFocus(ViewGroup root, View focused, int direction) {
        Rect r = new Rect();
        if (focused != null) { focused.getDrawingRect(r); root.offsetDescendantRectToMyCoords(focused, r); }
        return find(root, focused, focused == null ? null : r, direction);
    }
    public View findNextFocusFromRect(ViewGroup root, Rect focusedRect, int direction) { return find(root, null, focusedRect == null ? null : new Rect(focusedRect), direction); }
    public View findNearestTouchable(ViewGroup root, int x, int y, int direction, int[] deltas) { return null; }
    private View find(ViewGroup root, View focused, Rect from, int dir) {
        ArrayList<View> all = new ArrayList<View>(); root.addFocusables(all, dir);
        all.remove(focused);
        if (all.isEmpty()) return null;
        if (dir == View.FOCUS_FORWARD || dir == View.FOCUS_BACKWARD) {
            ArrayList<View> order = new ArrayList<View>(); root.addFocusables(order, dir);
            int i = focused == null ? -1 : order.indexOf(focused);
            if (dir == View.FOCUS_FORWARD) return i + 1 < order.size() ? order.get(i + 1) : order.get(0);
            return i > 0 ? order.get(i - 1) : order.get(order.size() - 1);
        }
        View best = null; long bestScore = Long.MAX_VALUE; Rect c = new Rect();
        for (View v : all) {
            v.getDrawingRect(c); root.offsetDescendantRectToMyCoords(v, c);
            if (from == null) return v;
            int major, minor;
            switch (dir) {
                case View.FOCUS_LEFT: if (c.right > from.left || c.centerX() >= from.centerX()) continue; major = from.left - c.right; minor = Math.abs(c.centerY() - from.centerY()); break;
                case View.FOCUS_RIGHT: if (c.left < from.right || c.centerX() <= from.centerX()) continue; major = c.left - from.right; minor = Math.abs(c.centerY() - from.centerY()); break;
                case View.FOCUS_UP: if (c.bottom > from.top || c.centerY() >= from.centerY()) continue; major = from.top - c.bottom; minor = Math.abs(c.centerX() - from.centerX()); break;
                case View.FOCUS_DOWN: if (c.top < from.bottom || c.centerY() <= from.centerY()) continue; major = c.top - from.bottom; minor = Math.abs(c.centerX() - from.centerX()); break;
                default: continue;
            }
            long score = 13L * major * major + (long) minor * minor;   // Android's weighting
            if (score < bestScore) { bestScore = score; best = v; }
        }
        return best;
    }
}
