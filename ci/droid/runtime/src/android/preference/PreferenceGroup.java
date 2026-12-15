package android.preference;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import java.util.*;

/** A preference that holds others (a screen or a category). */
public abstract class PreferenceGroup extends Preference {
    private final List<Preference> mList = new ArrayList<Preference>();
    private boolean mOrderingAsAdded = true;
    private int mCurrentOrder;
    private boolean mAttachedToActivity;

    public PreferenceGroup(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        android.content.res.TypedArray a = PrefAttrs.read(context, attrs, defStyleAttr, defStyleRes, "orderingFromXml");
        try { mOrderingAsAdded = a.getBoolean(0, true); } finally { a.recycle(); }
    }
    public PreferenceGroup(Context context, AttributeSet attrs, int defStyleAttr) { this(context, attrs, defStyleAttr, 0); }
    public PreferenceGroup(Context context, AttributeSet attrs) { this(context, attrs, 0); }

    public void setOrderingAsAdded(boolean a) { mOrderingAsAdded = a; }
    public boolean isOrderingAsAdded() { return mOrderingAsAdded; }
    public void addItemFromInflater(Preference p) { addPreference(p); }
    public int getPreferenceCount() { synchronized (mList) { return mList.size(); } }
    public Preference getPreference(int index) { synchronized (mList) { return mList.get(index); } }

    public boolean addPreference(Preference p) {
        synchronized (mList) { if (mList.contains(p)) return true; }
        if (p.getOrder() == DEFAULT_ORDER) {
            if (mOrderingAsAdded) p.setOrder(mCurrentOrder++);
            if (p instanceof PreferenceGroup) ((PreferenceGroup) p).setOrderingAsAdded(mOrderingAsAdded);
        }
        if (!onPrepareAddPreference(p)) return false;
        synchronized (mList) {
            int at = Collections.binarySearch(mList, p);
            if (at < 0) at = -at - 1; else { while (at < mList.size() && mList.get(at).compareTo(p) == 0) at++; }
            mList.add(at, p);
        }
        p.mParentGroup = this;
        PreferenceManager pm = getPreferenceManager();
        if (pm != null) p.onAttachedToHierarchy(pm);
        p.onParentChanged(this, shouldDisableDependents());
        if (mAttachedToActivity) p.onAttachedToActivity();
        notifyHierarchyChanged();
        return true;
    }
    public boolean removePreference(Preference p) { boolean r = removeInner(p); notifyHierarchyChanged(); return r; }
    private boolean removeInner(Preference p) {
        synchronized (mList) {
            p.onPrepareForRemoval();
            if (p.mParentGroup == this) p.mParentGroup = null;
            return mList.remove(p);
        }
    }
    public void removeAll() {
        synchronized (mList) { for (int i = mList.size() - 1; i >= 0; i--) removeInner(mList.get(0)); }
        notifyHierarchyChanged();
    }
    protected boolean onPrepareAddPreference(Preference p) { p.onParentChanged(this, shouldDisableDependents()); return true; }

    public Preference findPreference(CharSequence key) {
        if (key == null) return null;
        if (TextUtils.equals(getKey(), key)) return this;
        for (int i = 0, n = getPreferenceCount(); i < n; i++) {
            Preference p = getPreference(i);
            if (TextUtils.equals(p.getKey(), key)) return p;
            if (p instanceof PreferenceGroup) { Preference r = ((PreferenceGroup) p).findPreference(key); if (r != null) return r; }
        }
        return null;
    }
    protected boolean isOnSameScreenAsChildren() { return true; }

    @Override protected void onAttachedToHierarchy(PreferenceManager pm) {
        super.onAttachedToHierarchy(pm);
        for (int i = 0, n = getPreferenceCount(); i < n; i++) getPreference(i).onAttachedToHierarchy(pm);
    }
    protected void onAttachedToActivity() {
        super.onAttachedToActivity();
        mAttachedToActivity = true;
        for (int i = 0, n = getPreferenceCount(); i < n; i++) getPreference(i).onAttachedToActivity();
    }
    protected void onPrepareForRemoval() { super.onPrepareForRemoval(); mAttachedToActivity = false; }
    public void notifyDependencyChange(boolean disableDependents) {
        super.notifyDependencyChange(disableDependents);
        for (int i = 0, n = getPreferenceCount(); i < n; i++) getPreference(i).onParentChanged(this, disableDependents);
    }
    void sortPreferences() { synchronized (mList) { Collections.sort(mList); } }
    protected void dispatchSaveInstanceState(Bundle container) {
        super.dispatchSaveInstanceState(container);
        for (int i = 0, n = getPreferenceCount(); i < n; i++) getPreference(i).dispatchSaveInstanceState(container);
    }
    protected void dispatchRestoreInstanceState(Bundle container) {
        super.dispatchRestoreInstanceState(container);
        for (int i = 0, n = getPreferenceCount(); i < n; i++) getPreference(i).dispatchRestoreInstanceState(container);
    }
}
