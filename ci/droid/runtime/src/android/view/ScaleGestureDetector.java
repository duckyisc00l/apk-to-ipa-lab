package android.view;

import android.content.Context;
import android.os.Handler;

/** Two-finger pinch: span between pointers around their focus, as Android reports it. */
public class ScaleGestureDetector {
    public interface OnScaleGestureListener {
        boolean onScale(ScaleGestureDetector d);
        boolean onScaleBegin(ScaleGestureDetector d);
        void onScaleEnd(ScaleGestureDetector d);
    }
    public static class SimpleOnScaleGestureListener implements OnScaleGestureListener {
        public boolean onScale(ScaleGestureDetector d) { return false; }
        public boolean onScaleBegin(ScaleGestureDetector d) { return true; }
        public void onScaleEnd(ScaleGestureDetector d) {}
    }
    private final OnScaleGestureListener mListener;
    private float mFocusX, mFocusY, mCurrSpan, mPrevSpan, mInitialSpan, mCurrSpanX, mCurrSpanY, mPrevSpanX, mPrevSpanY;
    private long mCurrTime, mPrevTime;
    private boolean mInProgress, mQuickScale = true, mStylus;
    private final int mSpanSlop, mMinSpan;

    public ScaleGestureDetector(Context c, OnScaleGestureListener l) { this(c, l, null); }
    public ScaleGestureDetector(Context c, OnScaleGestureListener l, Handler h) {
        mListener = l;
        ViewConfiguration vc = ViewConfiguration.get(c);
        mSpanSlop = vc.getScaledTouchSlop() * 2; mMinSpan = vc.getScaledMinimumScalingSpan();
    }
    public boolean onTouchEvent(MotionEvent ev) {
        mCurrTime = ev.getEventTime();
        final int action = ev.getActionMasked();
        final boolean streamComplete = action == MotionEvent.ACTION_UP || action == MotionEvent.ACTION_CANCEL;
        if (action == MotionEvent.ACTION_DOWN || streamComplete) {
            if (mInProgress) { mListener.onScaleEnd(this); mInProgress = false; mInitialSpan = 0; }
            if (streamComplete) return true;
        }
        final boolean configChanged = action == MotionEvent.ACTION_DOWN || action == MotionEvent.ACTION_POINTER_UP || action == MotionEvent.ACTION_POINTER_DOWN;
        final boolean pointerUp = action == MotionEvent.ACTION_POINTER_UP;
        final int skip = pointerUp ? ev.getActionIndex() : -1;
        final int count = ev.getPointerCount();
        int div = pointerUp ? count - 1 : count; if (div <= 0) div = 1;
        float sx = 0, sy = 0;
        for (int i = 0; i < count; i++) { if (skip == i) continue; sx += ev.getX(i); sy += ev.getY(i); }
        final float fx = sx / div, fy = sy / div;
        float devX = 0, devY = 0;
        for (int i = 0; i < count; i++) { if (skip == i) continue; devX += Math.abs(ev.getX(i) - fx); devY += Math.abs(ev.getY(i) - fy); }
        devX /= div; devY /= div;
        final float spanX = devX * 2, spanY = devY * 2;
        final float span = (float) Math.hypot(spanX, spanY);
        final boolean wasInProgress = mInProgress;
        mFocusX = fx; mFocusY = fy;
        if (mInProgress && (span < mMinSpan || configChanged)) { mListener.onScaleEnd(this); mInProgress = false; mInitialSpan = span; }
        if (configChanged) { mPrevSpanX = mCurrSpanX = spanX; mPrevSpanY = mCurrSpanY = spanY; mInitialSpan = mPrevSpan = mCurrSpan = span; }
        final int minSpan = mMinSpan;
        if (!mInProgress && span >= minSpan && count - (pointerUp ? 1 : 0) >= 2 && (wasInProgress || Math.abs(span - mInitialSpan) > mSpanSlop)) {
            mPrevSpanX = mCurrSpanX = spanX; mPrevSpanY = mCurrSpanY = spanY; mPrevSpan = mCurrSpan = span; mPrevTime = mCurrTime;
            mInProgress = mListener.onScaleBegin(this);
        }
        if (action == MotionEvent.ACTION_MOVE) {
            mCurrSpanX = spanX; mCurrSpanY = spanY; mCurrSpan = span;
            boolean update = true;
            if (mInProgress) update = mListener.onScale(this);
            if (update) { mPrevSpanX = mCurrSpanX; mPrevSpanY = mCurrSpanY; mPrevSpan = mCurrSpan; mPrevTime = mCurrTime; }
        }
        return true;
    }
    public void setQuickScaleEnabled(boolean b) { mQuickScale = b; }
    public boolean isQuickScaleEnabled() { return mQuickScale; }
    public void setStylusScaleEnabled(boolean b) { mStylus = b; }
    public boolean isStylusScaleEnabled() { return mStylus; }
    public boolean isInProgress() { return mInProgress; }
    public float getFocusX() { return mFocusX; }
    public float getFocusY() { return mFocusY; }
    public float getCurrentSpan() { return mCurrSpan; }
    public float getCurrentSpanX() { return mCurrSpanX; }
    public float getCurrentSpanY() { return mCurrSpanY; }
    public float getPreviousSpan() { return mPrevSpan; }
    public float getPreviousSpanX() { return mPrevSpanX; }
    public float getPreviousSpanY() { return mPrevSpanY; }
    public float getScaleFactor() { return mPrevSpan > 0 ? mCurrSpan / mPrevSpan : 1; }
    public long getTimeDelta() { return mCurrTime - mPrevTime; }
    public long getEventTime() { return mCurrTime; }
    public int getMinSpan() { return mMinSpan; }
    public int getSpanSlop() { return mSpanSlop; }
}
