package android.view.accessibility;

public final class AccessibilityManager {
    public interface AccessibilityStateChangeListener { void onAccessibilityStateChanged(boolean enabled); }
    public interface TouchExplorationStateChangeListener { void onTouchExplorationStateChanged(boolean enabled); }
    public boolean isEnabled() { return false; }
    public boolean isTouchExplorationEnabled() { return false; }
    public java.util.List<Object> getEnabledAccessibilityServiceList(int t) { return new java.util.ArrayList<Object>(); }
    public boolean addAccessibilityStateChangeListener(AccessibilityStateChangeListener l) { return true; }
    public boolean removeAccessibilityStateChangeListener(AccessibilityStateChangeListener l) { return true; }
    public boolean addTouchExplorationStateChangeListener(TouchExplorationStateChangeListener l) { return true; }
    public boolean removeTouchExplorationStateChangeListener(TouchExplorationStateChangeListener l) { return true; }
    public void sendAccessibilityEvent(AccessibilityEvent e) {}
    public void interrupt() {}
    public int getRecommendedTimeoutMillis(int ms, int flags) { return ms; }
    public interface AccessibilityServicesStateChangeListener { void onAccessibilityServicesStateChanged(AccessibilityManager m); }
    public void addAccessibilityServicesStateChangeListener(java.util.concurrent.Executor e, AccessibilityServicesStateChangeListener l) { }
    public void addAccessibilityServicesStateChangeListener(AccessibilityServicesStateChangeListener l) { }
    public boolean removeAccessibilityServicesStateChangeListener(AccessibilityServicesStateChangeListener l) { return true; }
}
