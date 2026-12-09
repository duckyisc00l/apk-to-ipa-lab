package android.view;

public abstract class ActionProvider {
    public ActionProvider(android.content.Context c) {}
    @Deprecated public abstract View onCreateActionView();
    public View onCreateActionView(MenuItem forItem) { return onCreateActionView(); }
    public boolean onPerformDefaultAction() { return false; }
    public boolean hasSubMenu() { return false; }
    public void onPrepareSubMenu(SubMenu s) {}
}
