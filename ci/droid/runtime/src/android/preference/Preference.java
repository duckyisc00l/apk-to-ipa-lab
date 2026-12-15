package android.preference;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.*;
import android.widget.*;
import java.util.*;
import lab.droid.Droid;

/**
 * The framework's settings row (android.preference): its title, summary and icon, its saved value, and the
 * dependencies that switch other rows on and off. Rows are drawn by the runtime's own layout unless the app gives one.
 */
public class Preference implements Comparable<Preference> {
    public static final int DEFAULT_ORDER = Integer.MAX_VALUE;
    public interface OnPreferenceChangeListener { boolean onPreferenceChange(Preference preference, Object newValue); }
    public interface OnPreferenceClickListener { boolean onPreferenceClick(Preference preference); }
    public static class BaseSavedState extends AbsSavedState {
        public BaseSavedState(Parcel source) { super(source); }
        public BaseSavedState(Parcelable superState) { super(superState); }
        public static final Parcelable.Creator<BaseSavedState> CREATOR = new Parcel.lab$Ref<BaseSavedState>(BaseSavedState.class);
    }

    private final Context mContext;
    private PreferenceManager mPreferenceManager;
    private PreferenceDataStore mDataStore;
    private long mId;
    private OnPreferenceChangeListener mOnChangeListener;
    private OnPreferenceClickListener mOnClickListener;
    private int mOrder = DEFAULT_ORDER, mTitleRes, mIconResId, mLayoutResId, mWidgetLayoutResId;
    private CharSequence mTitle, mSummary;
    private Drawable mIcon;
    private String mKey, mFragment, mDependencyKey;
    private Intent mIntent;
    private Bundle mExtras;
    private boolean mEnabled = true, mSelectable = true, mPersistent = true, mDependencyMet = true, mParentDependencyMet = true,
        mShouldDisableView = true, mSingleLineTitle = true, mIconSpaceReserved, mRecycleEnabled = true;
    private Object mDefaultValue;
    PreferenceGroup mParentGroup;
    private List<Preference> mDependents;

    public Preference(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        mContext = context;
        TypedArray a = PrefAttrs.read(context, attrs, defStyleAttr, defStyleRes, "icon", "key", "title", "summary", "order", "fragment",
            "layout", "widgetLayout", "enabled", "selectable", "persistent", "dependency", "defaultValue", "shouldDisableView",
            "singleLineTitle", "iconSpaceReserved");
        try {
            mIconResId = a.getResourceId(0, 0);
            mKey = a.getString(1);
            mTitleRes = a.getResourceId(2, 0); mTitle = a.getText(2);
            mSummary = a.getText(3);
            mOrder = a.getInt(4, mOrder);
            mFragment = a.getString(5);
            mLayoutResId = a.getResourceId(6, 0);
            mWidgetLayoutResId = a.getResourceId(7, 0);
            mEnabled = a.getBoolean(8, true);
            mSelectable = a.getBoolean(9, true);
            mPersistent = a.getBoolean(10, true);
            mDependencyKey = a.getString(11);
            if (a.hasValue(12)) mDefaultValue = onGetDefaultValue(a, 12);
            mShouldDisableView = a.getBoolean(13, true);
            mSingleLineTitle = a.getBoolean(14, true);
            mIconSpaceReserved = a.getBoolean(15, false);
        } finally { a.recycle(); }
    }
    public Preference(Context context, AttributeSet attrs, int defStyleAttr) { this(context, attrs, defStyleAttr, 0); }
    public Preference(Context context, AttributeSet attrs) { this(context, attrs, 0); }
    public Preference(Context context) { this(context, null); }

    protected Object onGetDefaultValue(TypedArray a, int index) { return null; }

