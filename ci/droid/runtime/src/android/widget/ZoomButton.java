package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/** An ImageButton that repeats its click while held, every zoom-speed milliseconds. */
public class ZoomButton extends ImageButton implements View.OnLongClickListener {
    private long mZoomSpeed = 1000;
    private boolean mRepeating;
    private final Runnable mRepeater = new Runnable() {
        public void run() { if (mRepeating && isEnabled()) { performClick(); postDelayed(this, mZoomSpeed); } }
    };
    public ZoomButton(Context c) { this(c, null); }
    public ZoomButton(Context c, AttributeSet a) { this(c, a, 0); }
    public ZoomButton(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public ZoomButton(Context c, AttributeSet a, int s, int r) { super(c, a, s, r); setOnLongClickListener(this); }
    public void setZoomSpeed(long speed) { mZoomSpeed = speed; }
    public boolean onLongClick(View v) { mRepeating = true; post(mRepeater); return true; }
    @Override public boolean onTouchEvent(android.view.MotionEvent e) {
        int a = e.getAction() & 0xff;
        if (a == android.view.MotionEvent.ACTION_UP || a == android.view.MotionEvent.ACTION_CANCEL) { mRepeating = false; removeCallbacks(mRepeater); }
        return super.onTouchEvent(e);
    }
    @Override public void setEnabled(boolean e) { if (!e) { mRepeating = false; removeCallbacks(mRepeater); } super.setEnabled(e); }
}
