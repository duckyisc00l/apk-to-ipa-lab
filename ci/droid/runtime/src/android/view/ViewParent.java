package android.view;

public interface ViewParent {
    void requestLayout();
    boolean isLayoutRequested();
    void requestTransparentRegion(View child);
    ViewParent getParent();
    void requestChildFocus(View child, View focused);
    void recomputeViewAttributes(View child);
    void clearChildFocus(View child);
    View focusSearch(View v, int direction);
    void bringChildToFront(View child);
    void focusableViewAvailable(View v);
    boolean showContextMenuForChild(View originalView);
    void childDrawableStateChanged(View child);
    void requestDisallowInterceptTouchEvent(boolean disallowIntercept);
    boolean requestChildRectangleOnScreen(View child, android.graphics.Rect rectangle, boolean immediate);
    void childHasTransientStateChanged(View child, boolean hasTransientState);
    void invalidateChild(View child, android.graphics.Rect r);
    ViewParent invalidateChildInParent(int[] location, android.graphics.Rect r);
    boolean onStartNestedScroll(View child, View target, int nestedScrollAxes);
    void onNestedScrollAccepted(View child, View target, int axes);
    void onStopNestedScroll(View target);
    void onNestedScroll(View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed);
    void onNestedPreScroll(View target, int dx, int dy, int[] consumed);
    boolean onNestedFling(View target, float velocityX, float velocityY, boolean consumed);
    boolean onNestedPreFling(View target, float velocityX, float velocityY);
    ViewParent getParentForAccessibility();
    void notifySubtreeAccessibilityStateChanged(View child, View source, int changeType);
    boolean canResolveLayoutDirection();
    boolean isLayoutDirectionResolved();
    int getLayoutDirection();
}