    public void setIntent(Intent intent) { mIntent = intent; }
    public Intent getIntent() { return mIntent; }
    public void setFragment(String fragment) { mFragment = fragment; }
    public String getFragment() { return mFragment; }
    public void setPreferenceDataStore(PreferenceDataStore ds) { mDataStore = ds; }
    public PreferenceDataStore getPreferenceDataStore() { if (mDataStore != null) return mDataStore; return mPreferenceManager == null ? null : mPreferenceManager.getPreferenceDataStore(); }
    public Bundle getExtras() { if (mExtras == null) mExtras = new Bundle(); return mExtras; }
    public Bundle peekExtras() { return mExtras; }
    public void setLayoutResource(int id) { mLayoutResId = id; }
    public int getLayoutResource() { return mLayoutResId; }
    public void setWidgetLayoutResource(int id) { mWidgetLayoutResId = id; }
    public int getWidgetLayoutResource() { return mWidgetLayoutResId; }

    // ---- the row ----
    public View getView(View convertView, ViewGroup parent) {
        if (convertView == null) convertView = onCreateView(parent);
        onBindView(convertView);
        return convertView;
    }
    protected View onCreateView(ViewGroup parent) {
        LayoutInflater inf = LayoutInflater.from(mContext);
        View row = mLayoutResId != 0 ? inf.inflate(mLayoutResId, parent, false) : lab$row();
        ViewGroup frame = (ViewGroup) row.findViewById(PrefAttrs.id("widget_frame"));
        if (frame != null) {
            if (mWidgetLayoutResId != 0) inf.inflate(mWidgetLayoutResId, frame);
            else { View w = lab$widget(); if (w != null) frame.addView(w); }
            if (frame.getChildCount() == 0) frame.setVisibility(View.GONE);
        }
        return row;
    }
    /** the switch or tick box a two-state row shows when the app gives no widget layout */
    View lab$widget() { return null; }
    boolean lab$isCategory() { return false; }
    /** a settings row as Android's preference_material: icon, title over summary, and the widget at the end */
    View lab$row() { return lab$row(mContext); }
    static View lab$row(Context c) {
        float d = c.getResources().getDisplayMetrics().density;
        LinearLayout row = new LinearLayout(c);
        row.setOrientation(LinearLayout.HORIZONTAL); row.setGravity(Gravity.CENTER_VERTICAL);
        row.setMinimumHeight(Math.round(56 * d)); row.setPadding(Math.round(16 * d), 0, Math.round(16 * d), 0);
        FrameLayout iconFrame = new FrameLayout(c); iconFrame.setId(PrefAttrs.id("icon_frame"));
        ImageView icon = new ImageView(c); icon.setId(PrefAttrs.id("icon"));
        iconFrame.addView(icon, new FrameLayout.LayoutParams(Math.round(24 * d), Math.round(24 * d), Gravity.CENTER_VERTICAL));
        LinearLayout.LayoutParams ip = new LinearLayout.LayoutParams(Math.round(56 * d), -2); row.addView(iconFrame, ip);
        LinearLayout text = new LinearLayout(c); text.setOrientation(LinearLayout.VERTICAL);
        text.setPadding(0, Math.round(14 * d), 0, Math.round(14 * d));
        TextView title = new TextView(c); title.setId(PrefAttrs.id("title")); title.setTextSize(16); title.setEllipsize(TextUtils.TruncateAt.END);
        TextView summary = new TextView(c); summary.setId(PrefAttrs.id("summary")); summary.setTextSize(14); summary.setMaxLines(10);
        android.content.res.ColorStateList second = lab$secondary(c);
        if (second != null) summary.setTextColor(second); else summary.setAlpha(0.7f);
        text.addView(title, new LinearLayout.LayoutParams(-1, -2)); text.addView(summary, new LinearLayout.LayoutParams(-1, -2));
        row.addView(text, new LinearLayout.LayoutParams(0, -2, 1));
        LinearLayout widget = new LinearLayout(c); widget.setId(PrefAttrs.id("widget_frame")); widget.setGravity(Gravity.CENTER_VERTICAL);
        widget.setPadding(Math.round(16 * d), 0, 0, 0);
        row.addView(widget, new LinearLayout.LayoutParams(-2, -1));
        return row;
    }
    static android.content.res.ColorStateList lab$secondary(Context c) {
        try { TypedArray a = c.obtainStyledAttributes(new int[] { PrefAttrs.attr("textColorSecondary") }); try { return a.getColorStateList(0); } finally { a.recycle(); } }
        catch (Throwable t) { return null; }
    }
    protected void onBindView(View view) {
        View t = view.findViewById(PrefAttrs.id("title"));
        if (t instanceof TextView) {
            CharSequence title = getTitle();
            ((TextView) t).setText(title);
            t.setVisibility(TextUtils.isEmpty(title) ? View.GONE : View.VISIBLE);
            if (mSingleLineTitle) ((TextView) t).setSingleLine(true);
        }
        View s = view.findViewById(PrefAttrs.id("summary"));
        if (s instanceof TextView) {
            CharSequence summary = getSummary();
            ((TextView) s).setText(summary);
            s.setVisibility(TextUtils.isEmpty(summary) ? View.GONE : View.VISIBLE);
        }
        View i = view.findViewById(PrefAttrs.id("icon"));
        Drawable icon = getIcon();
        if (i instanceof ImageView) { ((ImageView) i).setImageDrawable(icon); i.setVisibility(icon != null ? View.VISIBLE : mIconSpaceReserved ? View.INVISIBLE : View.GONE); }
        View f = view.findViewById(PrefAttrs.id("icon_frame"));
        if (f != null) f.setVisibility(icon != null ? View.VISIBLE : mIconSpaceReserved ? View.INVISIBLE : View.GONE);
        if (mShouldDisableView) setEnabledStateOnViews(view, isEnabled());
    }
    private void setEnabledStateOnViews(View v, boolean enabled) {
        v.setEnabled(enabled);
        if (v instanceof ViewGroup) { ViewGroup g = (ViewGroup) v; for (int k = g.getChildCount() - 1; k >= 0; k--) setEnabledStateOnViews(g.getChildAt(k), enabled); }
    }

