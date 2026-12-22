package lab.droid;

import android.content.SharedPreferences;
import java.io.*;
import java.util.*;

/** SharedPreferences saved as JSON in the app's data folder (survives relaunches, like Android). */
public final class Prefs implements SharedPreferences {
    private static final Map<String, Prefs> open = new HashMap<String, Prefs>();
    private final File file;
    private final Map<String, Object> data = new LinkedHashMap<String, Object>();
    private final Set<OnSharedPreferenceChangeListener> listeners = new java.util.concurrent.CopyOnWriteArraySet<OnSharedPreferenceChangeListener>();   // no repeats, as Android

    public static synchronized Prefs get(String name) {
        Prefs p = open.get(name);
        if (p == null) { p = new Prefs(new File(new File(Droid.be.dataDir(), "shared_prefs"), name.replace('/', '_') + ".json")); open.put(name, p); }
        return p;
    }
    private Prefs(File f) { file = f; data.putAll(read(f)); stamp = stamp(f); }
    private long stamp;   // the file as last read or written here: another process (the app's keyboard or share entry) changed it if it differs
    private static long stamp(File f) { return f.lastModified() * 31 + f.length(); }
    @SuppressWarnings("unchecked")
    private static Map<String, Object> read(File f) {
        Map<String, Object> out = new LinkedHashMap<String, Object>();
        if (f.exists()) try {
            BufferedReader r = new BufferedReader(new InputStreamReader(new FileInputStream(f), "UTF-8"));
            StringBuilder b = new StringBuilder(); String l; while ((l = r.readLine()) != null) b.append(l); r.close();
            Map<String, Object> m = (Map<String, Object>) Json.parse(b.toString());
            for (Map.Entry<String, Object> e : m.entrySet()) {
                Map<String, Object> tv = (Map<String, Object>) e.getValue(); String t = (String) tv.get("t"); Object v = tv.get("v");
                if (t.equals("i")) v = ((Double) v).intValue(); else if (t.equals("l")) v = Long.parseLong(v.toString());
                else if (t.equals("f")) v = ((Double) v).floatValue();
                else if (t.equals("set")) v = new HashSet<String>((List<String>) (List<?>) v);
                out.put(e.getKey(), v);
            }
        } catch (Exception e) { Droid.log("prefs: can't read " + f + ": " + e); }
        return out;
    }
    /** the app came back to the front, or its keyboard came up: settings another of its processes saved since (an iPhone
     *  keyboard and share entry run apart from the app, over the same files) are read again, and listeners hear them */
    public static void reloadChanged() {
        List<Prefs> all; synchronized (Prefs.class) { all = new ArrayList<Prefs>(open.values()); }
        for (Prefs p : all) p.reload();
    }
    private void reload() {
        final List<String> changed = new ArrayList<String>();
        synchronized (this) {
            long now = stamp(file);
            if (now == stamp) return;
            stamp = now;
            Map<String, Object> fresh = read(file);
            for (String k : new ArrayList<String>(data.keySet())) if (!fresh.containsKey(k)) { data.remove(k); changed.add(k); }
            for (Map.Entry<String, Object> e : fresh.entrySet()) { Object was = data.get(e.getKey()); if (was == null || !was.equals(e.getValue())) { data.put(e.getKey(), e.getValue()); changed.add(e.getKey()); } }
        }
        if (changed.isEmpty() || listeners.isEmpty()) return;
        for (String k : changed) for (OnSharedPreferenceChangeListener l : new ArrayList<OnSharedPreferenceChangeListener>(listeners)) l.onSharedPreferenceChanged(this, k);
    }
    private synchronized void save() {
        StringBuilder b = new StringBuilder("{");
        for (Map.Entry<String, Object> e : data.entrySet()) {
            if (b.length() > 1) b.append(',');
            Object v = e.getValue(); String t, js;
            if (v instanceof Integer) { t = "i"; js = v.toString(); }
            else if (v instanceof Long) { t = "l"; js = Json.quote(v.toString()); }
            else if (v instanceof Float) { t = "f"; js = v.toString(); }
            else if (v instanceof Boolean) { t = "b"; js = v.toString(); }
            else if (v instanceof Set) { t = "set"; StringBuilder a = new StringBuilder("["); for (Object o : (Set<?>) v) { if (a.length() > 1) a.append(','); a.append(Json.quote(String.valueOf(o))); } js = a.append(']').toString(); }
            else { t = "s"; js = Json.quote(String.valueOf(v)); }
            b.append(Json.quote(e.getKey())).append(":{\"t\":\"").append(t).append("\",\"v\":").append(js).append('}');
        }
        b.append('}');
        try {
            file.getParentFile().mkdirs(); File tmp = new File(file.getPath() + ".tmp");
            Writer w = new OutputStreamWriter(new FileOutputStream(tmp), "UTF-8"); w.write(b.toString()); w.close();
            if (!tmp.renameTo(file)) { file.delete(); tmp.renameTo(file); }
            stamp = stamp(file);
        } catch (IOException e) { Droid.log("prefs: can't save " + file + ": " + e); }
    }

