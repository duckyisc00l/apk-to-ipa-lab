package android.preference;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.*;
import lab.droid.*;

/** The framework's preferences helper: the default SharedPreferences file and the defaults from res/xml screens. */
public class PreferenceManager {
    public static final String KEY_HAS_SET_DEFAULT_VALUES = "_has_set_default_values";
    public static final String METADATA_KEY_PREFERENCES = "android.preference";
    public interface OnActivityResultListener { boolean onActivityResult(int requestCode, int resultCode, android.content.Intent data); }
    public interface OnActivityStopListener { void onActivityStop(); }
    public interface OnActivityDestroyListener { void onActivityDestroy(); }
    /** who handles a tap that a row didn't handle itself: the fragment or activity showing the screen */
    interface TreeClick { boolean onPreferenceTreeClick(PreferenceScreen screen, Preference preference); }

    private final Context mContext;
    private String mName;
    private int mMode = Context.MODE_PRIVATE;
    private SharedPreferences mPrefs;
    private PreferenceDataStore mDataStore;
    private PreferenceScreen mScreen;
    private long mNextId;
    private boolean mNoCommit;
    TreeClick mTreeClick;
    private final List<OnActivityDestroyListener> mDestroy = new ArrayList<OnActivityDestroyListener>();
    private final List<OnActivityStopListener> mStop = new ArrayList<OnActivityStopListener>();
    private final List<OnActivityResultListener> mResult = new ArrayList<OnActivityResultListener>();

    PreferenceManager(Context context) { mContext = context; mName = getDefaultSharedPreferencesName(context); }

    synchronized long lab$nextId() { return mNextId++; }
    boolean lab$treeClick(PreferenceScreen screen, Preference p) { return mTreeClick != null && mTreeClick.onPreferenceTreeClick(screen, p); }
    Context lab$context() { return mContext; }

    public PreferenceScreen createPreferenceScreen(Context context) { PreferenceScreen s = new PreferenceScreen(context, null); s.onAttachedToHierarchy(this); return s; }
    public PreferenceScreen getPreferenceScreen() { return mScreen; }
    boolean lab$setScreen(PreferenceScreen s) { if (s == mScreen) return false; mScreen = s; return true; }
    public Preference findPreference(CharSequence key) { return mScreen == null ? null : mScreen.findPreference(key); }
    public String getSharedPreferencesName() { return mName; }
    public void setSharedPreferencesName(String name) { mName = name; mPrefs = null; }
    public int getSharedPreferencesMode() { return mMode; }
    public void setSharedPreferencesMode(int mode) { mMode = mode; mPrefs = null; }
    public void setStorageDefault() { mPrefs = null; }
    public void setStorageDeviceProtected() { mPrefs = null; }
    public boolean isStorageDefault() { return true; }
    public boolean isStorageDeviceProtected() { return false; }
    public void setPreferenceDataStore(PreferenceDataStore ds) { mDataStore = ds; }
    public PreferenceDataStore getPreferenceDataStore() { return mDataStore; }
    public SharedPreferences getSharedPreferences() {
        if (mDataStore != null) return null;
        if (mPrefs == null) mPrefs = mContext.getSharedPreferences(mName, mMode);
        return mPrefs;
    }
    /** a screen from a res/xml file, under rootPreferences when given */
    public PreferenceScreen inflateFromResource(Context context, int resId, PreferenceScreen rootPreferences) {
        return new PrefInflater(context, this).inflate(resId, rootPreferences);
    }
    void registerOnActivityDestroyListener(OnActivityDestroyListener l) { synchronized (mDestroy) { if (!mDestroy.contains(l)) mDestroy.add(l); } }
    void unregisterOnActivityDestroyListener(OnActivityDestroyListener l) { synchronized (mDestroy) { mDestroy.remove(l); } }
    void registerOnActivityStopListener(OnActivityStopListener l) { synchronized (mStop) { if (!mStop.contains(l)) mStop.add(l); } }
    void registerOnActivityResultListener(OnActivityResultListener l) { synchronized (mResult) { if (!mResult.contains(l)) mResult.add(l); } }
    void lab$activityStop() { List<OnActivityStopListener> c; synchronized (mStop) { c = new ArrayList<OnActivityStopListener>(mStop); } for (OnActivityStopListener l : c) l.onActivityStop(); }
    void lab$activityDestroy() { List<OnActivityDestroyListener> c; synchronized (mDestroy) { c = new ArrayList<OnActivityDestroyListener>(mDestroy); mDestroy.clear(); } for (OnActivityDestroyListener l : c) l.onActivityDestroy(); }
    void lab$activityResult(int req, int res, android.content.Intent data) { List<OnActivityResultListener> c; synchronized (mResult) { c = new ArrayList<OnActivityResultListener>(mResult); } for (OnActivityResultListener l : c) if (l.onActivityResult(req, res, data)) break; }