    // ---- what the row says ----
    public void setOrder(int order) { if (order != mOrder) { mOrder = order; notifyHierarchyChanged(); } }
    public int getOrder() { return mOrder; }
    public void setTitle(CharSequence title) { if (title == null && mTitle != null || title != null && !title.equals(mTitle)) { mTitleRes = 0; mTitle = title; notifyChanged(); } }
    public void setTitle(int titleResId) { setTitle(mContext.getString(titleResId)); mTitleRes = titleResId; }
    public int getTitleRes() { return mTitleRes; }
    public CharSequence getTitle() { return mTitle; }
    public void setIcon(Drawable icon) { if (icon == null && mIcon != null || icon != null && mIcon != icon) { mIcon = icon; notifyChanged(); } }
    public void setIcon(int iconResId) { if (mIconResId != iconResId) { mIconResId = iconResId; setIcon(iconResId == 0 ? null : mContext.getDrawable(iconResId)); } }
    public Drawable getIcon() { if (mIcon == null && mIconResId != 0) { try { mIcon = mContext.getDrawable(mIconResId); } catch (Exception e) {} } return mIcon; }
    public CharSequence getSummary() { return mSummary; }
    public void setSummary(CharSequence summary) { if (summary == null && mSummary != null || summary != null && !summary.equals(mSummary)) { mSummary = summary; notifyChanged(); } }
    public void setSummary(int summaryResId) { setSummary(mContext.getString(summaryResId)); }
    public void setEnabled(boolean enabled) { if (mEnabled != enabled) { mEnabled = enabled; notifyDependencyChange(shouldDisableDependents()); notifyChanged(); } }
    public boolean isEnabled() { return mEnabled && mDependencyMet && mParentDependencyMet; }
    public void setSelectable(boolean selectable) { if (mSelectable != selectable) { mSelectable = selectable; notifyChanged(); } }
    public boolean isSelectable() { return mSelectable; }
    public void setShouldDisableView(boolean s) { mShouldDisableView = s; notifyChanged(); }
    public boolean getShouldDisableView() { return mShouldDisableView; }
    public void setRecycleEnabled(boolean e) { mRecycleEnabled = e; notifyChanged(); }
    public boolean isRecycleEnabled() { return mRecycleEnabled; }
    public void setSingleLineTitle(boolean s) { mSingleLineTitle = s; notifyChanged(); }
    public boolean isSingleLineTitle() { return mSingleLineTitle; }
    public void setIconSpaceReserved(boolean r) { mIconSpaceReserved = r; notifyChanged(); }
    public boolean isIconSpaceReserved() { return mIconSpaceReserved; }

