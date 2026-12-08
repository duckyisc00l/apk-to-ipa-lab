package android.view.accessibility;

public final class AccessibilityEvent {
    public static final int TYPE_VIEW_CLICKED = 1, TYPE_VIEW_FOCUSED = 8, TYPE_WINDOW_STATE_CHANGED = 32, TYPE_ANNOUNCEMENT = 16384;
    public static AccessibilityEvent obtain(int type) { return new AccessibilityEvent(); }
    public static AccessibilityEvent obtain() { return new AccessibilityEvent(); }
    public int getEventType() { return 0; }
    public void setEventType(int t) {}
    public java.util.List<CharSequence> getText() { return new java.util.ArrayList<CharSequence>(); }
    public void recycle() {}
}