    public static SharedPreferences getDefaultSharedPreferences(Context context) {
        return context.getSharedPreferences(getDefaultSharedPreferencesName(context), getDefaultSharedPreferencesMode());
    }
    public static String getDefaultSharedPreferencesName(Context context) { return context.getPackageName() + "_preferences"; }
    public static int getDefaultSharedPreferencesMode() { return Context.MODE_PRIVATE; }

    public static void setDefaultValues(Context context, int resId, boolean readAgain) {
        setDefaultValues(context, getDefaultSharedPreferencesName(context), getDefaultSharedPreferencesMode(), resId, readAgain);
    }
    /** like Android: put each preference's android:defaultValue that isn't set yet (once, unless readAgain) */
    @SuppressWarnings("unchecked")
    public static void setDefaultValues(Context context, String name, int mode, int resId, boolean readAgain) {
        SharedPreferences done = context.getSharedPreferences(KEY_HAS_SET_DEFAULT_VALUES, Context.MODE_PRIVATE);
        if (!readAgain && done.getBoolean(KEY_HAS_SET_DEFAULT_VALUES, false)) return;
        String[] n = Droid.res.name(resId);
        Object tree = n == null ? null : Droid.res.xml.get(n[0] + "/" + n[1]);
        if (!(tree instanceof Map)) { Droid.missing("preference screen " + (n == null ? resId : n[1])); return; }
        SharedPreferences p = context.getSharedPreferences(name, mode);
        SharedPreferences.Editor e = p.edit();
        walk((Map<String, Object>) tree, p, e);
        e.apply();
        done.edit().putBoolean(KEY_HAS_SET_DEFAULT_VALUES, true).apply();
    }
    @SuppressWarnings("unchecked")
    private static void walk(Map<String, Object> t, SharedPreferences p, SharedPreferences.Editor e) {
        Map<String, Object> a = Res.map(t.get("attrs"));
        Object key = a.get("android:key"), dv = a.containsKey("android:defaultValue") ? a.get("android:defaultValue") : a.get("app:defaultValue");
        if (key != null && dv != null) {
            String k = String.valueOf(Droid.res.resolve(key));
            if (!p.contains(k)) {
                String tag = String.valueOf(t.get("tag")); tag = tag.substring(tag.lastIndexOf('.') + 1);
                Object v = Droid.res.resolve(dv);
                String s = v == null ? "" : Res.unescape(v.toString());
                if (tag.contains("CheckBox") || tag.contains("Switch") || tag.contains("TwoState")) e.putBoolean(k, "true".equals(s));
                else if (tag.contains("SeekBar")) e.putInt(k, Res.parseInt(s));
                else if (tag.contains("MultiSelect")) {
                    String[] arr = Droid.res.stringArray(Droid.res.refId(String.valueOf(dv)));
                    e.putStringSet(k, arr == null ? new HashSet<String>() : new HashSet<String>(Arrays.asList(arr)));
                } else e.putString(k, s);
            }
        }
        Object kids = t.get("children");
        if (kids instanceof List) for (Object o : (List<Object>) kids) if (o instanceof Map) walk((Map<String, Object>) o, p, e);
    }
}