    public synchronized Map<String, ?> getAll() { return new HashMap<String, Object>(data); }
    public synchronized String getString(String k, String d) { Object v = data.get(k); return v instanceof String ? (String) v : d; }
    @SuppressWarnings("unchecked") public synchronized Set<String> getStringSet(String k, Set<String> d) { Object v = data.get(k); return v instanceof Set ? new HashSet<String>((Set<String>) v) : d; }
    public synchronized int getInt(String k, int d) { Object v = data.get(k); return v instanceof Number ? ((Number) v).intValue() : d; }
    public synchronized long getLong(String k, long d) { Object v = data.get(k); return v instanceof Number ? ((Number) v).longValue() : d; }
    public synchronized float getFloat(String k, float d) { Object v = data.get(k); return v instanceof Number ? ((Number) v).floatValue() : d; }
    public synchronized boolean getBoolean(String k, boolean d) { Object v = data.get(k); return v instanceof Boolean ? (Boolean) v : d; }
    public synchronized boolean contains(String k) { return data.containsKey(k); }
    public Editor edit() { return new Ed(); }
    public void registerOnSharedPreferenceChangeListener(OnSharedPreferenceChangeListener l) { listeners.add(l); }
    public void unregisterOnSharedPreferenceChangeListener(OnSharedPreferenceChangeListener l) { listeners.remove(l); }

    final class Ed implements Editor {
        final Map<String, Object> put = new LinkedHashMap<String, Object>(); final Set<String> del = new HashSet<String>(); boolean clear;
        public Editor putString(String k, String v) { if (v == null) return remove(k); put.put(k, v); return this; }
        public Editor putStringSet(String k, Set<String> v) { if (v == null) return remove(k); put.put(k, new HashSet<String>(v)); return this; }
        public Editor putInt(String k, int v) { put.put(k, v); return this; }
        public Editor putLong(String k, long v) { put.put(k, v); return this; }
        public Editor putFloat(String k, float v) { put.put(k, v); return this; }
        public Editor putBoolean(String k, boolean v) { put.put(k, v); return this; }
        public Editor remove(String k) { del.add(k); put.remove(k); return this; }
        public Editor clear() { clear = true; return this; }
        /** as Android's SharedPreferencesImpl: a key counts as changed only if its value did; listeners hear the changed
         *  keys newest first, on the main thread (at once when already on it), and a clear that removed anything is
         *  reported as one null key (Android 11 and later). An app that writes from its own listener stops there. */
        public boolean commit() {
            final List<String> changed = new ArrayList<String>(); boolean cleared = false;
            synchronized (Prefs.this) {
                if (clear && !data.isEmpty()) { data.clear(); cleared = true; }
                for (String k : del) if (data.remove(k) != null) changed.add(k);
                for (Map.Entry<String, Object> e : put.entrySet()) {
                    Object was = data.get(e.getKey());
                    if (was != null && was.equals(e.getValue())) continue;
                    data.put(e.getKey(), e.getValue()); changed.remove(e.getKey()); changed.add(e.getKey());
                }
                if (cleared || !changed.isEmpty()) save();
            }
            if (cleared) changed.add(0, null);
            if (changed.isEmpty() || listeners.isEmpty()) return true;
            Runnable tell = new Runnable() { public void run() {
                for (int i = changed.size() - 1; i >= 0; i--) for (OnSharedPreferenceChangeListener l : new ArrayList<OnSharedPreferenceChangeListener>(listeners)) l.onSharedPreferenceChanged(Prefs.this, changed.get(i));
            }};
            android.os.Looper main = android.os.Looper.getMainLooper();
            if (main == null || android.os.Looper.myLooper() == main) tell.run(); else new android.os.Handler(main).post(tell);
            return true;
        }
        public void apply() { commit(); }
    }
}
