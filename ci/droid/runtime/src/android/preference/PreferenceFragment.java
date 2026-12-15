package android.preference;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListView;
import lab.droid.Framework;

/** A fragment showing a settings screen as a list (the framework's, deprecated in API 28 but still used). */
public abstract class PreferenceFragment extends Fragment {
    private static final String PREFERENCES_TAG = "android:preferences";
    public interface OnPreferenceStartFragmentCallback { boolean onPreferenceStartFragment(PreferenceFragment caller, Preference pref); }

    private PreferenceManager mPreferenceManager;
    private ListView mList;
    private boolean mHavePrefs, mInitDone;

    public PreferenceFragment() {}

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requireManager();
    }
    private PreferenceManager requireManager() {
        if (mPreferenceManager == null) {
            mPreferenceManager = new PreferenceManager(getActivity());
            mPreferenceManager.mTreeClick = new PreferenceManager.TreeClick() {
                public boolean onPreferenceTreeClick(PreferenceScreen screen, Preference p) { return PreferenceFragment.this.onPreferenceTreeClick(screen, p); }
            };
        }
        return mPreferenceManager;
    }
    /** Android's preference_list_fragment: a full-size list with id android:id/list */
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        LinearLayout root = new LinearLayout(getActivity());
        root.setOrientation(LinearLayout.VERTICAL);
        ListView list = new ListView(getActivity());
        list.setId(Framework.ID_LIST);
        list.setClipToPadding(false);
        root.addView(list, new LinearLayout.LayoutParams(-1, 0, 1));
        return root;
    }
    public void onViewCreated(View view, Bundle savedInstanceState) { super.onViewCreated(view, savedInstanceState); }
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (mHavePrefs) bindPreferences();
        mInitDone = true;
        if (savedInstanceState != null) {
            Bundle container = savedInstanceState.getBundle(PREFERENCES_TAG);
            PreferenceScreen s = getPreferenceScreen();
            if (container != null && s != null) s.restoreHierarchyState(container);
        }
    }
    public void onStart() { super.onStart(); }
    public void onStop() { super.onStop(); if (mPreferenceManager != null) mPreferenceManager.lab$activityStop(); }
    public void onDestroyView() { mList = null; super.onDestroyView(); }
    public void onDestroy() { super.onDestroy(); if (mPreferenceManager != null) mPreferenceManager.lab$activityDestroy(); }
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        PreferenceScreen s = getPreferenceScreen();
        if (s != null) { Bundle container = new Bundle(); s.saveHierarchyState(container); outState.putBundle(PREFERENCES_TAG, container); }
    }
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (mPreferenceManager != null) mPreferenceManager.lab$activityResult(requestCode, resultCode, data);
    }
    public PreferenceManager getPreferenceManager() { return requireManager(); }
    public void setPreferenceScreen(PreferenceScreen screen) {
        if (requireManager().lab$setScreen(screen) && screen != null) {
            mHavePrefs = true;
            if (mInitDone) bindPreferences();
        }
    }
    public PreferenceScreen getPreferenceScreen() { return mPreferenceManager == null ? null : mPreferenceManager.getPreferenceScreen(); }
    public void addPreferencesFromIntent(Intent intent) { lab.droid.Droid.missing("PreferenceFragment.addPreferencesFromIntent"); }
    public void addPreferencesFromResource(int preferencesResId) {
        setPreferenceScreen(requireManager().inflateFromResource(getActivity(), preferencesResId, getPreferenceScreen()));
    }
    public boolean onPreferenceTreeClick(PreferenceScreen preferenceScreen, Preference preference) {
        Activity a = getActivity();
        if (preference.getFragment() != null && a instanceof OnPreferenceStartFragmentCallback)
            return ((OnPreferenceStartFragmentCallback) a).onPreferenceStartFragment(this, preference);
        return false;
    }
    public Preference findPreference(CharSequence key) { return mPreferenceManager == null ? null : mPreferenceManager.findPreference(key); }
    /** hidden on Android, but some apps reach it */
    public ListView getListView() {
        if (mList != null) return mList;
        View root = getView();
        View l = root == null ? null : root.findViewById(Framework.ID_LIST);
        if (!(l instanceof ListView)) throw new RuntimeException("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
        return mList = (ListView) l;
    }
    private void bindPreferences() {
        PreferenceScreen s = getPreferenceScreen();
        if (s == null || getView() == null) return;
        s.bind(getListView());
    }
}
