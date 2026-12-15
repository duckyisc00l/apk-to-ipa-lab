package android.view;

import android.content.Context;
import android.util.AttributeSet;
import java.util.*;
import lab.droid.*;

public abstract class ViewGroup extends View implements ViewParent, ViewManager {
    /** as Android: this group's own state only, its children's left to them (RecyclerView, ViewPager keep theirs) */
    protected void dispatchFreezeSelfOnly(android.util.SparseArray<android.os.Parcelable> c) {
        if (getId() != NO_ID && isSaveEnabled()) { android.os.Parcelable st = onSaveInstanceState(); if (st != null) c.put(getId(), st); }
    }
    protected void dispatchThawSelfOnly(android.util.SparseArray<android.os.Parcelable> c) {
        if (getId() != NO_ID) { android.os.Parcelable st = c.get(getId()); if (st != null) onRestoreInstanceState(st); }
    }

    @Override public ViewGroupOverlay getOverlay() { if (lab$overlay == null) lab$overlay = new ViewGroupOverlay(this); return (ViewGroupOverlay) lab$overlay; }
    public static final int FOCUS_BEFORE_DESCENDANTS = 0x20000, FOCUS_AFTER_DESCENDANTS = 0x40000, FOCUS_BLOCK_DESCENDANTS = 0x60000;
    public static final int LAYOUT_MODE_CLIP_BOUNDS = 0, LAYOUT_MODE_OPTICAL_BOUNDS = 1;
    public static final int PERSISTENT_NO_CACHE = 0;
    private final ArrayList<View> mChildren = new ArrayList<View>();
    private OnHierarchyChangeListener mHierarchyListener;

    public interface OnHierarchyChangeListener { void onChildViewAdded(View parent, View child); void onChildViewRemoved(View parent, View child); }

    public static class LayoutParams {
        public static final int MATCH_PARENT = -1, FILL_PARENT = -1, WRAP_CONTENT = -2;
        public int width, height;
        public android.view.animation.LayoutAnimationController.AnimationParameters layoutAnimationParameters;
        public LayoutParams(int width, int height) { this.width = width; this.height = height; }
        public LayoutParams(LayoutParams source) { this.width = source.width; this.height = source.height; }
        public LayoutParams(Context c, AttributeSet attrs) {
            Attrs la = Attrs.of(attrs);
            if (la != null) { width = la.size("layout_width", WRAP_CONTENT); height = la.size("layout_height", WRAP_CONTENT); }
            else { width = WRAP_CONTENT; height = WRAP_CONTENT; }
        }
        LayoutParams() {}
        protected void setBaseAttributes(android.content.res.TypedArray a, int wAttr, int hAttr) {}
        public void resolveLayoutDirection(int d) {}
    }
    public static class MarginLayoutParams extends LayoutParams {
        public int leftMargin, topMargin, rightMargin, bottomMargin;
        public MarginLayoutParams(int w, int h) { super(w, h); }
        public MarginLayoutParams(MarginLayoutParams s) { super(s); leftMargin = s.leftMargin; topMargin = s.topMargin; rightMargin = s.rightMargin; bottomMargin = s.bottomMargin; }
        public MarginLayoutParams(LayoutParams s) { super(s); if (s instanceof MarginLayoutParams) { MarginLayoutParams m = (MarginLayoutParams) s; leftMargin = m.leftMargin; topMargin = m.topMargin; rightMargin = m.rightMargin; bottomMargin = m.bottomMargin; } }
        public MarginLayoutParams(Context c, AttributeSet attrs) {
            super(c, attrs);
            if (Attrs.of(attrs) != null) {
                Attrs a = Attrs.of(attrs);
                float m = a.dimen("layout_margin", -1);
                float mh = a.dimen("layout_marginHorizontal", m), mv = a.dimen("layout_marginVertical", m);
                leftMargin = Math.round(a.dimen("layout_marginLeft", a.dimen("layout_marginStart", Math.max(mh, 0))));
                rightMargin = Math.round(a.dimen("layout_marginRight", a.dimen("layout_marginEnd", Math.max(mh, 0))));
                topMargin = Math.round(a.dimen("layout_marginTop", Math.max(mv, 0)));
                bottomMargin = Math.round(a.dimen("layout_marginBottom", Math.max(mv, 0)));
            }
        }
        public void setMargins(int l, int t, int r, int b) { leftMargin = l; topMargin = t; rightMargin = r; bottomMargin = b; }
        public void setMarginStart(int s) { leftMargin = s; }
        public void setMarginEnd(int e) { rightMargin = e; }
        public int getMarginStart() { return leftMargin; }
        public int getMarginEnd() { return rightMargin; }
        public boolean isMarginRelative() { return false; }
        public int getLayoutDirection() { return 0; }
        public void setLayoutDirection(int d) {}
    }

