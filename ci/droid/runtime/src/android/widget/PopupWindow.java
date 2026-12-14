package android.widget;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import lab.droid.Droid;

/**
 * A floating view over the screen (dropdowns, overflow menus, tooltips). It is drawn as an overlay above the app:
 * a focusable popup, or one that closes on an outside tap, gets a clear layer behind it that catches those taps;
 * any other popup is just the card, so taps around it still reach the app (an autocomplete list under a text field).
 */
public class PopupWindow {
    public static final int INPUT_METHOD_FROM_FOCUSABLE = 0, INPUT_METHOD_NEEDED = 1, INPUT_METHOD_NOT_NEEDED = 2;
    public interface OnDismissListener { void onDismiss(); }

    private final Context mContext;
    private View mContentView;
    private int mWidth = ViewGroup.LayoutParams.WRAP_CONTENT, mHeight = ViewGroup.LayoutParams.WRAP_CONTENT;
    private boolean mFocusable, mOutsideTouchable, mTouchable = true, mClipping = true, mShowing, mAbove, mOverlap, mSplit, mInDecor = true;
    private Drawable mBackground; private float mElevation;
    private int mAnimStyle = -1, mInputMethodMode, mSoftInputMode, mLayoutType;
    private OnDismissListener mOnDismiss; private View.OnTouchListener mTouchInterceptor;
    private FrameLayout mLayer, mCard;
    private View mAnchor; private int mXoff, mYoff, mGravity;

