package android.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import lab.droid.*;

public class SeekBar extends AbsSeekBar {
    public interface OnSeekBarChangeListener {
        void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser);
        void onStartTrackingTouch(SeekBar seekBar);
        void onStopTrackingTouch(SeekBar seekBar);
    }
    private OnSeekBarChangeListener mListener;
    public SeekBar(Context c) { this(c, null); }
    public SeekBar(Context c, AttributeSet a) { this(c, a, 0); }
    public SeekBar(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public SeekBar(Context c, AttributeSet a, int s, int r) { super(c, a, s, r); mIndeterminate = false; mHorizontal = true; }
    @Override protected String lab$kind() { return "seek"; }
    @Override protected void lab$initNative(NView n) {
        super.lab$initNative(n);
        n.setOnChange(new Runnable() { public void run() {
            final int v = Res.parseInt(nv().getText()) + mMin;
            final SeekBar self = SeekBar.this;
            Droid.guard("onProgressChanged", new Runnable() { public void run() {
                if (v == mProgress) return; mProgress = v;
                if (mListener != null) { mListener.onStartTrackingTouch(self); mListener.onProgressChanged(self, v, true); mListener.onStopTrackingTouch(self); }
            }});
        }});
    }
    @Override public synchronized void setProgress(int p) {
        int old = mProgress; super.setProgress(p);
        if (old != mProgress && mListener != null) mListener.onProgressChanged(this, mProgress, false);
    }
    public void setOnSeekBarChangeListener(OnSeekBarChangeListener l) { mListener = l; }
    public void setThumb(Drawable d) {}
    public void setThumbOffset(int o) {}
    public void setKeyProgressIncrement(int i) {}
    @Override protected void onMeasure(int w, int h) {
        float d = Droid.res.density();
        setMeasuredDimension(resolveSize(Math.round(160 * d), w), resolveSize(Math.round(40 * d) + getPaddingTop() + getPaddingBottom(), h));
    }
}
