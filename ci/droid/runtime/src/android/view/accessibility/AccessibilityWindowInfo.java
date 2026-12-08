package android.view.accessibility;

public final class AccessibilityWindowInfo {
    public static final int TYPE_APPLICATION = 1, TYPE_INPUT_METHOD = 2, TYPE_SYSTEM = 3, TYPE_ACCESSIBILITY_OVERLAY = 4, TYPE_SPLIT_SCREEN_DIVIDER = 5, TYPE_MAGNIFICATION_OVERLAY = 6;
    public static AccessibilityWindowInfo obtain() { return new AccessibilityWindowInfo(); }
    public int getType() { return TYPE_APPLICATION; }
    public int getLayer() { return 0; }
    public int getId() { return -1; }
    public boolean isActive() { return true; }
    public boolean isFocused() { return true; }
    public boolean isAccessibilityFocused() { return false; }
    public CharSequence getTitle() { return null; }
    public void getBoundsInScreen(android.graphics.Rect r) {}
    public AccessibilityNodeInfo getRoot() { return null; }
    public AccessibilityWindowInfo getParent() { return null; }
    public int getChildCount() { return 0; }
    public AccessibilityWindowInfo getChild(int i) { return null; }
    public void recycle() {}
}
