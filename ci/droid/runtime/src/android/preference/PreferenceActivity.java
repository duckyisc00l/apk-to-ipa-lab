package android.preference;

import android.app.Fragment;
import android.app.FragmentTransaction;
import android.app.ListActivity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import java.util.*;
import lab.droid.Droid;
import lab.droid.Framework;
import lab.droid.Res;

/**
 * The framework's settings activity. On a phone it is single-pane, as Android: a list of headers, each opening its
 * fragment in a new copy of the activity; or (older apps) one screen from addPreferencesFromResource in its list.
 */
public abstract class PreferenceActivity extends ListActivity implements PreferenceFragment.OnPreferenceStartFragmentCallback {
    public static final String EXTRA_SHOW_FRAGMENT = ":android:show_fragment";
    public static final String EXTRA_SHOW_FRAGMENT_ARGUMENTS = ":android:show_fragment_args";
    public static final String EXTRA_SHOW_FRAGMENT_TITLE = ":android:show_fragment_title";
    public static final String EXTRA_SHOW_FRAGMENT_SHORT_TITLE = ":android:show_fragment_short_title";
    public static final String EXTRA_NO_HEADERS = ":android:no_headers";
    public static final long HEADER_ID_UNDEFINED = -1;
    private static final String HEADERS_TAG = ":android:headers";
    private static final String PREFERENCES_TAG = ":android:preferences";

    public static final class Header implements Parcelable {
        public long id = HEADER_ID_UNDEFINED;
        public int titleRes, summaryRes, breadCrumbTitleRes, breadCrumbShortTitleRes, iconRes;
        public CharSequence title, summary, breadCrumbTitle, breadCrumbShortTitle;
        public String fragment;
        public Bundle fragmentArguments, extras;
        public Intent intent;
        public Header() {}
        public CharSequence getTitle(Resources res) { return titleRes != 0 ? res.getText(titleRes) : title; }
        public CharSequence getSummary(Resources res) { return summaryRes != 0 ? res.getText(summaryRes) : summary; }
        public CharSequence getBreadCrumbTitle(Resources res) { return breadCrumbTitleRes != 0 ? res.getText(breadCrumbTitleRes) : breadCrumbTitle; }
        public CharSequence getBreadCrumbShortTitle(Resources res) { return breadCrumbShortTitleRes != 0 ? res.getText(breadCrumbShortTitleRes) : breadCrumbShortTitle; }
        public int describeContents() { return 0; }
        public void writeToParcel(Parcel dest, int flags) { dest.lab$put(this); }
        public void readFromParcel(Parcel in) {}
        public static final Parcelable.Creator<Header> CREATOR = new Parcel.lab$Ref<Header>(Header.class);
    }

    private final ArrayList<Header> mHeaders = new ArrayList<Header>();
    private PreferenceManager mPreferenceManager;
    private FrameLayout mPrefsContainer;
    private Bundle mSavedInstanceState;
    private boolean mSinglePane = true;
    private Header mCurHeader;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Android's preference_list_content: the header (or legacy preference) list, and a frame for a fragment
        LinearLayout root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        ListView list = new ListView(this); list.setId(Framework.ID_LIST);
        root.addView(list, new LinearLayout.LayoutParams(-1, 0, 1));
        mPrefsContainer = new FrameLayout(this); mPrefsContainer.setId(Framework.id("id", "prefs")); mPrefsContainer.setVisibility(View.GONE);
        root.addView(mPrefsContainer, new LinearLayout.LayoutParams(-1, 0, 1));
        setContentView(root);

        Intent in = getIntent();
        String initialFragment = in == null ? null : in.getStringExtra(EXTRA_SHOW_FRAGMENT);
        Bundle initialArguments = in == null ? null : in.getBundleExtra(EXTRA_SHOW_FRAGMENT_ARGUMENTS);
        int initialTitle = in == null ? 0 : in.getIntExtra(EXTRA_SHOW_FRAGMENT_TITLE, 0);
        int initialShortTitle = in == null ? 0 : in.getIntExtra(EXTRA_SHOW_FRAGMENT_SHORT_TITLE, 0);
        mSinglePane = !onIsMultiPane();

