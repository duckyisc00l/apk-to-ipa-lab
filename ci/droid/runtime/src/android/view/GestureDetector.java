package android.view;

import android.content.Context;
import android.os.Handler;
import android.os.Message;

/** Taps, double taps, long presses, scrolls and flings from raw touches, following Android's own GestureDetector. */
public class GestureDetector {
    public interface OnGestureListener {
        boolean onDown(MotionEvent e);
        void onShowPress(MotionEvent e);
        boolean onSingleTapUp(MotionEvent e);
        boolean onScroll(MotionEvent e1, MotionEvent e2, float dx, float dy);
        void onLongPress(MotionEvent e);
        boolean onFling(MotionEvent e1, MotionEvent e2, float vx, float vy);
    }
    public interface OnDoubleTapListener {
        boolean onSingleTapConfirmed(MotionEvent e);
        boolean onDoubleTap(MotionEvent e);
        boolean onDoubleTapEvent(MotionEvent e);
    }
    public interface OnContextClickListener { boolean onContextClick(MotionEvent e); }
    public static class SimpleOnGestureListener implements OnGestureListener, OnDoubleTapListener, OnContextClickListener {
        public boolean onSingleTapUp(MotionEvent e) { return false; }
        public void onLongPress(MotionEvent e) {}
        public boolean onScroll(MotionEvent e1, MotionEvent e2, float dx, float dy) { return false; }
        public boolean onFling(MotionEvent e1, MotionEvent e2, float vx, float vy) { return false; }
        public void onShowPress(MotionEvent e) {}
        public boolean onDown(MotionEvent e) { return false; }
        public boolean onDoubleTap(MotionEvent e) { return false; }
        public boolean onDoubleTapEvent(MotionEvent e) { return false; }
        public boolean onSingleTapConfirmed(MotionEvent e) { return false; }
        public boolean onContextClick(MotionEvent e) { return false; }
    }

    private static final int SHOW_PRESS = 1, LONG_PRESS = 2, TAP = 3;
    private static final int TAP_TIMEOUT = ViewConfiguration.getTapTimeout(), DOUBLE_TAP_TIMEOUT = ViewConfiguration.getDoubleTapTimeout();
    private int mTouchSlopSq, mDoubleTapTouchSlopSq, mDoubleTapSlopSq, mMinFling, mMaxFling;
    private final Handler mHandler;
    private final OnGestureListener mListener;
    private OnDoubleTapListener mDoubleTapListener;
    private OnContextClickListener mContextClickListener;
    private boolean mStillDown, mDeferConfirmSingleTap, mInLongPress, mAlwaysInTapRegion, mAlwaysInBiggerTapRegion, mIgnoreNextUpEvent, mIsDoubleTapping, mLongpressEnabled = true;
    private MotionEvent mCurrentDownEvent, mPreviousUpEvent;
    private float mLastFocusX, mLastFocusY, mDownFocusX, mDownFocusY;
    private VelocityTracker mVelocityTracker;

    @Deprecated public GestureDetector(OnGestureListener l, Handler h) { this(null, l, h); }
    @Deprecated public GestureDetector(OnGestureListener l) { this(null, l, null); }
    public GestureDetector(Context c, OnGestureListener l) { this(c, l, null); }
    public GestureDetector(Context c, OnGestureListener l, Handler h) {
        mHandler = new Handler(h != null ? h.getLooper() : android.os.Looper.getMainLooper()) {
            @Override public void handleMessage(Message m) {
                switch (m.what) {
                    case SHOW_PRESS: if (mCurrentDownEvent != null) mListener.onShowPress(mCurrentDownEvent); break;
                    case LONG_PRESS: dispatchLongPress(); break;
                    case TAP:
                        if (mDoubleTapListener != null) {
                            if (!mStillDown) mDoubleTapListener.onSingleTapConfirmed(mCurrentDownEvent);
                            else mDeferConfirmSingleTap = true;
                        }
                        break;
                }
            }
        };
        mListener = l;
        if (l instanceof OnDoubleTapListener) mDoubleTapListener = (OnDoubleTapListener) l;
        if (l instanceof OnContextClickListener) mContextClickListener = (OnContextClickListener) l;
        ViewConfiguration vc = ViewConfiguration.get(c);
        int slop = vc.getScaledTouchSlop(), dts = vc.getScaledDoubleTapSlop();
        mTouchSlopSq = slop * slop; mDoubleTapTouchSlopSq = slop * slop; mDoubleTapSlopSq = dts * dts;
        mMinFling = vc.getScaledMinimumFlingVelocity(); mMaxFling = vc.getScaledMaximumFlingVelocity();
    }
    @Deprecated public GestureDetector(Context c, OnGestureListener l, Handler h, boolean unused) { this(c, l, h); }

