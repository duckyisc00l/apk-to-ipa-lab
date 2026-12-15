package lab.droid;

import android.content.*;
import android.graphics.drawable.Drawable;
import android.view.*;
import java.util.*;

/** The runtime's Menu: items shown in the window's action bar and overflow list. */
public class LabMenu implements Menu, SubMenu, ContextMenu {
    private final Context mContext;
    private final List<MenuItem> mItems = new ArrayList<MenuItem>();
    private Item mParentItem;
    public LabMenu(Context c) { mContext = c; }
    /** the bar showing this menu: told when an action view opens or closes */
    public Runnable lab$onChange;
    void lab$changed() { if (lab$onChange != null) lab$onChange.run(); else if (mParentItem != null) mParentItem.mMenu.lab$changed(); }
    /** the item whose action view is open across the bar, if any */
    public Item lab$expanded() { for (MenuItem i : mItems) if (i instanceof Item && ((Item) i).mExpanded) return (Item) i; return null; }
    public List<MenuItem> lab$items() { List<MenuItem> l = new ArrayList<MenuItem>(mItems); Collections.sort(l, new Comparator<MenuItem>() { public int compare(MenuItem a, MenuItem b) { return a.getOrder() - b.getOrder(); } }); return l; }

    public static class Item implements MenuItem {
        final LabMenu mMenu; final int mId, mGroup, mOrder; CharSequence mTitle, mCondensed; Drawable mIcon; Intent mIntent;
        boolean mCheckable, mChecked, mVisible = true, mEnabled = true; int mShow; LabMenu mSub; OnMenuItemClickListener mClick; View mActionView; ActionProvider mProvider;
        public Item(LabMenu m, int id, int group, CharSequence title) { this(m, group, id, 0, title); }
        Item(LabMenu m, int group, int id, int order, CharSequence title) { mMenu = m; mGroup = group; mId = id; mOrder = order; mTitle = title; }
        public int lab$showAs() { return mShow; }
        public boolean lab$click() { return mClick != null && mClick.onMenuItemClick(this); }
        public int getItemId() { return mId; }
        public int getGroupId() { return mGroup; }
        public int getOrder() { return mOrder; }
        public MenuItem setTitle(CharSequence t) { mTitle = t; return this; }
        public MenuItem setTitle(int t) { mTitle = mMenu.mContext.getText(t); return this; }
        public CharSequence getTitle() { return mTitle; }
        public MenuItem setTitleCondensed(CharSequence t) { mCondensed = t; return this; }
        public CharSequence getTitleCondensed() { return mCondensed != null ? mCondensed : mTitle; }
        public MenuItem setIcon(Drawable d) { mIcon = d; return this; }
        public MenuItem setIcon(int r) { mIcon = r == 0 ? null : mMenu.mContext.getResources().getDrawable(r); return this; }
        public Drawable getIcon() { return mIcon; }
        public MenuItem setIntent(Intent i) { mIntent = i; return this; }
        public Intent getIntent() { return mIntent; }
        public MenuItem setShortcut(char n, char a) { return this; }
        public MenuItem setNumericShortcut(char n) { return this; }
        public char getNumericShortcut() { return 0; }
        public MenuItem setAlphabeticShortcut(char a) { return this; }
        public char getAlphabeticShortcut() { return 0; }
        public MenuItem setCheckable(boolean c) { mCheckable = c; return this; }
        public boolean isCheckable() { return mCheckable; }
        public MenuItem setChecked(boolean c) { mChecked = c; return this; }
        public boolean isChecked() { return mChecked; }
        public MenuItem setVisible(boolean v) { mVisible = v; return this; }
        public boolean isVisible() { return mVisible; }
        public MenuItem setEnabled(boolean e) { mEnabled = e; return this; }
        public boolean isEnabled() { return mEnabled; }
        public boolean hasSubMenu() { return mSub != null; }
        public SubMenu getSubMenu() { return mSub; }
        public MenuItem setOnMenuItemClickListener(OnMenuItemClickListener l) { mClick = l; return this; }
        public ContextMenu.ContextMenuInfo getMenuInfo() { return null; }
        public void setShowAsAction(int a) { mShow = a; }
        public MenuItem setShowAsActionFlags(int a) { mShow = a; return this; }
        public MenuItem setActionView(View v) { mActionView = v; return this; }
        public MenuItem setActionView(int r) { mActionView = LayoutInflater.from(mMenu.mContext).inflate(r, null); return this; }
        public View getActionView() { if (mActionView == null && mProvider != null) mActionView = mProvider.onCreateActionView(this); return mActionView; }   // as Android's MenuItemImpl
        public MenuItem setActionProvider(ActionProvider p) { mProvider = p; return this; }
        public ActionProvider getActionProvider() { return mProvider; }
        boolean mExpanded; OnActionExpandListener mExpandListener;
        /** as Android: an item shown with SHOW_AS_ACTION_COLLAPSE_ACTION_VIEW and an action view opens it across the bar */
        public boolean lab$collapsible() { return getActionView() != null && (mShow & SHOW_AS_ACTION_COLLAPSE_ACTION_VIEW) != 0; }
        public boolean expandActionView() {
            if (mExpanded || !lab$collapsible()) return false;
            if (mExpandListener != null && !mExpandListener.onMenuItemActionExpand(this)) return false;
            mExpanded = true;
            if (mActionView instanceof CollapsibleActionView) ((CollapsibleActionView) mActionView).onActionViewExpanded();
            mMenu.lab$changed();
            return true;
        }
        public boolean collapseActionView() {
            if (!mExpanded) return false;
            if (mExpandListener != null && !mExpandListener.onMenuItemActionCollapse(this)) return false;
            mExpanded = false;
            if (mActionView instanceof CollapsibleActionView) ((CollapsibleActionView) mActionView).onActionViewCollapsed();
            mMenu.lab$changed();
            return true;
        }
        public boolean isActionViewExpanded() { return mExpanded; }
        public MenuItem setOnActionExpandListener(OnActionExpandListener l) { mExpandListener = l; return this; }
    }
    public MenuItem add(CharSequence t) { return add(0, 0, 0, t); }
    public MenuItem add(int t) { return add(0, 0, 0, t); }
    public MenuItem add(int g, int id, int order, CharSequence t) { Item i = new Item(this, g, id, order, t); mItems.add(i); return i; }
    public MenuItem add(int g, int id, int order, int t) { return add(g, id, order, mContext.getText(t)); }
    public SubMenu addSubMenu(CharSequence t) { return addSubMenu(0, 0, 0, t); }
    public SubMenu addSubMenu(int t) { return addSubMenu(0, 0, 0, t); }
    public SubMenu addSubMenu(int g, int id, int order, CharSequence t) { Item i = (Item) add(g, id, order, t); LabMenu s = new LabMenu(mContext); s.mParentItem = i; i.mSub = s; return s; }
    public SubMenu addSubMenu(int g, int id, int order, int t) { return addSubMenu(g, id, order, mContext.getText(t)); }
    public int addIntentOptions(int g, int id, int o, ComponentName c, Intent[] s, Intent i, int f, MenuItem[] out) { return 0; }
    public void removeItem(int id) { for (Iterator<MenuItem> it = mItems.iterator(); it.hasNext();) if (it.next().getItemId() == id) it.remove(); }
    public void removeGroup(int g) { for (Iterator<MenuItem> it = mItems.iterator(); it.hasNext();) if (it.next().getGroupId() == g) it.remove(); }
    public void clear() { mItems.clear(); }
    public void setGroupCheckable(int g, boolean c, boolean e) { for (MenuItem i : mItems) if (i.getGroupId() == g) i.setCheckable(c); }
    public void setGroupVisible(int g, boolean v) { for (MenuItem i : mItems) if (i.getGroupId() == g) i.setVisible(v); }
    public void setGroupEnabled(int g, boolean e) { for (MenuItem i : mItems) if (i.getGroupId() == g) i.setEnabled(e); }
    public boolean hasVisibleItems() { for (MenuItem i : mItems) if (i.isVisible()) return true; return false; }
    public MenuItem findItem(int id) { for (MenuItem i : mItems) { if (i.getItemId() == id) return i; if (i.hasSubMenu()) { MenuItem f = i.getSubMenu().findItem(id); if (f != null) return f; } } return null; }
    public int size() { return mItems.size(); }
    public MenuItem getItem(int index) { return mItems.get(index); }
    public void close() {}
    public boolean performShortcut(int k, KeyEvent e, int f) { return false; }
    public boolean isShortcutKey(int k, KeyEvent e) { return false; }
    public boolean performIdentifierAction(int id, int f) { MenuItem i = findItem(id); return i != null && mContext instanceof android.app.Activity && ((android.app.Activity) mContext).lab$menuItemSelected(i); }
    public void setQwertyMode(boolean q) {}
    // SubMenu / ContextMenu
    public LabMenu setHeaderTitle(int r) { return this; }
    public LabMenu setHeaderTitle(CharSequence t) { return this; }
    public LabMenu setHeaderIcon(int r) { return this; }
    public LabMenu setHeaderIcon(Drawable d) { return this; }
    public LabMenu setHeaderView(View v) { return this; }
    public void clearHeader() {}
    public SubMenu setIcon(int r) { if (mParentItem != null) mParentItem.setIcon(r); return this; }
    public SubMenu setIcon(Drawable d) { if (mParentItem != null) mParentItem.setIcon(d); return this; }
    public MenuItem getItem() { return mParentItem; }
}