        if (savedInstanceState != null) {
            ArrayList<Header> h = savedInstanceState.getParcelableArrayList(HEADERS_TAG);
            if (h != null) { mHeaders.addAll(h); }
        } else if (initialFragment == null) {
            onBuildHeaders(mHeaders);
        }
        if (initialFragment != null) {
            // one fragment fills the screen (the copy of this activity opened from a header)
            list.setVisibility(View.GONE);
            mPrefsContainer.setVisibility(View.VISIBLE);
            switchToFragment(initialFragment, initialArguments);
            if (initialTitle != 0) setTitle(getText(initialTitle));
            else if (in.getStringExtra(EXTRA_SHOW_FRAGMENT_TITLE) != null) setTitle(in.getStringExtra(EXTRA_SHOW_FRAGMENT_TITLE));
            if (initialShortTitle != 0) { /* the short title only shows on tablets */ }
        } else if (mHeaders.size() > 0) {
            setListAdapter(new HeaderAdapter(this, mHeaders));
        } else {
            // the legacy mode: addPreferencesFromResource fills this activity's own list
            mPreferenceManager = newManager();
        }
        if (savedInstanceState != null) mSavedInstanceState = savedInstanceState;
    }
    private PreferenceManager newManager() {
        PreferenceManager pm = new PreferenceManager(this);
        pm.mTreeClick = new PreferenceManager.TreeClick() {
            public boolean onPreferenceTreeClick(PreferenceScreen screen, Preference p) { return PreferenceActivity.this.onPreferenceTreeClick(screen, p); }
        };
        return pm;
    }
    private void switchToFragment(String name, Bundle args) {
        if (!isValidFragment(name)) throw new IllegalArgumentException("Invalid fragment for this activity: " + name);
        Fragment f = Fragment.instantiate(this, name, args);
        FragmentTransaction t = getFragmentManager().beginTransaction();
        t.replace(mPrefsContainer.getId(), f);
        t.commit();
    }
    @Override public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == Framework.id("id", "home")) { onBackPressed(); return true; }
        return super.onOptionsItemSelected(item);
    }
    @Override public void onBackPressed() { super.onBackPressed(); }
    public boolean hasHeaders() { return getListView().getVisibility() == View.VISIBLE && mPreferenceManager == null; }
    List<Header> getHeaders() { return mHeaders; }
    public boolean isMultiPane() { return !mSinglePane; }
    public boolean onIsMultiPane() { return false; }
    public boolean onIsHidingHeaders() { return getIntent() != null && getIntent().getBooleanExtra(EXTRA_NO_HEADERS, false); }
    public Header onGetInitialHeader() { for (Header h : mHeaders) if (h.fragment != null) return h; throw new IllegalStateException("Must have at least one header with a fragment"); }
    public Header onGetNewHeader() { return null; }
    public void onBuildHeaders(List<Header> target) {}
    public void invalidateHeaders() {
        mHeaders.clear(); onBuildHeaders(mHeaders);
        ListAdapter a = getListAdapter();
        if (a instanceof BaseAdapter) ((BaseAdapter) a).notifyDataSetChanged();
    }
    /** reads <preference-headers> (each <header> with its <extra> and <intent> children) */
    @SuppressWarnings("unchecked")
    public void loadHeadersFromResource(int resid, List<Header> target) {
        String[] n = Droid.res.name(resid);
        Object tree = n == null ? null : Droid.res.xml.get(n[0] + "/" + n[1]);
        if (!(tree instanceof Map)) throw new Resources.NotFoundException("headers " + (n == null ? resid : n[1]));
        Object kids = ((Map<String, Object>) tree).get("children");
        if (!(kids instanceof List)) return;
        for (Object o : (List<Object>) kids) {
            if (!(o instanceof Map)) continue;
            Map<String, Object> k = (Map<String, Object>) o;
            if (!"header".equals(k.get("tag"))) continue;
            Map<String, Object> a = Res.map(k.get("attrs"));
            Header h = new Header();
            Object id = a.get("android:id"); if (id != null) { int v = Droid.res.refId(String.valueOf(id)); h.id = v == 0 ? HEADER_ID_UNDEFINED : v; }
            h.titleRes = ref(a.get("android:title")); if (h.titleRes == 0) h.title = str(a.get("android:title"));
            h.summaryRes = ref(a.get("android:summary")); if (h.summaryRes == 0) h.summary = str(a.get("android:summary"));
            h.breadCrumbTitleRes = ref(a.get("android:breadCrumbTitle")); if (h.breadCrumbTitleRes == 0) h.breadCrumbTitle = str(a.get("android:breadCrumbTitle"));
            h.breadCrumbShortTitleRes = ref(a.get("android:breadCrumbShortTitle")); if (h.breadCrumbShortTitleRes == 0) h.breadCrumbShortTitle = str(a.get("android:breadCrumbShortTitle"));
            h.iconRes = ref(a.get("android:icon"));
            h.fragment = str(a.get("android:fragment"));
            Bundle extras = new Bundle();
            Object hk = k.get("children");
            if (hk instanceof List) for (Object c : (List<Object>) hk) {
                if (!(c instanceof Map)) continue;
                Map<String, Object> cm = (Map<String, Object>) c; Map<String, Object> ca = Res.map(cm.get("attrs"));
                String tag = String.valueOf(cm.get("tag"));
                if ("extra".equals(tag)) { String name = str(ca.get("android:name")); if (name != null) extras.putString(name, str(ca.get("android:value"))); }
                else if ("intent".equals(tag)) {
                    Intent i = new Intent();
                    String act = str(ca.get("android:action")); if (act != null) i.setAction(act);
                    String data = str(ca.get("android:data")); if (data != null) i.setData(android.net.Uri.parse(data));
                    String cls = str(ca.get("android:targetClass")), pkg = str(ca.get("android:targetPackage"));
                    if (cls != null) i.setClassName(pkg != null ? pkg : getPackageName(), cls);
                    h.intent = i;
                }
            }
            if (extras.size() > 0) h.fragmentArguments = extras;
            target.add(h);
        }
    }
    private static int ref(Object v) { if (v == null) return 0; String s = v.toString(); return s.startsWith("@") ? Droid.res.refId(s) : 0; }
    private static String str(Object v) { if (v == null) return null; Object r = Droid.res.resolve(v); return r == null ? null : Res.unescape(r.toString()); }
    /** Android throws here for apps targeting KitKat or later unless they override it; this runtime lets every fragment through */
    protected boolean isValidFragment(String fragmentName) { return true; }
    public void setListFooter(View view) { getListView().addFooterView(view); }

    @Override protected void onStop() { super.onStop(); if (mPreferenceManager != null) mPreferenceManager.lab$activityStop(); }
    @Override protected void onDestroy() { super.onDestroy(); if (mPreferenceManager != null) mPreferenceManager.lab$activityDestroy(); }
    @Override protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        if (mHeaders.size() > 0) outState.putParcelableArrayList(HEADERS_TAG, mHeaders);
        PreferenceScreen s = getPreferenceScreen();
        if (s != null) { Bundle container = new Bundle(); s.saveHierarchyState(container); outState.putBundle(PREFERENCES_TAG, container); }
    }
    @Override protected void onRestoreInstanceState(Bundle state) {
        if (mPreferenceManager != null) {
            Bundle container = state.getBundle(PREFERENCES_TAG);
            PreferenceScreen s = getPreferenceScreen();
            if (container != null && s != null) { s.restoreHierarchyState(container); mSavedInstanceState = state; return; }
        }
        super.onRestoreInstanceState(state);
    }
    @Override protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (mPreferenceManager != null) mPreferenceManager.lab$activityResult(requestCode, resultCode, data);
    }
    @Override public void onContentChanged() { super.onContentChanged(); if (mPreferenceManager != null && getPreferenceScreen() != null) bindPreferences(); }
    @Override protected void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        ListAdapter a = getListAdapter();
        if (a instanceof HeaderAdapter) onHeaderClick((Header) a.getItem(position), position);
    }
    public void onHeaderClick(Header header, int position) {
        if (header == null) return;
        if (header.fragment != null) switchToHeader(header);
        else if (header.intent != null) startActivity(header.intent);
    }
    public Intent onBuildStartFragmentIntent(String fragmentName, Bundle args, int titleRes, int shortTitleRes) {
        Intent intent = new Intent(Intent.ACTION_MAIN);
        intent.setClass(this, getClass());
        intent.putExtra(EXTRA_SHOW_FRAGMENT, fragmentName);
        intent.putExtra(EXTRA_SHOW_FRAGMENT_ARGUMENTS, args);
        intent.putExtra(EXTRA_SHOW_FRAGMENT_TITLE, titleRes);
        intent.putExtra(EXTRA_SHOW_FRAGMENT_SHORT_TITLE, shortTitleRes);
        intent.putExtra(EXTRA_NO_HEADERS, true);
        return intent;
    }
    public void startWithFragment(String fragmentName, Bundle args, Fragment resultTo, int resultRequestCode) { startWithFragment(fragmentName, args, resultTo, resultRequestCode, 0, 0); }
    public void startWithFragment(String fragmentName, Bundle args, Fragment resultTo, int resultRequestCode, int titleRes, int shortTitleRes) {
        Intent intent = onBuildStartFragmentIntent(fragmentName, args, titleRes, shortTitleRes);
        if (resultTo == null) startActivity(intent); else resultTo.startActivityForResult(intent, resultRequestCode);
    }
    public void showBreadCrumbs(CharSequence title, CharSequence shortTitle) { if (title != null) setTitle(title); }
    public void setParentTitle(CharSequence title, CharSequence shortTitle, View.OnClickListener listener) {}
    public void switchToHeader(String fragmentName, Bundle args) {
        for (Header h : mHeaders) if (fragmentName != null && fragmentName.equals(h.fragment)) { switchToHeader(h); return; }
        startWithFragment(fragmentName, args, null, 0);
    }
    public void switchToHeader(Header header) {
        mCurHeader = header;
        if (header.fragment == null) { if (header.intent != null) startActivity(header.intent); return; }
        if (!isValidFragment(header.fragment)) throw new IllegalArgumentException("Invalid fragment for this activity: " + header.fragment);
        startWithFragment(header.fragment, header.fragmentArguments, null, 0, header.breadCrumbTitleRes, header.breadCrumbShortTitleRes);
    }
    public void startPreferenceFragment(Fragment fragment, boolean push) {
        getListView().setVisibility(View.GONE); mPrefsContainer.setVisibility(View.VISIBLE);
        FragmentTransaction t = getFragmentManager().beginTransaction();
        t.replace(mPrefsContainer.getId(), fragment);
        if (push) t.addToBackStack(":android:prefs");
        t.commit();
    }
    public void startPreferencePanel(String fragmentClass, Bundle args, int titleRes, CharSequence titleText, Fragment resultTo, int resultRequestCode) {
        Intent intent = onBuildStartFragmentIntent(fragmentClass, args, titleRes, 0);
        if (titleRes == 0 && titleText != null) intent.putExtra(EXTRA_SHOW_FRAGMENT_TITLE, titleText.toString());
        if (resultTo == null) startActivity(intent); else resultTo.startActivityForResult(intent, resultRequestCode);
    }
    public void finishPreferencePanel(Fragment caller, int resultCode, Intent resultData) { setResult(resultCode, resultData); finish(); }
    public boolean onPreferenceStartFragment(PreferenceFragment caller, Preference pref) {
        startPreferencePanel(pref.getFragment(), pref.getExtras(), pref.getTitleRes(), pref.getTitle(), null, 0);
        return true;
    }

    // ---- the legacy (one screen) mode ----
    private PreferenceManager requireManager() {
        if (mPreferenceManager == null) {
            if (getListAdapter() instanceof HeaderAdapter) throw new RuntimeException("This should be called after super.onCreate.");
            mPreferenceManager = newManager();
        }
        return mPreferenceManager;
    }
    @Deprecated public PreferenceManager getPreferenceManager() { return mPreferenceManager; }
    @Deprecated public void setPreferenceScreen(PreferenceScreen screen) {
        if (requireManager().lab$setScreen(screen) && screen != null) {
            bindPreferences();
            CharSequence title = screen.getTitle();
            if (title != null) setTitle(title);
        }
    }
    @Deprecated public PreferenceScreen getPreferenceScreen() { return mPreferenceManager == null ? null : mPreferenceManager.getPreferenceScreen(); }
    @Deprecated public void addPreferencesFromIntent(Intent intent) { Droid.missing("PreferenceActivity.addPreferencesFromIntent"); }
    @Deprecated public void addPreferencesFromResource(int preferencesResId) {
        setPreferenceScreen(requireManager().inflateFromResource(this, preferencesResId, getPreferenceScreen()));
    }
    @Deprecated public boolean onPreferenceTreeClick(PreferenceScreen preferenceScreen, Preference preference) { return false; }
    @Deprecated public Preference findPreference(CharSequence key) { return mPreferenceManager == null ? null : mPreferenceManager.findPreference(key); }
    private void bindPreferences() {
        PreferenceScreen s = getPreferenceScreen();
        if (s == null) return;
        s.bind(getListView());
        if (mSavedInstanceState != null) {
            Bundle container = mSavedInstanceState.getBundle(PREFERENCES_TAG);
            if (container != null) s.restoreHierarchyState(container);
            mSavedInstanceState = null;
        }
    }
    @Override protected void onNewIntent(Intent intent) { super.onNewIntent(intent); }

    /** the header rows: icon, title and summary, as Android's preference_header_item */
    private static final class HeaderAdapter extends BaseAdapter {
        private final Context mContext; private final List<Header> mList;
        HeaderAdapter(Context c, List<Header> l) { mContext = c; mList = l; }
        public int getCount() { return mList.size(); }
        public Object getItem(int position) { return mList.get(position); }
        public long getItemId(int position) { return position; }
        public View getView(int position, View convertView, ViewGroup parent) {
            Header h = mList.get(position);
            View v = convertView != null ? convertView : Preference.lab$row(mContext);
            Resources res = mContext.getResources();
            TextView t = (TextView) v.findViewById(PrefAttrs.id("title"));
            TextView s = (TextView) v.findViewById(PrefAttrs.id("summary"));
            ImageView i = (ImageView) v.findViewById(PrefAttrs.id("icon"));
            View frame = v.findViewById(PrefAttrs.id("icon_frame"));
            View w = v.findViewById(PrefAttrs.id("widget_frame"));
            if (w != null) w.setVisibility(View.GONE);
            CharSequence title = h.getTitle(res), summary = h.getSummary(res);
            t.setText(title);
            s.setText(summary); s.setVisibility(TextUtils.isEmpty(summary) ? View.GONE : View.VISIBLE);
            Drawable d = null;
            if (h.iconRes != 0) { try { d = mContext.getDrawable(h.iconRes); } catch (Exception e) {} }
            i.setImageDrawable(d);
            if (frame != null) frame.setVisibility(d != null ? View.VISIBLE : View.GONE);
            return v;
        }
    }
}
