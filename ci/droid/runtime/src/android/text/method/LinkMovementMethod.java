package android.text.method;

import android.text.Layout;
import android.text.Spannable;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.widget.TextView;

/** Android's link mover: a tap on a ClickableSpan (a URLSpan from Linkify, an app's own span) runs its onClick */
public class LinkMovementMethod extends ScrollingMovementMethod {
    private static LinkMovementMethod sInstance;
    public static MovementMethod getInstance() { if (sInstance == null) sInstance = new LinkMovementMethod(); return sInstance; }
    private ClickableSpan down;

    @Override public boolean onTouchEvent(TextView widget, Spannable buffer, MotionEvent event) {
        int action = event.getAction();
        if (action != MotionEvent.ACTION_DOWN && action != MotionEvent.ACTION_UP && action != MotionEvent.ACTION_CANCEL) return down != null;
        if (action == MotionEvent.ACTION_CANCEL) { down = null; return false; }
        ClickableSpan hit = spanAt(widget, buffer, event.getX(), event.getY());
        if (action == MotionEvent.ACTION_DOWN) { down = hit; return hit != null; }
        ClickableSpan was = down; down = null;
        if (hit != null && (was == null || was == hit)) { hit.onClick(widget); return true; }
        return was != null;
    }

    /** lab: the link under (x, y). The text is drawn natively, so the offset comes from the view's layout; when that
     * misses by a few letters the nearest link on the line still counts, as a finger is wider than a letter */
    public static ClickableSpan spanAt(TextView widget, Spannable buffer, float fx, float fy) {
        ClickableSpan[] all = buffer.getSpans(0, buffer.length(), ClickableSpan.class);
        if (all == null || all.length == 0) return null;
        Layout layout = widget.getLayout();
        if (layout == null) return all.length == 1 ? all[0] : null;
        int x = (int) fx - widget.getTotalPaddingLeft() + widget.getScrollX();
        int y = (int) fy - widget.getTotalPaddingTop() + widget.getScrollY();
        int line = layout.getLineForVertical(y);
        int off = layout.getOffsetForHorizontal(line, x);
        ClickableSpan best = null; int bestD = Integer.MAX_VALUE;
        int ls = layout.getLineStart(line), le = layout.getLineEnd(line);
        int slack = Math.max(3, (le - ls) / 6);
        for (ClickableSpan s : all) {
            int a = buffer.getSpanStart(s), b = buffer.getSpanEnd(s);
            if (a < 0) continue;
            int d = off < a ? a - off : off > b ? off - b : 0;
            if (d < bestD) { bestD = d; best = s; }
        }
        if (bestD == 0) return best;
        if (bestD <= slack) return best;
        return null;
    }
}
