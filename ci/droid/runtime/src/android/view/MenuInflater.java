package android.view;

import android.content.Context;
import java.util.*;
import lab.droid.*;

/** Fills a Menu from res/menu XML (converted to trees at build time). */
public class MenuInflater {
    private final Context mContext;
    public MenuInflater(Context c) { mContext = c; }
    @SuppressWarnings("unchecked")
    public void inflate(int menuRes, Menu menu) {
        String[] n = Droid.res.name(menuRes);
        Object tree = n == null ? null : Droid.res.xml.get("menu/" + n[1]);
        if (!(tree instanceof Map)) { Droid.missing("menu " + (n == null ? menuRes : n[1])); return; }
        fill((Map<String, Object>) tree, menu, 0);
    }
    @SuppressWarnings("unchecked")
    void fill(Map<String, Object> t, Menu menu, int group) {
        Object kids = t.get("children"); if (!(kids instanceof List)) return;
        for (Object o : (List<Object>) kids) {
            Map<String, Object> k = (Map<String, Object>) o; Map<String, Object> a = Res.map(k.get("attrs"));
            String tag = String.valueOf(k.get("tag"));
            if (tag.equals("group")) { fill(k, menu, Droid.res.refId(String.valueOf(a.get("android:id")))); continue; }
            if (!tag.equals("item")) continue;
            int id = Droid.res.refId(String.valueOf(a.get("android:id")));
            int order = Res.parseInt(String.valueOf(a.get("android:orderInCategory") == null ? "0" : Droid.res.resolve(a.get("android:orderInCategory"))));
            Object title = Droid.res.resolve(a.get("android:title"));
            MenuItem item;
            List<Object> sub = null;
            for (Object c : k.get("children") instanceof List ? (List<Object>) k.get("children") : new ArrayList<Object>()) if ("menu".equals(((Map<String, Object>) c).get("tag"))) sub = Collections.singletonList(c);
            if (sub != null) { SubMenu sm = menu.addSubMenu(group, id, order, title == null ? "" : Res.unescape(title.toString())); fill((Map<String, Object>) sub.get(0), sm, 0); item = sm.getItem(); }
            else item = menu.add(group, id, order, title == null ? "" : Res.unescape(title.toString()));
            String icon = (String) (a.get("android:icon") != null ? a.get("android:icon") : a.get("app:icon"));
            if (icon != null) item.setIcon(Drawables.from(icon, mContext == null ? null : mContext.getTheme().lab$style));
            Object show = a.get("app:showAsAction") != null ? a.get("app:showAsAction") : a.get("android:showAsAction");
            if (show != null) { String s = Droid.res.resolve(show).toString(); int f = 0; if (s.contains("always")) f |= 2; if (s.contains("ifRoom")) f |= 1; if (s.contains("withText")) f |= 4; if (s.matches("[0-9]+")) f = Integer.parseInt(s);
                // Android's own inflater reads only android:showAsAction; app:showAsAction is for AppCompat's. A library's
                // own menu items may refuse it (FabSpeedDial in Briar throws), so app: is only a hint here
                if (a.get("android:showAsAction") != null) item.setShowAsAction(f); else try { item.setShowAsAction(f); } catch (RuntimeException e) { } }
            if (show != null && Droid.res.resolve(show).toString().contains("collapseActionView") && item instanceof LabMenu.Item) item.setShowAsActionFlags(((LabMenu.Item) item).lab$showAs() | MenuItem.SHOW_AS_ACTION_COLLAPSE_ACTION_VIEW);
            lab$actionView(item, a);
            if ("false".equals(String.valueOf(a.get("android:visible")))) item.setVisible(false);
            if ("false".equals(String.valueOf(a.get("android:enabled")))) item.setEnabled(false);
            if ("true".equals(String.valueOf(a.get("android:checkable")))) item.setCheckable(true);
            if ("true".equals(String.valueOf(a.get("android:checked")))) item.setChecked(true);
        }
    }
    /** android:actionViewClass / android:actionLayout (app: ones too: AppCompat menus on the runtime's bar) */
    private void lab$actionView(MenuItem item, Map<String, Object> a) {
        if (!(item instanceof LabMenu.Item) || mContext == null) return;
        Object cls = a.get("android:actionViewClass") != null ? a.get("android:actionViewClass") : a.get("app:actionViewClass");
        Object lay = a.get("android:actionLayout") != null ? a.get("android:actionLayout") : a.get("app:actionLayout");
        try {
            if (cls != null) {
                Class<?> c = Class.forName(String.valueOf(cls), true, mContext.getClassLoader());
                item.setActionView((View) c.getConstructor(android.content.Context.class).newInstance(mContext));
            } else if (a.get("android:actionProviderClass") != null) {
                Class<?> c = Class.forName(String.valueOf(a.get("android:actionProviderClass")), true, mContext.getClassLoader());
                item.setActionProvider((ActionProvider) c.getConstructor(android.content.Context.class).newInstance(mContext));
            } else if (lay != null) {
                int r = Droid.res.refId(String.valueOf(lay));
                if (r != 0) item.setActionView(r);
            }
        } catch (Throwable e) { Droid.missing("menu action view " + (cls != null ? cls : lay) + " (" + e + ")"); }
    }
}