    // ---- taps ----
    protected void onClick() {}
    /** a tap on the row, from the screen's list */
    void performClick(PreferenceScreen screen) {
        if (!isEnabled() || !isSelectable()) return;
        onClick();
        if (mOnClickListener != null && mOnClickListener.onPreferenceClick(this)) return;
        PreferenceManager pm = getPreferenceManager();
        if (pm != null && screen != null && pm.lab$treeClick(screen, this)) return;
        if (mIntent != null) mContext.startActivity(mIntent);
    }

    // ---- the saved value ----
    public void setKey(String key) { mKey = key; }
    public String getKey() { return mKey; }
    public boolean hasKey() { return !TextUtils.isEmpty(mKey); }
    public boolean isPersistent() { return mPersistent; }
    protected boolean shouldPersist() { return mPreferenceManager != null && isPersistent() && hasKey(); }
    public void setPersistent(boolean p) { mPersistent = p; }
    protected boolean callChangeListener(Object newValue) { return mOnChangeListener == null || mOnChangeListener.onPreferenceChange(this, newValue); }
    public void setOnPreferenceChangeListener(OnPreferenceChangeListener l) { mOnChangeListener = l; }
    public OnPreferenceChangeListener getOnPreferenceChangeListener() { return mOnChangeListener; }
    public void setOnPreferenceClickListener(OnPreferenceClickListener l) { mOnClickListener = l; }
    public OnPreferenceClickListener getOnPreferenceClickListener() { return mOnClickListener; }
    public Context getContext() { return mContext; }
    public SharedPreferences getSharedPreferences() { return mPreferenceManager == null || getPreferenceDataStore() != null ? null : mPreferenceManager.getSharedPreferences(); }
    public SharedPreferences.Editor getEditor() { return mPreferenceManager == null || getPreferenceDataStore() != null ? null : mPreferenceManager.getSharedPreferences().edit(); }
    public boolean shouldCommit() { return mPreferenceManager != null; }
    public void setDefaultValue(Object v) { mDefaultValue = v; }
    protected void onSetInitialValue(boolean restorePersistedValue, Object defaultValue) {}
    private void dispatchSetInitialValue() {
        PreferenceDataStore ds = getPreferenceDataStore();
        if (ds != null) { onSetInitialValue(true, mDefaultValue); return; }
        boolean persist = shouldPersist();
        SharedPreferences sp = getSharedPreferences();
        if (!persist || sp == null || !sp.contains(mKey)) { if (mDefaultValue != null) onSetInitialValue(false, mDefaultValue); }
        else onSetInitialValue(true, null);
    }
    protected boolean persistString(String v) {
        if (!shouldPersist()) return false;
        if (TextUtils.equals(v, getPersistedString(null))) return true;
        PreferenceDataStore ds = getPreferenceDataStore();
        if (ds != null) ds.putString(mKey, v); else getEditor().putString(mKey, v).apply();
        return true;
    }
    protected String getPersistedString(String def) {
        if (!shouldPersist()) return def;
        PreferenceDataStore ds = getPreferenceDataStore(); if (ds != null) return ds.getString(mKey, def);
        try { return getSharedPreferences().getString(mKey, def); } catch (ClassCastException e) { return def; }
    }
    public boolean persistStringSet(Set<String> v) {
        if (!shouldPersist()) return false;
        if (v != null && v.equals(getPersistedStringSet(null))) return true;
        PreferenceDataStore ds = getPreferenceDataStore();
        if (ds != null) ds.putStringSet(mKey, v); else getEditor().putStringSet(mKey, v).apply();
        return true;
    }
    public Set<String> getPersistedStringSet(Set<String> def) {
        if (!shouldPersist()) return def;
        PreferenceDataStore ds = getPreferenceDataStore(); if (ds != null) return ds.getStringSet(mKey, def);
        try { return getSharedPreferences().getStringSet(mKey, def); } catch (ClassCastException e) { return def; }
    }
    protected boolean persistInt(int v) {
        if (!shouldPersist()) return false;
        if (v == getPersistedInt(~v)) return true;
        PreferenceDataStore ds = getPreferenceDataStore();
        if (ds != null) ds.putInt(mKey, v); else getEditor().putInt(mKey, v).apply();
        return true;
    }
    protected int getPersistedInt(int def) {
        if (!shouldPersist()) return def;
        PreferenceDataStore ds = getPreferenceDataStore(); if (ds != null) return ds.getInt(mKey, def);
        try { return getSharedPreferences().getInt(mKey, def); } catch (ClassCastException e) { return def; }
    }
    protected boolean persistFloat(float v) {
        if (!shouldPersist()) return false;
        if (v == getPersistedFloat(Float.NaN)) return true;
        PreferenceDataStore ds = getPreferenceDataStore();
        if (ds != null) ds.putFloat(mKey, v); else getEditor().putFloat(mKey, v).apply();
        return true;
    }
    protected float getPersistedFloat(float def) {
        if (!shouldPersist()) return def;
        PreferenceDataStore ds = getPreferenceDataStore(); if (ds != null) return ds.getFloat(mKey, def);
        try { return getSharedPreferences().getFloat(mKey, def); } catch (ClassCastException e) { return def; }
    }
    protected boolean persistLong(long v) {
        if (!shouldPersist()) return false;
        if (v == getPersistedLong(~v)) return true;
        PreferenceDataStore ds = getPreferenceDataStore();
        if (ds != null) ds.putLong(mKey, v); else getEditor().putLong(mKey, v).apply();
        return true;
    }
    protected long getPersistedLong(long def) {
        if (!shouldPersist()) return def;
        PreferenceDataStore ds = getPreferenceDataStore(); if (ds != null) return ds.getLong(mKey, def);
        try { return getSharedPreferences().getLong(mKey, def); } catch (ClassCastException e) { return def; }
    }
    protected boolean persistBoolean(boolean v) {
        if (!shouldPersist()) return false;
        if (v == getPersistedBoolean(!v)) return true;
        PreferenceDataStore ds = getPreferenceDataStore();
        if (ds != null) ds.putBoolean(mKey, v); else getEditor().putBoolean(mKey, v).apply();
        return true;
    }
    protected boolean getPersistedBoolean(boolean def) {
        if (!shouldPersist()) return def;
        PreferenceDataStore ds = getPreferenceDataStore(); if (ds != null) return ds.getBoolean(mKey, def);
        try { return getSharedPreferences().getBoolean(mKey, def); } catch (ClassCastException e) { return def; }
    }