    public PopupWindow(Context c) { this(c, null); }
    public PopupWindow(Context c, AttributeSet a) { this(c, a, 0); }
    public PopupWindow(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public PopupWindow(Context c, AttributeSet a, int s, int r) { mContext = c; }
    public PopupWindow() { this((View) null, 0, 0, false); }
    public PopupWindow(View content) { this(content, 0, 0, false); }
    public PopupWindow(int w, int h) { this((View) null, w, h, false); }
    public PopupWindow(View content, int w, int h) { this(content, w, h, false); }
    public PopupWindow(View content, int w, int h, boolean focusable) { mContext = content == null ? Droid.app : content.getContext(); mContentView = content; mWidth = w; mHeight = h; mFocusable = focusable; }

    public View getContentView() { return mContentView; }
    public void setContentView(View v) { if (mShowing) return; mContentView = v; }
    public Drawable getBackground() { return mBackground; }
    public void setBackgroundDrawable(Drawable d) { mBackground = d; if (mCard != null) mCard.setBackground(d); }
    public float getElevation() { return mElevation; }
    public void setElevation(float e) { mElevation = e; if (mCard != null) mCard.setElevation(e); }
    public int getAnimationStyle() { return mAnimStyle; }
    public void setAnimationStyle(int s) { mAnimStyle = s; }
    public void setEpicenterBounds(Rect r) {}
    public Rect getEpicenterBounds() { return null; }
    public boolean isFocusable() { return mFocusable; }
    public void setFocusable(boolean f) { mFocusable = f; }
    public int getInputMethodMode() { return mInputMethodMode; }
    public void setInputMethodMode(int m) { mInputMethodMode = m; }
    public void setSoftInputMode(int m) { mSoftInputMode = m; }
    public int getSoftInputMode() { return mSoftInputMode; }
    public boolean isTouchable() { return mTouchable; }
    public void setTouchable(boolean t) { mTouchable = t; }
    public boolean isOutsideTouchable() { return mOutsideTouchable; }
    public void setOutsideTouchable(boolean t) { mOutsideTouchable = t; }
    public boolean isClippingEnabled() { return mClipping; }
    public void setClippingEnabled(boolean c) { mClipping = c; }
    public boolean isClippedToScreen() { return mClipping; }
    public void setIsClippedToScreen(boolean c) { mClipping = c; }
    public boolean isSplitTouchEnabled() { return mSplit; }
    public void setSplitTouchEnabled(boolean s) { mSplit = s; }
    public boolean isLayoutInScreenEnabled() { return false; }
    public void setLayoutInScreenEnabled(boolean e) {}
    public boolean isLaidOutInScreen() { return false; }
    public void setIsLaidOutInScreen(boolean e) {}
    public boolean isAttachedInDecor() { return mInDecor; }
    public void setAttachedInDecor(boolean e) { mInDecor = e; }
    public void setLayoutInsetDecor(boolean e) {}
    public void setOverlapAnchor(boolean o) { mOverlap = o; }
    public boolean getOverlapAnchor() { return mOverlap; }
    public void setWindowLayoutType(int t) { mLayoutType = t; }
    public int getWindowLayoutType() { return mLayoutType; }
    public void setTouchModal(boolean m) {}
    public void setTouchInterceptor(View.OnTouchListener l) { mTouchInterceptor = l; }
    public void setWindowLayoutMode(int w, int h) {}
    public int getWidth() { return mWidth; }
    public void setWidth(int w) { mWidth = w; }
    public int getHeight() { return mHeight; }
    public void setHeight(int h) { mHeight = h; }
    public boolean isShowing() { return mShowing; }
    public boolean isAboveAnchor() { return mAbove; }
    public void setOnDismissListener(OnDismissListener l) { mOnDismiss = l; }

    public int getMaxAvailableHeight(View anchor) { return getMaxAvailableHeight(anchor, 0); }
    public int getMaxAvailableHeight(View anchor, int yOffset) { return getMaxAvailableHeight(anchor, yOffset, false); }
    public int getMaxAvailableHeight(View anchor, int yOffset, boolean ignoreBottomDecorations) {
        int[] l = new int[2]; anchor.getLocationInWindow(l);
        int screen = Droid.screen == null ? Droid.be.screenHeight() : Droid.screen.getHeight();
        int below = screen - (l[1] + anchor.getHeight()) - yOffset, above = l[1] + yOffset;
        int pad = 0; if (mBackground != null) { Rect r = new Rect(); if (mBackground.getPadding(r)) pad = r.top + r.bottom; }
        return Math.max(below, above) - pad;
    }

    public void showAtLocation(View parent, int gravity, int x, int y) {
        if (mShowing || mContentView == null) return;
        mAnchor = null; mGravity = gravity == Gravity.NO_GRAVITY ? Gravity.TOP | Gravity.START : gravity; mXoff = x; mYoff = y;
        show();
    }
    public void showAsDropDown(View anchor) { showAsDropDown(anchor, 0, 0); }
    public void showAsDropDown(View anchor, int xoff, int yoff) { showAsDropDown(anchor, xoff, yoff, Gravity.TOP | Gravity.START); }
    public void showAsDropDown(View anchor, int xoff, int yoff, int gravity) {
        if (mShowing || mContentView == null) return;
        mAnchor = anchor; mXoff = xoff; mYoff = yoff; mGravity = gravity;
        show();
    }
    private void show() {
        mShowing = true;
        mCard = new FrameLayout(mContext);
        if (mBackground != null) mCard.setBackground(mBackground);
        if (mElevation > 0) mCard.setElevation(mElevation);
        mCard.setClickable(true);
        if (mContentView.getParent() instanceof ViewGroup) ((ViewGroup) mContentView.getParent()).removeView(mContentView);
        mCard.addView(mContentView, new FrameLayout.LayoutParams(mWidth == ViewGroup.LayoutParams.MATCH_PARENT ? -1 : -2, mHeight == ViewGroup.LayoutParams.MATCH_PARENT ? -1 : -2));
        FrameLayout.LayoutParams lp = place();
        if (mFocusable || mOutsideTouchable) {
            mLayer = new FrameLayout(mContext);
            mLayer.setOnTouchListener(new View.OnTouchListener() { public boolean onTouch(View v, MotionEvent e) {
                if (mTouchInterceptor != null) { MotionEvent o = MotionEvent.obtain(e); o.setAction(MotionEvent.ACTION_OUTSIDE); if (mTouchInterceptor.onTouch(mContentView, o)) return true; }
                if (e.getAction() == MotionEvent.ACTION_DOWN) dismiss();
                return true;
            } });
            mLayer.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { dismiss(); } });
            mLayer.addView(mCard, lp);
            Droid.addOverlay(mLayer);
        } else {
            Droid.addOverlay(mCard, lp);
        }
    }
    /** where the card goes: below the anchor (or above it when there is more room there), or at the given gravity */
    private FrameLayout.LayoutParams place() {
        int w = mWidth == 0 ? -2 : mWidth, h = mHeight == 0 ? -2 : mHeight;
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(w, h, Gravity.TOP | Gravity.LEFT);
        int screenH = Droid.screen == null ? Droid.be.screenHeight() : Droid.screen.getHeight(), screenW = Droid.screen == null ? Droid.be.screenWidth() : Droid.screen.getWidth();
        if (mAnchor == null) {
            lp.gravity = mGravity; lp.leftMargin = mXoff; lp.topMargin = mYoff;
            if ((mGravity & Gravity.VERTICAL_GRAVITY_MASK) == Gravity.BOTTOM) { lp.topMargin = 0; lp.bottomMargin = mYoff; }
            if ((mGravity & Gravity.HORIZONTAL_GRAVITY_MASK) == Gravity.RIGHT || (mGravity & Gravity.RELATIVE_HORIZONTAL_GRAVITY_MASK) == Gravity.END) { lp.leftMargin = 0; lp.rightMargin = mXoff; }
            return lp;
        }
        int[] a = new int[2]; mAnchor.getLocationInWindow(a);
        int cw = w > 0 ? w : -1, ch = h > 0 ? h : -1;
        if (cw < 0 || ch < 0) {
            int ws = w == -1 ? View.MeasureSpec.makeMeasureSpec(screenW, View.MeasureSpec.EXACTLY) : View.MeasureSpec.makeMeasureSpec(screenW, View.MeasureSpec.AT_MOST);
            mCard.measure(ws, View.MeasureSpec.makeMeasureSpec(screenH, View.MeasureSpec.AT_MOST));
            if (cw < 0) cw = mCard.getMeasuredWidth(); if (ch < 0) ch = mCard.getMeasuredHeight();
        }
        int x = a[0] + mXoff;
        if ((Gravity.getAbsoluteGravity(mGravity, mAnchor.getLayoutDirection()) & Gravity.HORIZONTAL_GRAVITY_MASK) == Gravity.RIGHT) x = a[0] + mAnchor.getWidth() - cw + mXoff;
        int below = a[1] + (mOverlap ? 0 : mAnchor.getHeight()) + mYoff;
        int y = below; mAbove = false;
        if (below + ch > screenH && a[1] - ch - mYoff >= 0) { y = a[1] - ch - mYoff + (mOverlap ? mAnchor.getHeight() : 0); mAbove = true; }
        if (mClipping) { x = Math.max(0, Math.min(x, screenW - cw)); y = Math.max(0, Math.min(y, screenH - Math.min(ch, screenH))); }
        if (ch > screenH - y) lp.height = screenH - y;
        lp.leftMargin = x; lp.topMargin = y;
        return lp;
    }
    public void update() { if (!mShowing) return; FrameLayout.LayoutParams lp = place(); mCard.setLayoutParams(lp); }
    public void update(int w, int h) { mWidth = w; mHeight = h; update(); }
    public void update(int x, int y, int w, int h) { update(x, y, w, h, false); }
    public void update(int x, int y, int w, int h, boolean force) { if (x >= 0 || y >= 0) { mAnchor = null; mXoff = Math.max(0, x); mYoff = Math.max(0, y); mGravity = Gravity.TOP | Gravity.LEFT; } if (w >= 0) mWidth = w; if (h >= 0) mHeight = h; update(); }
    public void update(View anchor, int w, int h) { mAnchor = anchor; update(w, h); }
    public void update(View anchor, int xoff, int yoff, int w, int h) { mAnchor = anchor; mXoff = xoff; mYoff = yoff; update(w, h); }
    public void dismiss() {
        if (!mShowing) return;
        mShowing = false;
        if (mLayer != null) { Droid.removeOverlay(mLayer); mLayer.removeAllViews(); mLayer = null; }
        else if (mCard != null) Droid.removeOverlay(mCard);
        if (mCard != null) { mCard.removeAllViews(); mCard = null; }
        if (mOnDismiss != null) Droid.guard("PopupWindow.onDismiss", new Runnable() { public void run() { mOnDismiss.onDismiss(); } });
    }
}
