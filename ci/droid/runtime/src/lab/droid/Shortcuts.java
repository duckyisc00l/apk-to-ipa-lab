package lab.droid;

import android.content.Intent;
import android.content.pm.ShortcutInfo;
import java.util.*;

/** The app's shortcuts as one list for the platform (iPhone: the icon's quick actions) and the way back in when one is chosen. */
public final class Shortcuts {
    /** Set by the platform: shows the given shortcuts (id, title, subtitle), in order. */
    public interface Publisher { void publish(List<String[]> items); }
    public static Publisher publisher;
    private static final Map<String, ShortcutInfo> live = new LinkedHashMap<String, ShortcutInfo>();
    private static String pending;   // chosen before the app was ready

    public static synchronized void set(Collection<ShortcutInfo> all) {
        live.clear();
        for (ShortcutInfo s : all) if (s.isEnabled()) live.put(s.getId(), s);
        if (publisher == null) return;
        final List<String[]> items = new ArrayList<String[]>();
        List<ShortcutInfo> sorted = new ArrayList<ShortcutInfo>(live.values());
        Collections.sort(sorted, new Comparator<ShortcutInfo>() { public int compare(ShortcutInfo a, ShortcutInfo b) { return a.getRank() - b.getRank(); } });
        for (ShortcutInfo s : sorted) {
            String title = s.getShortLabel() != null ? s.getShortLabel().toString() : s.getId();
            String sub = s.getLongLabel() != null && !s.getLongLabel().toString().equals(title) ? s.getLongLabel().toString() : null;
            items.add(new String[] { s.getId(), title, sub });
            if (items.size() == 4) break;   // iPhone shows four
        }
        final Publisher p = publisher;
        Droid.guard("shortcuts", new Runnable() { public void run() { p.publish(items); } });
    }

    /** The platform calls this when a quick action is chosen. */
    public static synchronized void chosen(String id) {
        if (Droid.app == null || Droid.be == null) { pending = id; return; }
        final ShortcutInfo s = live.get(id);
        if (s == null) { Droid.log("shortcut: unknown " + id); return; }
        Droid.runOnMain(new Runnable() { public void run() {
            Intent[] in = s.getIntents();
            for (Intent i : in) Droid.launch(i, -1, Droid.top());
        } });
    }
    /** Called once the app's first screen is up. */
    public static synchronized void ready() { if (pending != null) { String p = pending; pending = null; chosen(p); } }
}
