package android.content.pm;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import java.util.*;
import lab.droid.Shortcuts;

/** App shortcuts. Dynamic and pinned ones show as the iPhone app icon's quick actions; four at most, by rank. */
public class ShortcutManager {
    public static final int FLAG_MATCH_MANIFEST = 1, FLAG_MATCH_DYNAMIC = 2, FLAG_MATCH_PINNED = 4, FLAG_MATCH_CACHED = 8;
    private final Map<String, ShortcutInfo> dynamic = new LinkedHashMap<String, ShortcutInfo>();
    private final Map<String, ShortcutInfo> pinned = new LinkedHashMap<String, ShortcutInfo>();
    public ShortcutManager() {}

    private void changed() {
        Map<String, ShortcutInfo> all = new LinkedHashMap<String, ShortcutInfo>(pinned);
        all.putAll(dynamic);
        Shortcuts.set(all.values());
    }
    private static List<ShortcutInfo> mark(List<ShortcutInfo> l, boolean dyn) { for (ShortcutInfo s : l) { if (dyn) s.mDynamic = true; } return l; }

    public boolean setDynamicShortcuts(List<ShortcutInfo> l) { dynamic.clear(); for (ShortcutInfo s : mark(l, true)) dynamic.put(s.getId(), s); changed(); return true; }
    public boolean addDynamicShortcuts(List<ShortcutInfo> l) { for (ShortcutInfo s : mark(l, true)) dynamic.put(s.getId(), s); changed(); return true; }
    public void pushDynamicShortcut(ShortcutInfo s) { s.mDynamic = true; dynamic.remove(s.getId()); dynamic.put(s.getId(), s); changed(); }
    public boolean updateShortcuts(List<ShortcutInfo> l) {
        for (ShortcutInfo s : l) { if (dynamic.containsKey(s.getId())) { s.mDynamic = true; dynamic.put(s.getId(), s); } if (pinned.containsKey(s.getId())) { s.mPinned = true; pinned.put(s.getId(), s); } }
        changed(); return true;
    }
    public void removeDynamicShortcuts(List<String> ids) { for (String id : ids) dynamic.remove(id); changed(); }
    public void removeAllDynamicShortcuts() { dynamic.clear(); changed(); }
    public void removeLongLivedShortcuts(List<String> ids) { removeDynamicShortcuts(ids); }
    public List<ShortcutInfo> getDynamicShortcuts() { return new ArrayList<ShortcutInfo>(dynamic.values()); }
    public List<ShortcutInfo> getPinnedShortcuts() { return new ArrayList<ShortcutInfo>(pinned.values()); }
    public List<ShortcutInfo> getManifestShortcuts() { return new ArrayList<ShortcutInfo>(); }
    public List<ShortcutInfo> getShortcuts(int flags) {
        List<ShortcutInfo> r = new ArrayList<ShortcutInfo>();
        if ((flags & FLAG_MATCH_DYNAMIC) != 0) r.addAll(dynamic.values());
        if ((flags & FLAG_MATCH_PINNED) != 0) for (ShortcutInfo s : pinned.values()) if (!r.contains(s)) r.add(s);
        return r;
    }
    public void enableShortcuts(List<String> ids) { for (String id : ids) { ShortcutInfo s = pinned.get(id); if (s != null) s.mEnabled = true; } changed(); }
    public void disableShortcuts(List<String> ids) { disableShortcuts(ids, null); }
    public void disableShortcuts(List<String> ids, CharSequence msg) {
        for (String id : ids) { dynamic.remove(id); ShortcutInfo s = pinned.get(id); if (s != null) { s.mEnabled = false; s.mDisabledMsg = msg == null ? null : msg.toString(); } }
        changed();
    }
    public int getMaxShortcutCountPerActivity() { return 4; }
    public int getMaxShortcutCountForActivity() { return 4; }
    public int getIconMaxWidth() { return 96; }
    public int getIconMaxHeight() { return 96; }
    public boolean isRateLimitingActive() { return false; }
    public void reportShortcutUsed(String id) {}
    /** Pinning to the home screen: iPhone has no API for it, so it becomes a quick action instead. */
    public boolean isRequestPinShortcutSupported() { return true; }
    public boolean requestPinShortcut(ShortcutInfo s, IntentSender done) {
        s.mPinned = true; pinned.put(s.getId(), s); changed();
        lab.droid.Droid.log("shortcut: pinned " + s.getId() + " (shown as a quick action on the app icon)");
        return true;
    }
    public Intent createShortcutResultIntent(ShortcutInfo s) { return new Intent(); }
}