    public void setOnDoubleTapListener(OnDoubleTapListener l) { mDoubleTapListener = l; }
    public void setContextClickListener(OnContextClickListener l) { mContextClickListener = l; }
    public void setIsLongpressEnabled(boolean b) { mLongpressEnabled = b; }
    public boolean isLongpressEnabled() { return mLongpressEnabled; }

    public boolean onTouchEvent(MotionEvent ev) {
        final int action = ev.getActionMasked();
        if (mVelocityTracker == null) mVelocityTracker = VelocityTracker.obtain();
        mVelocityTracker.addMovement(ev);
        final boolean pointerUp = action == MotionEvent.ACTION_POINTER_UP;
        final int skip = pointerUp ? ev.getActionIndex() : -1;
        float sx = 0, sy = 0; final int count = ev.getPointerCount(); int div = 0;
        for (int i = 0; i < count; i++) { if (skip == i) continue; sx += ev.getX(i); sy += ev.getY(i); div++; }
        if (div == 0) div = 1;
        final float fx = sx / div, fy = sy / div;
        boolean handled = false;
        switch (action) {
            case MotionEvent.ACTION_POINTER_DOWN:
                mDownFocusX = mLastFocusX = fx; mDownFocusY = mLastFocusY = fy; cancelTaps(); break;
            case MotionEvent.ACTION_POINTER_UP:
                mDownFocusX = mLastFocusX = fx; mDownFocusY = mLastFocusY = fy; break;
            case MotionEvent.ACTION_DOWN: {
                if (mDoubleTapListener != null) {
                    boolean hadTap = mHandler.hasMessages(TAP);
                    if (hadTap) mHandler.removeMessages(TAP);
                    if (mCurrentDownEvent != null && mPreviousUpEvent != null && hadTap && isConsideredDoubleTap(mCurrentDownEvent, mPreviousUpEvent, ev)) {
                        mIsDoubleTapping = true;
                        handled |= mDoubleTapListener.onDoubleTap(mCurrentDownEvent);
                        handled |= mDoubleTapListener.onDoubleTapEvent(ev);
                    } else mHandler.sendEmptyMessageDelayed(TAP, DOUBLE_TAP_TIMEOUT);
                }
                mDownFocusX = mLastFocusX = fx; mDownFocusY = mLastFocusY = fy;
                mCurrentDownEvent = MotionEvent.obtain(ev);
                mAlwaysInTapRegion = mAlwaysInBiggerTapRegion = true;
                mStillDown = true; mInLongPress = false; mDeferConfirmSingleTap = false;
                if (mLongpressEnabled) { mHandler.removeMessages(LONG_PRESS); mHandler.sendEmptyMessageDelayed(LONG_PRESS, ViewConfiguration.getLongPressTimeout()); }
                mHandler.sendEmptyMessageDelayed(SHOW_PRESS, TAP_TIMEOUT);
                handled |= mListener.onDown(ev);
                break;
            }
            case MotionEvent.ACTION_MOVE: {
                if (mInLongPress) break;
                final float dx = mLastFocusX - fx, dy = mLastFocusY - fy;
                if (mIsDoubleTapping) handled |= mDoubleTapListener.onDoubleTapEvent(ev);
                else if (mAlwaysInTapRegion) {
                    int ddx = (int) (fx - mDownFocusX), ddy = (int) (fy - mDownFocusY), dist = ddx * ddx + ddy * ddy;
                    if (dist > mTouchSlopSq) {
                        handled = mListener.onScroll(mCurrentDownEvent, ev, dx, dy);
                        mLastFocusX = fx; mLastFocusY = fy; mAlwaysInTapRegion = false;
                        mHandler.removeMessages(TAP); mHandler.removeMessages(SHOW_PRESS); mHandler.removeMessages(LONG_PRESS);
                    }
                    if (dist > mDoubleTapTouchSlopSq) mAlwaysInBiggerTapRegion = false;
                } else if (Math.abs(dx) >= 1 || Math.abs(dy) >= 1) {
                    handled = mListener.onScroll(mCurrentDownEvent, ev, dx, dy);
                    mLastFocusX = fx; mLastFocusY = fy;
                }
                break;
            }
            case MotionEvent.ACTION_UP: {
                mStillDown = false;
                MotionEvent up = MotionEvent.obtain(ev);
                if (mIsDoubleTapping) handled |= mDoubleTapListener.onDoubleTapEvent(ev);
                else if (mInLongPress) { mHandler.removeMessages(TAP); mInLongPress = false; }
                else if (mAlwaysInTapRegion && !mIgnoreNextUpEvent) {
                    handled = mListener.onSingleTapUp(ev);
                    if (mDeferConfirmSingleTap && mDoubleTapListener != null) mDoubleTapListener.onSingleTapConfirmed(ev);
                } else if (!mIgnoreNextUpEvent && mCurrentDownEvent != null) {
                    final int id = ev.getPointerId(0);
                    mVelocityTracker.computeCurrentVelocity(1000, mMaxFling);
                    final float vy = mVelocityTracker.getYVelocity(id), vx = mVelocityTracker.getXVelocity(id);
                    if (Math.abs(vy) > mMinFling || Math.abs(vx) > mMinFling) handled = mListener.onFling(mCurrentDownEvent, ev, vx, vy);
                }
                mPreviousUpEvent = up;
                if (mVelocityTracker != null) { mVelocityTracker.recycle(); mVelocityTracker = null; }
                mIsDoubleTapping = false; mDeferConfirmSingleTap = false; mIgnoreNextUpEvent = false;
                mHandler.removeMessages(SHOW_PRESS); mHandler.removeMessages(LONG_PRESS);
                break;
            }
            case MotionEvent.ACTION_CANCEL: cancel(); break;
        }
        return handled;
    }
    public boolean onGenericMotionEvent(MotionEvent ev) { return false; }