    public ViewGroup(Context c) { super(c); }
    public ViewGroup(Context c, AttributeSet a) { super(c, a); }
    public ViewGroup(Context c, AttributeSet a, int s) { super(c, a, s); }
    public ViewGroup(Context c, AttributeSet a, int s, int r) { super(c, a, s, r); }

    // ---- children ----
    public int getChildCount() { return mChildren.size(); }
    public View getChildAt(int i) { return i < 0 || i >= mChildren.size() ? null : mChildren.get(i); }
    public int indexOfChild(View c) { return mChildren.indexOf(c); }
    /** the real child list (AbsListView.getChildAt hands out item views instead of cells) */
    public final View lab$childAt(int i) { return mChildren.get(i); }
    public void addView(View child) { addView(child, -1); }
    public void addView(View child, int index) {
        LayoutParams p = child.getLayoutParams();
        if (p == null) { p = generateDefaultLayoutParams(); if (p == null) throw new IllegalArgumentException("generateDefaultLayoutParams() cannot return null"); }
        addView(child, index, p);
    }
    public void addView(View child, int w, int h) { LayoutParams p = generateDefaultLayoutParams(); p.width = w; p.height = h; addView(child, -1, p); }
    public void addView(View child, LayoutParams p) { addView(child, -1, p); }
    public void addView(View child, int index, LayoutParams p) { lab$addViewInner(child, index, p, true); }
    // shared by addView and addViewInLayout; the latter must not call the overridable addView (ViewPager's addView
    // calls addViewInLayout while laying out, so going back through addView loops until the stack runs out)
    private void lab$addViewInner(View child, int index, LayoutParams p, boolean relayout) {
        if (child.mParent != null) throw new IllegalStateException("The specified child already has a parent. You must call removeView() on the child's parent first.");
        if (!checkLayoutParams(p)) p = generateLayoutParams(p);
        child.mLayoutParams = p; child.lab$resolveParams();
        if (index < 0 || index > mChildren.size()) index = mChildren.size();
        mChildren.add(index, child);
        child.mParent = this;
        if (index == mChildren.size() - 1) lab$nativeParent().add(child.nv());
        else lab$nativeParent().addBefore(child.nv(), mChildren.get(index + 1).nv());
        if (lab$attached) { lab$attachTree(child, true); View.lab$applyInsets(child); }
        onViewAdded(child);
        if (mHierarchyListener != null) mHierarchyListener.onChildViewAdded(this, child);
        if (relayout) requestLayout();
    }
    protected boolean addViewInLayout(View child, int index, LayoutParams p) { if (p == null) p = generateDefaultLayoutParams(); lab$addViewInner(child, index, p, false); return true; }
    protected boolean addViewInLayout(View child, int index, LayoutParams p, boolean prevent) { return addViewInLayout(child, index, p); }
    // as Android: attach/detach move a child in and out of the list without the add/remove callbacks
    // (RecyclerView recycles this way; ViewPager2 attaches its RecyclerView so and refuses any other child)
    protected void attachViewToParent(View child, int index, LayoutParams p) {
        child.mLayoutParams = p != null ? p : child.mLayoutParams; child.lab$resolveParams();
        if (index < 0 || index > mChildren.size()) index = mChildren.size();
        mChildren.add(index, child);
        child.mParent = this;
        if (index == mChildren.size() - 1) lab$nativeParent().add(child.nv());
        else lab$nativeParent().addBefore(child.nv(), mChildren.get(index + 1).nv());
        if (lab$attached && !child.lab$attached) { lab$attachTree(child, true); View.lab$applyInsets(child); }
    }
    protected void detachViewFromParent(View child) { int i = mChildren.indexOf(child); if (i >= 0) detachViewFromParent(i); }
    protected void detachViewFromParent(int index) {
        if (index < 0 || index >= mChildren.size()) return;
        View c = mChildren.remove(index);
        lab$nativeParent().remove(c.nv());
        c.mParent = null;
    }
    protected void detachViewsFromParent(int start, int count) { for (int i = 0; i < count; i++) detachViewFromParent(start); }
    protected void detachAllViewsFromParent() { while (!mChildren.isEmpty()) detachViewFromParent(mChildren.size() - 1); }
    protected void removeDetachedView(View child, boolean animate) { View f = child.findFocus(); if (f != null) f.lab$loseFocus(); if (lab$focusedChild == child) clearChildFocus(child); if (child.lab$attached) lab$attachTree(child, false); }
    /** where children's native widgets go (ScrollView: its scroll area) */
    protected NView lab$nativeParent() { return nv(); }
    protected int lab$childScrollX() { return 0; }
    protected int lab$childScrollY() { return 0; }
    public void updateViewLayout(View v, LayoutParams p) { v.setLayoutParams(p); }
    // as Android: each remove goes through a private step, never through another overridable remove method, because
    // apps override them and call each other (a ViewGroup whose removeView calls removeViewInLayout looped until the
    // stack ran out); only removeAllViews goes through removeAllViewsInLayout, as Android's does
    public void removeView(View child) { int i = mChildren.indexOf(child); if (i >= 0) lab$removeAt(i, true); }
    public void removeViewInLayout(View child) { int i = mChildren.indexOf(child); if (i >= 0) lab$removeAt(i, false); }
    public void removeViewAt(int i) { lab$removeAt(i, true); }
    private void lab$removeAt(int i, boolean relayout) {
        View c = mChildren.remove(i);
        if (c == lab$focusedChild) { View f = c.findFocus(); if (f != null) f.lab$loseFocus(); if (lab$focusedChild == c) clearChildFocus(c); }   // as Android: removing the focused view takes focus with it
        lab$nativeParent().remove(c.nv());
        c.mParent = null;
        if (c.lab$attached) lab$attachTree(c, false);
        onViewRemoved(c);
        if (mHierarchyListener != null) mHierarchyListener.onChildViewRemoved(this, c);
        if (relayout) requestLayout();
    }
    public void removeViews(int start, int count) { for (int i = 0; i < count && start < mChildren.size(); i++) lab$removeAt(start, false); requestLayout(); }
    public void removeViewsInLayout(int start, int count) { for (int i = 0; i < count && start < mChildren.size(); i++) lab$removeAt(start, false); }
    public void removeAllViews() { removeAllViewsInLayout(); requestLayout(); }
    public void removeAllViewsInLayout() { while (!mChildren.isEmpty()) lab$removeAt(mChildren.size() - 1, false); }
    public void onViewAdded(View child) {}
    public void onViewRemoved(View child) {}
    public void setOnHierarchyChangeListener(OnHierarchyChangeListener l) { mHierarchyListener = l; }
    private boolean lab$suppressed, lab$requestedWhileSuppressed;
    /** as Android: while suppressed, layout requests wait and come through once it ends (transitions use this) */
    public void suppressLayout(boolean s) { lab$suppressed = s; if (!s && lab$requestedWhileSuppressed) { lab$requestedWhileSuppressed = false; requestLayout(); } }
    public boolean isLayoutSuppressed() { return lab$suppressed; }
    @Override public void requestLayout() { if (lab$suppressed) { lab$requestedWhileSuppressed = true; return; } super.requestLayout(); }
    public void bringChildToFront(View child) { int i = mChildren.indexOf(child); if (i < 0) return; mChildren.remove(i); mChildren.add(child); NView n = lab$nativeParent(); n.remove(child.nv()); n.add(child.nv()); requestLayout(); }

