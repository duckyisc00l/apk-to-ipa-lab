package android.content.pm;

import android.content.Intent;
import java.util.*;

/** Launcher shortcuts. iPhone has no Android launcher, so shortcuts are kept for the app to read back and never shown. */
public class ShortcutManager {
    public static final int FLAG_MATCH_MANIFEST = 1, FLAG_MATCH_DYNAMIC = 2, FLAG_MATCH_PINNED = 4, FLAG_MATCH_CACHED = 8;
    private final LinkedHashMap<String, ShortcutInfo> mDynamic = new LinkedHashMap<String, ShortcutInfo>();
    public ShortcutManager() {}
    public int getMaxShortcutCountPerActivity() { return 4; }
    public List<ShortcutInfo> getDynamicShortcuts() { return new ArrayList<ShortcutInfo>(mDynamic.values()); }
    public List<ShortcutInfo> getManifestShortcuts() { return new ArrayList<ShortcutInfo>(); }
    public List<ShortcutInfo> getPinnedShortcuts() { return new ArrayList<ShortcutInfo>(); }
    public List<ShortcutInfo> getShortcuts(int matchFlags) { return (matchFlags & FLAG_MATCH_DYNAMIC) != 0 ? getDynamicShortcuts() : new ArrayList<ShortcutInfo>(); }
    public boolean setDynamicShortcuts(List<ShortcutInfo> list) { mDynamic.clear(); return addDynamicShortcuts(list); }
    public boolean addDynamicShortcuts(List<ShortcutInfo> list) { if (list != null) for (ShortcutInfo s : list) mDynamic.put(s.getId(), s); return true; }
    public void pushDynamicShortcut(ShortcutInfo s) { if (s != null) mDynamic.put(s.getId(), s); }
    public boolean updateShortcuts(List<ShortcutInfo> list) { if (list != null) for (ShortcutInfo s : list) if (mDynamic.containsKey(s.getId())) mDynamic.put(s.getId(), s); return true; }
    public void removeDynamicShortcuts(List<String> ids) { if (ids != null) for (String id : ids) mDynamic.remove(id); }
    public void removeAllDynamicShortcuts() { mDynamic.clear(); }
    public void removeLongLivedShortcuts(List<String> ids) { removeDynamicShortcuts(ids); }
    public void disableShortcuts(List<String> ids) { removeDynamicShortcuts(ids); }
    public void disableShortcuts(List<String> ids, CharSequence message) { removeDynamicShortcuts(ids); }
    public void enableShortcuts(List<String> ids) {}
    public void reportShortcutUsed(String id) {}
    public boolean isRateLimitingActive() { return false; }
    public int getIconMaxWidth() { return 192; }
    public int getIconMaxHeight() { return 192; }
    public boolean isRequestPinShortcutSupported() { return false; }
    public boolean requestPinShortcut(ShortcutInfo s, android.content.IntentSender result) { return false; }
    public Intent createShortcutResultIntent(ShortcutInfo s) { return new Intent(); }
}