    private void cancel() {
        mHandler.removeMessages(SHOW_PRESS); mHandler.removeMessages(LONG_PRESS); mHandler.removeMessages(TAP);
        if (mVelocityTracker != null) { mVelocityTracker.recycle(); mVelocityTracker = null; }
        mIsDoubleTapping = false; mStillDown = false; mAlwaysInTapRegion = false; mAlwaysInBiggerTapRegion = false; mDeferConfirmSingleTap = false; mInLongPress = false; mIgnoreNextUpEvent = false;
    }
    private void cancelTaps() {
        mHandler.removeMessages(SHOW_PRESS); mHandler.removeMessages(LONG_PRESS); mHandler.removeMessages(TAP);
        mIsDoubleTapping = false; mAlwaysInTapRegion = false; mAlwaysInBiggerTapRegion = false; mDeferConfirmSingleTap = false; mInLongPress = false; mIgnoreNextUpEvent = false;
    }
    private boolean isConsideredDoubleTap(MotionEvent firstDown, MotionEvent firstUp, MotionEvent secondDown) {
        if (!mAlwaysInBiggerTapRegion) return false;
        long t = secondDown.getEventTime() - firstUp.getEventTime();
        if (t > DOUBLE_TAP_TIMEOUT || t < 40) return false;
        int dx = (int) firstDown.getX() - (int) secondDown.getX(), dy = (int) firstDown.getY() - (int) secondDown.getY();
        return dx * dx + dy * dy < mDoubleTapSlopSq;
    }
    private void dispatchLongPress() {
        mHandler.removeMessages(TAP); mDeferConfirmSingleTap = false; mInLongPress = true;
        if (mCurrentDownEvent != null) mListener.onLongPress(mCurrentDownEvent);
    }
}