    // ---- the tree ----
    public int compareTo(Preference other) {
        if (mOrder != other.mOrder) return mOrder < other.mOrder ? -1 : 1;
        if (mTitle == other.mTitle) return 0;
        if (mTitle == null) return 1;
        if (other.mTitle == null) return -1;
        return mTitle.toString().compareToIgnoreCase(other.mTitle.toString());
    }
    /** something the row shows changed: redraw the lists that show it */
    protected void notifyChanged() { for (Preference p = this; p != null; p = p.mParentGroup) if (p instanceof PreferenceScreen) ((PreferenceScreen) p).lab$refresh(); }
    protected void notifyHierarchyChanged() { notifyChanged(); }
    public PreferenceManager getPreferenceManager() { return mPreferenceManager; }
    protected void onAttachedToHierarchy(PreferenceManager pm) { mPreferenceManager = pm; mId = pm.lab$nextId(); dispatchSetInitialValue(); }
    protected void onAttachedToActivity() { registerDependency(); }
    long lab$id() { return mId; }
    protected Preference findPreferenceInHierarchy(String key) { return TextUtils.isEmpty(key) || mPreferenceManager == null ? null : mPreferenceManager.findPreference(key); }
    private void registerDependency() {
        if (TextUtils.isEmpty(mDependencyKey)) return;
        Preference p = findPreferenceInHierarchy(mDependencyKey);
        if (p != null) p.registerDependent(this);
        else Droid.log("W/Preference: dependency \"" + mDependencyKey + "\" not found for preference \"" + mKey + "\" (title: \"" + mTitle + "\")");
    }
    private void unregisterDependency() {
        if (mDependencyKey == null) return;
        Preference p = findPreferenceInHierarchy(mDependencyKey);
        if (p != null && p.mDependents != null) p.mDependents.remove(this);
    }
    private void registerDependent(Preference dependent) {
        if (mDependents == null) mDependents = new ArrayList<Preference>();
        if (!mDependents.contains(dependent)) mDependents.add(dependent);
        dependent.onDependencyChanged(this, shouldDisableDependents());
    }
    public void notifyDependencyChange(boolean disableDependents) {
        if (mDependents == null) return;
        for (Preference p : new ArrayList<Preference>(mDependents)) p.onDependencyChanged(this, disableDependents);
    }
    public void onDependencyChanged(Preference dependency, boolean disableDependent) {
        if (mDependencyMet == disableDependent) { mDependencyMet = !disableDependent; notifyDependencyChange(shouldDisableDependents()); notifyChanged(); }
    }
    public void onParentChanged(Preference parent, boolean disableChild) {
        if (mParentDependencyMet == disableChild) { mParentDependencyMet = !disableChild; notifyDependencyChange(shouldDisableDependents()); notifyChanged(); }
    }
    public boolean shouldDisableDependents() { return !isEnabled(); }
    public void setDependency(String key) { unregisterDependency(); mDependencyKey = key; if (mPreferenceManager != null) registerDependency(); }
    public String getDependency() { return mDependencyKey; }
    public PreferenceGroup getParent() { return mParentGroup; }
    protected void onPrepareForRemoval() { unregisterDependency(); }

    public String toString() {
        StringBuilder b = new StringBuilder();
        if (!TextUtils.isEmpty(mTitle)) b.append(mTitle).append(' ');
        if (!TextUtils.isEmpty(mSummary)) b.append(mSummary).append(' ');
        if (b.length() > 0) b.setLength(b.length() - 1);
        return b.toString();
    }
    public void saveHierarchyState(Bundle container) { dispatchSaveInstanceState(container); }
    protected void dispatchSaveInstanceState(Bundle container) { if (hasKey()) { Parcelable s = onSaveInstanceState(); if (s != null && s != AbsSavedState.EMPTY_STATE) container.putParcelable(mKey, s); } }
    protected Parcelable onSaveInstanceState() { return AbsSavedState.EMPTY_STATE; }
    public void restoreHierarchyState(Bundle container) { dispatchRestoreInstanceState(container); }
    protected void dispatchRestoreInstanceState(Bundle container) { if (hasKey()) { Parcelable s = container.getParcelable(mKey); if (s != null) onRestoreInstanceState(s); } }
    protected void onRestoreInstanceState(Parcelable state) {}
}
