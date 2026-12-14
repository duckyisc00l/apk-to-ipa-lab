package android.view;

public abstract class ActionProvider {
    public ActionProvider(android.content.Context c) {}
    @Deprecated public abstract View onCreateActionView();
    public View onCreateActionView(MenuItem forItem) { return onCreateActionView(); }
    public boolean onPerformDefaultAction() { return false; }
    public boolean hasSubMenu() { return false; }
    public void onPrepareSubMenu(SubMenu s) {}
    private VisibilityListener mVisibility;
    public interface VisibilityListener { void onActionProviderVisibilityChanged(boolean isVisible); }
    public boolean overridesItemVisibility() { return false; }
    public boolean isVisible() { return true; }
    public void refreshVisibility() { if (mVisibility != null && overridesItemVisibility()) mVisibility.onActionProviderVisibilityChanged(isVisible()); }
    public void setVisibilityListener(VisibilityListener l) { mVisibility = l; }
}