    @Override public WindowInsets dispatchApplyWindowInsets(WindowInsets i) {
        WindowInsets r = super.dispatchApplyWindowInsets(i); if (r == null) r = i;
        for (int k = 0; k < mChildren.size(); k++) mChildren.get(k).dispatchApplyWindowInsets(r);
        return r;
    }
    // as Android: a parent is attached before its children and detached after them
    static void lab$attachTree(View v, boolean a) {
        if (a) v.lab$attach(true);
        if (v instanceof ViewGroup) { ViewGroup g = (ViewGroup) v; for (int i = 0; i < g.mChildren.size(); i++) lab$attachTree(g.mChildren.get(i), a); }
        if (!a) v.lab$attach(false);
    }
    /** for the runtime: the window root becomes attached */
    public void lab$attachRoot(boolean a) { lab$attachTree(this, a); }

    @Override protected View lab$find(int id) {
        if (id == getId() && id != NO_ID) return this;
        for (int i = 0; i < mChildren.size(); i++) { View f = mChildren.get(i).lab$find(id); if (f != null) return f; }
        return null;
    }
    @Override protected View lab$findTag(Object tag) {
        View s = super.lab$findTag(tag); if (s != null) return s;
        for (int i = 0; i < mChildren.size(); i++) { View f = mChildren.get(i).lab$findTag(tag); if (f != null) return f; }
        return null;
    }
    private View lab$focusedChild;
    /** as Android: a key goes to the focused view, down the chain of focused children */
    @Override public boolean dispatchKeyEvent(KeyEvent e) {
        if (isFocused()) return super.dispatchKeyEvent(e);
        return lab$focusedChild != null && lab$focusedChild.dispatchKeyEvent(e);
    }
    @Override public boolean dispatchKeyEventPreIme(KeyEvent e) {
        if (isFocused()) return super.dispatchKeyEventPreIme(e);
        return lab$focusedChild != null && lab$focusedChild.dispatchKeyEventPreIme(e);
    }
    public View getFocusedChild() { return lab$focusedChild; }
    public void clearChildFocus(View child) { if (lab$focusedChild != child) return; lab$focusedChild = null; if (getParent() != null) getParent().clearChildFocus(this); }
    public void requestChildFocus(View child, View focused) { lab$focusedChild = child; if (getParent() != null) getParent().requestChildFocus(this, focused); }
    @Override public boolean requestFocus(int direction, android.graphics.Rect prev) {
        int f = getDescendantFocusability();
        if (f == FOCUS_BLOCK_DESCENDANTS) return super.requestFocus(direction, prev);
        if (f == FOCUS_BEFORE_DESCENDANTS && super.requestFocus(direction, prev)) return true;
        if (onRequestFocusInDescendants(direction, prev)) return true;
        return f == FOCUS_AFTER_DESCENDANTS && super.requestFocus(direction, prev);
    }
    protected boolean onRequestFocusInDescendants(int direction, android.graphics.Rect prev) {
        int n = getChildCount(); boolean back = direction == View.FOCUS_UP || direction == View.FOCUS_LEFT || direction == View.FOCUS_BACKWARD;
        for (int k = 0; k < n; k++) { View c = getChildAt(back ? n - 1 - k : k); if (c.getVisibility() == VISIBLE && c.requestFocus(direction, prev)) return true; }
        return false;
    }
    @Override public View findFocus() { if (isFocused()) return this; return lab$focusedChild == null ? null : lab$focusedChild.findFocus(); }
    @Override public void clearFocus() { if (lab$focusedChild != null) { View f = findFocus(); if (f != null && f != this) { f.clearFocus(); return; } } super.clearFocus(); }
    public void focusableViewAvailable(View v) {}
    public View focusSearch(View focused, int direction) { return null; }
    public void childDrawableStateChanged(View child) {}
    public void requestTransparentRegion(View child) {}
    public void requestDisallowInterceptTouchEvent(boolean d) {}
    public boolean requestChildRectangleOnScreen(View child, android.graphics.Rect r, boolean immediate) { return false; }
    public void recomputeViewAttributes(View child) {}
    public void bringChildToFront(View c, boolean x) { bringChildToFront(c); }
    public void createContextMenu(ContextMenu menu) {}
    public boolean showContextMenuForChild(View v) { return false; }
    public void childHasTransientStateChanged(View c, boolean t) {}
    public ViewParent invalidateChildInParent(int[] location, android.graphics.Rect dirty) { return null; }
    public void invalidateChild(View child, android.graphics.Rect r) {}
    public boolean onStartNestedScroll(View child, View target, int axes) { return false; }
    private int lab$nestedAxes;
    // as Android's ViewGroup: a parent that accepted a nested scroll passes what it doesn't use further up
    public void onNestedScrollAccepted(View child, View target, int axes) { lab$nestedAxes = axes; }
    public void onStopNestedScroll(View target) { stopNestedScroll(); lab$nestedAxes = 0; }
    public void onNestedScroll(View t, int dx, int dy, int ux, int uy) { dispatchNestedScroll(dx, dy, ux, uy, null); }
    public void onNestedPreScroll(View t, int dx, int dy, int[] consumed) { dispatchNestedPreScroll(dx, dy, consumed, null); }
    public boolean onNestedFling(View t, float vx, float vy, boolean c) { return dispatchNestedFling(vx, vy, c); }
    public boolean onNestedPreFling(View t, float vx, float vy) { return dispatchNestedPreFling(vx, vy); }
    public int getNestedScrollAxes() { return lab$nestedAxes; }
    public ViewParent getParentForAccessibility() { return null; }
    public void notifySubtreeAccessibilityStateChanged(View c, View s, int t) {}
    public boolean canResolveLayoutDirection() { return true; }
    public boolean isLayoutDirectionResolved() { return true; }
    public int getLayoutDirection() { return LAYOUT_DIRECTION_LTR; }
    public boolean isLayoutRequested() { return super.isLayoutRequested(); }
    public void setClipChildren(boolean c) {}
    public void setClipToPadding(boolean c) {}
    public boolean getClipToPadding() { return true; }
    public boolean getClipChildren() { return true; }
    private int lab$descFocus = FOCUS_BEFORE_DESCENDANTS;
    public void setDescendantFocusability(int f) { lab$descFocus = f; }
    public int getDescendantFocusability() { return lab$descFocus; }
    @Override public void addFocusables(java.util.ArrayList<View> views, int direction, int mode) {
        if (getVisibility() != VISIBLE) return;
        if (lab$descFocus != FOCUS_AFTER_DESCENDANTS) super.addFocusables(views, direction, mode);
        if (lab$descFocus != FOCUS_BLOCK_DESCENDANTS) for (int i = 0; i < getChildCount(); i++) getChildAt(i).addFocusables(views, direction, mode);
        if (lab$descFocus == FOCUS_AFTER_DESCENDANTS) super.addFocusables(views, direction, mode);
    }
    public void offsetDescendantRectToMyCoords(View d, android.graphics.Rect r) { lab$offset(d, r, 1); }
    public void offsetRectIntoDescendantCoords(View d, android.graphics.Rect r) { lab$offset(d, r, -1); }
    private void lab$offset(View d, android.graphics.Rect r, int sign) {
        View v = d;
        while (v != null && v != this) {
            r.offset(sign * (v.getLeft() - v.getScrollX()), sign * (v.getTop() - v.getScrollY()));
            ViewParent p = v.getParent(); if (!(p instanceof View)) throw new IllegalArgumentException("parameter must be a descendant of this view");
            v = (View) p;
        }
        if (v == null) throw new IllegalArgumentException("parameter must be a descendant of this view");
    }
    public void setMotionEventSplittingEnabled(boolean s) {}
    private android.animation.LayoutTransition lab$lt; public void setLayoutTransition(android.animation.LayoutTransition t) { lab$lt = t; } public android.animation.LayoutTransition getLayoutTransition() { return lab$lt; }
    public void setAddStatesFromChildren(boolean a) {}
    private boolean lab$drawOrder;
    public void setChildrenDrawingOrderEnabled(boolean e) { lab$drawOrder = e; }
    protected boolean isChildrenDrawingOrderEnabled() { return lab$drawOrder; }
    protected int getChildDrawingOrder(int childCount, int drawingPosition) { return drawingPosition; }
    public final int getChildDrawingOrder(int drawingPosition) { return getChildDrawingOrder(getChildCount(), drawingPosition); }
    public void setChildrenDrawingCacheEnabled(boolean e) {}
    public boolean isTransitionGroup() { return lab$transitionGroup; }
    private boolean lab$transitionGroup;
    public void setTouchscreenBlocksFocus(boolean b) {}
    public void setLayoutMode(int m) {}
    public void setPersistentDrawingCache(int c) {}
    public void setAlwaysDrawnWithCacheEnabled(boolean a) {}
    public void setAnimationCacheEnabled(boolean a) {}
    protected void setChildrenDrawnWithCacheEnabled(boolean a) {}
    public void setLayoutAnimation(android.view.animation.LayoutAnimationController c) {}
    public void scheduleLayoutAnimation() {}
    public void startViewTransition(View v) {}
    public void endViewTransition(View v) {}
    public boolean shouldDelayChildPressedState() { return true; }
    public void setTransitionGroup(boolean g) { lab$transitionGroup = g; }
    public boolean onInterceptTouchEvent(MotionEvent e) { return false; }
    public boolean dispatchTouchEvent(MotionEvent e) { return super.dispatchTouchEvent(e); }
    protected void dispatchDraw(android.graphics.Canvas c) {}
    protected boolean drawChild(android.graphics.Canvas c, View child, long t) { return false; }
    protected void measureChildren(int w, int h) { for (View c : mChildren) if (c.getVisibility() != GONE) measureChild(c, w, h); }
    @Override public boolean hasFocus() { return lab$focusedChild != null || isFocused(); }

    // ---- layout params ----
    protected LayoutParams generateDefaultLayoutParams() { return new LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT); }
    public LayoutParams generateLayoutParams(AttributeSet attrs) { return new LayoutParams(getContext(), attrs); }
    protected LayoutParams generateLayoutParams(LayoutParams p) { return p; }
    protected boolean checkLayoutParams(LayoutParams p) { return p != null; }

    // ---- measuring children ----
    protected void measureChild(View child, int pw, int ph) {
        LayoutParams lp = child.getLayoutParams();
        child.measure(getChildMeasureSpec(pw, mPaddingLeft + mPaddingRight, lp.width), getChildMeasureSpec(ph, mPaddingTop + mPaddingBottom, lp.height));
    }
    protected void measureChildWithMargins(View child, int pw, int wUsed, int ph, int hUsed) {
        MarginLayoutParams lp = lab$margins(child);
        child.measure(getChildMeasureSpec(pw, mPaddingLeft + mPaddingRight + lp.leftMargin + lp.rightMargin + wUsed, lp.width),
                getChildMeasureSpec(ph, mPaddingTop + mPaddingBottom + lp.topMargin + lp.bottomMargin + hUsed, lp.height));
    }
    static final MarginLayoutParams NO_MARGINS = new MarginLayoutParams(0, 0);
    public static MarginLayoutParams lab$margins(View c) {
        LayoutParams p = c.getLayoutParams();
        if (p instanceof MarginLayoutParams) return (MarginLayoutParams) p;
        MarginLayoutParams m = new MarginLayoutParams(p == null ? -2 : p.width, p == null ? -2 : p.height);
        return m;
    }
    public static int getChildMeasureSpec(int spec, int padding, int childDimension) {
        int specMode = MeasureSpec.getMode(spec), specSize = MeasureSpec.getSize(spec);
        int size = Math.max(0, specSize - padding), resultSize = 0, resultMode = 0;
        switch (specMode) {
            case MeasureSpec.EXACTLY:
                if (childDimension >= 0) { resultSize = childDimension; resultMode = MeasureSpec.EXACTLY; }
                else if (childDimension == LayoutParams.MATCH_PARENT) { resultSize = size; resultMode = MeasureSpec.EXACTLY; }
                else if (childDimension == LayoutParams.WRAP_CONTENT) { resultSize = size; resultMode = MeasureSpec.AT_MOST; }
                break;
            case MeasureSpec.AT_MOST:
                if (childDimension >= 0) { resultSize = childDimension; resultMode = MeasureSpec.EXACTLY; }
                else if (childDimension == LayoutParams.MATCH_PARENT) { resultSize = size; resultMode = MeasureSpec.AT_MOST; }
                else if (childDimension == LayoutParams.WRAP_CONTENT) { resultSize = size; resultMode = MeasureSpec.AT_MOST; }
                break;
            default:
                if (childDimension >= 0) { resultSize = childDimension; resultMode = MeasureSpec.EXACTLY; }
                else { resultSize = 0; resultMode = MeasureSpec.UNSPECIFIED; }
        }
        return MeasureSpec.makeMeasureSpec(resultSize, resultMode);
    }
    @Override protected abstract void onLayout(boolean changed, int l, int t, int r, int b);
    public boolean requestSendAccessibilityEvent(View child, android.view.accessibility.AccessibilityEvent e) { return onRequestSendAccessibilityEvent(child, e); }
    public boolean onRequestSendAccessibilityEvent(View child, android.view.accessibility.AccessibilityEvent e) { AccessibilityDelegate d = getAccessibilityDelegate(); return d == null || d.onRequestSendAccessibilityEvent(this, child, e); }
    /** a child below drew differently; passes up so the window redraws */
    public void onDescendantInvalidated(View child, View target) { if (getParent() instanceof ViewGroup) ((ViewGroup) getParent()).onDescendantInvalidated(this, target); }
    @Override void lab$dispatchVisibility(View changed, int v) { super.lab$dispatchVisibility(changed, v); for (int i = 0; i < getChildCount(); i++) getChildAt(i).lab$dispatchVisibility(changed, v); }
    /** Android clears a removed child's pending layout flags here; the runtime keeps none to clear */
    protected void cleanupLayoutState(View child) {}
}
